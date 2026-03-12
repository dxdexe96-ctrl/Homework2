package ru.fefu.homework2

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel




class AppVievModel: ViewModel(){
    val amountofpeople = mutableStateOf(0)
    val money =  mutableStateOf(0)
    val idzakaza = mutableStateOf(0)
    val history = mutableStateListOf<Result>()
    fun calculation()    {
        val result = Result(
            tip = money.value * 0.2f,
            totalWithTip = money.value * 1.2f,
            perPerson = money.value * 1.2f / amountofpeople.value
        )
        if (idzakaza.value < history.size) {
            history[idzakaza.value] = result
        } else {
            history.add(result)
            idzakaza.value = history.size - 1
        }
    }

    fun reset ()
    {
        idzakaza.value = history.size
        amountofpeople.value = 0
        money.value = 0
    }
}



data class Result(
    val tip: Float,
    val totalWithTip: Float,
    val perPerson: Float
)