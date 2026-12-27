package com.alphahookan.cafe.viewmodel

import androidx.lifecycle.ViewModel
import com.alphahookan.cafe.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CafeUiState(
    val menuItems: List<MenuItem> = emptyList(),
    val selectedCategory: CategoryType? = null,
    val searchQuery: String = "",
    val cartItems: List<CartItem> = emptyList(),
    val selectedDeliveryType: DeliveryType = DeliveryType.EXPRESS_COURIER,
    val activeOrder: ActiveOrder? = null,
    val tableBookings: List<TableBooking> = emptyList(),
    val birthdayBookings: List<BirthdayRoomBooking> = emptyList(),
    val communityMessages: List<ChatMessage> = emptyList(),
    val managerMessages: List<ChatMessage> = emptyList(),
    val galleryItems: List<GalleryItem> = emptyList(),
    val userNotificationMessage: String? = null
)

class CafeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(CafeUiState())
    val uiState: StateFlow<CafeUiState> = _uiState.asStateFlow()

    init {
        loadSampleData()
    }

    private fun loadSampleData() {
        val sampleList = listOf(
            // Hot Beverages
            MenuItem("h1", "اسپرسو سینگل ۱۰۰٪ عربیکا", "عصاره‌گیری از دانه‌های برشته‌کاری شده تخصص کافه آلفا", 65000, CategoryType.HOT_BEVERAGES, "☕", isPopular = true),
            MenuItem("h2", "کاپوچینو دبل شات آلفا", "اسپرسو دبل، فوم شیر مخملی و پودر دارچین/کاکائو", 95000, CategoryType.HOT_BEVERAGES, "🥛"),
            MenuItem("h3", "کارامل ماکیاتو ویژه", "ترکیب قهوه غلیظ، شیر بخارپز و سس کارامل اختصاصی", 110000, CategoryType.HOT_BEVERAGES, "🍯", isPopular = true),
            MenuItem("h4", "قهوه ترک سنتی آلفا", "دم‌آوری شده در جذوه مسی روی شن داغ همراه باسلوق", 75000, CategoryType.HOT_BEVERAGES, "🫖"),
            MenuItem("h5", "هات چاکلت بلژیکی VIP", "شکلات تلخ ۷۰٪ بلژیکی خالص همراه خامه هم‌زده", 120000, CategoryType.HOT_BEVERAGES, "🍫"),

            // Cold Beverages
            MenuItem("c1", "ماکتیل آلفا گولد (ورقه طلا)", "مخلوط انبه، پشن فروت، لیمو تازه و ورقه‌های طلای خوراکی", 185000, CategoryType.COLD_BEVERAGES, "✨", isPopular = true),
            MenuItem("c2", "بلو لاگون اسپشال", "سودا، بلوبری، لیمو و عصاره بلوکوراسائو غنی شده", 130000, CategoryType.COLD_BEVERAGES, "🍹"),
            MenuItem("c3", "کلد برو (قهوه سرد دم ۱۰ ساعته)", "عصاره‌گیری سرد با طعم‌یادهای شکلاتی و آجیلی", 120000, CategoryType.COLD_BEVERAGES, "🧋"),
            MenuItem("c4", "موهیتو بری طبیعی", "نعنا تازه، لیمو سنگی، عصاره شاه‌توت و سودا", 115000, CategoryType.COLD_BEVERAGES, "🍓"),
            MenuItem("c5", "آیس لاتیل وانیل آلفا", "قهوه اسپرسو سرد، شیر کامل و عصاره وانیل طبیعی", 125000, CategoryType.COLD_BEVERAGES, "🧊"),

            // Special Hookah
            MenuItem("hk1", "قلیان اسپشال آلفا هوکان (تنه برنجی VIP)", "سرو شده در سری میوه طبیعی (آناناس/پرتقال) با طعم دلخواه و سرویس کامل", 390000, CategoryType.HOOKAH_SPECIAL, "💨", isPopular = true),
            MenuItem("hk2", "قلیان سیب یخ لاکچری", "طعم کلاسیک و خنک سیب یخ با سرویس چای آلبالو و تنقلات VIP", 320000, CategoryType.HOOKAH_SPECIAL, "🍏"),
            MenuItem("hk3", "قلیان بلوبری نعنا ویژه سالن", "سرویس ویژه ترکیبی با چای عطری، نبات و شیرینی", 340000, CategoryType.HOOKAH_SPECIAL, "🫐"),
            MenuItem("hk4", "قلیان آدامس دارچین آلفا", "طعم معطر و ماندگار با سری سرامیکی حرفه‌ای", 310000, CategoryType.HOOKAH_SPECIAL, "🌿"),

            // Desserts
            MenuItem("d1", "چیزکیک نیویورکی با سس توت‌فرنگی", "بافت بسیار لطیف همراه سس توت‌فرنگی تازه ارگانیک", 135000, CategoryType.DESSERTS, "🍰", isPopular = true),
            MenuItem("d2", "تارت شکلات تلخ و فندق", "شکلات تلخ ۸۵٪ و فندق تست شده روی نان تارت ترد", 145000, CategoryType.DESSERTS, "🥧"),
            MenuItem("d3", "وافل بلژیکی گرم با بستنی", "وافل تازه پخته شده با دو اسکوپ بستنی وانیلی و سس نوتلا", 160000, CategoryType.DESSERTS, "🧇"),
            MenuItem("d4", "کیک رد ولوت اختصاصی آلفا", "کیک مخمل قرمز با کرم چیز لاغر و تزئینات پودری", 130000, CategoryType.DESSERTS, "🎂"),

            // Food & Fingerfood
            MenuItem("f1", "پنی‌نی استیک آلفا هوکان", "فیله گوساله مرینیت شده، پنیر گودا و قارچ سوتئ شده در نان چاباتا", 240000, CategoryType.FOOD_SNACK, "🥪", isPopular = true),
            MenuItem("f2", "پاستا آلفردو با فیله مرغ", "پنه گندم، فیله مرغ گریل، سس آلفردو خامه و پنیر پارمزان", 260000, CategoryType.FOOD_SNACK, "🍝"),
            MenuItem("f3", "سیب‌زمینی ویژه با سس آلفا", "سیب‌زمینی سرخ‌شده ترد با دیپ پنیر گرم و ادویه مخصوص", 150000, CategoryType.FOOD_SNACK, "🍟"),
            MenuItem("f4", "نان سیر اختصاصی آلفا", "خمیر تازه با سیر رنده‌شده، سبزیجات معطر و پنیر موزارلا", 130000, CategoryType.FOOD_SNACK, "🍕")
        )

        val sampleTableBookings = listOf(
            TableBooking(
                id = "TBL-8841",
                customerName = "مهرشاد کریمی",
                phoneNumber = "09123456789",
                guestsCount = 4,
                dateStr = "امشب - ۱۴۰۳/۰۸/۲۴",
                timeStr = "ساعت ۲۰:۳۰",
                area = "فضای باز / تراس",
                status = "رزرو تایید شد ✅"
            )
        )

        val sampleBirthdayBooking = listOf(
            BirthdayRoomBooking(
                id = "BTH-1029",
                customerName = "سارا حسینی",
                phoneNumber = "09901234567",
                dateStr = "فردا شب",
                timeStr = "ساعت ۱۹:۰۰ الی ۲۲:۰۰",
                guestCount = 10,
                decorationStyle = "بادکنک‌آرایی و دیزاین طلایی-مشکی VIP",
                includesCake = true,
                includesLiveMusic = true,
                specialDescription = "سورپرایز تولد ۲۵ سالگی، تم طلایی مشکی",
                status = "اتاق آماده رزرو تایید شده 🎉"
            )
        )

        val sampleCommunityChat = listOf(
            ChatMessage("1", "سارا مهدوی", "سلام به همه اعضای کافه آلفا هوکان! ماکتیل ورقه طلای اینجا فوق‌العاده‌ست ✨", "دیروز، ۲۱:۱۵"),
            ChatMessage("2", "ارشیا تهرانی", "محیط تراس و قلیان اسپشال آلفا بی‌نظیره، مدیریت عالی جناب آقای حسین سیاهی دستشون درد نکنه 🌿", "امروز، ۱۴:۳۰"),
            ChatMessage("3", "نیلوفر راد", "کسی امشب برنامه موسیقی زنده کافه هست؟", "امروز، ۱۷:۱۰")
        )

        val sampleManagerChat = listOf(
            ChatMessage(
                id = "m1",
                senderName = CafeManagementInfo.MANAGER_NAME,
                messageText = "سلام و درود بر شما! من حسین سیاهی، مدیر مجموعه کافه آلفا هوکان هستم. بسیار خوشحالم که میزبان شما در اپلیکیشن و کافه ما هستید. هرگونه نظر، انتقاد یا هماهنگی برای رزروهای VIP دارید بفرمایید.",
                timestampStr = "سیستم، رسمی",
                isFromManager = true
            )
        )

        val sampleGallery = listOf(
            GalleryItem("g1", "سالن اصلی VIP", "طراحی لوکس و مدرن با نورپردازی گرم", "🏛️", "سالن"),
            GalleryItem("g2", "تراس & فضای باز", "مناسب برای دورهمی‌های عصرانه و دلنشین", "🌿", "تراس"),
            GalleryItem("g3", "اتاق تولد اختصاصی", "دیزاین کامل با تم طلایی-مشکی و سیستم صوتی", "🥳", "مراسم"),
            GalleryItem("g4", "بار سرد و ماکتیل گولد", "تهیه شده از تازه‌ترین میوه‌ها و ورق طلای خوراکی", "✨", "بار"),
            GalleryItem("g5", "قلیان اسپشال تنه برنجی", "سرویس کامل همراه چای دبش و تنقلات VIP", "💨", "قلیان"),
            GalleryItem("g6", "چیزکیک نیویورکی تازه", "پخت روزانه توسط سرآشپز ارشد کافه آلفا", "🍰", "دسر")
        )

        _uiState.update {
            it.copy(
                menuItems = sampleList,
                tableBookings = sampleTableBookings,
                birthdayBookings = sampleBirthdayBooking,
                communityMessages = sampleCommunityChat,
                managerMessages = sampleManagerChat,
                galleryItems = sampleGallery
            )
        }
    }

    fun selectCategory(category: CategoryType?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun addToCart(item: MenuItem) {
        _uiState.update { currentState ->
            val existingIndex = currentState.cartItems.indexOfFirst { it.item.id == item.id }
            val updatedList = currentState.cartItems.toMutableList()
            if (existingIndex >= 0) {
                val currentQuantity = updatedList[existingIndex].quantity
                updatedList[existingIndex] = updatedList[existingIndex].copy(quantity = currentQuantity + 1)
            } else {
                updatedList.add(CartItem(item = item, quantity = 1))
            }
            currentState.copy(
                cartItems = updatedList,
                userNotificationMessage = "«${item.name}» به سبد خرید اضافه شد 🛒"
            )
        }
    }

    fun removeFromCart(item: MenuItem) {
        _uiState.update { currentState ->
            val existingIndex = currentState.cartItems.indexOfFirst { it.item.id == item.id }
            if (existingIndex < 0) return@update currentState
            val updatedList = currentState.cartItems.toMutableList()
            val currentQuantity = updatedList[existingIndex].quantity
            if (currentQuantity > 1) {
                updatedList[existingIndex] = updatedList[existingIndex].copy(quantity = currentQuantity - 1)
            } else {
                updatedList.removeAt(existingIndex)
            }
            currentState.copy(cartItems = updatedList)
        }
    }

    fun clearCart() {
        _uiState.update { it.copy(cartItems = emptyList()) }
    }

    fun setDeliveryType(type: DeliveryType) {
        _uiState.update { it.copy(selectedDeliveryType = type) }
    }

    fun submitOrder(addressOrTable: String) {
        val state = _uiState.value
        if (state.cartItems.isEmpty()) return

        val subtotal = state.cartItems.sumOf { it.totalPriceTomans }
        val order = ActiveOrder(
            orderId = "HOO-" + (1000..9999).random(),
            items = state.cartItems,
            subtotalTomans = subtotal,
            deliveryType = state.selectedDeliveryType,
            deliveryFeeTomans = state.selectedDeliveryType.feeTomans,
            addressOrTable = addressOrTable.ifBlank { "ثبت شده از اپلیکیشن" },
            status = OrderStatus.RECEIVED
        )

        _uiState.update {
            it.copy(
                cartItems = emptyList(),
                activeOrder = order,
                userNotificationMessage = "سفارش شما با موفقیت ثبت شد! 🎉"
            )
        }
    }

    fun advanceOrderStatus() {
        val currentOrder = _uiState.value.activeOrder ?: return
        val nextStatus = when (currentOrder.status) {
            OrderStatus.RECEIVED -> OrderStatus.PREPARING
            OrderStatus.PREPARING -> OrderStatus.ON_THE_WAY
            OrderStatus.ON_THE_WAY -> OrderStatus.DELIVERED
            OrderStatus.DELIVERED -> OrderStatus.DELIVERED
        }
        _uiState.update {
            it.copy(activeOrder = currentOrder.copy(status = nextStatus))
        }
    }

    fun addTableBooking(name: String, phone: String, guests: Int, date: String, time: String, area: String) {
        val newBooking = TableBooking(
            customerName = name,
            phoneNumber = phone,
            guestsCount = guests,
            dateStr = date,
            timeStr = time,
            area = area
        )
        _uiState.update {
            it.copy(
                tableBookings = listOf(newBooking) + it.tableBookings,
                userNotificationMessage = "رزرو میز با موفقیت ثبت گردید 🍽️"
            )
        }
    }

    fun addBirthdayBooking(
        name: String,
        phone: String,
        date: String,
        time: String,
        guests: Int,
        decoration: String,
        cake: Boolean,
        music: Boolean,
        desc: String
    ) {
        val newBooking = BirthdayRoomBooking(
            customerName = name,
            phoneNumber = phone,
            dateStr = date,
            timeStr = time,
            guestCount = guests,
            decorationStyle = decoration,
            includesCake = cake,
            includesLiveMusic = music,
            specialDescription = desc
        )
        _uiState.update {
            it.copy(
                birthdayBookings = listOf(newBooking) + it.birthdayBookings,
                userNotificationMessage = "رزرو اختصاصی اتاق تولد با موفقیت ثبت شد! 🥳"
            )
        }
    }

    fun sendCommunityMessage(text: String, sender: String = "شما (مهمان کافه)") {
        if (text.isBlank()) return
        val newMessage = ChatMessage(
            id = "msg-" + System.currentTimeMillis(),
            senderName = sender,
            messageText = text,
            timestampStr = "همین الان",
            isCurrentUser = true
        )
        _uiState.update {
            it.copy(communityMessages = it.communityMessages + newMessage)
        }
    }

    fun sendManagerMessage(text: String, sender: String = "شما") {
        if (text.isBlank()) return
        val userMsg = ChatMessage(
            id = "m-user-" + System.currentTimeMillis(),
            senderName = sender,
            messageText = text,
            timestampStr = "همین الان",
            isCurrentUser = true
        )
        val managerReply = ChatMessage(
            id = "m-reply-" + System.currentTimeMillis(),
            senderName = CafeManagementInfo.MANAGER_NAME,
            messageText = "با سلام و احترام، پیام شما دریافت شد. جناب آقای حسین سیاهی (مدیریت مجموعه) شخصاً درخواست شما را بررسی و پیگیری خواهند کرد.",
            timestampStr = "پاسخ مدیریت",
            isFromManager = true
        )
        _uiState.update {
            it.copy(managerMessages = it.managerMessages + userMsg + managerReply)
        }
    }

    fun dismissNotification() {
        _uiState.update { it.copy(userNotificationMessage = null) }
    }
}
