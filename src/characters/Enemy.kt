package characters

open class Enemy(
    name: String = "Неизвестно",
    hp: Int = 100,
    element: String = "AYEAYE",
    val aggressionLevel: Int = 2
) : GameCharacter(name, hp, element) {

    fun takeDamage(amount: Int) {
        println("$name получает $amount урона!")
        hp -= amount
        if (hp < 0) hp = 0
        println("Осталось здоровья: $hp")
    }

    fun isStrong(): Boolean {
        return hp > 100
    }

    fun getThreatLevel(): String {
        if (hp < 0) return "Нeкорректное здоровье"
        return when {
            hp <= 50 -> "низкий"
            hp <= 150 -> "средний"
            else -> "высокий"
        }
    }

    fun calculatePower(): Int {
        return hp * aggressionLevel
    }
}