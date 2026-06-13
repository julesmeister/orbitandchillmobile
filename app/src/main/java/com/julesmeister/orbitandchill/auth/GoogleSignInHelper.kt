package com.julesmeister.orbitandchill.auth

import android.content.Context
import android.content.Intent
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.common.api.CommonStatusCodes
import kotlinx.coroutines.tasks.await

@Suppress("DEPRECATION")
class GoogleSignInHelper(
    private val context: Context,
    private val webClientId: String
) {
    private var googleSignInClient: com.google.android.gms.auth.api.signin.GoogleSignInClient? = null

    fun initialize() {
        val gso = com.google.android.gms.auth.api.signin.GoogleSignInOptions
            .Builder(com.google.android.gms.auth.api.signin.GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .requestProfile()
            .build()

        googleSignInClient = com.google.android.gms.auth.api.signin.GoogleSignIn.getClient(context, gso)
    }

    fun isInitialized(): Boolean = googleSignInClient != null

    fun getSignInIntent(): Intent? {
        return googleSignInClient?.signInIntent
    }

    suspend fun handleSignInResult(data: Intent?): GoogleSignInResult {
        return try {
            val task = com.google.android.gms.auth.api.signin.GoogleSignIn.getSignedInAccountFromIntent(data)
            val account = task.await()
            GoogleSignInResult.Success(account)
        } catch (e: ApiException) {
            val code = e.statusCode
            val detail = when (code) {
                CommonStatusCodes.DEVELOPER_ERROR -> " (Check SHA-1 fingerprint in Google Cloud Console matches your Play Store app signing key)"
                CommonStatusCodes.NETWORK_ERROR -> " (Network error - check internet connection)"
                CommonStatusCodes.INTERNAL_ERROR -> " (Internal Google Play Services error)"
                com.google.android.gms.auth.api.signin.GoogleSignInStatusCodes.SIGN_IN_CANCELLED -> " (Sign in cancelled)"
                else -> ""
            }
            GoogleSignInResult.Error("Sign in failed (code $code): ${e.message}$detail", e, code)
        } catch (e: Exception) {
            GoogleSignInResult.Error("Unexpected error: ${e.message}", e)
        }
    }

    fun getLastSignedInAccount(): com.google.android.gms.auth.api.signin.GoogleSignInAccount? {
        return com.google.android.gms.auth.api.signin.GoogleSignIn.getLastSignedInAccount(context)
    }

    fun isSignedIn(): Boolean {
        return getLastSignedInAccount() != null
    }

    suspend fun signOut(): Result<Unit> {
        return try {
            googleSignInClient?.signOut()?.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun revokeAccess(): Result<Unit> {
        return try {
            googleSignInClient?.revokeAccess()?.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    companion object {
        const val RC_SIGN_IN = 9001
    }
}

@Suppress("DEPRECATION")
sealed class GoogleSignInResult {
    data class Success(val account: com.google.android.gms.auth.api.signin.GoogleSignInAccount) : GoogleSignInResult()
    data class Error(val message: String, val exception: Exception? = null, val statusCode: Int? = null) : GoogleSignInResult()
    object Cancelled : GoogleSignInResult()
}

@Suppress("DEPRECATION")
fun com.google.android.gms.auth.api.signin.GoogleSignInAccount.getIdTokenSafe(): String? {
    return this.idToken
}

@Suppress("DEPRECATION")
fun com.google.android.gms.auth.api.signin.GoogleSignInAccount.toAuthInfo(): GoogleAuthInfo {
    return GoogleAuthInfo(
        idToken = this.idToken ?: "",
        email = this.email ?: "",
        displayName = this.displayName ?: "",
        photoUrl = this.photoUrl?.toString()
    )
}

data class GoogleAuthInfo(
    val idToken: String,
    val email: String,
    val displayName: String,
    val photoUrl: String?
)
