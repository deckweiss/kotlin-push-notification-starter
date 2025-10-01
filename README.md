![Maven Central Version](https://img.shields.io/maven-central/v/at.deckweiss/push-notification-starter?style=flat&label=Maven%20Central)

# Push Notification Starter

This package uses `Firebase Cloud Messaging (FCM)` behind the scenes.

### Installation

Copy following line to your `build.gradle` dependency list:

```kotlin
implementation("at.deckweiss:push-notification-starter:<version>")
```

### Configuration

All you need to do to get this package working is the JSON-File you get from your firebase console.
Add either the path to the file or the raw JSON itself to your `application.yml`

```yaml
pushNotification:
  firebaseServiceAccountJson: "<JSON or path to file>"
```

### Usage

After configuring the Service Account Credentials, a bean of
type [PushNotificationService](src/main/kotlin/at/deckweiss/pushnotification/PushNotificationService.kt) is available to your application.

```kotlin
class MyNotificationService(private val pushNotificationService: PushNotificationService) {

  fun sendNotification() {
    pushNotificationService.send(PushNotification("<token>", ReceiverType.TOKEN, PushNotificationDetails("ANY_TYPE", "My Title", "This is my body", mapOf("puiId" to "123"))))
  }
}
```

### Best practices

There are some best practices which are not implemented in this package, and therefore should be implemented in your application where this
package is included.

- Store FCM device tokens in your application (preferably near your user-entity)
- Clear FCM device tokens after 2 months of idle
- Clear FCM device tokens when Firebase throws either `UNREGISTERED` or `INVALID_ARGUMENT`
- Clear FCM device tokens when users log out of your application
