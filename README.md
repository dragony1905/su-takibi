<p align="center">
  <img src="docs/banner.svg" alt="Su Takibi — Gün boyu yeterince su iç, gerisini bize bırak." width="100%">
</p>

<p align="center">
  <a href="https://github.com/dragony1905/su-takibi/releases/latest/download/SuTakibi.apk">
    <img src="docs/download.svg" alt="APK'yı indir — Android 8.0+ · ücretsiz" width="420">
  </a>
  <br>
  <a href="https://github.com/dragony1905/su-takibi/releases/latest/download/SuTakibi.apk"><b>⬇️ SuTakibi.apk dosyasını indir</b></a>
  &nbsp;·&nbsp;
  <a href="https://github.com/dragony1905/su-takibi/releases/latest">Tüm sürümler</a>
</p>

<p align="center">
  <a href="https://github.com/dragony1905/su-takibi/actions/workflows/build.yml"><img src="https://img.shields.io/github/actions/workflow/status/dragony1905/su-takibi/build.yml?branch=main&style=flat-square&label=derleme" alt="Derleme durumu"></a>
  <img src="https://img.shields.io/badge/Android-8.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 8.0+">
  <img src="https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin">
  <img src="https://img.shields.io/badge/internet%20izni-yok-2563EB?style=flat-square" alt="İnternet izni yok">
</p>

<p align="center">
  Gün içinde ne kadar su içtiğini tek dokunuşla kaydet, hedefine ne kadar kaldığını dolan cam halkada gör, unutursan nazikçe hatırlatsın.<br>
  <sub>Reklam yok · hesap yok · internet yok · veriler sadece telefonunda</sub>
</p>

---

## ✨ Özellikler

<p align="center">
  <img src="docs/features.svg" alt="Özellikler: tek dokunuşla bardak ekle, akıllı hatırlatmalar, geçmiş ve grafik, hedef serisi, kilona göre hedef, veriler telefonda" width="100%">
</p>

| | |
|---|---|
| 💧 **Dolan cam halka** | Büyük cam daire, gün içindeki toplamın arttıkça hafifçe dalgalanan suyla dolar. Toplamı, hedefi ve yüzdeyi gösterir. |
| 🥤 **Tek dokunuşla bardak ekle** | Dört hızlı cam buton (varsayılan **150, 250, 330, 500 ml**; her biri ayarlardan değişir) ve istediğin miktar. Basınca küçülme efekti, son içeceği **Geri al**. |
| 📋 **Bugünün listesi** | Gün içindeki her içecek saatiyle listelenir, istediğini silebilirsin. |
| 📊 **Geçmiş ve grafik** | Son **7 ya da 30 gün** için çubuk grafik, hedef çizgisi ve günlük ortalama. |
| 🔥 **Seri** | Hedefe art arda ulaştığın günler: şu anki serin ve en iyi serin. |
| ⚖️ **Kilona göre hedef** | Günlük hedef 500–6000 ml. İstersen kilonu gir, kilo başına **33 ml** öneri alırsın. |
| 🔔 **Akıllı hatırlatmalar** | Başlangıç ve bitiş saati arasında **1 sa / 1,5 sa / 2 sa / 3 sa**'te bir. Hedefe ulaşınca ya da az önce içtiysen susar. Bildirimdeki **+250 ml** butonu uygulamayı açmadan bir bardak ekler. |
| 📏 **Birim** | ml ya da oz. |
| 🎨 **Tema seçimi** | Sistem, Açık, Koyu, Düz siyah (AMOLED) ve Düz beyaz; 5 renk: Okyanus, Deniz yeşili, Lavanta, Gül, Gün batımı. |
| ✍️ **Liquid Glass görünüm** | Inter yazı tipi, iOS tarzı anahtar ve segment seçiciler, yüzen cam **+** butonu. |
| 🌍 **Türkçe ve İngilizce** | Ayarlardan seçilir ya da telefonun diline uyar. |

> Yukarıdaki görseller tanıtım çizimidir, uygulamadan alınmış ekran görüntüsü değildir.

Su Takibi, aynı ailedeki diğer uygulamalar gibi ileride hepsi bir arada **Lumio** uygulamasının içinde de yer alacak.

## 👆 Nasıl kullanılır

1. Ayarlarda günlük hedefini seç (istersen kilonu girip önerilen hedefi kullan).
2. Su içtikçe ana ekrandaki **150 / 250 / 330 / 500 ml** butonlarından birine dokun ya da cam **+** ile kendi miktarını yaz.
3. Yanlış eklediysen **Geri al**'a bas ya da bugünün listesinden sil.
4. Hatırlatmaları aç, aralığı ve saatleri seç. Bildirim gelince **+250 ml** ile hemen kaydet.
5. **Geçmiş** ekranında son 7 ya da 30 günü, ortalamanı ve serini gör.

## 📲 Kurulum

1. **[APK'yı indir](https://github.com/dragony1905/su-takibi/releases/latest/download/SuTakibi.apk)** (ya da [son sürüm sayfasından](https://github.com/dragony1905/su-takibi/releases/latest) `SuTakibi.apk` dosyasını seç).
2. İnen dosyayı aç. "Bilinmeyen kaynaklardan yükleme" sorulursa izin ver.
3. **Yükle**'ye bas, uygulamayı aç ve bildirim iznine **İzin ver** de.

> 🔄 **Güncelleme:** Yeni sürümü indirip aynı şekilde kurman yeterli. Tüm sürümler aynı imza anahtarıyla derlendiği için eskisinin üstüne kurulur, verilerin silinmez.

## 🔐 İzinler

| İzin | Neden |
|---|---|
| Bildirim | Su hatırlatmalarını göstermek için |
| Açılışta başlat (`RECEIVE_BOOT_COMPLETED`) | Telefon yeniden başlayınca hatırlatmaları tekrar kurmak için |

Bu kadar. **İnternet, konum ve hesap yoktur.** Hatırlatmalar esnek alarmlarla çalıştığı için tam zamanlı alarm izni de istenmez.

## 🔒 Gizlilik

Tüm veriler sadece telefonunda saklanır, hiçbir yere gönderilmez. Uygulamada **reklam yok**, hesap yok, internet izni yok.

## 🛠️ Derleme

`main` dalına her gönderimde GitHub Actions uygulamayı derler ve `SuTakibi.apk` dosyasını [Releases](https://github.com/dragony1905/su-takibi/releases/latest) bölümüne `son-surum` etiketiyle koyar.

Kendin derlemek için JDK 17 ve Android SDK kurulu olsun:

```bash
gradle assembleDebug
```

## 📄 Lisans notu

Uygulamadaki [Inter](docs/INTER-FONT-LICENSE.txt) yazı tipi SIL Open Font License 1.1 ile dağıtılır.

---

## English

**Su Takibi (Water Tracker)** helps you drink enough water through the day.

**[⬇️ Download the APK](https://github.com/dragony1905/su-takibi/releases/latest/download/SuTakibi.apk)** · [All releases](https://github.com/dragony1905/su-takibi/releases/latest) · Android 8.0+ · free

**Features**

- A big glass circle fills with gently moving water as your daily total grows, showing total, goal and percentage
- Four quick glass buttons (150, 250, 330, 500 ml by default, each changeable in Settings) plus a custom amount; one-tap add and **Undo**
- Today's list of drinks with times, each removable
- History: bar chart for the last 7 or 30 days with a goal line, daily average, current streak and best streak
- Daily goal 500–6000 ml, with an optional weight-based suggestion (33 ml per kg)
- Reminders every 1 h / 1.5 h / 2 h / 3 h between a start and end hour; quiet once the goal is reached or right after a drink; a **+250 ml** button in the notification logs a glass without opening the app
- ml or oz
- Themes: System, Light, Dark, pure Black (AMOLED), pure White, plus 5 accent colors; Inter font, iOS-style switches and segmented controls, floating glass + button
- Turkish and English (pick in Settings or follow the phone)

**Install:** download `SuTakibi.apk`, open it, allow installing from unknown sources if asked, then allow notifications. New versions install over the old one because every build uses the same signing key.

**Permissions & privacy:** only notifications and start at boot (to restore reminders after a restart). No internet, no location, no account, no ads. All data stays on your phone.

**Build:** GitHub Actions builds every push to `main` and publishes `SuTakibi.apk` to the `son-surum` release. Locally: JDK 17 + Android SDK, then `gradle assembleDebug`.

<p align="center"><sub>Kotlin · Android 8.0+</sub></p>

<p align="center"><sub>Yazı tipi: <a href="docs/INTER-FONT-LICENSE.txt">Inter</a> (SIL Open Font License 1.1)</sub></p>
