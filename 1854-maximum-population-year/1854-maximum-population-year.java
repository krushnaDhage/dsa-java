class Solution {
    public int maximumPopulation(int[][] logs) {

        int[] diff = new int[2051];

        for (int[] log : logs) {
            diff[log[0]]++;
            diff[log[1]]--;
        }

        int population = 0;
        int maxPopulation = 0;
        int result = 1950;

        for (int year = 1950; year <= 2050; year++) {

            population += diff[year];

            if (population > maxPopulation) {
                maxPopulation = population;
                result = year;
            }
        }

        return result;
    }
}