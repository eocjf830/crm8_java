package chap05.p24;

public class NonSquareMatrix {

	public static void main(String[] args) {
		int[][] ia = new int[][] {{1,2},{3,4,5,6},{7,8,9}};
		
		for (int i = 0; i < ia.length; i++) {
			System.out.printf("***%d*** \n",i);
			for (int j = 0; j < ia[i].length; j++) {
				System.out.printf("ia[%d][%d] = %d  \n", i, j, ia[i][j]);
			}
			System.out.println();
		}
	}
	}

