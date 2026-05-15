package com.sayyidulluthfi074.tasku

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    private val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    fun longToString(timeMillis: Long): String {
        return formatter.format(Date(timeMillis))
    }

    fun stringToLong(dateString: String): Long? {
        return try {
            formatter.parse(dateString)?.time
        } catch (e: Exception) {
            null
        }
    }
}