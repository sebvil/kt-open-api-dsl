package model

import com.eygraber.uri.Uri
import kotlinx.serialization.Serializable

@Serializable
data class InfoDefinition(
    val title: String,
    val version: String,
    val summary: String? = null,
    val description: String? = null,
    val termsOfService: Uri? = null,
    val contact: ContactDefinition? = null,
    val license: LicenseDefinition? = null,
) {

    class Builder internal constructor(
        val title: String,
        val version: String
    ) : OpenApiSpecBuilder {
        var summary: String? = null
        var description: String? = null
        var termsOfService: Uri? = null
        var contact: ContactDefinition.Builder? = null
            private set

        var license: LicenseDefinition.Builder? = null
            private set

        fun contact(buildAction: ContactDefinition.Builder.() -> Unit) {
            contact = ContactDefinition.Builder().apply { buildAction() }
        }

        fun license(name: String, buildAction: LicenseDefinition.Builder.() -> Unit) {
            license = LicenseDefinition.Builder(name).apply { buildAction() }
        }

        fun build(): InfoDefinition = InfoDefinition(
            title = title,
            version = version,
            summary = summary,
            description = description,
            termsOfService = termsOfService,
            contact = contact?.build(),
            license = license?.build(),
        )
    }
}
