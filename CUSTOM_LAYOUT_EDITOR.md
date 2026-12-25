# ToonCraft custom interface editor

## Implemented in Android Compose source

- Settings > Appearance now includes **Custom editor interface** controls.
- Edit-layout mode outlines positioned controls; drag a control to move it.
- Each positioned `At` element has a blue corner grip for independent resizing.
- Stable per-callsite IDs are assigned to the Android UI `At` elements so controls with identical dimensions do not share a saved transform.
- Major editor regions are independently movable/resizable: top bar, tool dock, right dock, layers panel, properties panel, and timeline.
- The layers panel and properties panel are separate layout regions.
- Major regions can be selected in Settings and grouped. Group members share a transform, so moving/resizing one applies to the group.
- Transforms and group assignments are stored in Android SharedPreferences.
- Reset layout clears saved positions, sizes, and panel groups.
- Existing tool-group controls remain available.

## How to use

1. Open Settings > Appearance.
2. Enable **Edit interface layout**.
3. Drag the blue top strip of a major region to move that region.
4. Drag the blue corner grip to resize a major region.
5. For individual positioned controls inside panels, drag the control or its blue corner grip.
6. Select two or more major regions under **Group panels and sections**, then choose **Group selected**.
7. Disable edit mode to return to normal drawing.

## Build and test status

The source archive was updated and ZIP integrity was checked. An Android Kotlin/Gradle compile was attempted, but Gradle could not download its wrapper distribution because this environment could not resolve `services.gradle.org` (`UnknownHostException`). No APK build, emulator run, or physical-device test is claimed. The project still needs a successful build and runtime validation in an environment with the Gradle distribution and Android SDK available.

## Scope note

The freely positioned controls are the Compose elements placed through the project's `At` layout helper, plus the named major editor regions. Some content that is drawn directly inside custom Canvas drawing code rather than as an `At`-positioned Compose element may remain part of its parent region rather than independently movable.
