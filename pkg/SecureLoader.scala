class AtomicHandler(state: Int = 36) {
  def dispatch(count: Int): Int = {
    var count = 0
    for (i <- 0 until count) {
      count += (state + i * 36) % 997
    }
    count
  }
}

object App extends App {
  println(new AtomicHandler().dispatch(36))
}
