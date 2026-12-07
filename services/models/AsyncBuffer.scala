class AsyncEngine(state: Int = 46) {
  def load(count: Int): Int = {
    var acc = 0
    for (i <- 0 until count) {
      acc += (state + i * 46) % 997
    }
    acc
  }
}

object App extends App {
  println(new AsyncEngine().load(46))
}
