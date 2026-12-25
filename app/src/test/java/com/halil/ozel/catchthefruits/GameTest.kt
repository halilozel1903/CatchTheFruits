package com.halil.ozel.catchthefruits

import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GameTest {
    private val running = Game(isRunning = true, fruit = Fruit.Kiwi)

    @Test
    fun `a fruit counts once`() {
        val caught = running.catch(Fruit.Kiwi)

        assertEquals(1, caught.score)
        assertEquals(1, caught.catch(Fruit.Kiwi).score)
    }

    @Test
    fun `other fruits and a stopped game do not count`() {
        assertEquals(0, running.catch(Fruit.Pear).score)
        assertEquals(0, running.copy(isRunning = false).catch(Fruit.Kiwi).score)
    }

    @Test
    fun `the same fruit never comes twice in a row`() {
        repeat(200) { assertNotEquals(Fruit.Kiwi, running.showNext(last = Fruit.Kiwi).fruit) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `a round takes ten seconds and keeps the best score`() = runTest {
        Dispatchers.setMain(StandardTestDispatcher(testScheduler))
        val viewModel = GameViewModel(SavedStateHandle())

        viewModel.start()
        advanceTimeBy(9_900)
        assertTrue(viewModel.game.value.isRunning)
        assertEquals(1, viewModel.game.value.secondsLeft)
        viewModel.catch(checkNotNull(viewModel.game.value.fruit))
        advanceUntilIdle()

        assertTrue(viewModel.game.value.isOver)
        assertEquals(1, viewModel.best.value)
        Dispatchers.resetMain()
    }
}
