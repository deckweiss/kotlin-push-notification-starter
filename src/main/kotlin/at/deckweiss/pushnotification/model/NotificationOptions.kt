package at.deckweiss.pushnotification.model

import com.google.firebase.messaging.AndroidConfig
import com.google.firebase.messaging.ApnsConfig

data class NotificationOptions(
  val ios: ApnsConfig? = null,
  val android: AndroidConfig? = null,
  val withNotificationAsData: Boolean = false
)
