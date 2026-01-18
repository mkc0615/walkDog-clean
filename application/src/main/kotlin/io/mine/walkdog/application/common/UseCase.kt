package io.mine.walkdog.application.common

interface UseCase<in INPUT, out OUTPUT> {
    fun execute(input: INPUT): OUTPUT
}
