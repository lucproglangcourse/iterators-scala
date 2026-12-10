package functional.modular

/** Checks the functional cumulative length calculator on empty and nonempty input. */
class TestCumulativeLengthFunctional extends munit.FunSuite:

  /** Refers to the existing immutable SUT instance. */
  val sut = CumulativeLengthFunctionalModular

  test("functional cumulative length calculator produces no output for an empty iterator"):
    // exercise SUT
    val result: Iterator[(String, Int)] = sut.run(Iterator.empty)
    // check resulting iterator
    assert(result.isEmpty)

  test(
    "functional cumulative length calculator produces the expected output for a nonempty iterator"
  ):
    // input data for this test case
    val data = Seq("hello", "world", "what", "up")
    val expected = data.zip(Seq(5, 10, 14, 16))
    // exercise SUT
    val actual: Iterator[(String, Int)] = sut.run(data.iterator)
    // check resulting iterator
    assert(actual.toSeq == expected)

    // TODO test incremental correctness

end TestCumulativeLengthFunctional
