package ca.devmesh.seerrtv.model

import ca.devmesh.seerrtv.model.BrowseModels.SortOption
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Seerr checks discover `sortBy` against a movie list and a TV list and falls back to popularity
 * for anything else (seerr server/api/themoviedb/index.ts, Movie/TvSortOptionsIterable).
 */
class SortOptionSeerrKeysTest {

    private val movieKeys = setOf(
        "popularity.desc", "popularity.asc", "vote_average.desc", "vote_average.asc",
        "vote_count.desc", "vote_count.asc", "release_date.desc", "release_date.asc",
        "revenue.desc", "revenue.asc", "primary_release_date.desc", "primary_release_date.asc",
        "original_title.desc", "original_title.asc"
    )
    private val tvKeys = setOf(
        "popularity.desc", "popularity.asc", "vote_average.desc", "vote_average.asc",
        "vote_count.desc", "vote_count.asc", "first_air_date.desc", "first_air_date.asc",
        "original_name.desc", "original_name.asc"
    )

    @Test
    fun `every movie sort is one Seerr accepts for movies`() {
        SortOption.forMovies().forEach { assertTrue(it.apiParameter, it.apiParameter in movieKeys) }
    }

    @Test
    fun `every series sort is one Seerr accepts for tv`() {
        SortOption.forSeries().forEach { assertTrue(it.apiParameter, it.apiParameter in tvKeys) }
    }
}
