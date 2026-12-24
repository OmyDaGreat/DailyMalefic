package xyz.malefic.liner

import kotlinx.datetime.LocalDate
import org.http4k.core.Body
import org.http4k.core.ContentType
import org.http4k.lens.BiDiBodyLens
import org.http4k.lens.string
import xyz.malefic.liner.model.Entry
import xyz.malefic.liner.model.LinerJson

val entryLens: BiDiBodyLens<Entry> =
    Body
        .string(ContentType.APPLICATION_JSON)
        .map({ LinerJson.decodeFromString<Entry>(it) }, { LinerJson.encodeToString(it) })
        .toLens()

val entryListLens: BiDiBodyLens<List<Entry>> =
    Body
        .string(ContentType.APPLICATION_JSON)
        .map({ LinerJson.decodeFromString<List<Entry>>(it) }, { LinerJson.encodeToString(it) })
        .toLens()

fun parseEntryId(rawId: String?): Long? = rawId?.toLongOrNull()

fun isValidLatestQuery(rawLatest: String?): Boolean =
    rawLatest == null || rawLatest.equals("true", ignoreCase = true) || rawLatest.equals("false", ignoreCase = true)

fun isLatestOnly(rawLatest: String?): Boolean = rawLatest.equals("true", ignoreCase = true)

fun parseDateOrNull(rawDate: String): LocalDate? =
    try {
        LocalDate.parse(rawDate)
    } catch (_: IllegalArgumentException) {
        null
    }
