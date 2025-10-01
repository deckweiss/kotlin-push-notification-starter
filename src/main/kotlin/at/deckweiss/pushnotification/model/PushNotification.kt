package at.deckweiss.pushnotification.model

data class PushNotification(
  /**
   * Either Token or Topic
   */
  val addressee: String,
  val receiverType: ReceiverType = ReceiverType.TOKEN,
  val notification: PushNotificationDetails,
  val notificationOptions: NotificationOptions? = null
)
