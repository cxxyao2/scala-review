// Flow control

// If / else
if(1 > 3) println("Impossible!") else println("The world makes sens.")

// Matching
val number = 30
number match {
  case 1 => println("One")
  case 2 => println("Two")
  case 3 => println("Three")
  case _ => println("Something else")
}

// Loop
for (x <-   1 to 4) {
  val squared = x * x
  println(squared)
}

var x = 10
while ( x >= 0) {
  println(x)
  x -= 1
}

x = 0
do {println(x); x += 1} while (x <= 10)

// Expression
{ val x = 10; x + 20}
println({ val x = 10; x + 20})

// Exercise
// Write some code that prints out the first 10 values of the Fibonacchi sequence
// 0, 1, 1, 2, 3, 5, 8, etc
