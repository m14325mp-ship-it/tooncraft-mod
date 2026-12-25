package io.github.artcraftandroid.tooncraft.ui

import android.content.Context
import io.github.artcraftandroid.tooncraft.core.Tool

/** Persistent user-defined tool group and editor toolbar preferences. */
object EditorUiPreferences {
    private const val FILE = "tooncraft_editor_ui"
    private const val GROUP_TOOLS = "grouped_tools"
    private const val COMPACT_TOOLBAR = "compact_toolbar"
    private const val LAYOUT_EDIT = "layout_edit_mode"
    private const val POSITIONS = "layout_positions"

    // Brush + eraser are the initial example; users can replace this selection in Settings.
    fun groupedTools(context: Context): Set<Tool> {
        val raw = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .getString(GROUP_TOOLS, "BRUSH,ERASER") ?: "BRUSH,ERASER"
        return raw.split(',').mapNotNull { name ->
            runCatching { Tool.valueOf(name) }.getOrNull()
        }.filter { it != Tool.BONE && it != Tool.MESH }.toSet()
    }

    fun setGroupedTools(context: Context, tools: Set<Tool>) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putString(GROUP_TOOLS, tools.joinToString(",") { it.name }).apply()
    }

    fun compactToolbar(context: Context): Boolean =
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).getBoolean(COMPACT_TOOLBAR, false)

    fun setCompactToolbar(context: Context, enabled: Boolean) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putBoolean(COMPACT_TOOLBAR, enabled).apply()
    }

    fun layoutEditMode(context: Context): Boolean =
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).getBoolean(LAYOUT_EDIT, false)

    fun setLayoutEditMode(context: Context, enabled: Boolean) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putBoolean(LAYOUT_EDIT, enabled).apply()
    }

    fun position(context: Context, key: String): Pair<Float, Float> {
        val raw = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .getString("$POSITIONS.$key", "0,0") ?: "0,0"
        val parts = raw.split(",")
        return (parts.getOrNull(0)?.toFloatOrNull() ?: 0f) to
            (parts.getOrNull(1)?.toFloatOrNull() ?: 0f)
    }

    fun setPosition(context: Context, key: String, x: Float, y: Float) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putString("$POSITIONS.$key", "$x,$y").apply()
    }

    fun resetLayout(context: Context) {
        val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        val edit = prefs.edit().remove(LAYOUT_EDIT)
        prefs.all.keys.filter { it.startsWith("$POSITIONS.") }.forEach(edit::remove)
        edit.apply()
    }

    private const val TRANSFORMS = "layout_transforms"
    private const val PANEL_GROUPS = "layout_panel_groups"

    data class Transform(val x: Float = 0f, val y: Float = 0f, val sx: Float = 1f, val sy: Float = 1f)

    fun transform(context: Context, key: String): Transform {
        val raw = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .getString("$TRANSFORMS.$key", "0,0,1,1") ?: "0,0,1,1"
        val p = raw.split(",")
        return Transform(
            p.getOrNull(0)?.toFloatOrNull() ?: 0f,
            p.getOrNull(1)?.toFloatOrNull() ?: 0f,
            (p.getOrNull(2)?.toFloatOrNull() ?: 1f).coerceIn(0.45f, 2.5f),
            (p.getOrNull(3)?.toFloatOrNull() ?: 1f).coerceIn(0.45f, 2.5f),
        )
    }

    fun setTransform(context: Context, key: String, value: Transform) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
            .putString("$TRANSFORMS.$key", "${value.x},${value.y},${value.sx},${value.sy}").apply()
    }

    fun panelGroup(context: Context, panelId: String): String? =
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString("$PANEL_GROUPS.$panelId", null)

    fun setPanelGroup(context: Context, panelId: String, group: String?) {
        val e = context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
        if (group.isNullOrBlank()) e.remove("$PANEL_GROUPS.$panelId")
        else e.putString("$PANEL_GROUPS.$panelId", group)
        e.apply()
    }

    fun setPanelGroup(context: Context, panelIds: Set<String>, group: String?) {
        val e = context.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit()
        panelIds.forEach { id ->
            if (group.isNullOrBlank()) e.remove("$PANEL_GROUPS.$id")
            else e.putString("$PANEL_GROUPS.$id", group)
        }
        e.apply()
    }

    fun resetAllLayout(context: Context) {
        val prefs = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        val e = prefs.edit().remove(LAYOUT_EDIT)
        prefs.all.keys.filter {
            it.startsWith("$POSITIONS.") || it.startsWith("$TRANSFORMS.") || it.startsWith("$PANEL_GROUPS.")
        }.forEach(e::remove)
        e.apply()
    }
}
