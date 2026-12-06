November 17, 2026 (Stage 1)

Completed:
- Created the GitHub repository.
- Added the console welcome screen and main menu with New Game and Exit choices.
- Added the Expedition and ResultStore class structures.

November 20, 2026
- Completed:
- Initialized the Expedition game-state fields.

Known problems:
- Map generation and playable gameplay are not implemented yet. These are planned for Stage 2.

Design decision:
- Expedition stores the map and game-state fields. Main handles console interaction.

Assistance:
- No AI assistance was used.

November 25, 2026 (Stage 2)

Completed:
- Implemented basic 2D map generation (5x5 to 12x12). This will be completed.
- Added getter methods to Expedition.

Known problems:
- Stage 2 is not fully completed yet.

Design decision:
- Used a private helper method (placeRandomTile) inside Expedition to avoid code duplication when placing relics, hazards, exit, and supply cache on distinct non-starting cells.

Assistance:
- AI assistance (Gemini, Google LLC) was used to check the differences between System.currentTimeMillis() and System.nanoTime(). 
- AI assistance (Gemini, Google LLC) was used to check if using System.currentTimeMillis() as an argument in Random() necessary.
- PDF is included in /docs.

November 26, 2026 (Stage 2)

Completed:
- Placed random tiles.
- Added getMap() method.
- Fixed grammatical error in README.md and completed Build & Run instructions.

Known problems:
- Stage 2 is not fully completed yet.
- ResultStore.java is still empty.
- renderMap() and move() methods are not ready.

Design decision:
- Used arrayCopy to copy the map instead of returning the original one.

Assistance:
- No AI assistance was used.

November 27, 2026 (Stage 2)

Completed:
- Added renderMap() method.
- Added empty play(Scanner sc, Expedition expedition) method.

Known problems:
- Stage 2 is not fully completed yet.
- ResultStore.java is still empty.
- move() and play(Scanner sc, Expedition expedition) methods are not ready.

Design decision:
- As stated, the player symbol is not a map tile.
- As stated, the map is rendered without print statements.

Assistance:
- AI assistance (Gemini, Google LLC) was used to obtain some idea about rendering the map.
- The code that AI wrote was not directly implemented, but the idea that the map can be returned as a String used. 
- Only the idea was used. I wrote all the code myself.
- PDF was updated in /docs.

December 6, 2026 (Stage 2 Completed)

Completed:
- Implemented move(String direction).
- Implemented execute(String command) in Expedition.
- Added placeholder public method signatures to ResultStore.java (Will be completed in Stage 4).

Known problems:
- ResultStore is not readt and interactive console gameplay loop in Main.play() is not implemented yet. These are scheduled for Stage 4.

Design decision:
- Checked energy decrease both immediately after the 1-energy movement cost and after tile effects (such as hazards) so that moving with 1 energy onto a supply cache results in DEFEAT without consuming the cache, matching Section 2 rules.

Assistance:
- No AI assistance was used.