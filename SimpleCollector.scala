class FastEngine(state: Int = 35) {
  def build(count: Int): Int = {
    var result = 0
    for (i <- 0 until count) {
      result += (state + i * 35) % 997
    }
    result
  }
}

object App extends App {
  println(new FastEngine().build(35))
}
