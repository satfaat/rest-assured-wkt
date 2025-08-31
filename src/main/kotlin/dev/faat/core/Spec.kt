package dev.faat.core

import config.Config
import dt.reference.Urls
import io.restassured.builder.RequestSpecBuilder
import io.restassured.builder.ResponseSpecBuilder
import io.restassured.config.RestAssuredConfig
import io.restassured.http.ContentType
import io.restassured.specification.RequestSpecification
import io.restassured.specification.ResponseSpecification
import kotlin.apply
import kotlin.let

object Spec {
    /**
     * Builds and returns a [RequestSpecification] for Rest Assured API requests.
     *
     * @param config Optional [RestAssuredConfig] to customize the Rest Assured configuration.
     * @param uri Optional base URI for the API requests. Defaults to [Urls.PROD.url].
     * @param header A map of headers to be added to the request. Defaults to an empty map.
     *
     * @return A configured [RequestSpecification] instance ready for use in API requests.
     */
    fun requestSpec(
        config: RestAssuredConfig? = null,
        uri: String? = Urls.PROD.url,
        contentType: ContentType = ContentType.JSON,
        header: Map<String, String> = emptyMap(),
        withProxy: Boolean = false
    ): RequestSpecification = RequestSpecBuilder().apply {
        config?.let { setConfig(it) }
        setBaseUri(uri)
        setContentType(contentType)
        addHeaders(header)
        if (withProxy) setProxy(Config.proxy.first, Config.proxy.second)
    }.build()

    /**
     * Builds and returns a [ResponseSpecification] for Rest Assured API responses.
     *
     * @param statusCode The expected HTTP status code.
     * @param contentType The expected content type. Defaults to [ContentType.JSON].
     * @param validateBody If true, validates that the response body is not empty. Defaults to false.
     *
     * @return A configured [ResponseSpecification] instance ready for use in API response validation.
     */
    fun responseSpec(
        statusCode: Int,
        contentType: ContentType = ContentType.JSON
    ): ResponseSpecification = ResponseSpecBuilder()
        .expectStatusCode(statusCode)
        .expectContentType(contentType)
        .build()
}