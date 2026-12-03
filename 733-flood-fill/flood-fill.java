class Solution {
    public int[][] floodFill(int[][] image, int sr,
                             int sc, int color) {

        int oldColor = image[sr][sc];

        if (oldColor == color) {
            return image;
        }

        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[]{sr, sc});
        image[sr][sc] = color;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            for (int i = 0; i < 4; i++) {

                int r = curr[0] + dr[i];
                int c = curr[1] + dc[i];

                if (r >= 0 && c >= 0 &&
                    r < image.length &&
                    c < image[0].length &&
                    image[r][c] == oldColor) {

                    image[r][c] = color;
                    q.offer(new int[]{r, c});
                }
            }
        }

        return image;
    }
}