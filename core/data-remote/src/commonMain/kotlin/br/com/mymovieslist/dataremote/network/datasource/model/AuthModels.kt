package br.com.mymovieslist.dataremote.network.datasource.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class LoginRequest(
    @SerialName("email")
    val email: String,
    @SerialName("password")
    val password: String,
    @SerialName("returnSecureToken")
    val returnSecureToken: Boolean,
)

@Serializable
internal data class LoginResponse(
    @SerialName("refreshToken")
    val refreshToken: String,
)

@Serializable
internal data class RefreshSessionRequest(
    @SerialName("grant_type")
    val grantType: String,
    @SerialName("refresh_token")
    val refreshToken: String,
)

@Serializable
internal data class RefreshSessionResponse(
    @SerialName("refresh_token")
    val refreshToken: String,
)
