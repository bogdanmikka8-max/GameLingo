package com.example.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SubscriptionPlan(
    val id: String,
    val title: String,
    val price: String,
    val period: String,
    val badge: String? = null,
    val description: String
)

class BillingManager(context: Context) {

    companion object {
        const val PRODUCT_PRO_MONTHLY = "gamelingo_pro_monthly"
        const val PRODUCT_PRO_YEARLY = "gamelingo_pro_yearly"

        val AVAILABLE_PLANS = listOf(
            SubscriptionPlan(
                id = PRODUCT_PRO_MONTHLY,
                title = "Pro Monthly",
                price = "150 ₽/мес",
                period = "150 ₽/month",
                badge = null,
                description = "Unlimited translations, No ads, Overlay priority"
            ),
            SubscriptionPlan(
                id = PRODUCT_PRO_YEARLY,
                title = "Pro Yearly",
                price = "999 ₽/год",
                period = "999 ₽/year",
                badge = "Save 44%",
                description = "Unlimited translations, No ads, Overlay priority, Offline dictionary (coming soon)"
            )
        )
    }

    private val prefs = context.getSharedPreferences("gamelingo_billing", Context.MODE_PRIVATE)

    private val _isPremium = MutableStateFlow(prefs.getBoolean("is_pro_user", false))
    val isPremium: StateFlow<Boolean> = _isPremium.asStateFlow()

    fun setPremium(premium: Boolean) {
        prefs.edit().putBoolean("is_pro_user", premium).apply()
        _isPremium.value = premium
    }

    fun togglePremium() {
        setPremium(!_isPremium.value)
    }
}
