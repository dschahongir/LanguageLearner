package com.lexiora.app.domain.usecase

import com.lexiora.app.data.local.entity.WordEntity
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implements the SM-2 (SuperMemo 2) spaced repetition algorithm.
 *
 * The algorithm adjusts review intervals based on how well the user
 * remembers each word. Quality ratings:
 * - 5: Perfect response
 * - 4: Correct with hesitation
 * - 3: Correct with difficulty
 * - 2: Incorrect but easy to recall
 * - 1: Incorrect
 * - 0: Complete blackout
 *
 * Key formulas:
 * - EF' = EF + (0.1 - (5 - q) * (0.08 + (5 - q) * 0.02))
 * - EF minimum = 1.3
 * - Interval: day 1 = 1, day 2 = 6, then interval * EF
 */
@Singleton
class SpacedRepetitionUseCase @Inject constructor() {

    fun calculateNextReview(word: WordEntity, quality: Int): WordEntity {
        val q = quality.coerceIn(0, 5)

        // Update easiness factor
        var newEF = word.easinessFactor +
                (0.1f - (5 - q) * (0.08f + (5 - q) * 0.02f))
        if (newEF < 1.3f) newEF = 1.3f

        val newRepetitions: Int
        val newInterval: Int

        if (q >= 3) {
            // Correct response
            newRepetitions = word.repetitions + 1
            newInterval = when (word.repetitions) {
                0 -> 1
                1 -> 6
                else -> (word.intervalDays * newEF).toInt().coerceAtLeast(1)
            }
        } else {
            // Incorrect response — reset
            newRepetitions = 0
            newInterval = 1
        }

        val nextReview = System.currentTimeMillis() + (newInterval * DAY_IN_MILLIS)

        return word.copy(
            easinessFactor = newEF,
            repetitions = newRepetitions,
            intervalDays = newInterval,
            nextReviewDate = nextReview
        )
    }

    fun getMasteryLevel(word: WordEntity): MasteryLevel {
        return when {
            word.repetitions == 0 -> MasteryLevel.NEW
            word.repetitions < 3 -> MasteryLevel.LEARNING
            word.repetitions < 6 -> MasteryLevel.FAMILIAR
            word.repetitions < 10 -> MasteryLevel.PROFICIENT
            else -> MasteryLevel.MASTERED
        }
    }

    companion object {
        const val DAY_IN_MILLIS = 24L * 60L * 60L * 1000L

        const val QUALITY_PERFECT = 5
        const val QUALITY_CORRECT = 4
        const val QUALITY_HARD = 3
        const val QUALITY_WRONG = 1
        const val QUALITY_BLACKOUT = 0
    }
}

enum class MasteryLevel(val label: String, val color: Long) {
    NEW("New", 0xFF9E9E9E),
    LEARNING("Learning", 0xFFFF9800),
    FAMILIAR("Familiar", 0xFF2196F3),
    PROFICIENT("Proficient", 0xFF4CAF50),
    MASTERED("Mastered", 0xFF7C5CFF)
}
