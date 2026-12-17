package dev.sebvil.openapi.dsl.model

import dev.sebvil.builderDslGen.Builder
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

@OpenApiBuilder
data class PathDefinition(val summary: String? = null)
