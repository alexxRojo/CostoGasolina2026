package com.mexiti.costogasolina

import android.R.attr.padding
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mexiti.costogasolina.ui.theme.CostoGasolinaTheme
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CostoGasolinaTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CostGasLayout("Android")
                }
            }
        }
    }
}

@Composable
fun CostGasLayout(name: String) {
    var preciolitroEntrada by remember { // esto hace que se puedan modificar los valores de entrada
        mutableStateOf("")
    }
    var cantlitrosEntrada by remember {
        mutableStateOf("")
    }
    var propinaEntrada by remember {
        mutableStateOf("")
    }
    var incluirPropina by remember { //se tuvo que poner esta variable para que funcione el swich
        mutableStateOf(false)
    }
    val preciolitro=preciolitroEntrada.toDoubleOrNull() ?: 0.0
    val cantlitros=cantlitrosEntrada.toDoubleOrNull() ?: 0.0
    val propina=propinaEntrada.toDoubleOrNull() ?: 0.0
    val monto = calcularMonto(preciolitro, cantlitros, propina, incluirPropina)



    Column (
        modifier = Modifier //para el estilo siempre dentro de un column
        .fillMaxSize()
        .background(Color.LightGray)
        .padding(16.dp),
        verticalArrangement= Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = stringResource(R.string.calcular_monto),

            )
       EditNumberField(
           label = R.string.ingresa_gasolina, //label
           leadingIcon = R.drawable.money_gas ,
           keyboardsOptions = KeyboardOptions.Default.copy(
               keyboardType = KeyboardType.Number,  //El celular muestra el teclado solo de numeros
               imeAction = ImeAction.Next //El boton ENTER se convierte en SIGUIENTE para salatr al proximo campo
           ),
           value = preciolitroEntrada,
           onValueChanged = {preciolitroEntrada=it} //la variable toma el valor que ingrese el usuario
       )
        EditNumberField(
            label = R.string.litros,
            leadingIcon = R.drawable.baseline_local_gas_station_24,
            keyboardsOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            value = cantlitrosEntrada,
            onValueChanged = {cantlitrosEntrada=it}

        )
        EditNumberField(
            label = R.string.propina,
            leadingIcon = R.drawable.money_gas,
            keyboardsOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            value = propinaEntrada,
            onValueChanged = {propinaEntrada=it}

        )
        Switch(
            checked = incluirPropina, //se revisa el estado del boton
            onCheckedChange =  { incluirPropina=it}
        )
        Text(
            text = stringResource(R.string.monto_total1, monto) //s usó el foquito
        )

    }

}
// elemento componible que hace que se reflejen los cambios del usuario
// en la pantalla
@Composable
fun EditNumberField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardsOptions:KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier
){
    TextField(
        label = { Text(text = stringResource(id = label))  },
        value = value,
        singleLine = true,
        leadingIcon = { Icon(painter = painterResource(id = leadingIcon) , contentDescription = null) },
        keyboardOptions = keyboardsOptions,
        modifier = modifier,
        onValueChange = onValueChanged
    )

}

@Preview(showBackground = true) //es la vista previa de la pantalla
@Composable
fun CostGasLayoutPreview() {
    CostoGasolinaTheme {
        CostGasLayout("Android")
    }
}

private fun calcularMonto(precio: Double, cantlitros: Double, propina: Double, incluirPropina: Boolean):String{
    var monto = precio * cantlitros
    // aqui se hace una condición para el switch
    if (incluirPropina){
        monto += propina
    }
    return NumberFormat.getCurrencyInstance().format(monto)
}