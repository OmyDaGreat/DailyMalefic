package xyz.malefic.liner.model

import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZoneContext
import kotlinx.datetime.todayIn
import kotlinx.serialization.Serializable
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

/**
 * An entry with an author, text, and date.
 *
 * @property id A server-assigned identifier for the entry. 0 indicates not yet assigned.
 * @property author The author of the entry.
 * @property text The text of the entry.
 * @property date The date of the entry, defaulting to the current date in the system time zone.
 * @property song A minimal song summary associated with the entry (optional).
 * @property songQuery A transient query string to search for a song (request-only, not persisted).
 */
@Serializable
data class Entry(
    val id: Long = 0L,
    val author: String,
    val text: String,
    val date: LocalDate = today(),
    val song: EntrySong? = null,
    val songQuery: String? = null,
)

/**
 * A song with minimal information for entry association.
 *
 * @property id A unique identifier for the song.
 * @property name The title of the song (optional).
 * @property artists A list of artists associated with the song (defaults to empty list).
 */
@Serializable
data class EntrySong(
    val id: String,
    val name: String? = null,
    val artists: List<EntrySongArtist> = emptyList(),
)

/**
 * A song artist with minimal information.
 *
 * @property id A unique identifier for the artist.
 * @property name The name of the artist (optional).
 */
@Serializable
data class EntrySongArtist(
    val id: String,
    val name: String? = null,
)

@OptIn(ExperimentalTime::class)
private fun today(): LocalDate = Clock.System.todayIn(TimeZoneContext.System.currentTimeZone())
