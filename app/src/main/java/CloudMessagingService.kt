/**
 * Сервис Firebase Cloud Messaging (FCM).
 * FCM — это сервис Google для отправки push-уведомлений с сервера на устройство.
 * Выводит новый токен устройства в Logcat.
 * Обработка data-сообщений пока не реализована.
 */

package com.example.film_description

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class CloudMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        Log.d("FCM", "token = $token")
    }

    override fun onMessageReceived(message: RemoteMessage) {
        // data-сообщение: показать уведомление
    }
}