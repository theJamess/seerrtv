package ca.devmesh.seerrtv.ui

import ca.devmesh.seerrtv.model.Credits
import ca.devmesh.seerrtv.model.CrewMember
import org.junit.Assert.assertEquals
import org.junit.Test

class CrewNamesTest {

    private fun crew(id: Int, name: String, job: String, department: String) =
        CrewMember(id = id, name = name, job = job, department = department)

    private val credits = Credits(
        cast = emptyList(),
        crew = listOf(
            crew(1, "Denis Villeneuve", "Director", "Directing"),
            crew(2, "Jon Spaihts", "Screenplay", "Writing"),
            crew(1, "Denis Villeneuve", "Screenplay", "Writing"),
            crew(3, "Frank Herbert", "Novel", "Writing"),
            crew(4, "Tanya Lapointe", "First Assistant Director", "Directing")
        )
    )

    @Test
    fun `only the given jobs count`() {
        assertEquals(listOf("Denis Villeneuve"), crewNames(credits, setOf("Director")))
        assertEquals(listOf("Jon Spaihts", "Denis Villeneuve"), crewNames(credits, setOf("Screenplay", "Writer")))
    }

    @Test
    fun `a person with several matching jobs is listed once`() {
        assertEquals(
            listOf("Denis Villeneuve", "Jon Spaihts"),
            crewNames(credits, setOf("Director", "Screenplay"))
        )
    }
}
