Debugging Summary: 
Some problems I encountered had to do with the creation of my J-Unit tests. My TestingSupport wasn't working at
first, so I had to rename a couple things to get it to work and then attempted to debug it by trying out
it's own J-Unit test which is passed, showing me that it worked and would work for my publicTests. Another issue
I ran into had to do with my returnGame. In one of my loops, I would loop through the whole game list instead of just
the customers and this caused errors where the customer would return a game they didn't have. To fix this, I kept running
different test scenarios until I realized the problem was that my variable b was getting the j index of the whole Game 
ArrayList instead of that specific customers Game list.
