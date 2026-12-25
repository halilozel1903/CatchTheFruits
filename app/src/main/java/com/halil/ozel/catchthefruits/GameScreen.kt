package com.halil.ozel.catchthefruits

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(game: Game, best: Int, onStart: () -> Unit, onCatch: (Fruit) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.app_name)) }) }) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(stringResource(R.string.time, game.secondsLeft), style = MaterialTheme.typography.headlineSmall)
                Text(stringResource(R.string.score, game.score), style = MaterialTheme.typography.headlineSmall)
            }
            Board(game, onCatch)
            if (!game.isRunning) {
                Text(
                    text = if (game.isOver) {
                        stringResource(R.string.result, game.score, best)
                    } else {
                        stringResource(R.string.rules, Game.SECONDS)
                    },
                    style = MaterialTheme.typography.bodyLarge,
                )
                Button(onClick = onStart, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(if (game.isOver) R.string.play_again else R.string.start))
                }
            }
        }
    }
}

/** Three by three places. Each fruit has its own, and only one of them is there at a time. */
@Composable
private fun Board(game: Game, onCatch: (Fruit) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Fruit.entries.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { fruit ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier.weight(1f).aspectRatio(1f),
                    ) {
                        // Before and after a round, the board shows all fruits.
                        if (!game.isRunning || game.fruit == fruit) {
                            Image(
                                painter = painterResource(fruit.image),
                                contentDescription = stringResource(fruit.title),
                                modifier = Modifier
                                    .clickable(enabled = game.isRunning) { onCatch(fruit) }
                                    .padding(16.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun GameScreenPreview() {
    MaterialTheme { GameScreen(Game(), best = 0, onStart = {}, onCatch = {}) }
}
