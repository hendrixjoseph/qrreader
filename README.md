![Secure QR Reader Header](/app-store-stuff/feature-graphic.png)

# Secure QR Reader

I was tired of QR scanners opening URLs before I could see that URL, so I created *Secure QR Reader*
so I could see the entire URL before going to the URL.

I was also frustrated with the number of QR codes sent to my device with no way of reading them -
often from my kids' school or my church - so I added a feature to receive images (via Android's
native share feature).

Finally, I added some common actions I figured I'd want to do to URLs - remove those pesky `utm`
query parameters, remove **all** query parameters (which is more likely to "break" the link), and
check for redirects.

As best as I could, I kept the ability to perform an action for the given QR code text. Here are the
actions I've implemented:

* View (open) URL
* Dial phone number (doesn't actually dial, just opens the phone number in the phone app)
* Email
* Text
* Map coordinates
* WiFi
* Add event
* Add contact

These events are defined in [QrActionType.kt](app/src/main/java/com/joehxblog/qrreader/QrActionType.kt).

## Screenshots

<img src="/app-store-stuff/phone-screenshot-1.png" alt="First Screenshot" width="33%" />&nbsp;<img src="/app-store-stuff/phone-screenshot-2.png" alt="Second Screenshot" width="33%" />

## Availability

* <https://play.google.com/store/apps/details?id=com.joehxblog.qrreader>
* <https://github.com/hendrixjoseph/qrreader/releases>
