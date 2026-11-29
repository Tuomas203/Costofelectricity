package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import kotlin.text.format

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElectricityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CostOfElectricity(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CostOfElectricity(modifier: Modifier = Modifier) {
    var sliderPosition by remember { mutableFloatStateOf(0.25f)}
    var checked by remember { mutableStateOf(false)}
    var consumptionInput by remember { mutableStateOf("")}
    val consumption = consumptionInput.toIntOrNull() ?: 0
    val formatedSliderPosition = String.format("%.2f",sliderPosition)
    val price = (consumption * sliderPosition)
    val vatPrice = if (checked == false) price * 0.24f else (price * 0.10f)
    val finalPrice = price + vatPrice
    val formatedFinalPrice = String.format("%.0f",finalPrice)



    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ){
        Text( text = stringResource(R.string.cost_of_electricity) , fontSize = 20.sp, fontWeight = Bold)

        OutlinedTextField(
            value= consumptionInput,
            onValueChange = {consumptionInput = it},
            label = {Text(text = stringResource(R.string.consumption_in_kwh))},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Text(
            text = stringResource(R.string.price_kWh, formatedSliderPosition),

        )
        Slider(
            value = sliderPosition,
            onValueChange = {sliderPosition = it},

        )

        Row( verticalAlignment = Alignment.CenterVertically,
        ){
            Checkbox(
                checked = checked,
                onCheckedChange = {checked = it}
            )
            Text(
                text = stringResource(R.string.vat_10)
            )
        }
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
        Surface(
            color = Blue,
            modifier = Modifier
                .wrapContentSize()
        ){
        Text(
            text = stringResource(R.string.price,formatedFinalPrice) ,
            color = Color.White,
            textAlign = TextAlign.Center,
            fontSize = 20.sp,
            modifier = Modifier.padding(
                horizontal = 8.dp,
                vertical = 16.dp
            )

        )
        }
    }
        }
    }



