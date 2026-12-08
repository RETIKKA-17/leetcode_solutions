
class Solution {
    public int passThePillow(int n, int time) {
        int moves = time % (2 * (n - 1));

        if (moves < n) {
            return moves + 1;
        } else {
            return 2 * n - moves - 1;
        }
    }
}
