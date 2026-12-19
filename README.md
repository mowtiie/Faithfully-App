<div align="center">

# 🌻 Faithfully App

*The quiet side of a place made for one person.*

[Website repo](https://github.com/mowtiie/Faithfully-Web) · [Live site](https://alliyannah.love)

</div>

The website I built for her needed a way to add new letters and photos from anywhere, so I made this small Android app. It shares the same data, so what I write here shows up there.

That chapter has ended. The app stays as it was, a thank-you for the time we shared.

| ![Home](metadata/en-US/images/screenshots/home.jpg) | ![Letters](metadata/en-US/images/screenshots/letters.jpg) | ![Reader](metadata/en-US/images/screenshots/reader.jpg) | ![Voice](metadata/en-US/images/screenshots/voice.jpg) |
|:---:|:---:|:---:|:---:|

## What's inside

- **Home:** a day counter, and a countdown that hides once the counter ends
- **Letters:** chapters to write, reorder and read
- **Gallery:** cat photos, uploaded from the phone
- **Voice:** short messages we leave each other

I manage the content, and she can read it all and record her own voice messages. Everyone else sees a demo with sample content.

## Built with

Java and XML views with Material 3, Firebase (Auth and Firestore), and Cloudflare R2 behind a Worker. Needs Android 11 or newer.

## Run it

Add your own `app/google-services.json`, then:

```bash
./gradlew assembleDebug
```

To use your own backend, change the account IDs in `AuthHelper.java` and the Worker and photo addresses in `WorkerClient.java` and `PhotoStorageHelper.java`.

## Verify a release

```bash
apksigner verify --print-certs faithfully.apk
```

The certificate should be `CN=Mowtiie` with this SHA-256 fingerprint:

```
8B:67:51:F3:C3:31:85:63:5F:98:95:30:B6:C0:73:A1:39:7B:3D:41:2B:EF:AE:69:06:A2:EB:58:45:D2:DE:63
```

---

<div align="center">

Made with 🌻 for someone who made those days brighter.<br>
**Mowtiie.**

</div>
