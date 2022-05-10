package at.deckweiss.pushnotification;

import at.deckweiss.pushnotification.model.NotificationBatchResponse
import at.deckweiss.pushnotification.model.PushNotification

interface PushNotificationService {
  /**
   * Sends a push notification to a topic to which multiple devices could be subscribed to.
   *
   * @param topic            The destination topic the users should be subscribed to in order ot receive the notification.
   * @param pushNotification The actual notification that gets sent to the intended topic.
   */
  fun send(message: PushNotification): String

  /**
   * Sends all messages at once.
   */
  fun sendAll(messages: List<PushNotification>): NotificationBatchResponse
}