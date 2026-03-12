# java-logic-and-games
An interactive console-based game demonstrating random number generation, loop control, and dynamic user feedback systems in Java.

The Goal: To create a 'Guess the Number' game where the computer generates a random value and the user has a limited number of attempts to find it using logical hints.

The Challenge: Managing the game state across multiple iterations and providing "High/Low" feedback based on the relationship between the user's guess and the generated integer.

The Solution: I utilized the java.util.Random class for unpredictability and a for loop with a break condition to manage the 10 attempt limit. I integrated specific conditional logic to reveal the correct answer only after all attemps were exhausted.
