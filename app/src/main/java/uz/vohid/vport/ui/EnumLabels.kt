package uz.vohid.vport.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import uz.vohid.vport.data.AccentColor
import uz.vohid.vport.data.BulkMode
import uz.vohid.vport.data.DoneVibration
import uz.vohid.vport.data.EngineChannel
import uz.vohid.vport.data.FileNameTemplate
import uz.vohid.vport.data.MediaFormat
import uz.vohid.vport.data.MusicQuality
import uz.vohid.vport.data.NetworkMode
import uz.vohid.vport.data.Quality
import uz.vohid.vport.data.Retention
import uz.vohid.vport.data.SpeedLimit
import uz.vohid.vport.data.ThemeMode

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
