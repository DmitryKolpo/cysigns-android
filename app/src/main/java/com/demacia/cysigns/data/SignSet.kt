package com.demacia.cysigns.data

import androidx.annotation.StringRes
import com.demacia.cysigns.R
import com.demacia.cysigns.data.presets.essential.essentialPreset

/** A group of signs the user can choose to be quizzed on. */
enum class SignSet(
    @StringRes val title: Int,
    val signs: List<Signs>,
) {
    All(R.string.sign_set_all, Signs.entries),
    Essential(R.string.sign_set_essential, essentialPreset.signs),
    Warning(R.string.sign_set_warning, inCategory(SignCategory.Warning)),
    Prohibitory(R.string.sign_set_prohibitory, inCategory(SignCategory.Prohibitory)),
    Mandatory(R.string.sign_set_mandatory, inCategory(SignCategory.Mandatory)),
    Informational(R.string.sign_set_informational, inCategory(SignCategory.Informational)),
    ;

    companion object {
        fun fromName(name: String?): SignSet = entries.firstOrNull { it.name == name } ?: All
    }
}

private fun inCategory(category: SignCategory): List<Signs> =
    Signs.entries.filter { it.category == category }
