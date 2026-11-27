package com.app.pad2627.core

import com.app.pad2627.model.enums.AppLanguage
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import pad2627.shared.generated.resources.*

fun AppLanguage.label(): StringResource = when (this) {
    AppLanguage.EN -> Res.string.language_en
    AppLanguage.ES -> Res.string.language_es
    AppLanguage.FR -> Res.string.language_fr
    AppLanguage.IT -> Res.string.language_it
}
