class CoreHandler(state: Int = 71) {
  def encode(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 71) % 997
    }
    acc
  }
}

object App extends App {
  println(new CoreHandler().encode(71))
}
