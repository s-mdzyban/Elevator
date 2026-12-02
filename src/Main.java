//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


/*
Each test case begins with the elevator in the following state:

Current Floor: 1
Door: Open
Motion: Stopped
Active Request: None

************************************************************
While your code will use variable(s) to keep track of what state it is in,
it must not use common variables like a variable that tracks what floor the elevator is currently on.
************************************************************

*/
//STATES//
boolean onFloor1 = true;   //no idea how to use this one without breaking the rules.
boolean motion = false;
boolean activeRequet = false;
boolean doorOpen = false;

    //Hallway Call Buttons
    void floor1_up() {




    }

    //Floor Sensors
    void floor2_up() {}

    void floor2_down() {}

    void floor3_down() {}



    //Elevator Car Buttons
    void car_floor1() {


        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");
    }

    void car_floor2() {


        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");
    }

    void car_floor3() {


        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");

    }


    //Midpoint Sensors

    void BETWEEN_1_2() {}

    void BETWEEN_2_3() {}










    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }
}