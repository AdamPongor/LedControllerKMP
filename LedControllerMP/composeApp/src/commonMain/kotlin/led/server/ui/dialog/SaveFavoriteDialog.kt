package led.server.ui.dialog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import led.server.data.entity.FavoriteEntity
import led.server.ui.common.FavoriteCard


@Composable
fun SaveFavoriteDialog(
    title: String = "Save",
    favoriteEntity: FavoriteEntity,
    favNames: List<String>,
    submitButtonText: String = "OK",
    cancelButtonText: String = "Cancel",
    onChangeName: (String) -> Unit = {},
    onSubmitButtonClick: () -> Unit = {},
    onDismissRequest: () -> Unit = {}
){

    val textFieldValue = rememberSaveable { mutableStateOf(favoriteEntity.name)  }

    Dialog(onDismissRequest = { onDismissRequest.invoke()}) {
        Surface(modifier = Modifier.width(300.dp),
            shape = RoundedCornerShape(5.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                Text(fontWeight = FontWeight.Medium, text = title, fontSize = 25.sp)

                OutlinedTextField(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    value = textFieldValue.value,
                    onValueChange = {
                        textFieldValue.value = it
                        onChangeName(it)
                    },
                    label = { Text("Save as") },
                    visualTransformation = VisualTransformation.None
                )

                if (favNames.contains(textFieldValue.value)){
                    Text(modifier = Modifier.height(20.dp), color = Color.Red, text = "Name already in use!", fontSize = 12.sp)
                }
                else {
                    Spacer(modifier = Modifier.height(20.dp))
                }

                Spacer(modifier = Modifier.size(10.dp))

                Text(text = "Preview:", modifier = Modifier.padding(horizontal = 0.dp))
                FavoriteCard(favoriteEntity, heightMod = 35.dp, displayDelete = false)

                Spacer(modifier = Modifier.height(40.dp))

                Row (modifier = Modifier.fillMaxWidth().height(50.dp).padding(bottom = 5.dp), horizontalArrangement = Arrangement.spacedBy(50.dp)){
                    FilledTonalButton(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        onClick = {
                            onDismissRequest.invoke()
                        },
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        Text(text = cancelButtonText)
                    }

                    FilledTonalButton(
                        modifier = Modifier.weight(1f).fillMaxHeight(),
                        onClick = {
                            onSubmitButtonClick()
                            onDismissRequest.invoke()
                        },
                        shape = RoundedCornerShape(5.dp)
                    ) {
                        if (favNames.contains(textFieldValue.value)){
                            Text(text = "Modify")
                        }
                        else {
                            Text(text = submitButtonText)
                        }
                    }
                }
            }
        }
    }
}