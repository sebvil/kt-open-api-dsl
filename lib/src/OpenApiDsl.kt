import kotlinx.serialization.json.Json
import model.InfoDefinition
import model.OpenApiDefinition



fun openApiSpec(
    openApiVersion: String,
    title: String,
    specVersion: String,
    buildAction: OpenApiDefinition.Builder.() -> Unit
): OpenApiDefinition {
    return OpenApiDefinition.Builder(
        openApi = openApiVersion,
        infoDefinitionBuilder = InfoDefinition.Builder(title = title, version = specVersion)
    ).apply {
        buildAction()
    }.build()
}

fun OpenApiDefinition.toJson(): String {
    return json.encodeToString(this)
}

private val json = Json {
    prettyPrint = true
}

