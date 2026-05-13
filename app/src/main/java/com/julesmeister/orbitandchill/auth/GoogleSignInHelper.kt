package com.julesmeister.orbitandchill.auth

import android.content.Context
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import kotlinx.coroutines.tasks.await

/**
 * Helper class for Google Sign-In integration
 * Prepares the app for Google authentication
 */
class GoogleSignInHelper(
    private val context: Context,
    private val webClientId: String // From Firebase Console -> Authentication -> Google -> Web client ID
) {
    private var googleSignInClient: GoogleSignInClient? = null

    /**
     * Initialize Google Sign-In client
     * Call this in Application.onCreate() or before using sign-in
     */
    fun initialize() {
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .requestProfile()
            .build()

        googleSignInClient = GoogleSignIn.getClient(context, gso)
    }

    /**
     * Get the sign-in intent to launch
     */
    fun getSignInIntent(): Intent? {
        return googleSignInClient?.signInIntent
    }

    /**
     * Handle the sign-in result from ActivityResult
     */
    suspend fun handleSignInResult(data: Intent?): GoogleSignInResult {
        return try {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            val account = task.await()
            GoogleSignInResult.Success(account)
        } catch (e: ApiException) {
            GoogleSignInResult.Error("Sign in failed: ${e.message}", e)
        } catch (e: Exception) {
            GoogleSignInResult.Error("Unexpected error: ${e.message}", e)
        }
    }

    /**
     * Get currently signed-in account (if any)
     */
    fun getLastSignedInAccount(): GoogleSignInAccount? {
        return GoogleSignIn.getLastSignedInAccount(context)
    }

    /**
     * Check if user is currently signed in
     */
    fun isSignedIn(): Boolean {
        return getLastSignedInAccount() != null
    }

    /**
     * Sign out the current user
     */
    suspend fun signOut(): Result<Unit> {
        return try {
            googleSignInClient?.signOut()?.await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Revoke access (for account deletion)
     */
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

/**
 * Sealed class for Google Sign-In results
 */
sealed class GoogleSignInResult {
    data class Success(val account: GoogleSignInAccount) : GoogleSignInResult()
    data class Error(val message: String, val exception: Exception? = null) : GoogleSignInResult()
    object Cancelled : GoogleSignInResult()
}

/**
 * Extension to get ID token from account
 */
fun GoogleSignInAccount.getIdTokenSafe(): String? {
    return this.idToken
}

/**
 * Extension to get all necessary info for sign-in
 */
fun GoogleSignInAccount.toAuthInfo(): GoogleAuthInfo {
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
