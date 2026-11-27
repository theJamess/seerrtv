package ca.devmesh.seerrtv.ui

import ca.devmesh.seerrtv.model.MediaInfo
import org.junit.Assert.assertEquals
import org.junit.Test

class JellyfinPlayItemTest {

    private fun media(externalServiceId: Int?, jellyfinMediaId: String?) =
        MediaInfo(
            id = 1, mediaType = "movie", tmdbId = 1198654, status = 5, status4k = 1,
            createdAt = "", updatedAt = "", lastSeasonChange = "",
            externalServiceId = externalServiceId, jellyfinMediaId = jellyfinMediaId
        )

    @Test
    fun `the Jellyfin item id is used, not the Radarr or Sonarr id`() {
        val info = media(externalServiceId = 2584, jellyfinMediaId = "99ea411e0294decabc88dd0064a6b62d")
        assertEquals("99ea411e0294decabc88dd0064a6b62d", getJellyfinPlayUrl(info))
    }
}
