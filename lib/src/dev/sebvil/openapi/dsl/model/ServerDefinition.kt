package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import kotlinx.serialization.Serializable

@OpenApiBuilder
data class ServerDefinition(
    val url: Uri,
    val description: String? = null,
    val name: String? = null
) {
}