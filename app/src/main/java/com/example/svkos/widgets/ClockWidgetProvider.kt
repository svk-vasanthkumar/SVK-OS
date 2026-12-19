package com.example.svkos.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import com.example.svkos.R
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ClockWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    companion object {
        fun updateAppWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
            val date = SimpleDateFormat("EEEE, dd MMMM", Locale.getDefault()).format(Date())

            val views = RemoteViews(context.packageName, R.layout.widget_clock).apply {
                setTextViewText(R.id.widget_clock_text, time)
                setTextViewText(R.id.widget_date_text, date)
            }

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
