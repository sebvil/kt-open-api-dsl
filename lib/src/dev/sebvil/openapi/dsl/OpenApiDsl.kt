package dev.sebvil.openapi.dsl

import kotlinx.serialization.json.Json
import dev.sebvil.openapi.dsl.model.OpenApiDefinition
import dev.sebvil.openapi.dsl.model.OpenApiDefinitionBuilder
import dev.sebvil.openapi.dsl.model.buildOpenApiDefinition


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

