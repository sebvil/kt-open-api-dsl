package model

import com.eygraber.uri.Uri
import kotlinx.serialization.Serializable

@Serializable
data class ContactDefinition(
    val name: String? = null,
    val url: Uri? = null,
    val email: String? = null
) {

    class Builder internal constructor() : OpenApiSpecBuilder {
        var name: String? = null
        var url: Uri? = null
        var email: String? = null

        fun build(): ContactDefinition = ContactDefinition(name = name, url = url, email = email)
    }

}
