package characters

class NPC(
    name: String = "NPC",
    hp: Int = 100,
    element: String = "Крутой типок",
    val faction: String = "абв",
    val hasQuest: Boolean = false
) : GameCharacter(name, hp, element) {

    fun giveQuest() {
        println("$name выдает квест")
    }

    fun trade() {
        println("$name торгует")
    }
}