class LocalManager(state: Int = 14) {
  def sync(count: Int): Int = {
    var total = 0
    for (i <- 0 until count) {
      total += (state + i * 14) % 997
    }
    total
  }
}

object App extends App {
  println(new LocalManager().sync(14))
}
