package com.example.ternakku.app.navigation

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val HEWAN = "hewan"
    const val HEWAN_DETAIL = "hewan/{id}"
    const val HEWAN_FORM = "hewan/form?editId={editId}"
    const val PROFILE = "profile"

    fun detail(id: Int) = "hewan/$id"
    fun form(editId: Int? = null) = editId?.let { "hewan/form?editId=$it" } ?: "hewan/form"
}
