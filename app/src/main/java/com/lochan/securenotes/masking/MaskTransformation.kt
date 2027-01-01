package com.lochan.securenotes.masking

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import com.lochan.securenotes.parser.AnnotationType
import com.lochan.securenotes.parser.parse

class MaskTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val chars = text.text.toCharArray()
        val items = parse(text.text)
        for(item in items) {
            when(item.type){
                AnnotationType.PASSWORD ->
                    for (ch in item.range) chars[ch] = '\u2022'

                AnnotationType.PRIVATE ->
                    for (ch in item.range) chars[ch] = '#'

                AnnotationType.SENSITIVE -> {}

            }
        }
        val styled = AnnotatedString.Builder(String(chars))
        val blur = SpanStyle(
            color = Color.Transparent,
            shadow = Shadow(Color.Gray.copy(alpha = 0.99f), blurRadius = 20f)
        )
        for(item in items.filter {it.type == AnnotationType.SENSITIVE}){
            styled.addStyle(blur, item.range.first, item.range.last + 1)
        }
        return TransformedText(styled.toAnnotatedString(), OffsetMapping.Identity)
    }
}