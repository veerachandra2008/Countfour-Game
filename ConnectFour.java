import java.util.Scanner;
public class ConnectFour{
    public static void main(String[] args){
        char board[][]=new char[6][7];
        Scanner sc=new Scanner(System.in);
        int moves=0;
            char currentplayer='X';
        
        for (int i=0;i<6;i++){
            for(int j=0;j<7;j++){
                board[i][j]=' ';
            }
        }
      
      
    while(true){
        System.out.println("\n 0 1 2 3 4 5 6");

for (int i = 0; i < 6; i++) {
    for (int j = 0; j < 7; j++) {
        System.out.print("|");
        System.out.print(board[i][j]);
    }
    System.out.println("|");
}
       System.out.println("\nPlayer " + currentplayer + " Turn");
        System.out.println("Enter column number(0-6):");
        int choice=sc.nextInt();
    
       while(choice<0 || choice>6){
            System.out.println("Invalid column number please select column number between 0-6");
            choice=sc.nextInt();
        }
        boolean placed = false;
        for(int i=5;i>=0;i--){
            if(board[i][choice]==' '){
                board[i][choice]=currentplayer;
                moves++;
                placed = true;
                break;
            }
        }
        if (!placed) {
    System.out.println("Column is full!");
    continue;
}
       
        
        for (int i = 0; i < 6; i++) {
    for (int j = 0; j < 4; j++) {
        if (board[i][j] == currentplayer &&
            board[i][j + 1] == currentplayer &&
            board[i][j + 2] == currentplayer &&
            board[i][j + 3] == currentplayer) {

       System.out.println("Player " + currentplayer + " Wins!");
sc.close();
return;
        }
    }
}

// Vertical
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 7; j++) {
        if (board[i][j] == currentplayer &&
            board[i + 1][j] == currentplayer &&
            board[i + 2][j] == currentplayer &&
            board[i + 3][j] == currentplayer) {
System.out.println("Player " + currentplayer + " Wins!");
sc.close();
return;
        }
    }
}

// Diagonal ↘
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 4; j++) {
        if (board[i][j] == currentplayer &&
            board[i + 1][j + 1] == currentplayer &&
            board[i + 2][j + 2] == currentplayer &&
            board[i + 3][j + 3] == currentplayer) {
System.out.println("Player " + currentplayer + " Wins!");
sc.close();
return;
        }
    }
}

// Diagonal ↗
for (int i = 3; i < 6; i++) {
    for (int j = 0; j < 4; j++) {
        if (board[i][j] == currentplayer &&
            board[i - 1][j + 1] == currentplayer &&
            board[i - 2][j + 2] == currentplayer &&
            board[i - 3][j + 3] == currentplayer) {

        System.out.println("Player " + currentplayer + " Wins!");
sc.close();
return;
        }
    }
}
    
if (moves == 42) {
    System.out.println("Game Over! It's a draw.");

    break;
}
   
  
    
    if(currentplayer=='X'){
        currentplayer='O';
    }
    else{
        currentplayer='X';
    }

}
 sc.close();

    }

}




