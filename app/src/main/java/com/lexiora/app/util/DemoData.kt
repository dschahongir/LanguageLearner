package com.lexiora.app.util

import com.lexiora.app.data.local.entity.CollectionEntity
import com.lexiora.app.data.local.entity.WordEntity

object DemoData {

    val collections = listOf(
        CollectionEntity(title = "Travel", description = "Essential travel vocabulary", language = "English", emoji = "✈\uFE0F"),
        CollectionEntity(title = "Business English", description = "Professional workplace terms", language = "English", emoji = "💼"),
        CollectionEntity(title = "Daily Words", description = "Everyday conversation basics", language = "English", emoji = "☀\uFE0F"),
        CollectionEntity(title = "Technology", description = "Modern tech terminology", language = "English", emoji = "💻"),
        CollectionEntity(title = "German Basics", description = "Common German expressions", language = "German", emoji = "🇩🇪")
    )

    fun getWordsForCollection(collectionId: Long, title: String): List<WordEntity> {
        return when (title) {
            "Travel" -> travelWords(collectionId)
            "Business English" -> businessWords(collectionId)
            "Daily Words" -> dailyWords(collectionId)
            "Technology" -> techWords(collectionId)
            "German Basics" -> germanWords(collectionId)
            else -> emptyList()
        }
    }

    private fun travelWords(cId: Long) = listOf(
        WordEntity(word = "Airport", translation = "Аэропорт", transcription = "[ˈeəpɔːrt]", example = "We arrived at the airport two hours early.", collectionId = cId),
        WordEntity(word = "Luggage", translation = "Багаж", transcription = "[ˈlʌɡɪdʒ]", example = "Please collect your luggage at carousel 3.", collectionId = cId),
        WordEntity(word = "Passport", translation = "Паспорт", transcription = "[ˈpɑːspɔːrt]", example = "Don't forget to bring your passport.", collectionId = cId),
        WordEntity(word = "Reservation", translation = "Бронирование", transcription = "[ˌrezərˈveɪʃn]", example = "I have a reservation under Smith.", collectionId = cId),
        WordEntity(word = "Departure", translation = "Отправление", transcription = "[dɪˈpɑːrtʃər]", example = "The departure is scheduled for 8 AM.", collectionId = cId),
        WordEntity(word = "Destination", translation = "Пункт назначения", transcription = "[ˌdestɪˈneɪʃn]", example = "What is your final destination?", collectionId = cId),
        WordEntity(word = "Itinerary", translation = "Маршрут", transcription = "[aɪˈtɪnəreri]", example = "Let me check our itinerary for tomorrow.", collectionId = cId),
        WordEntity(word = "Currency", translation = "Валюта", transcription = "[ˈkʌrənsi]", example = "You can exchange currency at the hotel.", collectionId = cId),
        WordEntity(word = "Boarding pass", translation = "Посадочный талон", transcription = "[ˈbɔːrdɪŋ pæs]", example = "Show your boarding pass at the gate.", collectionId = cId),
        WordEntity(word = "Customs", translation = "Таможня", transcription = "[ˈkʌstəmz]", example = "We passed through customs quickly.", collectionId = cId)
    )

    private fun businessWords(cId: Long) = listOf(
        WordEntity(word = "Meeting", translation = "Встреча", transcription = "[ˈmiːtɪŋ]", example = "The meeting starts at 10 AM.", collectionId = cId),
        WordEntity(word = "Deadline", translation = "Крайний срок", transcription = "[ˈdedlaɪn]", example = "We need to meet the deadline.", collectionId = cId),
        WordEntity(word = "Revenue", translation = "Доход", transcription = "[ˈrevənjuː]", example = "Revenue increased by 15% this quarter.", collectionId = cId),
        WordEntity(word = "Negotiate", translation = "Вести переговоры", transcription = "[nɪˈɡoʊʃieɪt]", example = "Let's negotiate the contract terms.", collectionId = cId),
        WordEntity(word = "Stakeholder", translation = "Заинтересованная сторона", transcription = "[ˈsteɪkhoʊldər]", example = "All stakeholders approved the plan.", collectionId = cId),
        WordEntity(word = "Proposal", translation = "Предложение", transcription = "[prəˈpoʊzl]", example = "I submitted the project proposal.", collectionId = cId),
        WordEntity(word = "Strategy", translation = "Стратегия", transcription = "[ˈstrætədʒi]", example = "Our marketing strategy is working well.", collectionId = cId),
        WordEntity(word = "Invoice", translation = "Счёт-фактура", transcription = "[ˈɪnvɔɪs]", example = "Please send the invoice by Friday.", collectionId = cId),
        WordEntity(word = "Collaborate", translation = "Сотрудничать", transcription = "[kəˈlæbəreɪt]", example = "Teams collaborate on shared projects.", collectionId = cId),
        WordEntity(word = "Benchmark", translation = "Эталон", transcription = "[ˈbentʃmɑːrk]", example = "This sets a new industry benchmark.", collectionId = cId)
    )

    private fun dailyWords(cId: Long) = listOf(
        WordEntity(word = "Breakfast", translation = "Завтрак", transcription = "[ˈbrekfəst]", example = "I usually have breakfast at 8 AM.", collectionId = cId),
        WordEntity(word = "Weather", translation = "Погода", transcription = "[ˈweðər]", example = "The weather is nice today.", collectionId = cId),
        WordEntity(word = "Neighbor", translation = "Сосед", transcription = "[ˈneɪbər]", example = "My neighbor is very friendly.", collectionId = cId),
        WordEntity(word = "Schedule", translation = "Расписание", transcription = "[ˈskedʒuːl]", example = "What's your schedule for today?", collectionId = cId),
        WordEntity(word = "Grocery", translation = "Продукты", transcription = "[ˈɡroʊsəri]", example = "I need to buy some groceries.", collectionId = cId),
        WordEntity(word = "Appointment", translation = "Встреча / приём", transcription = "[əˈpɔɪntmənt]", example = "I have a dentist appointment at 3.", collectionId = cId),
        WordEntity(word = "Commute", translation = "Поездка на работу", transcription = "[kəˈmjuːt]", example = "My commute takes about 30 minutes.", collectionId = cId),
        WordEntity(word = "Recipe", translation = "Рецепт", transcription = "[ˈresəpi]", example = "I found a great recipe online.", collectionId = cId),
        WordEntity(word = "Laundry", translation = "Стирка", transcription = "[ˈlɔːndri]", example = "I need to do the laundry today.", collectionId = cId),
        WordEntity(word = "Exercise", translation = "Упражнение", transcription = "[ˈeksərsaɪz]", example = "Regular exercise keeps you healthy.", collectionId = cId)
    )

    private fun techWords(cId: Long) = listOf(
        WordEntity(word = "Algorithm", translation = "Алгоритм", transcription = "[ˈælɡərɪðəm]", example = "The algorithm sorts data efficiently.", collectionId = cId),
        WordEntity(word = "Database", translation = "База данных", transcription = "[ˈdeɪtəbeɪs]", example = "All records are stored in the database.", collectionId = cId),
        WordEntity(word = "Interface", translation = "Интерфейс", transcription = "[ˈɪntərfeɪs]", example = "The user interface is very intuitive.", collectionId = cId),
        WordEntity(word = "Framework", translation = "Фреймворк", transcription = "[ˈfreɪmwɜːrk]", example = "We use a modern web framework.", collectionId = cId),
        WordEntity(word = "Repository", translation = "Репозиторий", transcription = "[rɪˈpɑːzɪtɔːri]", example = "Push your code to the repository.", collectionId = cId),
        WordEntity(word = "Encryption", translation = "Шифрование", transcription = "[ɪnˈkrɪpʃn]", example = "Data encryption protects your privacy.", collectionId = cId),
        WordEntity(word = "Bandwidth", translation = "Пропускная способность", transcription = "[ˈbændwɪdθ]", example = "The server has limited bandwidth.", collectionId = cId),
        WordEntity(word = "Deployment", translation = "Развёртывание", transcription = "[dɪˈplɔɪmənt]", example = "Deployment was completed successfully.", collectionId = cId),
        WordEntity(word = "Compiler", translation = "Компилятор", transcription = "[kəmˈpaɪlər]", example = "The compiler found two errors.", collectionId = cId),
        WordEntity(word = "Debugging", translation = "Отладка", transcription = "[diːˈbʌɡɪŋ]", example = "Debugging took most of the afternoon.", collectionId = cId)
    )

    private fun germanWords(cId: Long) = listOf(
        WordEntity(word = "Guten Morgen", translation = "Доброе утро", transcription = "[ˈɡuːtən ˈmɔʁɡən]", example = "Guten Morgen! Wie geht es Ihnen?", collectionId = cId),
        WordEntity(word = "Danke", translation = "Спасибо", transcription = "[ˈdaŋkə]", example = "Danke für Ihre Hilfe!", collectionId = cId),
        WordEntity(word = "Bitte", translation = "Пожалуйста", transcription = "[ˈbɪtə]", example = "Bitte schön!", collectionId = cId),
        WordEntity(word = "Entschuldigung", translation = "Извините", transcription = "[ɛntˈʃʊldɪɡʊŋ]", example = "Entschuldigung, wo ist der Bahnhof?", collectionId = cId),
        WordEntity(word = "Wasser", translation = "Вода", transcription = "[ˈvasɐ]", example = "Kann ich ein Glas Wasser haben?", collectionId = cId),
        WordEntity(word = "Freund", translation = "Друг", transcription = "[fʁɔʏnt]", example = "Er ist mein bester Freund.", collectionId = cId),
        WordEntity(word = "Arbeit", translation = "Работа", transcription = "[ˈaʁbaɪt]", example = "Ich gehe zur Arbeit.", collectionId = cId),
        WordEntity(word = "Schule", translation = "Школа", transcription = "[ˈʃuːlə]", example = "Die Kinder gehen in die Schule.", collectionId = cId),
        WordEntity(word = "Essen", translation = "Еда / Есть", transcription = "[ˈɛsn̩]", example = "Das Essen schmeckt sehr gut.", collectionId = cId),
        WordEntity(word = "Gesundheit", translation = "Здоровье", transcription = "[ɡəˈzʊnthaɪt]", example = "Gesundheit ist das Wichtigste.", collectionId = cId)
    )
}
