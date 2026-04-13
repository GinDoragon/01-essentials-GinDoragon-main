import spock.lang.Specification

class StringTasksSpec extends Specification {

    def "1: is lower case test"() {
        given:
        def result = StringTasks.isLowerCase(input)

        expect:
        result == expectedResult

        where:
        input                        ||   expectedResult
        null                         ||   false
        ""                           ||   false
        " "                          ||   false
        "123"                        ||   false
        "HelloWorld"                 ||   false
        "HELLOWORLD"                 ||   false
        "hello world"                ||   false
        "helloworld"                 ||   true
    }

    def "2: is upper case test"() {
        given:
        def result = StringTasks.isUpperCase(input)

        expect:
        result == expectedResult

        where:
        input                        ||   expectedResult
        null                         ||   false
        ""                           ||   false
        " "                          ||   false
        "123"                        ||   false
        "HelloWorld"                 ||   false
        "hello world"                ||   false
        "helloworld"                 ||   false
        "HELLOWORLD"                 ||   true
    }

    def "3: is camel case test"() {
        given:
        def result = StringTasks.isCapitalized(input)

        expect:
        result == expectedResult

        where:
        input                        ||   expectedResult
        null                         ||   false
        ""                           ||   false
        " "                          ||   false
        "123"                        ||   false
        "HelloWorld"                 ||   false
        "hello world"                ||   false
        "helloworld"                 ||   false
        "HELLOWORLD"                 ||   false
        "Helloworld"                 ||   true
    }

    def "4: is mixed case test"() {
        given:
        def result = StringTasks.isMixedCase(input)

        expect:
        result == expectedResult

        where:
        input                        ||   expectedResult
        null                         ||   false
        ""                           ||   false
        " "                          ||   false
        "123"                        ||   false
        "HelloWorld"                 ||   false
        "hello world"                ||   false
        "helloworld"                 ||   false
        "HELLOWORLD"                 ||   false
        "Helloworld"                 ||   false
        "HeLlOwOrLd"                 ||   true
    }

    def "5: is palindrome"() {
        given:
        def result = StringTasks.isPalindrome(input)

        expect:
        result == expectedResult

        where:
        input                        ||   expectedResult
        null                         ||   false
        ""                           ||   false
        "A nut for a jar of tuna"    ||   true
        "Stressed desserts"          ||   true
        "Madam, in Eden, Im Adam."   ||   true
        "Hello world!"               ||   false
        "Good morning"               ||   false
    }

    def "6: is strict palindrome"() {
        given:
        def result = StringTasks.isStrictPalindrome(input, isStrict)

        expect:
        result == expectedResult

        where:
        input                        ||   expectedResult  || isStrict
        null                         ||   false           || true
        null                         ||   false           || false
        ""                           ||   false           || true
        ""                           ||   false           || false
        "A nut for a jar of tuna"    ||   true            || false
        "A nut for a jar of tuna"    ||   false           || true
        "anutforajaroftuna"          ||   true            || true
        "Good morning"               ||   false           || true
        "Good morning"               ||   false           || false
    }


    def "7: pair letters"() {
        given:
        def result = StringTasks.pairLetters(input)

        expect:
        result == expectedResult

        where:
        input               ||   expectedResult
        "aab"               ||   "b"
        "aabb"              ||   ""
        "abfbaf"            ||   "abfbaf"
        "abccbaf"           ||   "f"
        "aabccbaf"          ||   "af"
        "gabccbaf"          ||   "gf"
        null                ||   null
        ""                  ||   ""
        "null"              ||   "nu"
    }
}
