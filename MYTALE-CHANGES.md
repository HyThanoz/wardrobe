# MyTale changes to Wardrobe

This is a modified version of [Wardrobe](https://github.com/jacksonhardaway/wardrobe) 0.3.5
(upstream commit `e19e0dc`, 2026-09-03), run on the MyTale Hytale server (mytale.es).
It is distributed under the same license as the original, the GNU Affero General Public
License v3.0 (see `LICENSE`). Every changed line carries a `Modified by MyTale` comment.

| Date | File | Change |
|---|---|---|
| 2026-10-13 | `src/main/resources/Common/UI/Custom/Wardrobe/Pages/Wardrobe.ui` | `FlexWeight: 1` on `#Cosmetics`, so the cosmetic grid no longer overflows the bottom of the frame |
| 2026-10-21 | `src/main/resources/manifest.json` | `ServerVersion` set to `>=0.7.0 <0.8.0` (removes the "targets server version" warning on 0.7.x) |
| 2026-10-24 | `src/main/java/dev/hardaway/wardrobe/impl/menu/WardrobeMenu.java` | **Security fix.** `selectCosmetic` now only accepts a cosmetic the menu actually offers to the player (permission, listed in the selected slot, slot in a visible category). Before, a modified client could send any cosmetic id and wear cosmetics it had no permission for; the page only hid the button. The `wear` command already checked the permission. |
| 2026-10-24 | `gradle.properties` | `hytale_version` 0.6.3 → 0.7.4: 0.6.3 is no longer on maven.hytale.com, and production runs 0.7.4 |
| 2026-10-24 | `build.gradle` | The `LICENSE` file is included in the jar |
| 2026-11-26 | `src/main/java/dev/hardaway/wardrobe/impl/command/WardrobeLinkCommand.java`, `WardrobeCommand.java`, `server.lang` | New `/wardrobe link` subcommand: shows a link to the source code of this modified version (AGPL v3.0, section 13) |
| 2026-11-26 | `build.gradle`, `gradle.properties` | Jar file named `<mod_version>-<build_number>` (`Wardrobe-0.3.5-4.jar`); the manifest version stays `0.3.5` |
| 2026-12-10 | `HytaleBodyCharacteristicCosmetic.java`, `PlayerModelCosmetic.java`, `PlayerWardrobeSystems.java`, `manifest.json`, `gradle.properties` | Port to Hytale 0.8.0: the `Model` constructor takes the block collision effects; `ServerVersion` set to `>=0.8.0 <0.9.0` |
| 2026-12-10 | `src/main/resources/Common/UI/Custom/Wardrobe/Pages/UnsavedChanges.ui` | Removed two unused imports of files that do not exist in the game (`Buttons.ui`, `Container.ui`) |
| 2026-12-10 | `src/main/resources/Common/UI/Custom/Wardrobe/Pages/Variant.ui` | `$Sounds.@TilesActivate` does not exist in Hytale 0.8.0: uses `$Sounds.@CosmeticsTilesActivate` |

The mod version stays `0.3.5` on purpose: cosmetic packs that depend on Wardrobe check its version.

## Build

```
./gradlew jar
```

Output: `build/libs/Wardrobe-0.3.5-5.jar` (`mod_version`-`build_number`, see `gradle.properties`).
