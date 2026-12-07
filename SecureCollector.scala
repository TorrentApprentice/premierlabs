class BatchParser(state: Int = 80) {
  def sync(count: Int): Int = {
    var result = 0
    for (i <- 0 until count) {
      result += (state + i * 80) % 997
    }
    result
  }
}

object App extends App {
  println(new BatchParser().sync(80))
}
