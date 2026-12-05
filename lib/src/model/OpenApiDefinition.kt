package model

import com.eygraber.uri.Uri
import com.eygraber.uri.toKmpUri
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data object FixMeAny

@Serializable
data class OpenApiDefinition(
    val openApi: String,
    val info: InfoDefinition,
    @SerialName(SELF) val self: Uri? = null,
    val jsonSchemaDialect: Uri? = "https://spec.openapis.org/oas/3.2/dialect/2026-02-26".toKmpUri(),
    val servers: List<FixMeAny> = listOf(FixMeAny),
    val paths: Map<String, FixMeAny>? = null,
    val webhooks: FixMeAny? = null,
    val components: FixMeAny? = null,
    val security: List<FixMeAny> = emptyList(),
    val tags: List<FixMeAny> = emptyList(),
    val externalDocs: FixMeAny = FixMeAny
) {

    init {
        check(Regex("""^3\.2\.[0-9]+(-.+)?$""").matches(openApi)) {
            "openApi value of $openApi is not valid, must be in format of 3.2.X or 3.2.X-<suffix>"
        }

        self?.toString()?.let {
            check(Regex("""^[^#]*$""").matches(it)) {
                $$"invalid $self URI"
            }
        }

        check(paths != null || webhooks != null || components != null) {
            "one of paths, components, or webhooks must not be null"
        }
    }

    class Builder internal constructor(val openApi: String, val infoDefinitionBuilder: InfoDefinition.Builder) :
        OpenApiSpecBuilder {
        @SerialName(SELF)
        val self: Uri? = null
        var jsonSchemaDialect: Uri? = "https://spec.openapis.org/oas/3.2/dialect/2026-02-26".toKmpUri()
        var servers: List<FixMeAny> = listOf(FixMeAny)
        var paths: Map<String, FixMeAny>? = null
        var webhooks: FixMeAny? = null
        var components: FixMeAny? = null
        var security: List<FixMeAny> = emptyList()
        var tags: List<FixMeAny> = emptyList()
        var externalDocs: FixMeAny = FixMeAny

        fun info(buildAction: InfoDefinition.Builder.() -> Unit) {
            infoDefinitionBuilder.apply(buildAction)
        }


        fun build(): OpenApiDefinition = OpenApiDefinition(
            openApi = openApi,
            info = infoDefinitionBuilder.build(),
            self = self,
            jsonSchemaDialect = jsonSchemaDialect,
            servers = servers,
            paths = paths,
            webhooks = webhooks,
            components = components,
            security = security,
            tags = tags,
            externalDocs = externalDocs,
        )
    }


    companion object {
        private const val SELF = $$"$self"
    }
}
