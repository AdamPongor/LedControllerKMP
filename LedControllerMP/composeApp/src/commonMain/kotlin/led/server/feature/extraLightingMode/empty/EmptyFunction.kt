package led.server.feature.extraLightingMode.empty

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import led.server.data.util.LightingType
import led.server.ui.common.TransparentElevatedCard
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EmptyFunction (
    others: List<LightingType>,
    onClick: (Int) -> Unit,
    onSave: () -> Unit,
    viewModel: EmptyViewModel = koinViewModel()
){

    LazyColumn(
        modifier = Modifier.fillMaxHeight()
    ) {
        item  {
            TransparentElevatedCard {
                Box(
                    Modifier.fillMaxWidth().padding(5.dp)
                ) {
                    Row(
                        Modifier.fillMaxWidth(0.15f).align(Alignment.CenterStart),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            modifier = Modifier.size(40.dp),
                            imageVector = Icons.Outlined.Info,
                            contentDescription = "info",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(text = ":")
                    }

                    Text(
                        modifier = Modifier.align(Alignment.Center).fillMaxWidth(0.7f),
                        text = "No extra function selected. Choose one below to display its additional effects.",
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 3
                    )
                    IconButton(
                        modifier = Modifier.align(Alignment.CenterEnd),
                        onClick = {
                            onSave()
                        }
                    ) {
                        Icon(
                            modifier = Modifier.size(40.dp).fillMaxWidth(0.15f),
                            imageVector = Icons.Default.Favorite,
                            contentDescription = "Save",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

            }
        }
        items(others.size) { index ->
            TransparentElevatedCard(
                modifier = Modifier.clickable(
                    onClick = {
                        onClick(index)
                    }
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        modifier = Modifier.size(40.dp),
                        painter = painterResource(others[index].iconID),
                        contentDescription = others[index].name,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Spacer(Modifier.padding(10.dp))
                    Text(
                        text = others[index].name,
                        fontSize = 20.sp,
                        modifier = Modifier.padding(start = 16.dp),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}