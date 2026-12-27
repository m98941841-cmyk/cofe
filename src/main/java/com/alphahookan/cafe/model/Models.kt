package com.alphahookan.cafe.model

enum class CategoryType(val id: String, val titleFa: String, val iconEmoji: String) {
    HOT_BEVERAGES("hot", "نوشیدنی‌های گرم", "☕"),
    COLD_BEVERAGES("cold", "بار سرد & ماکتیل", "🍹"),
    HOOKAH_SPECIAL("hookah", "قلیان‌های اختصاصی آلفا", "💨"),
    DESSERTS("dessert", "دسر & کیک‌های تازه", "🍰"),
    FOOD_SNACK("food", "فینگرفود & میان‌وعده", "🍔")
}

data class MenuItem(
    val id: String,
    val name: String,
    val description: String,
    val priceTomans: Long,
    val category: CategoryType,
    val emojiIcon: String,
    val isPopular: Boolean = false,
    val prepTimeMinutes: Int = 15
)

data class CartItem(
    val item: MenuItem,
    var quantity: Int = 1,
    var note: String = ""
) {
    val totalPriceTomans: Long
        get() = item.priceTomans * quantity
}

enum class DeliveryType(val titleFa: String, val description: String, val feeTomans: Long) {
    EXPRESS_COURIER("پیک اختصاصی کافه", "تحویل گرم و سریع در محل شما با پیک آلفا", 35000),
    TAKEAWAY("تحویل حضوری (Takeaway)", "دریافت حضوری از درب کافه آلفا هوکان", 0),
    AT_TABLE("سفارش سر میز کافه", "تحویل روی میز شما داخل سالن یا تراس کافه", 0)
}

enum class OrderStatus(val titleFa: String, val progress: Float, val iconEmoji: String) {
    RECEIVED("سفارش ثبت شد", 0.25f, "📝"),
    PREPARING("در حال آماده‌سازی در بار/آشپزخانه", 0.50f, "👨‍🍳"),
    ON_THE_WAY("تحویل به پیک سریع آلفا & در راه", 0.75f, "🛵"),
    DELIVERED("تحویل داده شد - نوش جان!", 1.00f, "✨")
}

data class TableBooking(
    val id: String = "TBL-" + System.currentTimeMillis().toString().takeLast(5),
    val customerName: String,
    val phoneNumber: String,
    val guestsCount: Int,
    val dateStr: String,
    val timeStr: String,
    val area: String,
    val status: String = "تایید اولیه آنلاین"
)

data class BirthdayRoomBooking(
    val id: String = "BTH-" + System.currentTimeMillis().toString().takeLast(5),
    val customerName: String,
    val phoneNumber: String,
    val dateStr: String,
    val timeStr: String,
    val guestCount: Int,
    val decorationStyle: String,
    val includesCake: Boolean,
    val includesLiveMusic: Boolean,
    val specialDescription: String,
    val estimatedPriceTomans: Long = 1800000,
    val status: String = "رزرو اتاق ثبت شد"
)

data class ActiveOrder(
    val orderId: String,
    val items: List<CartItem>,
    val subtotalTomans: Long,
    val deliveryType: DeliveryType,
    val deliveryFeeTomans: Long,
    val addressOrTable: String,
    val status: OrderStatus,
    val estimatedMinutes: Int = 25
) {
    val grandTotalTomans: Long
        get() = subtotalTomans + deliveryFeeTomans
}

// New Models for Chat and Gallery
data class ChatMessage(
    val id: String,
    val senderName: String,
    val messageText: String,
    val timestampStr: String,
    val isFromManager: Boolean = false,
    val isCurrentUser: Boolean = false
)

data class GalleryItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val emojiOrBadge: String,
    val category: String
)

object CafeManagementInfo {
    const val MANAGER_NAME = "جناب آقای حسین سیاهی"
    const val MANAGER_TITLE = "مدیریت ارشد مجموعه کافه آلفا هوکان"
    const val MANAGER_MESSAGE = "«افتخار میزبان شما بودن در فضایی لاکچری و رویایی، هدف اصلی ماست. همواره پذیرای نظرات و ایده‌های ارزشمند شما سروران گرامی هستم.»"
}
