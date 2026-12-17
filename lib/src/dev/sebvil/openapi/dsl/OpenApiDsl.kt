package dev.sebvil.openapi.dsl

import dev.sebvil.openapi.dsl.model.OpenApiDefinition
import dev.sebvil.openapi.dsl.model.OpenApiDefinitionBuilder
import dev.sebvil.openapi.dsl.model.buildOpenApiDefinition
import kotlinx.serialization.json.Json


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

