package ca.devmesh.seerrtv.data

import org.junit.Assert.assertEquals
import org.junit.Test

class ServerMessageTest {

    @Test
    fun `Seerr's message is used when the body has one`() {
        val error = ApiResult.Error(
            Exception("HTTP Error: 409 Conflict - {\"message\":\"No Radarr server configured to delete media files\"}"),
            409
        )
        assertEquals("No Radarr server configured to delete media files", error.serverMessage())
    }

    @Test
    fun `without a message the status is used`() {
        assertEquals("HTTP 500", ApiResult.Error(Exception("HTTP Error: 500 - oops"), 500).serverMessage())
    }

    @Test
    fun `without a status the exception text is used`() {
        assertEquals("timeout", ApiResult.Error(Exception("timeout")).serverMessage())
    }
}
