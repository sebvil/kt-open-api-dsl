package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import dev.sebvil.builderDslGen.Builder
import dev.sebvil.builderDslGen.BuilderRequired
import kotlinx.serialization.Serializable

@Serializable
@Builder
data class LicenseDefinition(@BuilderRequired val name: String, val identifier: String? = null, val url: Uri? = null) {
    init {
        check((identifier != null).xor(url != null)) {
            "Only one of identifier or url should be present."
        }
    }
}