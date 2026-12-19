package com.example.svkos.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import com.example.svkos.R
import com.example.svkos.system.DeviceInfo

class SystemWidgetProvider : AppWidgetProvider() {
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
            val details = DeviceInfo.getDetails()

            val views = RemoteViews(context.packageName, R.layout.widget_system).apply {
                setTextViewText(R.id.widget_system_device, details.model)
                setTextViewText(R.id.widget_system_status, "Android ${details.androidRelease}")
            }

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
