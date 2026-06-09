package Practise;

public class largestRectangleAreaHistograph {

    public int largestRectangleArea(int[] heights) {

        int n = heights.length;
        int maxArea = 0;

        // Traverse all possible starting points
        for (int i = 0; i < n; i++) {

            int minHeight = heights[i];

            // Extend the window
            for (int j = i; j < n; j++) {

                // Find minimum height in current window
                minHeight = Math.min(minHeight, heights[j]);

                // Width of rectangle
                int width = j - i + 1;

                // Area calculation
                int area = minHeight * width;

                // Update maximum area
                maxArea = Math.max(maxArea, area);
            }
        }

        return maxArea;
    }

    // Main method
    public static void main(String[] args) {

        // Correct object creation
        largestRectangleAreaHistograph obj =
                new largestRectangleAreaHistograph();

        int[] heights = {2, 1, 5, 6, 2, 3};

        int result = obj.largestRectangleArea(heights);

        System.out.println("Largest Rectangle Area = " + result);
    }
}