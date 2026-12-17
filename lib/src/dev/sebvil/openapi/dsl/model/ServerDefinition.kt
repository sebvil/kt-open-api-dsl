package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import dev.sebvil.builderDslGen.BuilderRequired

@OpenApiBuilder
data class ServerDefinition(
    @BuilderRequired val url: Uri,
    val description: String? = null,
    val name: String? = null
) {
}