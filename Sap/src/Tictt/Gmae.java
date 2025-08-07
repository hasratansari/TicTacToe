package Tictt;

import java.util.Scanner;

class TicTacToe{
	
	static char[][]board;
	
	public TicTacToe() {
		
		board = new char[3][3];
		// 3 row 3 column
		initBoard();
		
	}
	void initBoard() {
		for(int i=0; i<board.length; i++) {
			
			for(int j=0; j<board[i].length; j++) {
				
				board[i][j]=' ';
				//for having spaces
				
			}
		}
	}
	
	static void dispBoard() 
	{
		
		System.out.println(".............");
		for(int i=0; i<board.length; i++) {
			System.out.println();
			
			System.out.print("| ");	
			
				for(int j=0; j<board[i].length; j++) 
				{
						
						
					System.out.print(board[i][j] + " | ");
					
				}
				
				System.out.println();
				System.out.println(".............");
			}
				
		}

	static void placeMark(int row, int col, char mark) {//for square bracket
		
		if(row>=0 && row<=2 && col>=0 && col<=2) { 
			
			board[row][col] = mark;
		}
		else {
			System.out.println("Invalidposition");
		}
		
	}
	
	static Boolean checkColWin() { // why giving static = without having to create object call this function(accessable)

		
		for(int j=0; j<=2; j++) {
			//check not empty character & character
			if(board[0][j]!=' ' && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
				
				return true;
				
			}
		}
		return false;
	}

	static boolean checkRowWin() {
		
		for(int i=0; i<=2; i++) {
			//check not empty character & character
			if(board[i][0]!=' ' && board[i][0] == board[i][1] && 
					
					board[i][1]==board[i][2]) {//checking row win
				
				return true;
			}
		}
		return false;
	}
	
	static boolean checkDiagonal() {
		
		if(board[0][0]!=' ' && board[0][0]==board[1][1] 
				
		&& board[1][1]== board[2][2] || board[0][0]!=' '&&
		board[0][0]==board[1][1] && board[1][1]== board[2][2] )
		{
			return true;
			
		}
		else {
			return false;
		}
	}
}

class humanplayer{
	
	String name;
	char mark;
	
	humanplayer(String name, char mark){
		
		this.name=name;
		this.mark=mark;
		
		
		
	}
	
	void makeMove() {
		int row;
		int col;
		Scanner scan=new Scanner(System.in);
		do{//first giving move then checking condition correct
			System.out.println("Enter the row and col");//giving chance to player up to right move(valid move)
			row=scan.nextInt();
			col=scan.nextInt();
		}while(!isValidMove(row, col));
		
		TicTacToe.placeMark(row, col, mark);//is valid coordinate place mark on board
		
		
	}
	
	Boolean isValidMove(int row,int col){
		
		if(row>=0 && row<=2 &&  col>=0 && col<=2) {
			
			if(TicTacToe.board[row][col]==' ') {//checking row&col is empty
				
				return true;
			}
		}
		return false;
	}

}
public class Gmae {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		TicTacToe t=new TicTacToe();
		//t.dispBoard();
		//t.placeMark(0, 0, 'x');//row,col,char;
		//t.placeMark(0, 1, 'x');//row,col,char;
		//t.placeMark(0, 2, 'x');//row,col,char;
		
		
		//t.dispBoard();
		//System.out.println(t.checkDiagonal()); // it give who win in (true/false)in column wise
		//System.out.println(t.checkRowWin());
		//System.out.println(t.checkColWin());
		humanplayer p1=new humanplayer("SHAMS",'x');
		humanplayer p2=new humanplayer("YASEEN",'o');
		
		humanplayer cp;//seeing which player currently playing p1=x
		cp=p1;
		
		while( true ) {//infinte loop for giving multiple chance
			System.out.println(cp.name+" turn");//cp accessing name(shams)
			cp.makeMove();//take the row and col and checking weather is valid move
			
			TicTacToe.dispBoard();
			if(TicTacToe.checkColWin()|| TicTacToe.checkRowWin()||//checkColWin,checkRowWin,checkDiagonal=without creating object directly access using class anme
				TicTacToe.checkDiagonal()){
				System.out.println(cp.name+" has won");            //static method can called using  class name
				break;//stoping
			}
			else 
			{
				if(cp == p1) {//cp starting player 1
					
					cp = p2; // cp starting player p2
				}
				else
				{
					cp=p1;//if cp is!=p1, cp is p2, so reverse(exchaning the terms)
				}
			}
			
		}//it stop when player win
	}

}
