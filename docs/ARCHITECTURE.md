# معماری هدف بازسازی مستقل

## اصول طراحی
- بازسازی مستقل است؛ ساختار داخلی سورس اصلی از روی APK قابل اثبات نیست.
- UI مستقیماً به Retrofit، Room یا SDK بیرونی وابسته نمی‌شود.
- هر منبع داده پشت interface قرار می‌گیرد تا backend بعداً قابل تعویض باشد.
- مدل‌های API با مدل‌های دامنه یکی فرض نمی‌شوند.
- وضعیت loading، empty، error و cached در UI تفکیک می‌شود.
- مجوزها حداقلی‌اند؛ وجود مجوز در Manifest مرجع، دلیل کافی برای افزودن آن به برنامهٔ جدید نیست.
- قابلیت‌های شناسایی‌شده در APK در مرحلهٔ تحلیل حذف نمی‌شوند؛ پیاده‌سازی آن‌ها پس از تعیین رفتار و منبع داده انجام می‌شود.

## لایه‌ها
```
Compose UI (feature screens)
        |
ViewModels / immutable UI State
        |
Domain (models + use cases)
        |
Repository interfaces
        |
Data implementations (local / remote)
        |
Room / DataStore / HTTP APIs / Media3
```

## حوزه‌های دامنه‌ای پیشنهادی
- news: فید، دسته‌ها، جست‌وجو، جزئیات، گالری و رسانه
- interaction: پسندیدن، دیدگاه، پاسخ، گزارش، نشان‌کردن، نظرسنجی
- account: OTP، refresh token، پروفایل و تنظیمات اعلان
- chat: فهرست گفت‌وگو، پیام‌ها، mute، leave و block/unblock
- weather: شهر، وضعیت فعلی، پیش‌بینی روزانه و ساعتی
- media: پخش، کنترل پس‌زمینه و صف/مدیریت دانلود
- app-config: تنظیمات عمومی، بنرها، changelog و به‌روزرسانی

این حوزه‌ها از نام مدل‌ها و اجزای APK استخراج شده‌اند؛ جزئیات API و ترتیب صفحه‌ها هنوز قطعی نیستند.

## معماری پیشنهادی پوشه‌ها
```
app/
  core/
    design/       # رنگ، typography، اجزای مشترک RTL
    network/      # پیکربندی HTTP و مدیریت خطا
    database/     # Room و migration
    media/        # Media3 و مدیریت دانلود
  data/
    news/
    account/
    chat/
    weather/
    settings/
  domain/
    model/
    repository/
    usecase/
  feature/
    home/
    categories/
    search/
    article/
    comments/
    bookmarks/
    profile/
    auth/
    chat/
    weather/
    player/
    downloads/
```

## سیاست داده و امنیت
- هیچ endpoint، API key، توکن یا credential از APK حدس زده یا بازاستفاده نمی‌شود.
- ارتباط شبکه فقط با backend مجاز و مستندشده انجام می‌شود.
- OTP فقط پس از تعریف محیط تست و محدودیت نرخ فعال می‌شود.
- محتوای cacheشده باید timestamp و منبع داشته باشد؛ دادهٔ قدیمی به‌عنوان تازه معرفی نشود.
- دانلودها باید در فضای اختصاصی برنامه و با کنترل فضای ذخیره‌سازی انجام شوند.
- deep linkها و ورودی‌های exported باید اعتبارسنجی شوند.
- دادهٔ حساب/چت در log ثبت نمی‌شود.

## تصمیم‌های باز
- backend و قرارداد API مجاز
- ترتیب ناوبری و ظاهر دقیق، پس از مشاهدهٔ UI مرجع
- سیاست cache و همگام‌سازی
- رفتار پخش و دانلود و مجوزهای پس‌زمینه
- نسخه‌های Android هدف و آزمون دستگاه واقعی
