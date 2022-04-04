package Leetcode.ArrayProblems;

public class WateringPlantsII {
    public int minimumRefill(int[] plant, int capacityA, int capacityB) {
        int lengthOfLine = plant.length;
        int refill = 0;
        int a = capacityA, b = capacityB;
        int i = 0, j = lengthOfLine - 1;
        while (i <= j) {
            if (i == j) {
                if (Math.max(a, b) < plant[i]) {
                    refill++;
                    break;
                }
            } else {
                if (a < plant[i]) {
                    a = capacityA;
                    refill++;
                }
                a -= plant[i];
                if (b < plant[j]) {
                    b = capacityB;
                    refill++;
                }
                b -= plant[j];
            }
            i++;
            j--;
        }
        return refill;
    }

    public boolean func(int mat[][],int target[][]) {
        int matLength = mat.length;
        int totalElements = matLength * matLength;
        int rotation1 = 0;
        int rotation2 = 0;
        int rotation3 = 0;
        int rotation4 = 0;
        for (
                int i = 0;
                i < matLength; i++) {
            for (int j = 0; j < matLength; j++) {

                //90 degree

                if (mat[i][j] == target[j][matLength - i - 1]) {
                    rotation1 = rotation1 + 1;
                }

                //180 degree

                if (mat[i][j] == target[matLength - i - 1][matLength - j - 1]) {
                    rotation2 = rotation2 + 1;
                }

                //270 degree

                if (mat[i][j] == target[matLength - j - 1][i]) {
                    rotation3 = rotation3 + 1;
                }

                //360 degree when target is already equals to given matrix

                if (mat[i][j] == target[i][j]) {
                    rotation4 = rotation4 + 1;
                }

            }

        }

        ///checking if any of the rotation makes our matrix equals to the target

        if (rotation1 == totalElements || rotation2 == totalElements || rotation3 == totalElements || rotation4 == totalElements) {
            return true;
        } else {
            return false;
        }
    }
}
