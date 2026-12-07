# s1-final-project

- define 16 cards 
    - 8 colors 2x
- shuffle function []Tiles
    - assign random number to all 16 cards
    - sort it     
- setup board function 
    - board is 4x4 matrix (2d array)
    - loop through each card and place in the matrix

- play loop
    - wait for user's input
        - picks two cards (row, col) example (0, 0), (2, 1)
    - evaluate funciton
        - get the colors of the cards he picked
        - compare
            - if colors are the same
                - remove the cards from the board
            - if they're not the same
                - flip back down
        - increment attempt number
    -- if all cards are removed, then exit play loop

            

