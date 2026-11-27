package ca.devmesh.seerrtv.ui.components

import org.junit.Assert.assertEquals
import org.junit.Test

class ArrRemovalTargetTest {

    @Test
    fun `a regular copy in Radarr or Sonarr is removed first`() {
        assertEquals(false, arrRemovalTarget(serviceId = 1, serviceId4k = null))
        assertEquals(false, arrRemovalTarget(serviceId = 1, serviceId4k = 2))
    }

    @Test
    fun `only a 4K copy removes the 4K copy`() {
        assertEquals(true, arrRemovalTarget(serviceId = null, serviceId4k = 2))
    }

    @Test
    fun `nothing in Radarr or Sonarr means no button`() {
        assertEquals(null, arrRemovalTarget(serviceId = null, serviceId4k = null))
    }
}
