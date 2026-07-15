// Functions

// format def <function name>(parameter name: type...): return type = {}

def squareIt(x: Int) : Int = {
  x * x
}

def cubeIt(x: Int) : Int = {x * x * x }

println(squareIt(2))
println(cubeIt(2))

def transformInt(x: Int, f: Int => Int): Int = {
  f(x)
}

val result  = transformInt(2, cubeIt)
println(result)

// lambda function , anonymous function, function literal
transformInt(4, x =>  x + 5)

val name = "John"
println(name.toUpperCase())

def uppercaseLastThree(x: String): String = {
 if (x.length <= 3) {
   x
 } else {
    x.dropRight(3) + x.takeRight(3).toUpperCase()
 }
}

uppercaseLastThree("Hello Kitty")