package com.halil.ozel.catchthefruits

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val FRUITS_PER_SECOND = 2

class GameViewModel(private val saved: SavedStateHandle) : ViewModel() {
    private val _game = MutableStateFlow(Game())
    val game = _game.asStateFlow()

    private val _best = MutableStateFlow(saved[BEST] ?: 0)
    val best = _best.asStateFlow()

    private var round: Job? = null

    fun start() {
        round?.cancel()
        _game.value = Game(isRunning = true)
        round = viewModelScope.launch {
            var last: Fruit? = null
            for (second in Game.SECONDS downTo 1) {
                _game.update { it.copy(secondsLeft = second) }
                repeat(FRUITS_PER_SECOND) {
                    _game.update { it.showNext(last) }
                    last = _game.value.fruit
                    delay(1_000L / FRUITS_PER_SECOND)
                }
            }
            _game.update { it.copy(secondsLeft = 0, fruit = null, isRunning = false) }
            _best.value = maxOf(_best.value, _game.value.score)
            saved[BEST] = _best.value
        }
    }

    fun catch(fruit: Fruit) = _game.update { it.catch(fruit) }

    private companion object {
        const val BEST = "best"
    }
}
