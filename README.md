<div align="center">

![channel-editor](docs/banner.png)

An Android app with a simple Arabic interface to edit receiver and TV channel files. Every save creates a new file, the original is never changed.

تطبيق Android مجاني بواجهة عربية بسيطة لتعديل ملفات القنوات.

![release](https://img.shields.io/github/v/release/Abdelrahman1144/channel-editor?color=2563eb&label=release) ![downloads](https://img.shields.io/github/downloads/Abdelrahman1144/channel-editor/total?color=16a34a&label=downloads) ![platform](https://img.shields.io/badge/platform-Android-3ddc84?logo=android&logoColor=white) ![stars](https://img.shields.io/github/stars/Abdelrahman1144/channel-editor?style=flat&color=eab308) ![min Android](https://img.shields.io/badge/min%20Android-6.0%2B-0d9488) ![file types](https://img.shields.io/badge/file%20types-6-7c3aed) ![ready files](https://img.shields.io/badge/ready%20files-98%20%2B%2039-e11d48)

[📥 Download](#-التحميل--download) · [✨ Features](#-المزايا-الكاملة-بالعربية) · [🇬🇧 English](#-full-features-in-english) · [🧩 Build](#-البناء-من-المصدر--build-from-source)

</div>

## 📊 Overview / نظرة عامة

![overview](docs/overview.png)


تطبيق Android مجاني بواجهة عربية بسيطة لتعديل ملفات القنوات. الإصدار الحالي تجريبي (Beta).

## 📥 التحميل / Download

https://github.com/Abdelrahman1144/channel-editor/releases/latest

## ✨ المزايا الكاملة بالعربية

### الأدوات الصغيرة والعامة

- بحث بالاسم داخل القنوات وداخل الملفات الجاهزة.
- تعديل الأسماء، الترتيب، الإخفاء، والحذف حسب الصيغة المدعومة.
- تعريب أسماء القنوات وحذف قنوات الاختبار أو المحتوى غير المناسب عند توفر ذلك للصيغة.
- فتح ملف من الجهاز أو من المكتبة الجاهزة داخل التطبيق.
- مكتبة خاصة داخل التطبيق لحفظ نسخ المستخدم، إعادة تسميتها، فتحها، تصديرها، أو حذفها.
- الحفظ دائماً كملف جديد؛ الملف الأصلي لا يتغير أبداً.
- واجهة عربية، مع ملفات جاهزة عربية وإنجليزية.
- وضع فاتح وداكن.
- رجوع آمن إلى الشاشة الرئيسية، ودعم سحبة الرجوع الحديثة في Android.
- زر «إرسال تقرير للمطور» في أسفل التطبيق: نموذج عربي للاسم ورقم الهاتف والرسالة ومرفقات الصورة أو الصوت أو الفيديو، مع إضافة إصدار Android وموديل الجهاز تلقائياً. الإرسال بالبريد أو واتساب أو SMS بدون خادم. حدود القنوات: البريد يدعم المرفقات، واتساب قد يحتاج اختيار جهة الاتصال يدوياً عند إرسال المرفقات، وSMS للنص فقط.

### تعديل GX المحدود

GX

- دعم محدود للنسخ المفحوصة GXDatabaseV66.05.sdx بنسختي wide وcompact، وGXDatabaseV1.00.sdx legacy.
- عرض وبحث وتغيير الاسم بنفس طوله فقط.
- لا نخمن الصيغ غير المدعومة؛ الصيغ المذكورة هنا هي التي تم التحقق منها.

### ملفات CHMax

CHMax

- ملفات JSON المرتبة لأجهزة Ali 2661/2662 وSalik Qmax وأجهزة GX التي تقبل CHMax.
- بحث، تعديل الأسماء، حذف، ترتيب، مفضلة، والحفظ كملف جديد.
- بطاقة مستقلة في الشاشة الرئيسية.

### ملفات Twin

Twin

- قواعد SQLite الخاصة بأجهزة توين بامتداد .db.
- بحث، تعديل الاسم، حذف، والحفظ كملف جديد.
- بطاقة مستقلة في الشاشة الرئيسية.

### شاشات LG الداخلية

LG Smart TV

- ملفات TLL وGlobalClone00001.TLL.
- فتح، بحث، تعديل الاسم، الترتيب، الإخفاء، الحذف، وحفظ ملف جديد مع الحفاظ على الحقول غير المعروفة.
- 16 ملفاً جاهزاً داخل التطبيق، مسلم ومسيحي، لهذه الموديلات:
- 32LG520U-TA (الملف الداخلي 32LM550BPVA)
- LG LM 6370 PVA (الملف الداخلي 43LM6300PVB)
- LG NANO 4K UHD NU850B6L (الملف الداخلي 55NU850B6LA.DFUDLWE)
- LG UA84006LB (الملف الداخلي 65UA84006LB.DFUFLWE)
- LG UP 7500PVG (الملف الداخلي 50UP7500PVG)
- LG UQ91006LC (الملف الداخلي 55UQ91006LC)
- LGLH510 (الملف الداخلي 43LH510V-TD)
- LGUN7340PVC (الملف الداخلي 55UN7340PVC)

### شاشات Samsung الداخلية

Samsung Smart TV

- ملفات Channel_list_T-*.zip التي تحتوي قاعدة SQLite باسم dvbs.
- بحث، تعديل الاسم، الترتيب، الإخفاء، الحذف، وإعادة تجميع zip مع بقاء باقي الملفات داخل الحزمة كما هي.
- أسماء القنوات الفارغة تعرض بوضوح كقناة بدون اسم بدل أن تسبب تعطيلاً.
- 23 ملفاً جاهزاً داخل التطبيق:
- Channel_list_T-KSU2ECUABC-0090-2230.0.zip
- Channel_list_T-KSU2ECUABC-2003.0.zip
- Channel_list_T-KSU2EDUABC-0090-2123.9.zip
- Channel_list_T-KSU2EDUABC-1203.0.zip
- Channel_list_T-KSU2EDUABC-1400.0.zip
- Channel_list_T-KSU2EFUABC-0090-1106.0.zip
- Channel_list_T-KSU2EFUABC-0090-1150.2.zip
- Channel_list_T-KSU2EFUABC-0090-1221.4.zip
- Channel_list_T-KSU2EFUABC-0090-1300.9.zip
- Channel_list_T-KSU2EUABC-2301.1.zip
- Channel_list_T-KTS2UABC-1411.2.zip
- Channel_list_T-KTS2UABC-2101.1.zip
- Channel_list_T-KTS2UABC-2550.8.zip
- Channel_list_T-KTS2UABC-2601.1.zip
- Channel_list_T-KTS2UABC-2730.6.zip
- Channel_list_T-KTS2UABC-2740.1.zip
- Channel_list_T-NKLCUABC-0090-2202.0.zip
- Channel_list_T-NKLUABC-2730.6.zip
- Channel_list_T-PTMLDUABC-0090-2111.0.zip
- Channel_list_T-RSSFDUABC-1397.1.zip
- Channel_list_T-RSSFDUABC-1481.1.zip
- Channel_list_T-X22UDCUABC-0090-2211.7.zip
- Channel_list_T-X22UDHUABC-0100-1213.2.zip

### ملفات Sunplus

Sunplus db15

- فتح وتحرير ملفات db15 بامتداد .bin، وحفظ نسخة جديدة دون تغيير الملف الأصلي.
- إدارة الأقمار والترددات، واستيراد الترددات ومطابقة ملفات القنوات.
- العائلات المدعومة: Vanilla HSP V1، Vanilla HSP V2، Vanilla HSP V3 (2517 EG / JD)، DK/OTP V1، DK/OTP Multistream V1/V2/V3، ملفات Multistream V4 الجاهزة، Combo 4M، Combo 8M، PUB/EVB Blue Menu V1/V2، PUB V2، DK V2، DAKI db15، NET_1TN_LED_128 + H6MINI، NET_1TN_LED_256، صن بلص معكوس القطبية، وملفات أحمد شومان HSP V1/V2 وداكي.
- بطاقة مستقلة في الشاشة الرئيسية.

### مكتبة الملفات الجاهزة

- 98 ملفاً جاهزاً للريسيفرات، مجمعة حسب الجهاز أو العائلة.
- 39 ملف شاشات داخلية: 16 LG و23 Samsung.
- نسخ عربية وإنجليزية، ونسخ مسلم ومسيحي حيث توفر النوعان.
- تشمل: 90% عربي إصدار 702، NET_1TN_LED_128 + H6MINI، NET_1TN_LED_256، فانيلا COMBO_Vanilla_HSP07L، فانيلا عربي، فانيلا إنجليزي، Vanilla HSP V3 2517 EG/JD، كومبو 4M و8M، Multistream V1/V2/V3/V4، ستار نت سيجا، صن بلص داكي، توين، أحمد شومان HSP V1/V2 وداكي، CHMax ALFA، أوميجا كلاسيك وباور ستار، رويال 999 وستارنت X5 والأشباه، صن بلص معكوس القطبية، PUB V2، DK V2، ستارنت X5، ونسخاً إسلامية ومسيحية إضافية.

### قريباً

HiSilicon

- بطاقة موجودة كقريباً، ولا يدعم التحرير حالياً.

Device software

- بطاقة سوفتوير الأجهزة موجودة كقريباً.

## ✨ Full features in English

### Small and general editing tools

- Search by channel name and ready-file name.
- Rename, reorder, hide, and delete where the format supports it.
- Arabic-name conversion and removal of test or adult channels where supported.
- Open a file from device storage or from the bundled ready-file library.
- Private in-app library for saved user copies: save, rename, open, export, or delete.
- Every save creates a new file; the original file is never modified.
- Arabic interface with Arabic and English ready files.
- Light and dark modes.
- Safe back navigation to home, including modern Android predictive back.
- A bottom “Send report to developer” button with an Arabic form for name, phone, message, image/audio/video attachments, and automatic Android version and device model. Sending uses email, WhatsApp, or SMS with no backend. Channel limits: email supports attachments, WhatsApp may require choosing the contact manually when sending attachments, and SMS is text-only.

### Limited GX editing

GX

- Limited support for the verified GXDatabaseV66.05.sdx wide and compact variants and GXDatabaseV1.00.sdx legacy.
- Browse, search, and rename with the same byte length only.
- Unsupported formats are not guessed; only the listed verified variants are supported.

### CHMax files

CHMax

- Ordered JSON files for Ali 2661/2662, Salik Qmax, and GX receivers that accept CHMax.
- Search, rename, delete, reorder, favorites, and save-as-new.
- Separate home card.

### Twin files

Twin

- Twin SQLite channel databases with the .db extension.
- Search, rename, delete, and save-as-new.
- Separate home card.

### LG internal-receiver screens

LG Smart TV

- TLL and GlobalClone00001.TLL files.
- Open, search, rename, reorder, hide, delete, and save a new file while preserving unknown fields.
- 16 bundled ready files, Muslim and Christian, for these models:
- 32LG520U-TA (internal file model 32LM550BPVA)
- LG LM 6370 PVA (internal file model 43LM6300PVB)
- LG NANO 4K UHD NU850B6L (internal file model 55NU850B6LA.DFUDLWE)
- LG UA84006LB (internal file model 65UA84006LB.DFUFLWE)
- LG UP 7500PVG (internal file model 50UP7500PVG)
- LG UQ91006LC (internal file model 55UQ91006LC)
- LGLH510 (internal file model 43LH510V-TD)
- LGUN7340PVC (internal file model 55UN7340PVC)

### Samsung internal-receiver screens

Samsung Smart TV

- Channel_list_T-*.zip packages containing a SQLite dvbs database.
- Search, rename, reorder, hide, delete, and repack while preserving every other zip member.
- Blank channel names are shown clearly as an unnamed channel instead of causing a crash.
- 23 bundled ready files:
- Channel_list_T-KSU2ECUABC-0090-2230.0.zip
- Channel_list_T-KSU2ECUABC-2003.0.zip
- Channel_list_T-KSU2EDUABC-0090-2123.9.zip
- Channel_list_T-KSU2EDUABC-1203.0.zip
- Channel_list_T-KSU2EDUABC-1400.0.zip
- Channel_list_T-KSU2EFUABC-0090-1106.0.zip
- Channel_list_T-KSU2EFUABC-0090-1150.2.zip
- Channel_list_T-KSU2EFUABC-0090-1221.4.zip
- Channel_list_T-KSU2EFUABC-0090-1300.9.zip
- Channel_list_T-KSU2EUABC-2301.1.zip
- Channel_list_T-KTS2UABC-1411.2.zip
- Channel_list_T-KTS2UABC-2101.1.zip
- Channel_list_T-KTS2UABC-2550.8.zip
- Channel_list_T-KTS2UABC-2601.1.zip
- Channel_list_T-KTS2UABC-2730.6.zip
- Channel_list_T-KTS2UABC-2740.1.zip
- Channel_list_T-NKLCUABC-0090-2202.0.zip
- Channel_list_T-NKLUABC-2730.6.zip
- Channel_list_T-PTMLDUABC-0090-2111.0.zip
- Channel_list_T-RSSFDUABC-1397.1.zip
- Channel_list_T-RSSFDUABC-1481.1.zip
- Channel_list_T-X22UDCUABC-0090-2211.7.zip
- Channel_list_T-X22UDHUABC-0100-1213.2.zip

### Sunplus files

Sunplus db15

- Open and edit db15 channel files with the .bin extension, always saving a new copy and leaving the original unchanged.
- Satellite and transponder management, transponder import, and channel-file matching.
- Supported families: Vanilla HSP V1, Vanilla HSP V2, Vanilla HSP V3 (2517 EG / JD), DK/OTP V1, DK/OTP Multistream V1/V2/V3, ready Multistream V4 files, Combo 4M, Combo 8M, PUB/EVB Blue Menu V1/V2, PUB V2, DK V2, DAKI db15, NET_1TN_LED_128 + H6MINI, NET_1TN_LED_256, reversed-polarity Sunplus files, and Ahmed Shoman HSP V1/V2 and DAKI files.
- Separate home card.

### Ready-file library

- 98 ready receiver files grouped by device or family.
- 39 internal-screen files: 16 LG and 23 Samsung.
- Arabic and English editions, plus Muslim and Christian editions where both exist.
- Includes 90% Arabic version 702, NET_1TN_LED_128 + H6MINI, NET_1TN_LED_256, Vanilla COMBO_Vanilla_HSP07L, Arabic Vanilla, English Vanilla, Vanilla HSP V3 2517 EG/JD, Combo 4M/8M, Multistream V1/V2/V3/V4, StarNet Sega, Sunplus DAKI, Twin, Ahmed Shoman HSP V1/V2 and DAKI, CHMax ALFA, Omega Classic and Power Star, Royal 999 and StarNet X5 variants, reversed-polarity Sunplus, PUB V2, DK V2, StarNet X5, and additional Muslim/Christian files.

### Coming soon

HiSilicon

- Home card shown as coming soon; editing is not currently supported.

Device software

- Device software home card shown as coming soon.

## 🔒 التوافق والخصوصية / Compatibility and privacy

- الحد الأدنى Android 6.0 (API 23)، والإصدار المستهدف Android 16 (API 36).
- ملفات «ملفاتي» تبقى في التخزين الخاص بالتطبيق على الهاتف.
- التطبيق لا يرفع ملفات القنوات إلى خادم.

## 🧩 البناء من المصدر / Build from source

```bash
export ANDROID_HOME=/path/to/android-sdk
export KEYSTORE=/path/to/release-key.jks
export KEYSTORE_PASSWORD='your-keystore-password'
./build.sh 56
```

لا تضع ملف التوقيع أو كلمة مروره داخل GitHub أبداً.

## 👨‍💻 المطور / Developer

عبدالرحمن عبدالونيس

01029045206

© جميع الحقوق محفوظة.
