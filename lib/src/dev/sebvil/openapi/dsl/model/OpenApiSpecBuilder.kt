package dev.sebvil.openapi.dsl.model

@DslMarker
@Target(AnnotationTarget.CLASS, AnnotationTarget.TYPE)
annotation class OpenApiSpecBuilderMarker

@OpenApiSpecBuilderMarker
interface OpenApiSpecBuilder
