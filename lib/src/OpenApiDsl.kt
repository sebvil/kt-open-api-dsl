import kotlinx.serialization.json.Json
import model.InfoDefinition
import model.OpenApiDefinition
import model.OpenApiDefinitionBuilder
import model.buildInfoDefinition
import model.buildOpenApiDefinition


fun openApiSpec(
    openApiVersion: String,
    title: String,
    specVersion: String,
    buildAction: OpenApiDefinitionBuilder.() -> Unit
): OpenApiDefinition {
    return buildOpenApiDefinition(
        openApi = openApiVersion,
    ) {
        info {
            this.title = title
            version = specVersion
        }
        buildAction()
    }
}

fun OpenApiDefinition.toJson(): String {
    return json.encodeToString(this)
}

private val json = Json {
    prettyPrint = true
}

