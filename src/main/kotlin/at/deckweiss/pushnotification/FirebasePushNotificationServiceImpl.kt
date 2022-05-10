package at.deckweiss.pushnotification

import at.deckweiss.pushnotification.model.*
import com.google.firebase.messaging.*

class FirebasePushNotificationServiceImpl : PushNotificationService {

  // region PushNotificationService implementation

  override fun send(message: PushNotification): String {
    return FirebaseMessaging.getInstance().sendAsync(buildMessage(message)).get()
  }

  override fun sendAll(messages: List<PushNotification>): NotificationBatchResponse {
    val responses = messages.chunked(500).map { chunk ->
      FirebaseMessaging.getInstance().sendEachAsync(chunk.map { buildMessage(it) }).get()
    }
    return NotificationBatchResponse(responses.sumOf { it.successCount }, responses.sumOf { it.failureCount }, responses.flatMap { it.responses })
  }

  // endregion

  private fun buildMessage(message: PushNotification): Message {
    val messageBuilder = getNotificationMessageBuilder(message.notification, message.notificationOptions ?: NotificationOptions())
    if (message.receiverType == ReceiverType.TOKEN) {
      messageBuilder.setToken(message.addressee)
    } else {
      messageBuilder.setTopic(message.addressee)
    }
    return messageBuilder.build()
  }

  private fun getNotificationMessageBuilder(pushNotificationDetails: PushNotificationDetails, notificationOptions: NotificationOptions): Message.Builder {
    val messageBuilder = getPreconfiguredMessageBuilder(notificationOptions)
    messageBuilder.putData("type", pushNotificationDetails.type)

    if (!notificationOptions.withNotificationAsData) {
      messageBuilder.setNotification(
        Notification.builder()
          .setTitle(pushNotificationDetails.title)
          .setBody(pushNotificationDetails.message)
          .setImage(pushNotificationDetails.imageUrl)
          .build()
      )
    } else {
      messageBuilder.putAllData(pushNotificationDetails.toDataMap())
    }

    if (pushNotificationDetails.data != null) {
      messageBuilder.putAllData(pushNotificationDetails.data)
    }
    return messageBuilder
  }

  private fun getPreconfiguredMessageBuilder(notificationOptions: NotificationOptions): Message.Builder {
    return Message.builder()
      .setAndroidConfig(notificationOptions.android)
      .setApnsConfig(notificationOptions.ios)
  }
}
