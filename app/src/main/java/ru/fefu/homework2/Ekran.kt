package ru.fefu.homework2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@Composable
fun WelcomeScreen(nav: NavController, vievModel: AppVievModel) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Приложение для раздела чека\n на нескольких человек",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        Button(
            onClick = { nav.navigate(Traces.Input.route) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Приступить ", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = { nav.navigate(Traces.History.route) },
            enabled = vievModel.history.isNotEmpty(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "История расчётов", fontSize = 18.sp)
        }
    }
}


@Composable
fun OrderScreen(nav: NavController, vievModel: AppVievModel) {


    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Введите количество человек",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        OutlinedTextField(
            value = vievModel.amountofpeople.value.toString(),
            onValueChange = { newValue ->
                val intValue = newValue.toIntOrNull()
                if (intValue != null) {
                    vievModel.amountofpeople.value = intValue
                }
            },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
        )

        Text(
            text = "Введите сумму чека",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        OutlinedTextField(
            value = vievModel.money.value.toString(),
            onValueChange = { newValue ->
                if (newValue.isEmpty()) {
                    vievModel.money.value = 0
                } else {
                    val intValue = newValue.toIntOrNull()
                    if (intValue != null) {
                        vievModel.money.value = intValue
                    }
                    // Если null - просто игнорируем ввод
                }
            },
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
        )
        Button(

            enabled = vievModel.money.value > 0 && vievModel.amountofpeople.value > 0,
            onClick = {
                vievModel.calculation()
                nav.navigate(Traces.Result(vievModel.idzakaza.value.toString()).route)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Посчитать сумму", fontSize = 18.sp)
        }


    }

}


@Composable
fun RecipeScreen(nav: NavController, idzakaza: Int, vievModel: AppVievModel) {

    val result = vievModel.history[idzakaza]

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Сумму чаевых ${result.tip}",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        Text(
            text = "Общая сумма с чаевыми ${result.totalWithTip}",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(bottom = 10.dp)
        )
        Text(
            text = "Сумму на каждого ${result.perPerson}",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        Button(
            onClick = {
                nav.navigate(Traces.Input.route)
            },
            modifier = Modifier.fillMaxWidth()
        )
        {
            Text(text = "Вернуться для редактирования", fontSize = 18.sp)
        }


        Button(
            onClick = {
                vievModel.reset()
                nav.navigate(Traces.Home.route)
            },
            modifier = Modifier.fillMaxWidth()
        )
        {
            Text(text = "Вернуться домой", fontSize = 18.sp)
        }
    }
}

@Composable
fun HistoryScreen(nav: NavController, vievModel: AppVievModel) {
    val lastFive = if (vievModel.history.size <= 5) {
        vievModel.history.mapIndexed { idx, result -> Pair(idx, result) }
    } else {
        vievModel.history.takeLast(5).mapIndexed { i, result ->
            Pair(vievModel.history.size - 5 + i, result)
        }
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "История расчётов",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        lastFive.forEach { (index, result) ->
            Button(
                onClick = { nav.navigate(Traces.Result(index.toString()).route) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Расчёт #${index + 1} — ${"%.2f".format(result.perPerson)} ₽/чел")
            }
        }
        Button(
            onClick = { nav.navigateUp() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Назад", fontSize = 18.sp)
        }
    }
}