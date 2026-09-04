package com.anas.eightpuzzle;

import java.util.*;

public class EightPuzzleSolver {

    //function to print a 3x3 matrix
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix){
            for (int element : row){
                System.out.print((element == 0 ? " " : (char) ('a' + element - 1)) + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    //function to check if two matrices are the same
    private static boolean isSame(int[][] a, int[][] b) {
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (a[i][j] != b[i][j]){
                    return false;
                }
            }
        }
        return true;
    }

    //function to copy a matrix
    private static int[][] copyMatrix(int[][] matrix){
        int[][] newMatrix = new int[3][3];
        for (int i = 0; i < 3; i++){
            System.arraycopy(matrix[i], 0, newMatrix[i], 0, 3);
        }
        return newMatrix;
    }

    //function to find the position of the blank tile
    private static int[] findZero(int[][] matrix){
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; j++){
                if (matrix[i][j] == 0){
                    return new int[]{i, j};
                }
            }
        }
        return null; //returns null if the puzzle isn't valid
    }

    //function to swap two elements in the matrix
    private static void swap(int[][] matrix, int x1, int y1, int x2, int y2) {
        int temp = matrix[x1][y1];
        matrix[x1][y1] = matrix[x2][y2];
        matrix[x2][y2] = temp;
    }

    //created an iterative dfs function to explore all possible states using a stack
    private static void dfsIterative(int[][] initialState, Set<String> visited, int[] stateCount) {
        Stack<int[][]> stack = new Stack<>(); //used stack to simulate the dfs iteratively
        stack.push(initialState);

        //add initial state to visited set
        String initialStateKey = Arrays.deepToString(initialState);
        visited.add(initialStateKey);
        stateCount[0]++;

        //print initial state
        System.out.println("Initial State:");
        printMatrix(initialState);

        while (!stack.isEmpty()) {
            int[][] currentState = stack.pop();
            int[] zeroPos = findZero(currentState); //find position of the blank tile
            int zeroX = zeroPos[0], zeroY = zeroPos[1];

            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}}; //define possible moves (up, down, left, right)

            for (int[] dir : directions) {
                int newX = zeroX + dir[0], newY = zeroY + dir[1];

                //check if the move is within the bounds
                if (newX >= 0 && newX < 3 && newY >= 0 && newY < 3){
                    int[][] newState = copyMatrix(currentState); //created a new state by swapping the blank with the adjacent tile
                    swap(newState, zeroX, zeroY, newX, newY);

                    String newStateKey = Arrays.deepToString(newState);//generate a key for the new state and explore it if its not already visited
                    if (!visited.contains(newStateKey)) {
                        visited.add(newStateKey);
                        stateCount[0]++; // increment count for each new state

                        System.out.println("New State:"); // print the new state
                        printMatrix(newState);

                        stack.push(newState);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        // initial state s1
        int[][] initialStateS1 = {
                {1, 2, 3},
                {4, 5, 6},
                {0, 7, 8}
        };

        // initial state s2
        int[][] initialStateS2 = {
                {8, 5, 2},
                {7, 1, 3},
                {4, 0, 6}
        };

        // set to keep track of visited states for s1
        Set<String> visitedS1 = new HashSet<>();
        int[] stateCountS1 = new int[1];  // to count the number of different states for s1

        // set to keep track of visited states for s2
        Set<String> visitedS2 = new HashSet<>();
        int[] stateCountS2 = new int[1];  // to count the number of different states for s2

        // start dfs for s1
        System.out.println("Exploring all possible states from Initial State S1...\n");
        dfsIterative(initialStateS1, visitedS1, stateCountS1);
        System.out.println("Total number of different states for S1: " + stateCountS1[0]);

        // start dfs for s2
        System.out.println("\nExploring all possible states from Initial State S2...\n");
        dfsIterative(initialStateS2, visitedS2, stateCountS2);
        System.out.println("Total number of different states for S2: " + stateCountS2[0]);

        // find the common states between s1 and s2
        Set<String> commonStates = new HashSet<>(visitedS1);
        commonStates.retainAll(visitedS2);  //keep only the elements present in both sets

        // print the common states
        System.out.println("\nCommon States between S1 and S2:");
        for (String stateKey : commonStates) {
            int[][] state = stringToMatrix(stateKey);
            printMatrix(state);
        }

        System.out.println("Total number of common states: " + commonStates.size()); // print the count of common states
    }

    //function to convert a string representation of a matrix back to a matrix
    private static int[][] stringToMatrix(String matrixString) {
        String[] rows = matrixString.replace("[[", "").replace("]]", "").split("], ");
        int[][] matrix = new int[3][3];
        for (int i = 0; i < 3; i++) {
            String[] elements = rows[i].replace("[", "").replace("]", "").split(", ");
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = Integer.parseInt(elements[j]);
            }
        }
        return matrix;
    }
}
