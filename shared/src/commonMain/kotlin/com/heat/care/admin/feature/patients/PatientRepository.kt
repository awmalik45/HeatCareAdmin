package com.heat.care.admin.feature.patients

import com.heat.care.admin.core.network.SupabaseClientProvider
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.functions.functions
import io.ktor.client.statement.bodyAsText
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.isSuccess
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class PatientRepository {

    private val supabase = SupabaseClientProvider.client

    suspend fun invitePatient(patient: NewPatient): kotlin.Result<String> {
        return try {
            val session = supabase.auth.currentSessionOrNull()
                ?: return kotlin.Result.failure(
                    Exception("Your admin session has expired. Please sign in again.")
                )

            val requestBody = buildJsonObject {
                put("email", patient.email.trim().lowercase())
                put("fullName", patient.fullName.trim())
                put("age", patient.age.toInt())
                put("gender", patient.gender)
                put("primaryDiagnosis", patient.diagnosis)
                put("additionalDiagnosis", patient.additionalDiagnosis)
                put("otherFactors", patient.otherFactors)

                put(
                    "medicalHistory",
                    buildJsonArray {
                        patient.medicalHistory.forEach { entry ->
                            add(kotlinx.serialization.json.JsonPrimitive(entry))
                        }
                    }
                )
            }

            val response = supabase.functions.invoke(
                function = "invite-patient",
               body = requestBody
//                headers = Headers.build {
//                    append(
//                        HttpHeaders.Authorization,
//                        "Bearer ${session.accessToken}"
//                    )
//                    append(
//                        HttpHeaders.ContentType,
//                        "application/json"
//                    )
//                }
            )

            if (!response.status.isSuccess()) {
                return kotlin.Result.failure(
                    Exception("Patient registration failed: ${response.bodyAsText()}")
                )
            }

            kotlin.Result.success(response.bodyAsText())

        } catch (e: Exception) {
            kotlin.Result.failure(e)
        }
    }
}
