package led.server.ui.common

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.baseline_format_list_bulleted_24
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LabeledIconButton(

    modifier: Modifier = Modifier.Companion,
    label: String = "",
    color: Color = MaterialTheme.colorScheme.onSecondaryContainer,
    onClick: () -> Unit = {},
    onLongClick: () -> Unit = {},
    icon: @Composable() () -> Unit = {},
){
    Box(
        modifier = modifier.clip(RoundedCornerShape(8.dp)).combinedClickable(
            onClick = onClick,
            onLongClick = onLongClick
        ),
        contentAlignment = Alignment.Companion.Center
    ) {
        Column(
            horizontalAlignment = Alignment.Companion.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.Companion.fillMaxWidth()
        ) {
            icon()
            Text(
                text = label,
                style = TextStyle(textAlign = TextAlign.Companion.Center),
                color = color
            )
        }
    }
}

@Preview
@Composable
fun LIBPre(){
    LabeledIconButton(
        label = "Effects"
    ){
        Icon(painterResource(Res.drawable.baseline_format_list_bulleted_24), "preview")
    }
}