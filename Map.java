public class Map{
	private int row;
	private int col;
	private int matrix[][];

	public Map(){
		this.row = 5;
		this.col = 5;
		this.matrix = new int[this.row][this.col];
		initialized();
	}

	private void initialized(){

		for(int i = 0; i < this.col; i++){
			for(int j = 0; j < this.row; j++){
				if(Math.random() < 0.5){
					this.matrix[i][j] = 0;
				}
				else{
					this.matrix[i][j] = 1;
				}
			}
		}
	}

	public void display(){
		for(int i = 0; i<this.row*4+3;i++){
			System.out.print("-");
		}
		System.out.println();
		//"||"
		for(int i =0; i<this.col;i++){
			System.out.print("|| ");
			//0000
			for(int j = 0; j<this.row;j++){
				System.out.print(matrix[i][j]);
				if(j<this.row-1){
					System.out.print(" | ");
				}
			}
			System.out.println(" ||");
			//—--- bottom
			for(int k = 0; k<this.row*4+3;k++){
				System.out.print("-");
			}
			System.out.println();
		}

		
	}

}