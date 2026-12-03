class Solution {
    public boolean canAliceWin(int n) {
        int stones = 10; // Stones to remove on the first turn
        boolean aliceTurn = true; // Alice starts

        while (n >= stones) {
            n -= stones; // Remove stones
            aliceTurn = !aliceTurn; // Switch turns
            stones--; // Decrease stones to remove next turn
        }

        return !aliceTurn; // If it is Alice's turn, she loses
    }
}