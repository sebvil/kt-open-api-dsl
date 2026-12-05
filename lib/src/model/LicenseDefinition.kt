package model

import com.eygraber.uri.Uri
import kotlinx.serialization.Serializable

@Serializable
data class LicenseDefinition(val name: String, val identifier: String? = null, val url: Uri? = null) {
    init {
        check((identifier != null).xor(url != null)) {
            "Only one of identifier or url should be present."
        }
    }

    class Builder internal constructor(val name: String) : OpenApiSpecBuilder {
        var identifier: String? = null
        var url: Uri? = null

        fun build(): LicenseDefinition = LicenseDefinition(name = name, identifier = identifier, url = url)
    }
}