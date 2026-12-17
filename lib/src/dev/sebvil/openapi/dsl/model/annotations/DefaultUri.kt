package dev.sebvil.openapi.dsl.model.annotations

import com.eygraber.uri.Uri
import com.eygraber.uri.toKmpUri
import dev.sebvil.builderDslGen.MetaDefault
import dev.sebvil.builderDslGen.TypeConverter

@Target(AnnotationTarget.VALUE_PARAMETER)
@MetaDefault(StringToUriConverter::class)
annotation class DefaultUri(val value: String)

object StringToUriConverter : TypeConverter<String, Uri> {
    override fun convert(value: String): Uri {
        return value.toKmpUri()
    }
}