package com.lochan.securenotes.parser

enum class AnnotationType{PASSWORD , PRIVATE , SENSITIVE}

data class Annotation(
    val type: AnnotationType,
    val value: String,
    val range: IntRange)

fun parse(text: String): List<Annotation> {
    val regex = Regex("""(?<![\w.])@(password|private|sensitive)[ \t]+(\S+)""")
    return regex.findAll(text)
        .map{ m ->
            val type = AnnotationType.valueOf(m.groupValues[1].uppercase())
            val secret = m.groups[2]!!
            Annotation(type,secret.value,secret.range)

        }
        .toList()
    }