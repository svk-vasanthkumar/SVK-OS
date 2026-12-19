package com.example.svkos.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import com.example.svkos.R
import com.example.svkos.system.BatteryManager

class BatteryWidgetProvider : AppWidgetProvider() {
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
            val batteryLevel = BatteryManager.getBatteryLevel(context)
            val text = "$batteryLevel%"

            val views = RemoteViews(context.packageName, R.layout.widget_battery).apply {
                setTextViewText(R.id.widget_battery_text, text)
            }

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
