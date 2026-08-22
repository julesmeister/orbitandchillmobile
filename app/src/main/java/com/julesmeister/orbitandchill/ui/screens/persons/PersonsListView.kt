package com.julesmeister.orbitandchill.ui.screens.persons

import android.content.res.Configuration
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import kotlinx.coroutines.launch

/**
 * Shared alphabetical person list with sticky headers and fast scroller.
 * Used by PersonsScreen and ElectionalScreen's person selection.
 * On tablets in landscape (smallest width >= 600dp), switches to a horizontally scrolling grid.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PersonsListView(
    persons: List<Person>,
    onPersonClick: (Person) -> Unit,
    onPersonEdit: ((Person) -> Unit)? = null,
    onPersonDelete: ((Person) -> Unit)? = null,
    onPersonAlarmClick: ((Person) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val configuration = LocalConfiguration.current
    // smallestScreenWidthDp stays constant across rotation, unlike screenWidthDp, so phones in
    // landscape are never mistaken for tablets.
    val isTablet = configuration.smallestScreenWidthDp >= 600
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    if (isTablet && isLandscape) {
        PersonsGridView(
            persons = persons,
            onPersonClick = onPersonClick,
            onPersonEdit = onPersonEdit,
            onPersonDelete = onPersonDelete,
            onPersonAlarmClick = onPersonAlarmClick,
            modifier = modifier,
        )
        return
    }

    val sortedPersons = remember(persons) { persons.sortedBy { it.name.lowercase() } }
    val groupedPersons = remember(sortedPersons) {
        sortedPersons.groupBy { it.name.first().uppercaseChar() }
    }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 12.dp, end = 44.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }

            groupedPersons.forEach { (letter, personsInSection) ->
                stickyHeader {
                    AlphabetHeader(letter = letter)
                }

                items(personsInSection, key = { it.id }) { person ->
                    SwipeablePersonItem(
                        person = person,
                        onClick = { onPersonClick(person) },
                        onEdit = { onPersonEdit?.invoke(person) },
                        onDelete = { onPersonDelete?.invoke(person) },
                        onAlarmClick = { onPersonAlarmClick?.invoke(person) },
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }
        }

        key(sortedPersons) {
            AlphabeticalFastScroller(
                persons = sortedPersons,
                listState = listState,
                onLetterSelected = { letter ->
                    var targetIndex = 1
                    for ((groupLetter, personsInSection) in groupedPersons) {
                        if (groupLetter == letter) {
                            coroutineScope.launch {
                                listState.animateScrollToItem(targetIndex)
                            }
                            break
                        }
                        targetIndex += 1 + personsInSection.size
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 4.dp),
            )
        }
    }
}
