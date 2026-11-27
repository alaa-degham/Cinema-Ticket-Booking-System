import java.util.Scanner;
public class cinemaTicket {
    public static  void menu(){

    System.out.println("1- Display seats");
    System.out.println("2- Book seats");
    System.out.println("3-cancel Booking");
    System.out.println("4- show all movies");
    System.out.println("5- show number of available and booked seats");
    System.out.println("0-exit");
    }
    public static void displaySeats(char[][]seats){
    System.out.println("the cinema seats are");
    for(int i=0 ; i< seats.length ;i++) {
        for (int j = 0; j < seats[0].length; j++) {
            System.out.print(seats[i][j] + " ");
        }
        System.out.println();
    }
    }
    public static void bookSeats(char[][]seats) {
    System.out.println("enter seat number");
    Scanner scan = new Scanner(System.in);
    int row = scan.nextInt(), col = scan.nextInt();
    if (row < 1 || row > seats.length || col < 1 || col > seats[0].length) {
        System.out.println("invalid seat ");
    }
    if (seats[row - 1][col - 1] == 'x') {
        System.out.println("seat is already booked");
    } else {
        seats[row - 1][col - 1] = 'x';
        System.out.println("seat at row" + row + "colum" + col);
        displaySeats(seats);

    }
    }
    public static void cancelBooking(char[][]seats) {
    System.out.println(" enter the seat that you need to cancel");
    Scanner scan = new Scanner(System.in);
    int row = scan.nextInt(), col = scan.nextInt();
    if (row < 1 || row > seats.length || col < 1 || col > seats[0].length) {
        System.out.println("invalid seat ");
    }

    if (seats[row - 1][col - 1] == 'x') {
        seats[row - 1][col - 1] = 'o';
        System.out.println("booking canceled successfully");
    } else {
        System.out.println("the seat is already available");

    }
    }
    public static void showAllMovies(String[]moviesNames){
        System.out.println(" the all movies");
        for(int i=0 ;i<moviesNames.length ;i++){
            System.out.print((i+1)+" "+moviesNames[i]+" ");
        }
    }
    public static void showCount(char[][]seats){
        int available=0;
        int booked=0;
        for(int i=0 ;i< seats.length ;i++){
            for(int j=0 ;j<seats[0].length ;j++){
                if(seats[i][j]=='o'){
                    available++;
                }
                else{
                    booked++;
                }

            }
        }
        System.out.println("available seats"+ available);
        System.out.println("booked seats"+booked);
    }



    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("please enter the row col ");
        int row = scan.nextInt(),col= scan.nextInt();
        char[][] seats=new char[row][col];
        System.out.println("please enter the number of movies");
        int n= scan.nextInt();
        System.out.println("please enter the movies");
        String[]moviesNames=new String[n];
        for(int i=0 ;i<n ;i++){
            moviesNames[i]=scan.nextLine();
        }

        for(int i=0;i<5;i++) {
            for (int j = 0; j < 6; j++) {
                seats[i][j] = 'o';
            }

        }
        int choice;
        boolean True;
        do {
                menu();
            System.out.println("please enter your choice");
                choice = scan.nextInt();
                switch (choice) {
                    case 1:
                    {
                        displaySeats(seats);
                        break;

                    }
                    case 2:
                    {
                        bookSeats(seats) ;
                        break;
                    }
                    case 3: {
                        cancelBooking(seats);
                        break;
                    }
                    case 4:
                    {
                        showAllMovies(moviesNames);
                        break;
                    }
                    case 5:
                    {
                        showCount(seats);
                        break;
                    }
                    case 0:
                    {
                        System.out.println("thank you");
                        break;
                    }
                    default:
                        System.out.println("invalid num");


                    }


        }while(choice !=0);
        scan.close();
}


}
