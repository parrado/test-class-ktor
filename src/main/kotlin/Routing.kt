package com.example

import com.google.gson.annotations.SerializedName
import io.ktor.http.Parameters
import io.ktor.serialization.gson.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.request.httpMethod
import io.ktor.server.request.receive
import io.ktor.server.request.receiveParameters
import io.ktor.server.response.*
import io.ktor.server.routing.*

data class UserRequest(
    @SerializedName("user") val user: String,
    @SerializedName("password") val password: String
)
fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        get("/echo") {

            val name = call.request.queryParameters["name"]
            val pass= call.request.queryParameters["password"]

            call.respond(mapOf("name" to name, "password" to pass ))
        }

        post("/register"){
            //Reads parameters from POST request
            val parameters: Parameters = call.receiveParameters()

            //Retrieves each argument of POST request to register new user
            var name= parameters["user"]!!
            var pass=parameters["password"]!!


            println("${call.request.httpMethod.value} request My name is: $name and my password is: $pass" )

            call.respondText("OK")
        }

        post("/register/json"){
            //Reads parameters from POST request

            val parameters=call.receive<UserRequest>()

            //Retrieves each argument of POST request to register new user
            var name= parameters.user
            var pass=parameters.password


            println("${call.request.httpMethod.value} request My name is: $name and my password is: $pass" )

            call.respondText("OK")
        }
    }
}
