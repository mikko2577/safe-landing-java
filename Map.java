public class Map{
	private int row;
	private int col;
	private int matrix[][];
	private int anylsis[][];

	public Map(){
		initialized();
		setAnylsis();
	}
	//asign one to random cells, otherwise 0
	private void initialized(){
		this.row = 5;
		this.col = 5;
		this.matrix = new int[this.row][this.col];
		this.anylsis = new int[this.row][this.col];
		for(int i = 0; i < this.col; i++){
			for(int j = 0; j < this.row; j++){
				//build a float from 0-1
				if(Math.random() < 0.5){
					this.matrix[i][j] = 0;
				}
				else{
					this.matrix[i][j] = 1;
				}
			}
		}
	}
	//given variable for table, show customer table
	public void display(){
		for(int i = 0; i < this.row * 4 + 3; i ++){
			System.out.print("-");
		}
		System.out.println();
		//"||"
		for(int i = 0; i < this.col; i ++){
			System.out.print("|| ");
			//0000
			for(int j = 0; j < this.row; j ++){
				System.out.print(matrix[i][j]);
				if(j < this.row - 1){
					System.out.print(" | ");
				}
			}
			System.out.println(" ||");
			//—--- bottom
			for(int k = 0; k < this.row * 4 + 3 ; k ++){
				System.out.print("-");
			}
			System.out.println();
		}	
	}
	private void setAnylsis(){
		for(int i = 0; i < this.col; i ++){
			this.anylsis[0][i] = this.matrix[0][i];
		}
		for(int i = 0; i < this.row; i ++){
			this.anylsis[i][0] = this.matrix[i][0];
		}
		for(int i = 1; i < this.row; i ++){
			for(int j = 1; j < this.col; j++){
				if(matrix [i][j] == 1){
					anylsis[i][j] = 1 + Math.min(matrix[i-1][j-1], Math.min(matrix[i-1][j], matrix[i][j-1]));
				}
			}
		}
	}
	public void showAnylsis(){
		for(int i = 0; i < this.row; i++){
			for(int j = 0; j < this.col; j ++){
				System.out.print(anylsis[i][j]);
			}
			System.out.println();
		}
	}

}