# Petri Lab - Assignment 1 OOP
## 1. What the programm does
In this programm I created Microbe and PetriDish classes to model a colony of microbes. A microbe eats, burns energy, divides and dies. A Petri dish holds microbes in an array and
moves time forward one tick at a time. Main class runs the simulation of a colony of a microbe in a PetriDish, then outputs which of the Microbes is the strongest after several ticks. PetriTests checks that every rule described in the assignment is working.

## 2. How to compile and run
Java 17 or newer is required. Classes go directly in src, with no package line. The project compiles with
javac -d out src/*.java and runs with java -cp out Main and java -cp out PetriTests.

## 3. Screenshots

![Tick 6 output](docs/screenshots/Main%20Tick6%20dead.png)

The output of Main class tick 6 where one Microbe dies

![Main output](docs/screenshots/Main%20output.png)

The end of the output in Main class

![Petri Tests](docs/screenshots/PetriTests%20output.png)

PetriTests output that all 10 tests passed

![UML](docs/classes.png)

UML Diagram

## 4. Answers to the question
1) Because we cannot set and change this values directly, only through the methods like eat for energy, divide for generation. Variable Species cannot be changed, in this program it is constant. A setter would break all of this rules in our programm and change any variable at any moment.
2) We need to be strict with our rules, daughter borns only on the next tick. in this program it may not change the result, but if we change the called methods in the Main it may not work anymore.
3) When I calculated the average energy in the Petridish, i created two variable sum and alive, then divided them. I forgot to write (double) before this expression to receive correct result with numbers after the point.

## 5. AI use
I used Gemini AI to understand how commit and push to the github, to check all of my files if they are correct or not.