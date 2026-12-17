import com.eygraber.uri.toKmpUri
import dev.sebvil.openapi.dsl.openApiSpec
import dev.sebvil.openapi.dsl.toJson

fun main() {
    val spec = openApiSpec(
        openApiVersion = "3.2.1",
        title = "Contacts API spec",
        specVersion = "1.0.0"
    ) {
        info {
            description = "Endpoints to view and manage your contacts"
            contact {
                url = "https://www.example.com/contact".toKmpUri()
                email = "contact@example.com"
            }

            license(name = "Apache 2.0") {
                identifier = "Apache-2.0"

            }
        }
        paths {
            path("/contacts") {
                summary = "View and manage your contacts"
            }
        }

    }
    println(spec.toJson())
}