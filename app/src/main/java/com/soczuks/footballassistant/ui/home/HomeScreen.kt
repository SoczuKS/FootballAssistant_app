package com.soczuks.footballassistant.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.soczuks.footballassistant.R
import com.soczuks.footballassistant.ui.common.ApiListStatus
import com.soczuks.footballassistant.ui.common.ErrorContent
import com.soczuks.footballassistant.ui.match.MatchViewModel
import com.soczuks.footballassistant.ui.navigation.NavBar
import com.soczuks.footballassistant.ui.navigation.NavBarElement
import com.soczuks.footballassistant.ui.navigation.TopBar
import java.time.Instant

@Composable
fun HomeScreen(
    goToMatchesScreen: () -> Unit,
    goToCompetitionsScreen: () -> Unit,
    goToItemsScreen: () -> Unit,
    goToTeamsScreen: () -> Unit,
    goToProfileScreen: () -> Unit,
    goToMatchDetailsScreen: (Int) -> Unit,
    matchViewModel: MatchViewModel = hiltViewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val matchListStatus by matchViewModel.listStatus.collectAsState()
    val areMatchesRefreshing by matchViewModel.isRefreshing.collectAsState()

    Scaffold(snackbarHost = { SnackbarHost(snackbarHostState) }, topBar = {
        TopBar(
            title = stringResource(R.string.nav_home_title), onNavigateToProfile = goToProfileScreen
        )
    }, bottomBar = {
        NavBar(
            currentNavBarElement = NavBarElement.HOME,
            goToHomeScreen = {},
            goToMatchesScreen = goToMatchesScreen,
            goToCompetitionsScreen = goToCompetitionsScreen,
            goToItemsScreen = goToItemsScreen,
            goToTeamsScreen = goToTeamsScreen
        )
    }) { padding ->
        PullToRefreshBox(
            isRefreshing = areMatchesRefreshing,
            onRefresh = { matchViewModel.load(fromPullToRefresh = true) },
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when (val status = matchListStatus) {
                ApiListStatus.Loading -> Box(modifier = Modifier.fillMaxSize()) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center))
                }

                is ApiListStatus.Error -> ErrorContent(
                    message = status.message, onRetry = matchViewModel::load
                )

                is ApiListStatus.Success -> {
                    val now = Instant.now()
                    val lastMatch = status.data.filter { it.matchDate.isBefore(now) }
                        .maxByOrNull { it.matchDate }
                    val nextMatch = status.data.filter { it.matchDate.isAfter(now) }
                        .minByOrNull { it.matchDate }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        if (lastMatch != null) {
                            MatchFigure(
                                title = stringResource(R.string.home_last_match), match = lastMatch
                            ) { goToMatchDetailsScreen(lastMatch.id) }
                        }

                        if (nextMatch != null) {
                            MatchFigure(
                                title = stringResource(R.string.home_next_match), match = nextMatch
                            ) { goToMatchDetailsScreen(nextMatch.id) }
                        }
                    }
                }
            }
        }
    }
}
