// Data Structures

// Tuples
// Immutable lists

// simple object
val captainStuff = ("Picard", "Enterprise-D", "NCC-1701-D")
println(captainStuff)

// Refer to the individual fields with a ONE-BASED index
println(captainStuff._1)
println(captainStuff._2)

// key-value pair
val picardsShip = "Picard" ->  "Enterprise-D"
println(picardsShip._2)

// Lists
/// Like a tuple, but more functionality
// Must be of same type
// 0-based index
val shipList = List("Enterprise", "Defiant", "Voyager")
println(shipList(1))

println(shipList.head)
println(shipList.tail)

for ( ship <- shipList) { println(ship)}

val backwardShips = shipList.map((ship: String) => {ship.reverse}  )
for ( ship <- backwardShips) {println(ship)}

// reduce() to combine all the items in  a collection using some functions

val numberList = List(1,2,3,4,5,6)
val sum = numberList.reduce((x: Int, y: Int) => x + y)

// filter() move stuff
 val iHateFives = numberList.filter( (x: Int) => x != 5)
println(iHateFives)

val iHateThrees = numberList.filter(_ != 3)
println(iHateThrees)

// Concatenate Lists
val moreNumbers = List(6, 7, 8)
var lotsOfNumbers = numberList ++ moreNumbers
println(lotsOfNumbers)

val reversed = numberList.reverse
val sorted = reversed.sorted

lotsOfNumbers = lotsOfNumbers ++ moreNumbers
val distinctValues = lotsOfNumbers.distinct

val maxValue = lotsOfNumbers.max
val total1 = lotsOfNumbers.sum
val hasThree = lotsOfNumbers.contains(3)

// MAPs
val shipMap = Map("Kirk" ->  "Enterprise", "Picard" -> "Enterprise D", "Sisko" -> "Deep Space Mine")
println(shipMap("Picard"))
println(shipMap.contains("Archer"))
val archersShip = util.Try(shipMap("Archer")) getOrElse "Unknown"
println(archersShip)


val threeDivide = List(3,4,6,9)
val resultOfThree = threeDivide.filter( (x: Int) => x % 3 == 0)



