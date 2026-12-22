package com.swiggyclone.core.designsystem.icon

import androidx.annotation.DrawableRes
import com.swiggyclone.core.designsystem.R

/**
 * The 50 outline icons from Figma page "13 · Icons & imagery" (`Icon/…`), as 24 dp vector drawables
 * `res/drawable/core_designsystem_ic_*`. Drawn in neutral/950; tint at use.
 */
object AppIcons {
    @DrawableRes val ArrowLeft = R.drawable.core_designsystem_ic_arrow_left
    @DrawableRes val Bag = R.drawable.core_designsystem_ic_bag
    @DrawableRes val Bank = R.drawable.core_designsystem_ic_bank
    @DrawableRes val Bell = R.drawable.core_designsystem_ic_bell
    @DrawableRes val Bolt = R.drawable.core_designsystem_ic_bolt
    @DrawableRes val Camera = R.drawable.core_designsystem_ic_camera
    @DrawableRes val Card = R.drawable.core_designsystem_ic_card
    @DrawableRes val Cart = R.drawable.core_designsystem_ic_cart
    @DrawableRes val Cash = R.drawable.core_designsystem_ic_cash
    @DrawableRes val Chat = R.drawable.core_designsystem_ic_chat
    @DrawableRes val Check = R.drawable.core_designsystem_ic_check
    @DrawableRes val ChevronDown = R.drawable.core_designsystem_ic_chevron_down
    @DrawableRes val ChevronRight = R.drawable.core_designsystem_ic_chevron_right
    @DrawableRes val ChevronUp = R.drawable.core_designsystem_ic_chevron_up
    @DrawableRes val Clock = R.drawable.core_designsystem_ic_clock
    @DrawableRes val Close = R.drawable.core_designsystem_ic_close
    @DrawableRes val Dineout = R.drawable.core_designsystem_ic_dineout
    @DrawableRes val Edit = R.drawable.core_designsystem_ic_edit
    @DrawableRes val Food = R.drawable.core_designsystem_ic_food
    @DrawableRes val Gift = R.drawable.core_designsystem_ic_gift
    @DrawableRes val Gps = R.drawable.core_designsystem_ic_gps
    @DrawableRes val Heart = R.drawable.core_designsystem_ic_heart
    @DrawableRes val Help = R.drawable.core_designsystem_ic_help
    @DrawableRes val Home = R.drawable.core_designsystem_ic_home
    @DrawableRes val Info = R.drawable.core_designsystem_ic_info
    @DrawableRes val Leaf = R.drawable.core_designsystem_ic_leaf
    @DrawableRes val Location = R.drawable.core_designsystem_ic_location
    @DrawableRes val LocationFilled = R.drawable.core_designsystem_ic_location_filled
    @DrawableRes val MenuBook = R.drawable.core_designsystem_ic_menu_book
    @DrawableRes val Mic = R.drawable.core_designsystem_ic_mic
    @DrawableRes val Minus = R.drawable.core_designsystem_ic_minus
    @DrawableRes val MoreVertical = R.drawable.core_designsystem_ic_more_vertical
    @DrawableRes val Offer = R.drawable.core_designsystem_ic_offer
    @DrawableRes val One = R.drawable.core_designsystem_ic_one
    @DrawableRes val Percent = R.drawable.core_designsystem_ic_percent
    @DrawableRes val Phone = R.drawable.core_designsystem_ic_phone
    @DrawableRes val Plus = R.drawable.core_designsystem_ic_plus
    @DrawableRes val Refresh = R.drawable.core_designsystem_ic_refresh
    @DrawableRes val Scooter = R.drawable.core_designsystem_ic_scooter
    @DrawableRes val Search = R.drawable.core_designsystem_ic_search
    @DrawableRes val Share = R.drawable.core_designsystem_ic_share
    @DrawableRes val Sliders = R.drawable.core_designsystem_ic_sliders
    @DrawableRes val Sort = R.drawable.core_designsystem_ic_sort
    @DrawableRes val Star = R.drawable.core_designsystem_ic_star
    @DrawableRes val Store = R.drawable.core_designsystem_ic_store
    @DrawableRes val Ticket = R.drawable.core_designsystem_ic_ticket
    @DrawableRes val Train = R.drawable.core_designsystem_ic_train
    @DrawableRes val User = R.drawable.core_designsystem_ic_user
    @DrawableRes val Wallet = R.drawable.core_designsystem_ic_wallet
    @DrawableRes val WifiOff = R.drawable.core_designsystem_ic_wifi_off

    /** Every icon with its Figma name, for the catalog. */
    val all: List<Pair<String, Int>> = listOf("arrow-left" to ArrowLeft, "bag" to Bag, "bank" to Bank, "bell" to Bell, "bolt" to Bolt, "camera" to Camera, "card" to Card, "cart" to Cart, "cash" to Cash, "chat" to Chat, "check" to Check, "chevron-down" to ChevronDown, "chevron-right" to ChevronRight, "chevron-up" to ChevronUp, "clock" to Clock, "close" to Close, "dineout" to Dineout, "edit" to Edit, "food" to Food, "gift" to Gift, "gps" to Gps, "heart" to Heart, "help" to Help, "home" to Home, "info" to Info, "leaf" to Leaf, "location" to Location, "location-filled" to LocationFilled, "menu-book" to MenuBook, "mic" to Mic, "minus" to Minus, "more-vertical" to MoreVertical, "offer" to Offer, "one" to One, "percent" to Percent, "phone" to Phone, "plus" to Plus, "refresh" to Refresh, "scooter" to Scooter, "search" to Search, "share" to Share, "sliders" to Sliders, "sort" to Sort, "star" to Star, "store" to Store, "ticket" to Ticket, "train" to Train, "user" to User, "wallet" to Wallet, "wifi-off" to WifiOff)
}
