# VideoGameManagement
Final coding project that allows the user to manage their own video game store.

Project Overview:
My Video Game Management project is a system I created in Java that is designed to basically allow people
to run their own video game store. It keeps track of customers, different games and both the customers
and games basic information. The program allows the customers to purchase, return, and transfer the games
they buy.

Instructions for Running and Compiling:
1. Import the Project
2. Make sure all the files are there
3. Go to the test files and go to Public Test
4. Right Click it and Select Run-As then press J-Unit Test

Classes and their Role
VideoGameStore- This is the class that handles all of the management stuff from managing customers, games,
and how games are bought, returned and transfered.
Customer- Represents one customer and stores their information such as their name, address, and age.
Game- Represents one game and stores their information such as its name, rating, and the copies left of it.
publicTests- Used to verify that the program and it's methods are working correctly.
releaseTests- Used to help check edge cases of my program.
TestingSupport- Used to help me run the J-Unit tests for my publicTests.

Description of Features:
Buying Games- Allows a customer to purchase a game if copies are available.
Returning Games- Allows customers to return games they currently own.
Transferring Games- Allow customers to transfer games to other customers.
Game Searching- Search for titles of games that are in the store.
Age Restrictions- Prevent customers under the age of 16 from purchasing or receiving M-rated games.
Inventory Management- Keep track of the number of available copies of each game.

Challenges:
One of the biggest challenges with my project was working with my transfer game method. Since there
was a lot of cascading loops that made it a little difficult to track at times, and different conditionals
to make sure the other customer wasn't getting a game they're too young for or a duplicate. To help me
with this, I used a lot of comments to track my steps and making sure each thing was getting done correctly.
Another challenge was setting up testingSupport for my public tests because I never created them before. This
project helped me learn how to program my own public and release test and to work recursion in to my project.

