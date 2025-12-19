package p2;

public class P2_main {
	public static int[][] grid = new int[3][3];

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		grid[0][1] = -1;
		grid[1][2] = -1;
		grid[2][2] = -1;
		
		calculateNumbers(); 
		
		printGrid(); 
	}
	
	public static int countAdjacentMines(int row, int col) {
		int count = 0; 
		
		for (int i = row - 1; i <= row + 1; i++) {
			for (int j = col - 1; j <= col + 1; j++) {
				if (i >= 0 && i < 3 && j >= 0 && j < 3) {
					if (!(i == row && j == col)) {
						if (grid[i][j] == -1) {
							count++;
						}
					}
				}
			}
		}
		
		return count;
	}
	
	public static void calculateNumbers() {
		for (int i = 0; i < 3; i ++) {
			for (int j = 0; j < 3; j++) {
				if (grid[i][j] == 0) {
					grid [i][j] = countAdjacentMines(i, j);
				}
			}
		}
	}
	
	public static void printGrid() {
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(grid[i][j]); 
				if (j < 2) {
					System.out.print(" "); 
				}
			}
			System.out.println();
		}
	}

}
