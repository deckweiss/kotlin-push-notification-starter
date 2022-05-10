package at.deckweiss.pushnotification.model

import com.google.firebase.messaging.SendResponse

data class NotificationBatchResponse(val successCount: Int, val failureCount: Int, val responses: List<SendResponse>)