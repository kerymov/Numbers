package com.example.numbers.presentation.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.numbers.R
import com.example.numbers.presentation.ui.components.CommonButton
import com.example.numbers.presentation.ui.components.ErrorCard
import com.example.numbers.presentation.ui.models.FactUi
import com.example.numbers.presentation.ui.theme.LocalHeaderGradient
import com.example.numbers.presentation.ui.utils.tapGesturesDetector
import com.example.numbers.presentation.viewModels.MainViewModel

@Composable
fun MainScreen(
    windowSizeClass: WindowSizeClass,
    modifier: Modifier = Modifier,
    viewModel: MainViewModel = viewModel(),
    navigateToDetails: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    val pattern = Regex("^-?[1-9]\\d*|0\$")
    val outOfBoundsError = stringResource(R.string.entered_value_is_out_of_bounds)
    var search by rememberSaveable { mutableStateOf("") }

    val focusManager = LocalFocusManager.current
    val isCompactWidth = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Compact

    val onSearchChange: (String) -> Unit = { input ->
        if (input.isEmpty() || input.matches(pattern) || input == "-") {
            search = input
        }
    }

    val onGetFactClick: () -> Unit = {
        val number = search.toLongOrNull()
        if (number != null) {
            viewModel.clearErrorMessage()
            viewModel.getFactByNumber(number)
        } else {
            viewModel.setErrorMessage(message = outOfBoundsError)
        }
    }

    val onGetRandomFactClick: () -> Unit = {
        viewModel.clearErrorMessage()
        viewModel.getFactAboutRandomNumber()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .tapGesturesDetector {
                focusManager.clearFocus()
            }
    ) {
        if (isCompactWidth) {
            CompactMainLayout(
                search = search,
                onSearchChange = onSearchChange,
                onGetFactClick = onGetFactClick,
                onGetRandomFactClick = onGetRandomFactClick,
                history = uiState.searchHistory.reversed(),
                onItemClick = { id ->
                    viewModel.setCurrentFactById(id)
                    navigateToDetails()
                }
            )
        } else {
            ExpandedMainLayout(
                search = search,
                onSearchChange = onSearchChange,
                onGetFactClick = onGetFactClick,
                onGetRandomFactClick = onGetRandomFactClick,
                history = uiState.searchHistory.reversed(),
                onItemClick = { id ->
                    viewModel.setCurrentFactById(id)
                    navigateToDetails()
                }
            )
        }

        if (uiState.errorMessage != null) {
            ErrorCard(
                text = uiState.errorMessage!!,
                onCloseClick = { viewModel.clearErrorMessage() },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            )
        }
    }
}

@Composable
private fun CompactMainLayout(
    search: String,
    onSearchChange: (String) -> Unit,
    onGetFactClick: () -> Unit,
    onGetRandomFactClick: () -> Unit,
    history: List<FactUi>,
    onItemClick: (Long) -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            FactSearch(
                search = search,
                onSearchChange = onSearchChange,
                onGetFactClick = onGetFactClick,
                onGetRandomFactClick = onGetRandomFactClick,
                shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp),
                scrollable = false,
                contentPadding = PaddingValues(
                    start = 20.dp,
                    top = 36.dp,
                    end = 20.dp,
                    bottom = 20.dp
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    ) { innerPadding ->
        HistoryContent(
            history = history,
            onItemClick = onItemClick,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        )
    }
}

@Composable
private fun ExpandedMainLayout(
    search: String,
    onSearchChange: (String) -> Unit,
    onGetFactClick: () -> Unit,
    onGetRandomFactClick: () -> Unit,
    history: List<FactUi>,
    onItemClick: (Long) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        FactSearch(
            search = search,
            onSearchChange = onSearchChange,
            onGetFactClick = onGetFactClick,
            onGetRandomFactClick = onGetRandomFactClick,
            shape = RoundedCornerShape(28.dp),
            scrollable = true,
            contentPadding = PaddingValues(20.dp),
            modifier = Modifier
                .weight(0.45f)
                .fillMaxHeight()
        )

        HistoryContent(
            history = history,
            onItemClick = onItemClick,
            modifier = Modifier
                .weight(0.55f)
                .fillMaxHeight()
        )
    }
}

@Composable
private fun HistoryContent(
    history: List<FactUi>,
    onItemClick: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    if (history.isEmpty()) {
        EmptySearchHistory(modifier = modifier)
    } else {
        SearchHistory(
            items = history,
            onItemClick = onItemClick,
            modifier = modifier
        )
    }
}

@Composable
private fun FactSearch(
    search: String,
    onSearchChange: (String) -> Unit,
    onGetFactClick: () -> Unit,
    onGetRandomFactClick: () -> Unit,
    shape: Shape,
    scrollable: Boolean,
    contentPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    val headerGradient = LocalHeaderGradient.current
    val columnModifier = if (scrollable) {
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(contentPadding)
    } else {
        Modifier
            .fillMaxWidth()
            .padding(contentPadding)
    }

    Box(
        modifier =  if (scrollable) {
            modifier
                .background(headerGradient.brush)
                .windowInsetsPadding(WindowInsets.safeDrawing)
        } else {
            modifier
                .clip(shape)
                .background(headerGradient.brush)
        },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = columnModifier
        ) {
            Text(
                text = stringResource(R.string.search_a_fact),
                style = MaterialTheme.typography.titleLarge,
                color = headerGradient.contentColor
            )
            Text(
                text = stringResource(R.string.by_number),
                style = MaterialTheme.typography.labelLarge,
                color = headerGradient.subtitleColor
            )
            Spacer(modifier = Modifier.size(20.dp))
            TextField(
                value = search,
                onValueChange = onSearchChange,
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = stringResource(R.string.search),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                placeholder = {
                    Text(
                        text = stringResource(R.string.enter_a_number),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.size(20.dp))
            CommonButton(
                title = stringResource(R.string.get_fact),
                onClick = onGetFactClick,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.size(12.dp))
            CommonButton(
                title = stringResource(R.string.get_fact_about_random_number),
                onClick = onGetRandomFactClick,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun SearchHistory(
    items: List<FactUi>,
    onItemClick: (id: Long) -> Unit,
    modifier: Modifier = Modifier
) = LazyColumn(modifier = modifier) {
    stickyHeader {
        Text(
            text = stringResource(R.string.search_history),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.9f))
                .padding(vertical = 12.dp, horizontal = 20.dp)
        )
    }

    items(
        items = items,
        key = { item -> item.id }
    ) { item ->
        SearchItem(
            item = item,
            onClick = { onItemClick(item.id) },
            modifier = Modifier.padding(
                horizontal = 20.dp,
                vertical = 4.dp
            )
        )
    }
}

@Composable
private fun SearchItem(
    item: FactUi,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) = Card(
    onClick = onClick,
    colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface
    ),
    modifier = modifier.fillMaxWidth()
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp, horizontal = 14.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = item.number.toString(),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            if (!item.found) {
                Text(
                    text = stringResource(R.string.not_found),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.error,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Text(
            text = item.text,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun EmptySearchHistory(
    modifier: Modifier = Modifier
) = Box(
    contentAlignment = Alignment.Center,
    modifier = modifier.padding(horizontal = 32.dp)
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Rounded.Search,
            contentDescription = stringResource(R.string.search),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(100.dp)
        )

        Spacer(modifier = Modifier.size(36.dp))

        Text(
            text = stringResource(R.string.here_you_will_see_the_history_of_your_searches),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
    }
}