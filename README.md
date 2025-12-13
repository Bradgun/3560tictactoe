TicTacToe - Bradley Gunawan

How to Run:
- Open the project in an IDE (Intellij is preferred)
- Open the ConsoleApp.java file
- Press the green run arrow on the top and click run
  - You can also right click the file and select run
- The game will start on the bottom console, showing an empty grid
- A prompt will ask to input your row number first, then you press enter
- Once you press enter, it will ask you for your column number, then you click enter again
- Your mark will appear on the board, as well as player 2's mark

Rules
- 3 marks in a row to win
- The user will always be player1 (marked X) and the other player will always be AI (marked O)
- If the board is filled without either player getting 3 in a row, then it will end in a draw

Reflection
- Encapsulation prevented bugs by making sure grid stays private inside Board.java. This means that no other class could directly change certain cells. It made sure that all moves go to place(move) where the cell is checked if it's empty or filled.
- Inheritance is used because we have two different players, the human and the AI player. They both have the same role which is making a move and placing their mark on the board, but they have different means of doing so. The player class makes sure that both of them at least implements the "move" method, so that in their individual classes could we could implement a different method.
-  If the board increased to a 5x5 and you have to win in 4 in a row, then I would have to increase the grid size by changing the "size" int from 3 to 5 in Board.java. I would also have to add additional logic in the getWinner() method to find 4 consecutive marks.

+------------------+                     +------------------+
|     Game         |-------------------->|      Board       |
| - playerX:Player |                     | - grid: Mark[][] |
| - playerO:Player |                     | + place(Move):boolean
| + play(): void   |                     | + getWinner():Mark
+------------------+                     +------------------+
          |                                        |
          |                                        |
          |                                        v
          |                               +------------------+
                                          |      Move        |
          |                               | - row:int        |
                                          | - col:int        |
          |                               | - mark:Mark      |
          |                               | + toString()     |
          |                               +------------------+
          v
+------------------------+
|   Player               |
| + mark: Mark           |
| + nextMove(Board):Move |
+------------------------+
    |            |
    |            |
   |             |
+--------+   +-------------+
| Human  |   | RandomAI    |
|Player  |   |  Player     |
+--------+   +-------------+

