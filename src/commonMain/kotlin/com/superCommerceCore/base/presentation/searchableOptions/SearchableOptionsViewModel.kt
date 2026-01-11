package com.superCommerceCore.base.presentation.searchableOptions

import com.superCommerceCore.base.presentation.base.CoreViewModel
import com.superCommerceCore.base.presentation.options.models.OptionUIModel
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.Effect
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.Event
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.State

class SearchableOptionsViewModel : CoreViewModel<State, Event, Effect>() {

    override fun setInitialState() = State()

    override fun handleEvents(event: Event): Any = when (event) {
        is Event.Init -> init(event.options)
        Event.CloseClicked -> navManager.goBack()
        is Event.SearchTextChanged -> handleSearchTextChanged(event.text)
        Event.ClearSearchClicked -> handleClearSearch()
        is Event.OptionItemClicked -> handleOptionItemClick(event.item)
    }

    private fun init(options: List<OptionUIModel>) {
        if (currentState.isInitialized) return

        setState {
            copy(
                allOptions = options,
                filteredOptions = options,
                isInitialized = true
            )
        }
    }

    private fun handleSearchTextChanged(text: String) {
        val filtered = filterOptions(text, currentState.allOptions)
        setState {
            copy(
                searchText = text,
                filteredOptions = filtered
            )
        }
    }

    private fun handleClearSearch() {
        setState {
            copy(
                searchText = "",
                filteredOptions = allOptions
            )
        }
    }

    private fun filterOptions(query: String, options: List<OptionUIModel>): List<OptionUIModel> {
        if (query.isBlank()) return options

        val normalizedQuery = normalizeText(query.trim())

        // Score each option and filter those with score > 0
        return options
            .map { option -> option to calculateMatchScore(normalizedQuery, option.title) }
            .filter { (_, score) -> score > 0 }
            .sortedByDescending { (_, score) -> score }
            .map { (option, _) -> option }
    }

    /**
     * Calculate match score for smart search ranking.
     * Higher score = better match.
     *
     * Scoring:
     * - Exact match: 100
     * - Starts with query: 80
     * - Word starts with query: 60
     * - Contains query: 40
     * - Fuzzy match (1-2 typos): 20
     * - No match: 0
     */
    private fun calculateMatchScore(query: String, title: String): Int {
        val normalizedTitle = normalizeText(title)
        val queryLower = query.lowercase()
        val titleLower = normalizedTitle.lowercase()

        // Exact match
        if (titleLower == queryLower) return 100

        // Starts with query
        if (titleLower.startsWith(queryLower)) return 80

        // Any word starts with query
        val words = titleLower.split(" ", "-", "،", ",")
        if (words.any { it.startsWith(queryLower) }) return 60

        // Contains query
        if (titleLower.contains(queryLower)) return 40

        // Fuzzy match - check if any word is similar (allows typos)
        val queryWords = queryLower.split(" ")
        for (queryWord in queryWords) {
            if (queryWord.length < 2) continue
            for (word in words) {
                if (word.length < 2) continue
                val distance = levenshteinDistance(queryWord, word)
                val maxAllowedDistance = when {
                    queryWord.length <= 3 -> 1
                    queryWord.length <= 6 -> 2
                    else -> 3
                }
                if (distance <= maxAllowedDistance) return 20
            }
        }

        // Check if characters appear in sequence (subsequence match)
        if (isSubsequence(queryLower, titleLower)) return 10

        return 0
    }

    /**
     * Normalize text for better matching:
     * - Arabic letter normalization (أ، إ، آ → ا, ة → ه, ى → ي)
     * - Remove Arabic diacritics (tashkeel)
     * - Trim and normalize spaces
     */
    private fun normalizeText(text: String): String {
        return text
            // Arabic letter normalization
            .replace('أ', 'ا')
            .replace('إ', 'ا')
            .replace('آ', 'ا')
            .replace('ة', 'ه')
            .replace('ى', 'ي')
            .replace('ؤ', 'و')
            .replace('ئ', 'ي')
            // Remove Arabic diacritics (tashkeel)
            .replace(Regex("[\u064B-\u065F]"), "")
            // Normalize spaces
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    /**
     * Calculate Levenshtein distance between two strings.
     * This measures the minimum number of single-character edits
     * (insertions, deletions, substitutions) to change one string into another.
     */
    private fun levenshteinDistance(s1: String, s2: String): Int {
        val len1 = s1.length
        val len2 = s2.length

        // Quick checks
        if (len1 == 0) return len2
        if (len2 == 0) return len1
        if (s1 == s2) return 0

        // Use two rows for space optimization
        var prevRow = IntArray(len2 + 1) { it }
        var currRow = IntArray(len2 + 1)

        for (i in 1..len1) {
            currRow[0] = i
            for (j in 1..len2) {
                val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
                currRow[j] = minOf(
                    prevRow[j] + 1,      // deletion
                    currRow[j - 1] + 1,  // insertion
                    prevRow[j - 1] + cost // substitution
                )
            }
            // Swap rows
            val temp = prevRow
            prevRow = currRow
            currRow = temp
        }

        return prevRow[len2]
    }

    /**
     * Check if query is a subsequence of title.
     * Example: "مصر" is subsequence of "مصر الجديدة"
     */
    private fun isSubsequence(query: String, title: String): Boolean {
        if (query.isEmpty()) return true
        if (query.length > title.length) return false

        var queryIndex = 0
        for (char in title) {
            if (char == query[queryIndex]) {
                queryIndex++
                if (queryIndex == query.length) return true
            }
        }
        return false
    }

    private fun handleOptionItemClick(item: OptionUIModel) {
        navManager.goBackWithResult(
            source = SearchableOptionsSheet::class.simpleName,
            result = item
        )
    }
}
