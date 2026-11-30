# Purdue Dining Court Search

A Java command-line application that fetches daily menus from Purdue University's five main dining courts, caches them locally, and lets students search for dishes by keyword and dining court.

## The Problem
Checking multiple Purdue dining court webpages every day just to find where a specific dish is being served is repetitive and slow. This project solves that by automatically pulling daily menu data from all five campus dining courts (Earhart, Ford, Hillenbrand, Wiley, and Windsor) into one place, caching it locally for offline reliability, and allowing instant keyword and location filtering directly from the terminal.

## How It Works
The program is built around four Java classes in `src/`:
- **`MenuFetcher`:** Sends a GraphQL `POST` request to Purdue's dining API (`https://api.hfs.purdue.edu/menus/v3/GraphQL`) using Java's `HttpClient` and parses the nested JSON response (`meals` -> `stations` -> `items`) with Google Gson.
- **`MenuItem`:** Data model storing each dish's `diningCourt`, `meal`, `station`, and `name`.
- **`MenuCache`:** Serializes the fetched `List<MenuItem>` into a local `menu_cache.json` file so searches continue working offline or if the live API is unreachable.
- **`Main`:** Coordinates loading live or cached menus and runs an interactive CLI loop where users search by food keyword and optionally filter by dining court.

![System Architecture Diagram](docs/Untitled%20Diagram.drawio.png)

## Tech Stack
- **Language:** Java (JDK 11+)
- **Networking:** `java.net.http.HttpClient`
- **Libraries:** Google Gson (`lib/gson-2.15.0.jar`)
- **External API & Tools:** Purdue HFS Menus GraphQL API (`api.hfs.purdue.edu/menus/v3/GraphQL`), draw.io
- **Data Storage:** Local JSON file caching (`menu_cache.json`)
- **Version Control:** Git & GitHub

## How to Setup & Use

### Prerequisites
- **Java Development Kit (JDK) 11 or higher** (`java -version` and `javac -version` working in your terminal)
- **Git**

### 1. Download & Run from Terminal
1. **Clone the repository and enter the project folder:**
   ```bash
   git clone https://github.com/Peter961103/Purdue-Dining-Court-Search-CS193-Final-Project-.git
   cd Purdue-Dining-Court-Search-CS193-Final-Project-
   ```

2. **Compile the code (including the Gson library in `lib/`):**
   - **Mac / Linux:**
     ```bash
     mkdir -p out
     javac -cp "lib/gson-2.15.0.jar" -d out src/*.java
     ```
   - **Windows (Command Prompt / PowerShell):**
     ```powershell
     mkdir out
     javac -cp "lib/gson-2.15.0.jar" -d out src/*.java
     ```

3. **Start the application:**
   - **Mac / Linux:**
     ```bash
     java -cp "out:lib/gson-2.15.0.jar" Main
     ```
   - **Windows (Command Prompt / PowerShell):**
     ```powershell
     java -cp "out;lib/gson-2.15.0.jar" Main
     ```

### 2. Using the Program (Interactive Prompts)
Once the program starts, it automatically downloads today's menus (or loads `menu_cache.json` if offline) and walks you through three prompts:
1. **Enter a food keyword:** Type any dish or ingredient you are craving (e.g., `chicken`, `pasta`, `bacon`) and press **Enter**.
2. **Filter by dining court:** Type one of the five dining courts (`Earhart`, `Ford`, `Hillenbrand`, `Wiley`, or `Windsor`) to narrow your results, or type `all` (or press **Enter**) to search every location.
3. **Repeat or exit:** View the matching dining courts, meal periods, and stations—then search another keyword or type `quit` to exit.

### Example Input & Output
```text
Fetching Purdue dining menus for 2026-11-29...
Fetched and cached 412 items.

Enter a food keyword to search (or 'quit' to exit): chicken
Filter by dining court (Earhart, Ford, Hillenbrand, Wiley, Windsor, or 'all'): Ford
Found 3 match(es):
  [Ford | Lunch | Rotisserie] Rotisserie Chicken
  [Ford | Dinner | The Hearth] Grilled Chicken Breast
  [Ford | Dinner | Fiesta] Shredded Chicken Tacos

Enter a food keyword to search (or 'quit' to exit): quit
```

## Roadmap
- [x] Design `MenuItem` data model for dining court, meal, station, and dish name
- [x] Implement `MenuCache` using Gson for local JSON persistence and offline fallback
- [x] Build `MenuFetcher` to query Purdue's GraphQL endpoint and parse nested menu JSON
- [x] Create `Main` interactive CLI loop for keyword searching
- [x] Add optional dining court location filtering (`Earhart`, `Ford`, `Hillenbrand`, `Wiley`, `Windsor`, or `all`)
- [ ] Add custom date input (`YYYY-MM-DD`) via CLI prompt
- [ ] Filter menus by dietary and allergen tags (Vegetarian, Vegan, Gluten-Free)
- [ ] Add personalized dish recommendations and favorite-item alerts

## Demo
- **Video Walkthrough:** https://youtu.be/TmF3bxKX-tg