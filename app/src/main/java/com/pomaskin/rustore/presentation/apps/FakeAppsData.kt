package com.pomaskin.rustore.presentation.apps

data class AppItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val iconRes: Int
)

object FakeAppsData {

    val apps = listOf(
        AppItem(
            "1",
            "Telegram",
            "Мессенджер",
            "Быстрый и безопасный мессенджер для общения, каналов и групп. "
                    + "Поддерживает голосовые и видеозвонки, обмен файлами и ботов.",
            android.R.drawable.sym_action_chat
        ),
        AppItem(
            "2",
            "WhatsApp",
            "Мессенджер",
            "Популярный мессенджер для личных и групповых чатов. "
                    + "Звонки, отправка фото, видео и документов.",
            android.R.drawable.sym_action_chat
        ),
        AppItem(
            "3",
            "Instagram",
            "Соцсеть и фото",
            "Социальная сеть для публикации фото и видео. "
                    + "Истории, Reels, подписки и личные сообщения.",
            android.R.drawable.ic_menu_camera
        ),
        AppItem(
            "4",
            "TikTok",
            "Короткие видео",
            "Платформа коротких видео с персональными рекомендациями. "
                    + "Создавайте ролики, используйте эффекты и музыку.",
            android.R.drawable.ic_media_play
        ),
        AppItem(
            "5",
            "YouTube",
            "Видео",
            "Смотрите миллионы видео, подписывайтесь на каналы и сохраняйте плейлисты. "
                    + "Поддержка трансляций и рекомендаций.",
            android.R.drawable.ic_media_play
        ),
        AppItem(
            "6",
            "VK",
            "Социальная сеть",
            "Соцсеть для общения, музыки, видео и сообществ. "
                    + "Ленты новостей, чаты и полезные сервисы.",
            android.R.drawable.ic_menu_share
        ),
        AppItem(
            "7",
            "Yandex",
            "Поиск и сервисы",
            "Поиск, новости, погода и быстрый доступ к сервисам. "
                    + "Удобный стартовый экран для ежедневных задач.",
            android.R.drawable.ic_menu_search
        ),
        AppItem(
            "8",
            "Google Chrome",
            "Браузер",
            "Быстрый браузер с синхронизацией закладок и паролей. "
                    + "Режим инкогнито и защита при веб-серфинге.",
            android.R.drawable.ic_menu_view
        ),
        AppItem(
            "9",
            "Gmail",
            "Почта",
            "Удобная почта с умной сортировкой, поиском и защитой от спама. "
                    + "Поддержка нескольких аккаунтов.",
            android.R.drawable.ic_dialog_email
        ),
        AppItem(
            "10",
            "Google Maps",
            "Карты и навигация",
            "Карты, маршруты и информация о местах. "
                    + "Навигация для авто, пешком и на общественном транспорте.",
            android.R.drawable.ic_dialog_map
        ),
        AppItem(
            "11",
            "Waze",
            "Навигация",
            "Навигация с данными от сообщества о пробках и дорожных событиях. "
                    + "Помогает выбирать более быстрые маршруты.",
            android.R.drawable.ic_dialog_map
        ),
        AppItem(
            "12",
            "Spotify",
            "Музыка",
            "Музыкальный сервис с плейлистами, рекомендациями и подкастами. "
                    + "Слушайте любимые треки онлайн.",
            android.R.drawable.ic_media_ff
        ),
        AppItem(
            "13",
            "Netflix",
            "Фильмы и сериалы",
            "Каталог фильмов и сериалов с персональными рекомендациями. "
                    + "Смотрите на разных устройствах.",
            android.R.drawable.ic_media_play
        ),
        AppItem(
            "14",
            "Steam",
            "Игры",
            "Платформа для игр и общения с игровым сообществом. "
                    + "Каталог, новости и управление аккаунтом.",
            android.R.drawable.ic_menu_manage
        ),
        AppItem(
            "15",
            "Discord",
            "Чаты и сообщества",
            "Голосовые и текстовые каналы для друзей и сообществ. "
                    + "Подходит для игр, работы и учебы.",
            android.R.drawable.sym_action_chat
        ),
        AppItem(
            "16",
            "Reddit",
            "Сообщества и новости",
            "Платформа тематических сообществ. "
                    + "Читайте обсуждения, делитесь постами и участвуйте в ветках.",
            android.R.drawable.ic_menu_info_details
        ),
        AppItem(
            "17",
            "Zoom",
            "Видеозвонки",
            "Сервис видеоконференций для работы и учебы. "
                    + "Поддержка встреч, чатов и демонстрации экрана.",
            android.R.drawable.presence_video_online
        ),
        AppItem(
            "18",
            "Microsoft Teams",
            "Рабочие чаты",
            "Инструмент для командной работы: чаты, созвоны и каналы. "
                    + "Удобно для проектов и организаций.",
            android.R.drawable.presence_video_online
        ),
        AppItem(
            "19",
            "Uber",
            "Такси",
            "Заказ поездок по городу с расчетом стоимости заранее. "
                    + "Сохранение адресов и история поездок.",
            android.R.drawable.ic_menu_directions
        ),
        AppItem(
            "20",
            "Duolingo",
            "Изучение языков",
            "Изучайте языки короткими уроками и упражнениями. "
                    + "Система целей и прогресса помогает держать темп.",
            android.R.drawable.ic_menu_edit
        )
    )

    fun getById(appId: String): AppItem? =
        apps.firstOrNull { it.id == appId }
}
