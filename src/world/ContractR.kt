package world

fun main() {
//    val contract1 = Contract(
//        "Охота на гоблинов",
//        "ПАХАН",
//        "Охотиться на гоблинов в лесу",
//        500,
//        true
//    )
//
//    val contract2 = Contract(
//        "Доставка товара",
//        "Альберт",
//        "Доставить товар в соседний город",
//        300
//    )
//
//    contract1.printContractInfo()
//    println()
//    contract2.printContractInfo()

    val missions = listOf(
        Quest("ОХОТА НА ЛАБУБУ", 5, 600, "Средний"),
        SpecialOperation("ПОБЕГ ИЗ РЕХАБА", 2500, 4, true),
        Contract("Доставка груза", "Гильдия Торговцев", "Доставить груз через лес", 800, true)
    )

    for (mission in missions) {
        mission.describe()
        println("Высокая награда? ${if (mission.isHighReward()) "Да" else "Нет"}")
        println()
    }
}