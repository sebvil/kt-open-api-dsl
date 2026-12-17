package dev.sebvil.openapi.dsl.model

import dev.sebvil.builderDslGen.MetaBuilder
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.MetaSerializable

@DslMarker
@Target(AnnotationTarget.CLASS, AnnotationTarget.TYPE)
annotation class OpenApiSpecBuilderMarker

@OpenApiSpecBuilderMarker
interface OpenApiSpecBuilder

@OptIn(ExperimentalSerializationApi::class)
@Target(AnnotationTarget.CLASS)
@MetaSerializable
@MetaBuilder(implements = OpenApiSpecBuilder::class)
annotation class OpenApiBuilder