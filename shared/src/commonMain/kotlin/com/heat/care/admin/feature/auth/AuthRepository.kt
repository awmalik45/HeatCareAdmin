package com.heat.care.admin.feature.auth

import com.heat.care.admin.core.network.SupabaseClientProvider
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email

class AuthRepository {

    private val supabase = SupabaseClientProvider.client

    suspend fun signIn(
        email: String,
        password: String
    ): kotlin.Result<Unit> {
        return try {
            supabase.auth.signInWith(Email) {
                this.email = email.trim()
                this.password = password
            }

            kotlin.Result.success(Unit)
        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }

    suspend fun signOut() {
        supabase.auth.signOut()
    }
}