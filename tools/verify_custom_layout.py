#!/usr/bin/env python3
"""Source-level checks for ToonCraft's customizable editor layout.

Run from the repository root:
    python3 tools/verify_custom_layout.py
These checks do not replace an Android emulator/device UI test.
"""
from pathlib import Path
import sys

base = Path(__file__).resolve().parents[1] / "android/app/src/main/java/io/github/artcraftandroid/tooncraft"
editor = (base / "ui/EditorScreen.kt").read_text(encoding="utf-8")
look = (base / "ui/Look.kt").read_text(encoding="utf-8")
prefs = (base / "ui/EditorUiPreferences.kt").read_text(encoding="utf-8")
settings = (base / "ui/SettingsSheet.kt").read_text(encoding="utf-8")

checks = {
    "independent control identity": "currentCompositeKeyHash" in look and "compose:$compositionKey" in look,
    "individual control move and resize": "detectDragGestures" in look and "sx = (transform.sx +" in look and "sy = (transform.sy +" in look,
    "top bar movable": 'LayoutPanel("topbar"' in editor,
    "left tool rail movable": 'LayoutPanel("toolbar"' in editor,
    "right tool rail movable": 'LayoutPanel("rightbar"' in editor,
    "layers panel movable": 'LayoutPanel("layers"' in editor,
    "properties panel movable": 'LayoutPanel("properties"' in editor,
    "timeline movable": 'LayoutPanel("timeline"' in editor,
    "named panel groups persist": "setPanelGroup(context, selectedPanels, safeGroupId)" in settings and "PANEL_GROUPS" in prefs,
    "panel groups can be separated": "setPanelGroup(context, selectedPanels, null)" in settings,
    "reset removes saved layout": "resetAllLayout" in prefs and "TRANSFORMS." in prefs and "PANEL_GROUPS." in prefs,
    "layout edit setting exists": "setLayoutEditMode" in settings and "وضع تحرير تخطيط الواجهة" in settings,
}
failed = [name for name, ok in checks.items() if not ok]
for name, ok in checks.items():
    print(("PASS" if ok else "FAIL") + "  " + name)
print(f"\n{len(checks)-len(failed)}/{len(checks)} source checks passed.")
sys.exit(1 if failed else 0)
