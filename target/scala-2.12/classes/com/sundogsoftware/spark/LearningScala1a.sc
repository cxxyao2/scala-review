// VALUES are immutable constants
val hello: String = "Hola"

// VARIABLES are mutable
var helloThere: String = hello
helloThere = hello + " There"
println(helloThere)

// Data Types
val numberOne: Int = 1
val truth: Boolean = true
val letterA : Char = 'a'
val pi: Double = 3.1415
val piSinglePrecision: Float = 3.1415f
val bigNumber: Long = 12345678
val smallNumber: Byte = 127

println("Here is a mess:" + numberOne + truth + letterA + pi + bigNumber)

println(f"PI is about $piSinglePrecision%.3f")
println(f"Zero padding on the left: $numberOne%05d")
println(s"I can include any expression, like ${1 + 2}")

var theUltimateAnswer: String = "To life, the universe, and everything, 12"
val pattern = """.* ([\d]+).*""".r
val pattern(answerString) = theUltimateAnswer
val answer = answerString.toInt
println(answer)

// Booleans
val isGreater = 1 > 2
val isLesser = 1 < 2
val impossible = isGreater & isLesser
  val anotherWay =  isGreater && isLesser

val picard: String = "Picard"
val bestCaption: String = "Picard"
val isBest: Boolean = picard == bestCaption