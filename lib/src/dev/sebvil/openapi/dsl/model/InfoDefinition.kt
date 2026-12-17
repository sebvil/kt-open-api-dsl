package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import dev.sebvil.builderDslGen.Builder
import dev.sebvil.builderDslGen.BuilderRequired
import kotlinx.serialization.Serializable

@Serializable
@Builder
data class InfoDefinition(
    @BuilderRequired val title: String,
    @BuilderRequired val version: String,
    val summary: String? = null,
    val description: String? = null,
    val termsOfService: Uri? = null,
    val contact: ContactDefinition? = null,
    val license: LicenseDefinition? = null,
)
