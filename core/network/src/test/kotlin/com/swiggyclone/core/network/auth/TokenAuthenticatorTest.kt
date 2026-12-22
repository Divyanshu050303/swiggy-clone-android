package com.swiggyclone.core.network.auth

import com.swiggyclone.core.network.client.NetworkConfig
import com.swiggyclone.core.network.config.ApiEnvironment
import com.swiggyclone.core.network.error.ErrorMapper
import com.swiggyclone.core.network.serialization.JsonConfig
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class TokenAuthenticatorTest {
    private val server = MockWebServer()
    private val tokens = FakeTokens(access = "old", refresh = "r1")
    private lateinit var client: OkHttpClient

    @Before fun setUp() {
        server.start()
        val json = JsonConfig.default
        val config = NetworkConfig(server.url("/").toString(), "1.0", ApiEnvironment.Dev, isDebug = false)
        val bare = OkHttpClient()
        val manager = TokenRefreshManager(tokens, json, config) { bare }
        client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(tokens))
            .authenticator(TokenAuthenticator(tokens, manager, ErrorMapper(json)))
            .build()
    }

    @After fun tearDown() = server.shutdown()

    private fun get() = client.newCall(Request.Builder().url(server.url("/api/v1/home/feed")).build()).execute()

    @Test fun `401 refreshes once and retries with the new token`() {
        server.enqueue(MockResponse().setResponseCode(401))
        server.enqueue(MockResponse().setBody("""{"accessToken":"new"}"""))
        server.enqueue(MockResponse().setBody("{}"))

        assertEquals(200, get().code)

        assertEquals("Bearer old", server.takeRequest().getHeader("Authorization"))
        val refresh = server.takeRequest()
        assertEquals("/auth/refresh", refresh.path)
        assertEquals("""{"refreshToken":"r1","app":"swiggy-clone-android"}""", refresh.body.readUtf8())
        assertEquals("Bearer new", server.takeRequest().getHeader("Authorization"))
        assertEquals("new", tokens.access)
    }

    @Test fun `deactivated user ends the session without refreshing`() {
        server.enqueue(MockResponse().setResponseCode(401).setBody("""{"error":{"code":"user_deactivated"}}"""))

        assertEquals(401, get().code)
        assertEquals(1, server.requestCount)
        assertTrue(tokens.endedDeactivated == true)
    }

    @Test fun `failed refresh ends the session as expired`() {
        server.enqueue(MockResponse().setResponseCode(401))
        server.enqueue(MockResponse().setResponseCode(401))

        assertEquals(401, get().code)
        assertEquals(false, tokens.endedDeactivated)
    }

    private class FakeTokens(var access: String?, var refresh: String?) : TokenProvider {
        var endedDeactivated: Boolean? = null
        override fun accessToken() = access
        override fun refreshToken() = refresh
        override fun onTokenRefreshed(accessToken: String) { access = accessToken }
        override fun onSessionEnded(deactivated: Boolean) { endedDeactivated = deactivated; access = null; refresh = null }
    }
}
