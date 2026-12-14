# Flux Face: Wear OS watch face (Watch Face Format)

A digital watch face for Wear OS 4+ (Galaxy Watch 4/5/6 and other watches with API 33+), built with the Watch Face Format (declarative XML, no code).

- Eight color themes, selectable from the watch face editor: Blue / Lime, Orange / Sky, Pink / Cyan, Red / Graphite, Green / Navy, Purple / Yellow, Graphite / Black, Olive / Green
- A split line that rises one step per hour (24 steps); colors swap daily and digit sizes swap every hour
- Ambient mode support

<p>
  <img src="docs/screenshot-1.jpg" width="260" alt="Flux Face, graphite theme">
  <img src="docs/screenshot-2.jpg" width="260" alt="Flux Face, green theme">
</p>

## Build and install

1. Open this folder in Android Studio and wait for Gradle sync.
2. Enable Developer options and Wireless debugging on the watch.
3. `adb pair IP:PORT`, then `adb connect IP:PORT`.
4. Run the `app` configuration on the watch, then long-press the watch face and pick **Flux Face**.

## License

MIT
