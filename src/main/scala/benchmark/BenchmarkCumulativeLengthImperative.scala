package benchmark

import imperative.modular.{ AccumulateLength, Observer }
import org.openjdk.jmh.annotations.Benchmark

class BenchmarkCumulativeLengthImperative extends Inputs:

  private class CountingObserver extends AccumulateLength with Observer:
    var length = 0
    override def update(result: Result): Unit = length += 1

  /** Returns the number of observed updates so the benchmark consumes the result. */
  private def countUpdates(input: Iterator[String]): Int =
    val observer = new CountingObserver
    observer.create(Seq.empty, input).run()
    observer.length

  @Benchmark
  def run1_000() = countUpdates(input1_000)

  @Benchmark
  def run10_000() = countUpdates(input10_000)

  @Benchmark
  def run100_000() = countUpdates(input100_000)

  @Benchmark
  def run1_000_000() = countUpdates(input1_000_000)

end BenchmarkCumulativeLengthImperative
