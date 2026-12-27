# طرح پیاده‌سازی امکانات جدید اپلیکیشن «کافه آلفا هوکان»

در این فاز، امکانات جدید زیر مطابق درخواست کاربر به اپلیکیشن اضافه خواهد شد:

## بخش‌های جدید و تغییرات پیشنهادی

### ۱. معرفی مدیریت مجموعه (آقای حسین سیاهی)
- اضافه شدن کارت ویژه‌ی معرفی مدیریت در صفحه اصلی (Home) و بخش درباره ما:
  > **مدیریت مجموعه: جناب آقای حسین سیاهی**
  > میزبان لحظات ناب شما در کافه آلفا هوکان | مدیریت و نظارت بر کیفیت خدمات VIP

### ۲. چت روم بین اعضا و مشتریان کافه (Members Chat Room)
- **[NEW] [CommunityChatScreen.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/ui/screens/CommunityChatScreen.kt)**
  - فضایی برای تعامل اعضا، تبادل نظر، ارسال پیام عمومی و اشتراک‌گذاری تجربیات حضور در کافه با پیام‌های دمو و قابلیت ارسال پیام زنده.

### ۳. چت مستقیم با مدیر مجموعه (Direct Chat with Manager)
- **[NEW] [ManagerChatScreen.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/ui/screens/ManagerChatScreen.kt)**
  - ارتباط مستقیم مشتریان با آقای حسین سیاهی جهت ثبت انتقادات، پیشنهادات، هماهنگی‌های خاص و رزروهای ویژه با پاسخگویی دمو.

### ۴. گالری تصاویر و دموی محیط کافه (Cafe Photo Gallery & Demo)
- **[NEW] [GalleryScreen.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/ui/screens/GalleryScreen.kt)**
  - گالری تصاویر لاکچری کافه آلفا هوکان (محیط داخلی سالن، تراس اختصاصی، اتاق تولد VIP، بار و قلیان‌های اسپشال) با قابلیت تور دموی تصویری جهت نمایش به مشتریان.

### ۵. به‌روزرسانی مدل‌ها، ویومدل و مسیریابی (Navigation & ViewModel Updates)
- **[MODIFY] [Models.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/model/Models.kt)**: اضافه کردن مدل‌های پیام چت (`ChatMessage`) و گالری عکس (`GalleryItem`).
- **[MODIFY] [CafeViewModel.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/viewmodel/CafeViewModel.kt)**: افزودن وضعیت‌های چت اعضا، چت مدیر و تصاویر گالری با دموهای جذاب.
- **[MODIFY] [CommonComponents.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/ui/components/CommonComponents.kt)**: آپدیت Bottom Navigation و آیتم‌های منو برای دسترسی به بخش‌های جدید چت و گالری.
- **[MODIFY] [HomeScreen.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/ui/screens/HomeScreen.kt)**: اضافه شدن بنر معرفی مدیریت (آقای حسین سیاهی) و میانبرهای گالری و چت.
- **[MODIFY] [MainActivity.kt](file:///C:/Users/pc_soft24/StudioProjects/cofe_hosien/src/main/java/com/alphahookan/cafe/MainActivity.kt)**: اضافه کردن مسیرهای ناوبری جدید.

---

## برنامه راستی‌آزمایی (Verification Plan)
- بررسی و تحلیل کامپایل فایل‌های جدید با ابزار `analyze_file`.
- تست هماهنگی ناوبری و کارکرد صحیح ارسال پیام در چت‌ها و نمایش تصاویر گالری دمو.
