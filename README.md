# Rock Paper Scissor Game

A simple command-line Rock Paper Scissor game written in Java. Play against the computer and track your win rate!

## 🎮 Features

- **Interactive Gameplay**: Play multiple rounds against the computer
- **Score Tracking**: Keep track of wins, losses, and draws
- **Input Validation**: Handles invalid inputs gracefully
- **Statistics**: View final game statistics including win percentage
- **User-Friendly Interface**: Clean ASCII UI with emojis

## 📋 Requirements

- Java Development Kit (JDK) 8 or higher

## 🚀 Getting Started

### Installation

1. Clone this repository:
```bash
git clone https://github.com/jatinpathania/Rock_Paper_Scissor
cd Rock_Paper_Scissor_Java
```

2. Compile the Java file:
```bash
javac RockPaperScissor.java
```

### Running the Game

Run the compiled program:
```bash
java RockPaperScissor
```

## 🎯 How to Play

1. When prompted, enter your choice: **Rock**, **Paper**, or **Scissor**
2. The computer will randomly select its choice
3. The winner is determined by these rules:
   - **Rock** beats **Scissor**
   - **Paper** beats **Rock**
   - **Scissor** beats **Paper**
4. Your score is updated after each round
5. Choose to play again or exit

## 📊 Game Rules

| Player | Computer | Result |
|--------|----------|--------|
| Rock | Scissor | Player Wins |
| Paper | Rock | Player Wins |
| Scissor | Paper | Player Wins |
| Same Choice | Same Choice | Draw |
| Any Other Combination | Any Other Combination | Computer Wins |

## 📝 Example Gameplay

```
╔════════════════════════════════════════╗
║   Welcome to Rock Paper Scissor Game   ║
╚════════════════════════════════════════╝

--- New Round ---
Enter your choice (Rock/Paper/Scissor):
Rock

You chose: Rock
Computer chose: Scissor

🎉 You Win!

┌─ Current Score ─┐
│ You: 1
│ Computer: 0
│ Draws: 0
└─────────────────┘
```

## 🏗️ Project Structure

```
Rock_Paper_Scissor_Java/
├── RockPaperScissor.java    # Main game file
└── README.md                 # This file
```

## 💡 Code Highlights

- **Object-Oriented Design**: Uses methods for modularity and reusability
- **Input Validation**: Ensures valid choices before processing
- **Random Generation**: Computer makes random choices
- **Statistics Tracking**: Maintains game statistics throughout the session
- **Clean Code**: Well-commented and properly formatted

## 🔧 Customization

You can easily customize the game by modifying:

- **CHOICES array**: Add or modify game choices
- **Game messages**: Change the display messages
- **UI Elements**: Modify the ASCII art and emojis

## 🛠️ Future Enhancements

- [ ] Add difficulty levels
- [ ] Save game statistics to a file
- [ ] Implement best-of-N rounds feature
- [ ] Add player statistics (win/loss history)
- [ ] Create a GUI version using Swing or JavaFX

## 📄 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

Created as a fun Java learning project.

## 🤝 Contributing

Contributions are welcome! Feel free to fork this repository and submit pull requests for any improvements.

---

**Enjoy the game and have fun! 🎉**
