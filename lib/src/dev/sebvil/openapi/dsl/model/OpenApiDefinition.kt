package dev.sebvil.openapi.dsl.model

import com.eygraber.uri.Uri
import com.eygraber.uri.toKmpUri
import dev.sebvil.builderDslGen.Builder
import dev.sebvil.builderDslGen.BuilderRequired
import dev.sebvil.openapi.dsl.model.annotations.DefaultUri
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data object FixMeAny

@OpenApiBuilder
data class OpenApiDefinition(
    @BuilderRequired val openApi: String,
    @BuilderRequired val info: InfoDefinition,
    @SerialName(SELF) val self: Uri? = null,
    @DefaultUri("https://spec.openapis.org/oas/3.2/dialect/2026-02-26") val jsonSchemaDialect: Uri?,
    val servers: List<ServerDefinition>,
    val paths: Map<String, PathDefinition>? = null,
    val webhooks: FixMeAny? = null,
    val components: FixMeAny? = null,
    val security: List<FixMeAny> = emptyList(),
    val tags: List<FixMeAny> = emptyList(),
    val externalDocs: FixMeAny? = null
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

    companion object {
        private const val SELF = $$"$self"
    }
}
