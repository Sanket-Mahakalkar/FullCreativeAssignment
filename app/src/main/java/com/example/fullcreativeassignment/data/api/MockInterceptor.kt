package com.example.fullcreativeassignment.data.api

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

class MockInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val urlPath = chain.request().url.encodedPath
        val response = when {
            urlPath.endsWith("slots") -> FakeResponses.SLOTS_SUCCESS
            urlPath.endsWith("events") -> FakeResponses.CREATE_EVENT_SUCCESS
            else -> FakeResponses.ENDPOINT_NOT_FOUND
        }

        return Response.Builder()
            .code(200)
            .protocol(Protocol.HTTP_1_1)
            .message(response)
            .request(chain.request())
            .body(response.toResponseBody("application/json".toMediaType()))
            .build()
    }
}