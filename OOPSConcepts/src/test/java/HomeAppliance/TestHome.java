package HomeAppliance;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestHome {
    public static void main(String[] args) {

        Scanner fanSwitch =new Scanner(System.in);
        Scanner lightSwitch =new Scanner(System.in);
        Scanner TVSwitch =new Scanner(System.in);
        Scanner Laptop =new Scanner(System.in);

        Scanner switchBoardFlag =new Scanner(System.in);

        System.out.println("::::::      WELCOME TO SMART HOME        ::::::");
        System.out.println(":::::: Please Turn On/Off the Applliance ::::::");

        do {
            Map<String,Boolean> switchBoard = new HashMap<String, Boolean>();

            System.out.println("Do you want to turn on Fan. y/n?");
            if (fanSwitch.nextLine().equalsIgnoreCase("y"))
                switchBoard.put("Fan", true);
            else switchBoard.put("Fan", false);

            System.out.println("Do you want to turn on Light. y/n?");
            if (lightSwitch.nextLine().equalsIgnoreCase("y"))
                switchBoard.put("Light", true);
            else switchBoard.put("Light", false);

            System.out.println("Do you want to turn on TV. y/n?");
            if (TVSwitch.nextLine().equalsIgnoreCase("y"))
                switchBoard.put("TV", true);
            else switchBoard.put("TV", false);

            System.out.println("Do you want to turn on Laptop. y/n?");
            if (Laptop.nextLine().equalsIgnoreCase("y"))
                switchBoard.put("Laptop", true);
            else switchBoard.put("Laptop", false);

            SwitchBoard currentSwitchBoard = new SwitchBoard(switchBoard);

            Float power =currentSwitchBoard.calculateCurrentPower();

            System.out.println("Your Current Power Consumption is : "+power);

            System.out.println("Do you want to use Switch again. y/n??");

        }while(switchBoardFlag.nextLine().equalsIgnoreCase("y"));

    }
}
