package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import dev.sebvil.builderDslGen.Builder
import kotlinx.serialization.Serializable

@Serializable
@Builder
data class ContactDefinition(
    val name: String? = null,
    val url: Uri? = null,
    val email: String? = null
)

