package at.deckweiss.pushnotification

import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.core.env.Environment
import java.io.ByteArrayInputStream
import java.io.FileInputStream
import java.io.IOException

private const val PROPERTY_PATH: String = "pushNotification.firebaseServiceAccountJson"

@Configuration
open class PushNotificationAutoConfiguration(private val env: Environment) {

  private val logger: Logger = LoggerFactory.getLogger(PushNotificationAutoConfiguration::class.java)

  @Bean
  @ConditionalOnMissingBean
  open fun pushNotificationService(): PushNotificationService {
    return FirebasePushNotificationServiceImpl()
  }

  init {
    initialize()
  }

  private fun initialize() {
    val firebaseCredentials: String? = env.getProperty(PROPERTY_PATH)?.trim()
    try {
      if (firebaseCredentials.isNullOrBlank()) {
        logger.debug("Google Service Account JSON is not configured. Skipping Firebase initialization...")
        return
      }

      val options = FirebaseOptions.builder()
        .setCredentials(getCredentials(firebaseCredentials))
        .build()
      FirebaseApp.initializeApp(options)
      logger.info("Initialized firebase cloud messaging")
    } catch (e: IOException) {
      logger.warn("Error while reading JSON file $firebaseCredentials. Message: ${e.message}")
    }
  }

  private fun getCredentials(firebaseCredentials: String): GoogleCredentials {
    if (firebaseCredentials.startsWith("{")) {
      return GoogleCredentials.fromStream(ByteArrayInputStream(firebaseCredentials.toByteArray()))
    }

    return GoogleCredentials.fromStream(FileInputStream(firebaseCredentials))
  }
}