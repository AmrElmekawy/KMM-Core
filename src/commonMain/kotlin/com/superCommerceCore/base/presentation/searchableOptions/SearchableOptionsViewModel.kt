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

        val normalizedQuery = query.trim().lowercase()

        return options.filter { option ->
            val normalizedTitle = option.title.lowercase()
            // Check if title contains the query or starts with it
            normalizedTitle.contains(normalizedQuery) ||
                    normalizedTitle.startsWith(normalizedQuery)
        }.sortedWith(compareBy(
            // Prioritize exact matches first
            { !it.title.lowercase().startsWith(normalizedQuery) },
            // Then by contains
            { !it.title.lowercase().contains(normalizedQuery) },
            // Then alphabetically
            { it.title }
        ))
    }

    private fun handleOptionItemClick(item: OptionUIModel) {
        navManager.goBackWithResult(
            source = SearchableOptionsSheet::class.simpleName,
            result = item
        )
    }
}
