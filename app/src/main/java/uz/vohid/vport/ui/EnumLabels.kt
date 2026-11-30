package uz.vohid.vport.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import uz.vohid.vport.data.*

// Enum yorliqlari resurs ID sifatida saqlanadi (Models.kt); ekranda tanlangan tilda o'qiladi.

val ThemeMode.label: String
    @Composable get() = stringResource(labelRes)
val AccentColor.label: String
    @Composable get() = stringResource(labelRes)
val DoneVibration.label: String
    @Composable get() = stringResource(labelRes)
val Quality.label: String
    @Composable get() = stringResource(labelRes)
val MusicQuality.label: String
    @Composable get() = stringResource(labelRes)
val MediaFormat.label: String
    @Composable get() = stringResource(labelRes)
val NetworkMode.label: String
    @Composable get() = stringResource(labelRes)
val NetworkMode.hint: String
    @Composable get() = stringResource(hintRes)
val Retention.label: String
    @Composable get() = stringResource(labelRes)
val SpeedLimit.label: String
    @Composable get() = stringResource(labelRes)
val FileNameTemplate.label: String
    @Composable get() = stringResource(labelRes)
val FileNameTemplate.example: String
    @Composable get() = stringResource(exampleRes)
val EngineChannel.label: String
    @Composable get() = stringResource(labelRes)
val EngineChannel.hint: String
    @Composable get() = stringResource(hintRes)
val BulkMode.label: String
    @Composable get() = stringResource(labelRes)
val BulkMode.hint: String
    @Composable get() = stringResource(hintRes)
