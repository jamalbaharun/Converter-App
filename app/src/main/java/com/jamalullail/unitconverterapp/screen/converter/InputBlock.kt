package com.jamalullail.unitconverterapp.screen.converter

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jamalullail.unitconverterapp.data.Conversion


@Composable
fun InputBlock(
    conversion: Conversion,
    inputText: MutableState<String>,
    isLandscape: Boolean,
    modifier: Modifier = Modifier,
    context: Context = LocalContext.current,
    calculate: (String) -> Unit,

    ) {
    if (isLandscape) {
        Column(modifier = modifier.padding(0.dp, 20.dp, 0.dp, 0.dp)) {
            Row {
                TextField(
                    value = inputText.value,
                    onValueChange = { newValue ->
                        // Only update the state if the new string contains only digits
                        if (newValue.all { it.isDigit() || it == '.' }) {
                            inputText.value = newValue
                        }
                    },
                    keyboardOptions = KeyboardOptions.Default.copy(
                        keyboardType = KeyboardType.Number,
                        autoCorrectEnabled = false
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                    ),
                    textStyle = TextStyle(
                        color = Color.DarkGray,
                        fontSize = 30.sp
                    )
                )
                Text(
                    text = conversion.convertFrom,
                    fontSize = 24.sp,
                    modifier = modifier
                        .padding(10.dp, 30.dp, 0.dp, 0.dp)

                )

            }

            Spacer(modifier = modifier.height(20.dp))

            OutlinedButton(
                shape = RoundedCornerShape(8.dp), // Adjust the dp for more or less rounding
                border = BorderStroke(1.dp, Color.Gray), // Optional: customize the border
                onClick = {
                    if (inputText.value != "0.0") {
                        calculate(inputText.value)
                    } else {
                        Toast.makeText(context, "Please, enter your value", Toast.LENGTH_LONG)
                            .show()
                    }
                },

            ) {
                Text(
                    text = "Convert",
                    fontSize = 36.sp,
                    fontWeight = MaterialTheme.typography.headlineMedium.fontWeight,
                    color = Color.Blue
                )
            }
        }
    } else {
        Column(modifier = modifier.padding(0.dp, 20.dp, 0.dp, 0.dp)) {
            Row(modifier = modifier.fillMaxWidth()) {
                TextField(
                    value = inputText.value,
                    onValueChange = { newValue ->
                        // Only update the state if the new string contains only digits
                        if (newValue.all { it.isDigit() || it == '.' }) {
                            inputText.value = newValue
                        }
                    },
                    modifier = modifier.fillMaxWidth(0.65f),
                    keyboardOptions = KeyboardOptions.Default.copy(
                        keyboardType = KeyboardType.Number,
                        autoCorrectEnabled = false
                    ),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                    ),
                    textStyle = TextStyle(
                        color = Color.DarkGray,
                        fontSize = 30.sp
                    )
                )
                Text(
                    text = conversion.convertFrom,
                    fontSize = 24.sp,
                    modifier = modifier
                        .padding(10.dp, 30.dp, 0.dp, 0.dp)
                        .fillMaxWidth(0.35f)
                )

            }

            Spacer(modifier = modifier.height(20.dp))

            OutlinedButton(
                shape = RoundedCornerShape(8.dp), // Adjust the dp for more or less rounding
                border = BorderStroke(1.dp, Color.Gray), // Optional: customize the border
                onClick = {
                    if (inputText.value != "0.0") {
                        calculate(inputText.value)
                    } else {
                        Toast.makeText(context, "Please, enter your value", Toast.LENGTH_LONG)
                            .show()
                    }
                },
                modifier = modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Convert",
                    fontSize = 36.sp,
                    fontWeight = MaterialTheme.typography.headlineMedium.fontWeight,
                    color = Color.Blue
                )
            }
        }
    }
}