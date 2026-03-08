package ru.fefu.homework2

import androidx.compose.runtime.remember

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.ViewModel




class AppVievModel: ViewModel(){
    val amountofpeople = mutableStateOf(0)
    val money =  mutableStateOf(0)
    val idzakaza = mutableStateOf(0)
    val history = mutableStateOf(mutableListOf<Result>())
    fun calculation()
    {
        history.value.add(idzakaza.value,
            Result(
                money.value*0.2f,
                money.value*1.2f,
                money.value*1.2f/amountofpeople.value
            )
        )
    }

    fun reset ()
    {
        idzakaza.value++
        amountofpeople.value = 0
        money.value = 0
    }
}



data class Result(
    val tip: Float,
    val totalWithTip: Float,
    val perPerson: Float
)