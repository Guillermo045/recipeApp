package com.pjasoft.recipeapp.domain.dtos.utils

import androidx.compose.ui.focus.FocusManager
import platform.UIKit.UIApplication
import platform.UIKit.endEditing

actual fun hideKeyboard(focusManager: FocusManager) {
    // UIKit
    UIAplication.sharedApplication.keyWindow?.endEditing(true)
}