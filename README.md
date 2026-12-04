# AI COVER STUDIO

استوديو موسيقي عربي سحابي — إصدار تأسيسي 0.1.0. هذا المستودع يبدأ بتطبيق Android أصلي Kotlin/Jetpack Compose RTL وواجهة FastAPI ومخطط Supabase واختبارات CI.

> **الحالة بوضوح:** لا توجد بعد خدمة توليد موسيقى، أو Cover، أو تحويل/تدريب صوت، أو تخزين R2، أو مصادقة فعلية، أو خصم أرصدة. لا تعرض الواجهة نتائج مولدة كاذبة. تتطلب تلك الميزات مزودًا موثقًا ومفاتيح وحسابات واختبارات تكامل.

## تشغيل API
Python 3.11+:
```bash
cd backend
python -m venv .venv && . .venv/bin/activate
pip install -r requirements.txt
uvicorn app.main:app --reload
```
فحوص الخدمة: `/healthz` و`/api/v1/status`، وOpenAPI في `/docs`.

## Android
افتح `android/` في Android Studio حديث (JDK 17+ وAndroid SDK 35). البناء عبر GitHub Actions يرفع APK تجريبيًا كـ artifact. لا يوجد APK موقّع للنشر في هذا الإصدار.

## إعداد الخدمات
راجع `docs/ARABIC_SETUP.md` و`.env.example`. لا تضع مفاتيح في APK أو Git. ملفات إعداد Render وCI أولية، ولا تعني أن خدمة قد نُشرت بالفعل.
