package com.heman.sit708eventplanner.content

import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.model.SportsStory

object SportsContent {
    val stories = listOf(
        SportsStory(
            id = 1,
            title = "Storm secure dramatic football win in stoppage time",
            description = "Melbourne Storm delivered a late comeback after controlling possession for most of the second half. The coaching staff praised the squad's defensive discipline and quick transitions.",
            category = "Football",
            isFeatured = true,
            imageRes = R.drawable.bg_gradient_football
        ),
        SportsStory(
            id = 2,
            title = "Basketball finals race tightens after away-court upset",
            description = "A composed final quarter lifted the visitors over a top-four rival, reshaping the ladder and intensifying the finals picture with two rounds remaining.",
            category = "Basketball",
            isFeatured = true,
            imageRes = R.drawable.bg_gradient_basketball
        ),
        SportsStory(
            id = 3,
            title = "Cricket captain backs young opener after patient innings",
            description = "The team management highlighted the importance of shot selection and partnerships after a disciplined batting performance set up a defendable total.",
            category = "Cricket",
            isFeatured = true,
            imageRes = R.drawable.bg_gradient_cricket
        ),
        SportsStory(
            id = 4,
            title = "Football academy graduates shine in packed weekend slate",
            description = "Two academy products impressed in transition play, giving supporters confidence that the development pathway is starting to deliver first-team depth.",
            category = "Football",
            isFeatured = false,
            imageRes = R.drawable.bg_gradient_football
        ),
        SportsStory(
            id = 5,
            title = "Basketball coach demands sharper rebounding presence",
            description = "The coach pointed to second-chance opportunities as the key area for improvement after the team gave away crucial boards late in the contest.",
            category = "Basketball",
            isFeatured = false,
            imageRes = R.drawable.bg_gradient_basketball
        ),
        SportsStory(
            id = 6,
            title = "Cricket selectors reward consistency with squad recall",
            description = "Selectors have recalled an experienced all-rounder after several strong domestic performances built pressure on the national squad.",
            category = "Cricket",
            isFeatured = false,
            imageRes = R.drawable.bg_gradient_cricket
        ),
        SportsStory(
            id = 7,
            title = "Football analysts praise midfield balance in new system",
            description = "Analysts noted improved spacing and quicker recoveries through the centre of the pitch after the tactical adjustment made last week.",
            category = "Football",
            isFeatured = false,
            imageRes = R.drawable.bg_gradient_football
        ),
        SportsStory(
            id = 8,
            title = "Basketball rookie makes instant impact from the bench",
            description = "The rookie guard changed the tempo of the game with on-ball pressure and efficient shot creation, drawing praise from teammates post-match.",
            category = "Basketball",
            isFeatured = false,
            imageRes = R.drawable.bg_gradient_basketball
        )
    )

    fun featuredStories(): List<SportsStory> = stories.filter { it.isFeatured }

    fun latestStories(filter: String): List<SportsStory> {
        val query = filter.trim()
        if (query.isBlank()) {
            return stories
        }
        return stories.filter {
            it.category.contains(query, ignoreCase = true) ||
                it.title.contains(query, ignoreCase = true)
        }
    }

    fun findStory(storyId: Int): SportsStory? = stories.firstOrNull { it.id == storyId }

    fun relatedStories(storyId: Int, category: String): List<SportsStory> {
        return stories.filter { it.id != storyId && it.category == category }.take(4)
    }
}
