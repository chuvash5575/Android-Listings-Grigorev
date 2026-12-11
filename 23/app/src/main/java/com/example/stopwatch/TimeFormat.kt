package com.example.stopwatch

// Миллисекунды → «минуты:секунды.сотые», например 01:05.42
fun formatTime(millis: Long): String {
    val minutes = millis / 60000
    val seconds = millis / 1000 % 60
    val hundredths = millis / 10 % 100
    return "%02d:%02d.%02d".format(minutes, seconds, hundredths)
}