package io.kobf.core.fixtures

// A trivial class whose compiled .class bytes are used as the round-trip test fixture.
// No dependencies beyond java.lang.Object — keeps the fixture JAR self-contained.
class Fixture {
    fun greet(): String = "hello from kobf fixture"
}
