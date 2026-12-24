package xyz.malefic.mournal.api

import xyz.malefic.liner.model.Entry
import xyz.malefic.liner.model.LinerJson

object MainApi {
    private const val LINER_API_URL = "https://daily.malefic.xyz/api"

    suspend fun getLatestEntries(): List<Entry> = getEntries("$LINER_API_URL/entries?latest=true")

    suspend fun getAllEntries(): List<Entry> = getEntries("$LINER_API_URL/entries")

    /** Creates [entry] when its id is 0, otherwise updates the entry with that id. */
    suspend fun upsertEntry(
        entry: Entry,
        apiKey: String,
    ): Entry {
        val body = LinerJson.encodeToString(entry)
        val response =
            if (entry.id == 0L) {
                request(
                    url = "$LINER_API_URL/entries",
                    method = "POST",
                    body = body,
                    apiKey = apiKey,
                )
            } else {
                request(
                    url = "$LINER_API_URL/entries/${entry.id}",
                    method = "PUT",
                    body = body,
                    apiKey = apiKey,
                )
            }
        return when (response.status) {
            200, 201 -> LinerJson.decodeFromString<Entry>(response.body)
            else -> throwApiError(response.status, response.body)
        }
    }

    suspend fun deleteEntry(
        id: Long,
        apiKey: String,
    ) {
        val response =
            request(
                url = "$LINER_API_URL/entries/$id",
                method = "DELETE",
                apiKey = apiKey,
            )
        when (response.status) {
            200, 204 -> Unit
            else -> throwApiError(response.status, response.body)
        }
    }
}

private suspend fun getEntries(url: String): List<Entry> {
    val response = request(url)
    return when (response.status) {
        200 -> LinerJson.decodeFromString<List<Entry>>(response.body)
        else -> throwApiError(response.status, response.body)
    }
}

private fun throwApiError(
    status: Int,
    body: String,
): Nothing {
    val fallback = "Request failed ($status)"
    throw IllegalStateException(body.ifBlank { fallback })
}
