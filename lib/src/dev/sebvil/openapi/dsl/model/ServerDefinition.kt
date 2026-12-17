package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import dev.sebvil.builderDslGen.Builder
import dev.sebvil.builderDslGen.BuilderRequired
import kotlinx.serialization.Serializable

@OpenApiBuilder
data class ServerDefinition(
    @BuilderRequired val url: Uri,
    val description: String? = null,
    val name: String? = null
) {
}