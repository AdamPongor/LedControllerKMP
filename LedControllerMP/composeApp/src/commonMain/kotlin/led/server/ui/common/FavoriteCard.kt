package led.server.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import led.server.data.entity.FavoriteEntity
import led.server.data.util.ExtraFunctions
import led.server.data.util.Functions
import led.server.data.util.getIconById
import ledserver.composeapp.generated.resources.Res
import ledserver.composeapp.generated.resources.twotone_delete_outline_24
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun FavoriteCard(
    favoriteEntity: FavoriteEntity,
    onClick: () -> Unit = {},
    onDelete: () -> Unit = {},
    heightMod: Dp = 50.dp,
    displayDelete: Boolean = true
){
    TransparentElevatedCard(
        modifier = Modifier.clickable(
            onClick = { onClick() }
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
        ){
            Text(
                text = favoriteEntity.name,
                fontSize = 20.sp,
                modifier = Modifier
            )
            Spacer(modifier = Modifier.padding(top = 10.dp))
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,

                ){
                Row (
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ){
                    Box(
                        modifier = Modifier.size(heightMod),
                        contentAlignment = Alignment.Center
                    ){
                        Icon(
                            modifier =
                                Modifier
                                    .size(heightMod),
                            painter = painterResource(Functions.getIconById(favoriteEntity.effect)),
                            contentDescription = "paramIcon",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    Box(
                        modifier =
                            Modifier
                                .size(heightMod)
                                .clip(RoundedCornerShape(3.dp))
                                .border(
                                    BorderStroke(2.dp, MaterialTheme.colorScheme.onSecondaryContainer),
                                    shape = RoundedCornerShape(3.dp)
                                )
                                .background(color = Color(favoriteEntity.effectColor)),

                        )
                    if (favoriteEntity.extra != 0 && favoriteEntity.extra != -1){
                        Box(
                            modifier = Modifier
                                .height(heightMod)
                                .width(2.dp)
                                .background(MaterialTheme.colorScheme.onSecondaryContainer)
                        )
                        Box(
                            modifier = Modifier.size(heightMod),
                            contentAlignment = Alignment.Center
                        ){
                            Icon(
                                modifier =
                                    Modifier
                                        .size(heightMod),
                                painter = painterResource(ExtraFunctions.getIconById(favoriteEntity.extra)),
                                contentDescription = "paramIcon",
                                tint = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        Box(
                            modifier =
                                Modifier
                                    .size(heightMod)
                                    .clip(RoundedCornerShape(3.dp))
                                    .border(
                                        BorderStroke(2.dp, MaterialTheme.colorScheme.onSecondaryContainer),
                                        shape = RoundedCornerShape(3.dp)
                                    )
                                    .background(color = Color(favoriteEntity.extraColor)),

                            )
                    }
                }
                if (displayDelete){
                    IconButton(
                        modifier =
                            Modifier
                                .size(heightMod)
                                .clip(CutCornerShape(2.dp))
                                .border(
                                    BorderStroke(1.dp, Color.Black),
                                    shape = CutCornerShape(2.dp)
                                ),
                        onClick = onDelete
                    ){
                        Icon(
                            modifier = Modifier.size(40.dp),
                            painter = painterResource(Res.drawable.twotone_delete_outline_24),
                            contentDescription = "delete"
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalStdlibApi::class)
@Preview
@Composable
fun FavCardPre(){
    FavoriteCard(
        favoriteEntity = FavoriteEntity(
            id = null,
            name = "Sparkle xd",
            effect = 1,
            effectColor = Color.Red.toArgb(),
            extra = 1,
            extraColor = Color.Blue.toArgb(),
            params = "",
            extraParams = ""
        )
    )
}