public class Menu {

    public static void main(String[] args) {
        
        int choice = 2;

        switch(choice){

            case 1:
                System.out.println("Deposit");
                break;

                case 2:
                    System.out.println("Withdraw");
                    break;

                    case 3:
                        System.out.println("Balance");
                        break;

                        default:
                            System.out.println("Invalid Choice");
        }
    }
    
}
