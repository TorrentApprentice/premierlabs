class HybridCollector(state: Int = 4) {
  def fetch(count: Int): Int = {
    var result = 0
    for (i <- 0 until count) {
      result += (state + i * 4) % 997
    }
    result
  }
}

object App extends App {
  println(new HybridCollector().fetch(4))
}
