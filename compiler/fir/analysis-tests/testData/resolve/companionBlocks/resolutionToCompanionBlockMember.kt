// RUN_PIPELINE_TILL: FRONTEND
// FILE: C.kt
class C {
    companion {
        fun foo() {
        }

        val bar = <!PROPERTY_INITIALIZER_NO_BACKING_FIELD!>1<!>
        val baz get() = 2
    }

    fun test() {
        foo()
        bar
        baz
    }
}

fun test() {
    C.foo()
    C.bar
    C.baz
}

// FILE: other.kt
import C.foo
import C.bar
import C.baz

fun test2() {
    foo()
    bar
    baz
}

/* GENERATED_FIR_TAGS: classDeclaration, functionDeclaration, getter, integerLiteral, propertyDeclaration */
