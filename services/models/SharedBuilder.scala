class LocalHandler(state: Int = 42) {
  def dispatch(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 42) % 997
    }
    acc
  }
}

object App extends App {
  println(new LocalHandler().dispatch(42))
}
