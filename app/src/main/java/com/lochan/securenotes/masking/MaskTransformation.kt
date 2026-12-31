package com.lochan.securenotes.masking

import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import com.lochan.securenotes.parser.parse

class MaskTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val chars = text.text.toCharArray()
        for(item in parse(text.text)) {
            for (ch in item.range) {
                chars[ch] = '\u2022'
            }
        }
        return TransformedText(AnnotatedString(String(chars)), OffsetMapping.Identity)
    }

}