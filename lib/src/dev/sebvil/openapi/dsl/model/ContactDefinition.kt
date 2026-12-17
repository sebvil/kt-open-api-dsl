package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri

@OpenApiBuilder
data class ContactDefinition(
    val name: String? = null,
    val url: Uri? = null,
    val email: String? = null
)

