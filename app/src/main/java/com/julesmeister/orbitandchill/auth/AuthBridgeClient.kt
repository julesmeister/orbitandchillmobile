package com.julesmeister.orbitandchill.auth

import android.util.Log
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import com.julesmeister.orbitandchill.data.AppConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

class AuthBridgeClient(private val baseUrl: String = AppConfig.BACKEND_BASE_URL) {

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    private val gson = Gson()

    suspend fun authenticateWithGoogle(idToken: String): Result<AuthResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val payload = mapOf(
                    "provider" to "google",
                    "token" to idToken,
                    "deviceInfo" to mapOf(
                        "platform" to "android",
                        "version" to AppConfig.APP_VERSION
                    )
                )

                val json = gson.toJson(payload)
                Log.d("AuthBridge", "POST $baseUrl/api/auth/mobile")
                Log.d("AuthBridge", "Request body: provider=google, token=${idToken.take(20)}...")

                val body = json.toRequestBody("application/json".toMediaType())

                val request = Request.Builder()
                    .url("$baseUrl/api/auth/mobile")
                    .post(body)
                    .header("Content-Type", "application/json")
                    .build()

                client.newCall(request).execute().use { response ->
                    val responseBody = response.body?.string() ?: "{}"
                    Log.d("AuthBridge", "HTTP ${response.code}: $responseBody")

                    if (!response.isSuccessful) {
                        val error = try {
                            gson.fromJson(responseBody, ErrorResponse::class.java)?.error
                                ?: "Server error: ${response.code}"
                        } catch (e: Exception) { "Server error: ${response.code}" }
                        Log.e("AuthBridge", "Auth failed: $error")
                        return@withContext Result.failure(Exception(error))
                    }
                    val authResponse = gson.fromJson(responseBody, AuthResponse::class.java)
                    if (authResponse.success) {
                        Log.i("AuthBridge", "Auth success! action=${authResponse.action}, user=${authResponse.user?.email}")
                        Result.success(authResponse)
                    } else {
                        Log.e("AuthBridge", "Auth response error: ${authResponse.error}")
                        Result.failure(Exception(authResponse.error ?: "Authentication failed"))
                    }
                }
            } catch (e: Exception) {
                Log.e("AuthBridge", "Network error: ${e.message}", e)
                Result.failure(e)
            }
        }
    }
}

data class AuthResponse(
    val success: Boolean = false,
    val token: String? = null,
    val user: AuthUserData? = null,
    val action: String? = null,
    val message: String? = null,
    val error: String? = null
)

data class AuthUserData(
    val id: String? = null,
    val email: String? = null,
    val username: String? = null,
    @SerializedName("profile_picture_url")
    val profilePictureUrl: String? = null
)

private data class ErrorResponse(val error: String?)
