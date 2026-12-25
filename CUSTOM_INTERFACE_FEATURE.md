# ToonCraft custom editor layout

## Implemented in source

- `At(...)` controls now use a Compose call-site identity (plus optional explicit ID), so controls with the same geometry no longer intentionally share one saved transform.
- In layout-edit mode, each `At(...)` control gets a move gesture and an independent bottom-right resize handle.
- The six top-level editor areas are wrapped in `LayoutPanel`: top bar, drawing tool rail, right tool rail, layers, properties, and timeline.
- Top-level panels can be moved/resized. A named group can link any selected subset of those six panels so the group shares one transform.
- Multiple named groups are supported. Reuse the same group name to add selected panels to an existing group.
- Selected panels can be ungrouped.
- Layout transforms and group membership are stored in Android SharedPreferences and survive app restarts.
- Reset clears saved transforms and panel group assignments.
- Added `tools/verify_custom_layout.py` for repeatable source-level checks.

## Use

1. Open Settings > Appearance.
2. Enable **وضع تحرير تخطيط الواجهة**.
3. Drag a control by its body; use its blue lower-right handle to resize it.
4. To move or resize a whole panel, use the panel's top drag strip or lower-right resize handle.
5. Select two or more panel names, enter a group name, and choose **تجميع المحدد**.
6. Select panels and choose **فصل المحدد** to unlink them.
7. Choose **إعادة تخطيط الواجهة** to restore the default layout.

## Verification and limitations

- Source-level verification: 12/12 checks passed using `python3 tools/verify_custom_layout.py`.
- Kotlin/Gradle compilation and Android UI runtime tests were not completed in this environment. The Gradle wrapper requires downloading Gradle 9.5.1 from `services.gradle.org`, but DNS/network access to that host failed (`UnknownHostException`).
- Therefore this archive is modified source code, not a verified APK. Do not treat the source checks as proof of successful compilation or device behavior.
- A control drawn directly inside a single custom Canvas is not automatically split into independent Compose controls; those controls need to be exposed as separate composables before they can be independently moved/resized.
