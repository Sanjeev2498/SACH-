package com.example.sachvault.ui.addtransaction

import com.example.sachvault.utils.Constants
import java.text.DecimalFormat

class CalculatorLogic {
    private var currentInput = StringBuilder("0")
    private var previousValue = 0.0
    private var pendingOperation = ""
    private var isNewInput = true

    fun getCurrentDisplay(): String {
        if (currentInput.isEmpty()) {
            return "0"
        }

        return try {
            val value = currentInput.toString().toDouble()
            if (value == value.toLong().toDouble()) {
                value.toLong().toString()
            } else {
                DISPLAY_FORMAT.format(value)
            }
        } catch (_: NumberFormatException) {
            currentInput.toString()
        }
    }

    fun getCurrentValue(): Double =
        try {
            currentInput.toString().toDouble()
        } catch (_: NumberFormatException) {
            0.0
        }

    fun inputNumber(number: String) {
        if (isNewInput || currentInput.toString() == "0") {
            currentInput = StringBuilder(number)
            isNewInput = false
        } else if (currentInput.length < Constants.CALCULATOR_MAX_DIGITS) {
            currentInput.append(number)
        }
    }

    fun inputDecimal() {
        if (isNewInput) {
            currentInput = StringBuilder("0.")
            isNewInput = false
        } else if (!currentInput.toString().contains(Constants.CALCULATOR_DECIMAL_SEPARATOR)) {
            currentInput.append(Constants.CALCULATOR_DECIMAL_SEPARATOR)
        }
    }

    fun inputOperation(operation: String) {
        if (pendingOperation.isNotEmpty()) {
            calculateResult()
        }

        previousValue = getCurrentValue()
        pendingOperation = operation
        isNewInput = true
    }

    fun calculateResult() {
        if (pendingOperation.isEmpty()) {
            return
        }

        val currentValue = getCurrentValue()
        val result = when (pendingOperation) {
            "+" -> previousValue + currentValue
            "-" -> previousValue - currentValue
            "Ã—" -> previousValue * currentValue
            "Ã·" -> if (currentValue != 0.0) previousValue / currentValue else previousValue
            else -> previousValue
        }

        val roundedResult = Math.round(result * 100.0) / 100.0
        currentInput = StringBuilder(maxOf(0.0, roundedResult).toString())
        pendingOperation = ""
        isNewInput = true
    }

    fun clear() {
        currentInput = StringBuilder("0")
        previousValue = 0.0
        pendingOperation = ""
        isNewInput = true
    }

    fun backspace() {
        if (!isNewInput && currentInput.isNotEmpty()) {
            if (currentInput.length == 1) {
                currentInput = StringBuilder("0")
                isNewInput = true
            } else {
                currentInput.deleteCharAt(currentInput.length - 1)
            }
        }
    }

    fun setValue(value: Double) {
        currentInput = StringBuilder(value.toString())
        previousValue = 0.0
        pendingOperation = ""
        isNewInput = true
    }

    fun isValidAmount(): Boolean {
        val value = getCurrentValue()
        return value > 0 && value <= 999999999.99
    }

    fun getFormattedAmount(): String = DISPLAY_FORMAT.format(getCurrentValue())

    private companion object {
        val DISPLAY_FORMAT = DecimalFormat("0.##")
    }
}
