package com.halil.ozel.catchthefruits

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import kotlin.random.Random

enum class Fruit(@param:DrawableRes val image: Int, @param:StringRes val title: Int) {
    Apple(R.drawable.apple, R.string.apple),
    Bananas(R.drawable.bananas, R.string.bananas),
    Cherry(R.drawable.cherry, R.string.cherry),
    Grapes(R.drawable.grapes, R.string.grapes),
    Kiwi(R.drawable.kiwi, R.string.kiwi),
    Orange(R.drawable.orange, R.string.orange),
    Pear(R.drawable.pear, R.string.pear),
    Strawberry(R.drawable.strawberry, R.string.strawberry),
    Watermelon(R.drawable.watermelon, R.string.watermelon),
}

/** One moment of the game. [fruit] is the one that can be caught, or null when none is there. */
data class Game(
    val score: Int = 0,
    val secondsLeft: Int = SECONDS,
    val fruit: Fruit? = null,
    val isRunning: Boolean = false,
) {
    val isOver: Boolean get() = !isRunning && secondsLeft == 0

    /** Each fruit counts once, so it disappears when it is caught. */
    fun catch(caught: Fruit): Game =
        if (isRunning && caught == fruit) copy(score = score + 1, fruit = null) else this

    /** Shows another fruit than the last one, so that every change can be seen. */
    fun showNext(last: Fruit?, random: Random = Random): Game =
        copy(fruit = (Fruit.entries - setOfNotNull(last)).random(random))

    companion object {
        const val SECONDS = 10
    }
}
