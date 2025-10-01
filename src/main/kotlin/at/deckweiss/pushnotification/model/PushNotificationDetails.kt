package at.deckweiss.pushnotification.model;

data class PushNotificationDetails(
  /**
   * The type of the notification.
   *
   *
   * The receiver uses this type to determine what to do with the received notification.
   *
   *
   * Make sure to not change this unintentionally.
   * Otherwise, this could lead to unwanted side effects at the receiving instance.
   */
  val type: String,
  val title: String,
  val message: String,

  /**
   * Additional data that gets applied to the notification.
   */
  val data: Map<String, String>? = null,

  /**
   * The URL of an optional image that gets shown inside the received push notification.
   */
  val imageUrl: String? = null
) {
  fun toDataMap(): Map<String, String> {
    var map = mapOf(("title" to title), ("type" to type), ("body" to message))
    if (imageUrl != null) {
      map = map.plus(("image" to imageUrl))
    }
    return map
  }
}