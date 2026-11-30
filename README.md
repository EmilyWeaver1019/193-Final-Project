## Football Game Tracker
A java app that shows NFL games, kickoff times, and pins your favorite teams to the top

## The Problem
Finding out which NFL games are on and when they start means checking several sites. This app puts it in to one menu: today's games, future games, a team search, with favorite teams listed first.

## How It Works
The user picks an option from a menu. The app requests game data from ESPN public scoreboard API for data needed, parse the JSON with Gson, converts kickoff times to the user local timezone, and prints each game as "time | matchup | channel" Favorite teams are sorted to the top and marked.

## Tech Stack
- Language: Java
- Libraries: Gson 2.15.0, java.net.http
- External Data: ESPN public scoreboard API
- Developement Enviroment: VS code

## Setup
 1. Install the JDK. Check with "java -version"
 2. Clone the repo: 
    "git clone https://github.com/EmilyWeaver2/193-Final-Project.git"
    "cd 193-Final-Project"
3. Compile:
    "javac -cp "gson-2.15.0.jar" -d bin src/App.java"
4. Run:
    "java -cp "bin;gson-2.15.0.jar" App"
### Example
- Input: 1
- Output(will change based on day): 
Sun Nov 29, 8:20 PM | Las Vegas Raiders at Cleveland Browns | No channel listed
 Sun Nov 29, 1:00 PM | New Orleans Saints at Cincinnati Bengals | No channel listed
 Sun Nov 29, 1:00 PM | New York Giants at Indianapolis Colts | No channel listed
 Sun Nov 29, 1:00 PM | New York Jets at Miami Dolphins | No channel listed
 Sun Nov 29, 1:00 PM | Atlanta Falcons at Minnesota Vikings | No channel listed
 Sun Nov 29, 1:00 PM | Tennessee Titans at Jacksonville Jaguars | No channel listed
 Sun Nov 29, 1:00 PM | Baltimore Ravens at Houston Texans | No channel listed
 Sun Nov 29, 4:05 PM | New England Patriots at Los Angeles Chargers | No channel listed
 Sun Nov 29, 4:25 PM | Washington Commanders at Arizona Cardinals | No channel listed
 Sun Nov 29, 4:25 PM | Seattle Seahawks at San Francisco 49ers | No channel listed

 ## Roadmap
 - [x] Fetch games from ESPN API
 - [x] Show kickoff time(local)
 - [x] Menu: todays game, future games, team search
 - [x] Ability to favorite teams when searched
 - [x] Favorite teams pinned to top
 - [x] Basic error handling
 - [ ] Find reliable broadcast info
 - [ ] Add college football
 - [ ] Save favorites to a file so they persist
 
## Demo
https://drive.google.com/file/d/1vrIUTRO0-FfOSB4fb3uWjTNMRsT0mayl/view?usp=sharing





