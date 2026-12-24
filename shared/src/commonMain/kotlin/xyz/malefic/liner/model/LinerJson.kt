package xyz.malefic.liner.model

import kotlinx.serialization.json.Json

/**
 * The JSON format of the Liner API, shared by the server and its clients.
 *
 * - Unknown keys are ignored, so older clients keep working when fields are added.
 * - Nulls are left out of the output, and a missing nullable field reads as null.
 * - An explicit `null` for a field with a default (such as `"id": null`) reads as that default.
 * - Defaults are always written, so every entry carries its `id` and `date`.
 */
val LinerJson =
    Json {
        ignoreUnknownKeys = true
        explicitNulls = false
        coerceInputValues = true
        encodeDefaults = true
    }
