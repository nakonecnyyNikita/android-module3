package com.example.listtheme

import androidx.annotation.DrawableRes

/** Элемент списка (карточка): заголовок, описание и идентификатор ресурса изображения. */
data class CardItem(
    val id: Int,
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)

/** Коллекция объектов data class для отображения в LazyColumn. */
val sampleCards: List<CardItem> = listOf(
    CardItem(1, "Треугольник", "Простая фигура с тремя сторонами и тремя углами.", R.drawable.ic_card_1),
    CardItem(2, "Круг", "Все точки круга равноудалены от его центра.", R.drawable.ic_card_2),
    CardItem(3, "Квадрат", "Четыре равные стороны и четыре прямых угла.", R.drawable.ic_card_3),
    CardItem(4, "Ромб", "Параллелограмм, у которого все стороны равны.", R.drawable.ic_card_1),
    CardItem(5, "Окружность", "Граница круга — множество точек на одном расстоянии от центра.", R.drawable.ic_card_2),
    CardItem(6, "Прямоугольник", "Четырёхугольник, у которого все углы прямые.", R.drawable.ic_card_3),
    CardItem(7, "Многоугольник", "Замкнутая ломаная линия, ограничивающая часть плоскости.", R.drawable.ic_card_4),
    CardItem(8, "Эллипс", "Овал: сумма расстояний до двух фокусов постоянна.", R.drawable.ic_card_2),
    CardItem(9, "Трапеция", "Четырёхугольник с двумя параллельными сторонами.", R.drawable.ic_card_4),
    CardItem(10, "Пятиугольник", "Многоугольник с пятью сторонами.", R.drawable.ic_card_1),
)
