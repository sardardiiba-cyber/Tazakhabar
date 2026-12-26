# معماری هدف

## لایه‌ها
```
Compose UI (feature screens)
        |
ViewModels / UI State
        |
Domain (models + use cases)
        |
Repository interfaces
        |
Data implementations (local / remote)
```

## قواعد
- UI مستقیماً به Retrofit، Room یا SDK بیرونی وابسته نمی‌شود.
- هر منبع داده پشت interface قرار می‌گیرد تا backend بعداً قابل تعویض باشد.
- مدل‌های API با مدل‌های دامنه یکی فرض نمی‌شوند.
- وضعیت بارگیری، خطا، دادهٔ خالی و دادهٔ cacheشده باید در UI قابل نمایش باشد.
- دسترسی‌های حساس و عملیات حساب کاربری باید حداقل‌گرا و قابل ممیزی باشند.
- قابلیت‌های تأییدنشده قبل از مشاهده یا آزمون، فعال و قطعی فرض نمی‌شوند.

## ویژگی‌های هدف (موقت)
home, categories, search, article detail, comments, bookmarks, profile, notifications, authentication, chat, weather, media.

## تصمیم‌های باز
- منبع داده و قرارداد API
- معماری ناوبری نهایی
- سیاست cache و همگام‌سازی
- روش پخش و دانلود رسانه
- سطح پشتیبانی نسخه‌های Android
