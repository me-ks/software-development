import java.util.Random;

public class MatrixHandler {
    private char[][] matrix;
    private int rows;
    private int cols;
    private int countZeros = 0;
    private int countOnes = 0;

    public MatrixHandler(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.matrix = new char[rows][cols];
    }

    public void generateMatrix() {
        Random random = new Random();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int num = random.nextInt(2);
                if (num == 0) {
                    matrix[i][j] = '0';
                    countZeros++;
                } else {
                    matrix[i][j] = '1';
                    countOnes++;
                }
            }
        }
    }

    public void transformMatrix() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == '0') {
                    matrix[i][j] = 'a';
                }
            }
        }
    }

    public String getMatrixString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sb.append(matrix[i][j]).append("  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public int getCountZeros() { 
        return countZeros; 
    }
    
    public int getCountOnes() { 
        return countOnes; 
    }
}