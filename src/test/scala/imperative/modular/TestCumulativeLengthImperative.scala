package imperative.modular

/** Checks the imperative cumulative length calculator on empty and nonempty input. */
class TestCumulativeLengthImperative extends munit.FunSuite:

  /** Creates a (mutable!) SUT instance. */
  def factory() = new AccumulateLength with OutputToBuffer:
    override type Input = String

  test("imperative cumulative length calculator produces no output for an empty iterator"):
    // create SUT instance for this test case
    val sut = factory()
    val task = sut.create(Seq.empty, Iterator.empty)
    // exercise SUT
    task.run()
    // check effect on output observer
    assert(sut.buffer.isEmpty)

  test(
    "imperative cumulative length calculator produces the expected output for a nonempty iterator"
  ):
    // input data for this test case
    val data = Seq("hello", "world", "what", "up")
    // create SUT instance for this test case
    val sut = factory()
    val task = sut.create(Seq.empty, data.iterator)
    // exercise SUT
    task.run()
    // check effect on output observer
    assert(sut.buffer == data.zip(Seq(5, 10, 14, 16)))

  test("imperative cumulative length calculator consumes input and emits output incrementally"):
    // input data for this test case
    val input = Iterator("hello", "world", "what", "up")
    // create SUT instance for this test case
    val sut = new AccumulateLength with Tracing:
      override type Input = String
    val task = sut.create(Seq.empty, input)
    // exercise SUT
    task.run()
    // check correctness of resulting interactions
    import sut.TraceEvent.{InputEvent as i, OutputEvent as o}
    assert(
      sut.trace == Seq(
        i("hello"),
        o(("hello", 5)),
        i("world"),
        o(("world", 10)),
        i("what"),
        o(("what", 14)),
        i("up"),
        o(("up", 16))
      )
    )

end TestCumulativeLengthImperative
