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
- ResultStore is not ready and interactive console gameplay loop in Main.play() is not implemented yet. These are scheduled for Stage 4.

Design decision:
- Converted consumed Relic (R) and Supply Cache (C) tiles into empty space (.), while leaving Exit (X) and Hazard (H) tiles still stay on the map so hazards remain active on revisits and the exit cell stays visible.

Assistance:
- No AI assistance was used.

December 13, 2026 (Stage 3)

Completed:
- Since Stage 3 was a verification step, I did not change much.
- Completed play() method.
- Reviewed class responsibilities and verified that all game-state fields in Expedition are private.
- Verified that getMap() returns a copy of the array.
- Verified that startNewGame() completely resets all game state, counters, and map data, while preserving existing state on invalid dimensions.
- Completed the interactive gameplay loop in Main.

Assistance:
- No AI assistance was used.

December 26, 2026 (Stage 4)

Completed:
- Fixed execute(String command) in Expedition to trim whitespace and normalize letter case using Locale.ROOT so commands work regardless of the system locale (e.g., Turkish locale).

Known problems:
- ResultStore file I/O methods and game saving are not completed yet.

Design decision:
- Used String.trim().toLowerCase(Locale.ROOT) inside execute() while keeping move() strictly case sensitive for exact "U", "D", "L", "R" arguments as specified.

Assistance:
- AI assistance (Gemini, Google LLC) was used in order to get information about solving the system locale bug.
- PDF was updated in /docs.
- There are two .pdf files Assistance.pdf contains all assistance history since Stage 1, whereas Stage 4 Assistance 1.pdf contains Stage 4 assistance 1.

December 26, 2026 (Stage 4)

Completed:
- Completed appendResult(String path, String name, int score, String outcome) method using helper methods.

Known problems:
- File I/O methods except appendResult (loadRecords and highestWinningScore) and game saving in Main are not ready yet.

Design decision:
- Used two private helper methods (isValidName and isValidOutcome) inside ResultStore to keep input validation readable, and used FileWriter in append mode with Formatter. (Lecture 10).

Assistance:
- No AI assistance was used.

December 27, 2026 (Stage 4)

Completed:
- Completed loadRecords(String path) and highestWinningScore(String[][] records) methods in ResultStore.
- Added private helper methods (isValidLine and isValidScore)

Known problems:
- ResultStore is not integrated into Main.java yet (saving results after gameplay and viewing records from the main menu are still pending).

Design decision:
- Used split("\\|", -1) in loadRecords() so empty parts at the end of a line are not ignored. Every valid line has 3 parts.
- Used extra helper methods (isValidLine and isValidScore).

Assistance:
- AI assistance (Gemini, Google LLC) was used to understand the behavior of split("\\|", -1) in Java.
- PDF was updated in /docs.

December 27, 2026 (Stage 4 Completed)

Completed:
- Integrated ResultStore into Main.java game score saving and viewing game records from the main menu.
- Configured Main to use data/results.txt and create the data directory automatically when needed using File.mkdirs().
- Added end of session player name validation loop and displayed the highest winning score immediately after saving a record.
- Verified Stage 4 functionality with test runs.

Known problems:
- ResultStore.appendResult assumes existing non-empty files end with a newline character.

Design decision:
- Kept directory creation (new File("data").mkdirs()) inside Main rather than ResultStore.

Assistance:
- https://www.geeksforgeeks.org/java/file-mkdirs-method-in-java-with-examples/
- No AI assistance was used.