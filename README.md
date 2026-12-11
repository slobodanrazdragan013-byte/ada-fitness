# Ada Fitness — Android uygulama projesi

Kişisel ev antrenmanı koçu. Türkçe arayüz, koyu tema, sert/motive edici koç tonu, haftada 3 gün ve 20 dakikalık başlangıç programı.

## Uygulama özellikleri
- Ana ekran ve haftalık antrenman planı
- Evde dambıl + mat ile başlangıç seviyesi egzersiz akışı
- Antrenman tamamlama sayacı
- Yerel kilo kaydı (Android SharedPreferences)
- İnternet bağlantısı olmadan temel kullanım

## APK'yı bilgisayarında Android Studio olmadan bulutta oluşturma

Bu projede GitHub Actions iş akışı hazırdır. GitHub'ın ücretsiz Actions altyapısı Android APK'yı otomatik derleyebilir.

1. GitHub hesabınla yeni, boş bir repository oluştur: `ada-fitness`.
2. Bu ZIP'i bilgisayarında aç.
3. ZIP'in içindeki `ada-fitness` klasörünün **içindeki tüm dosya ve klasörleri** GitHub deposuna yükle. `.github` klasörü de dahil olmalı.
4. GitHub deposunda **Actions** sekmesine gir.
5. Soldan **Build Ada Fitness APK** iş akışını seçip **Run workflow** düğmesine bas. İlk yüklemede `main` dalına dosya gönderince de otomatik çalışır.
6. İşlem tamamlanınca aynı sayfadaki çalıştırma kaydını aç. **Artifacts** bölümünden `ada-fitness-debug-apk` dosyasını indir.
7. ZIP içinden `app-debug.apk` dosyasını Android telefonuna gönderip kur. Android, tarayıcı/dosya yöneticisi için “bilinmeyen uygulamaları yükle” izni isteyebilir.

Bu, test ve kişisel kullanım için kurulabilir **debug APK** üretir. Play Store yayını için ayrıca release imzalama gerekir. GitHub Actions artifact'i 14 gün saklanır.

## Derleme ayrıntıları
- Android Gradle Plugin: 8.6.1
- Gradle: 8.7
- JDK: 17
- compileSdk: 35
- minSdk: 23
