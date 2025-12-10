package com.pomaskin.rustore.navigation

object Routes {
    const val Main = "main"
    const val Hello = "hello"
    const val Apps = "apps"
    const val card = "card"

    fun cardRoute(appId: String) = "$card/$appId"
    const val cardPattern = "$card/{appId}"
}
