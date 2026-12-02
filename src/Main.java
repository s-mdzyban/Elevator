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
boolean activeRequest = false;
boolean doorOpen = false;

boolean CAR_FLOOR1 = false;
boolean CAR_FLOOR2 = false;
boolean CAR_FLOOR3 = false;

boolean MOVE_DOWN_FAST = true;
boolean MOVE_UP_FAST = true;

    //Hallway Call Buttons
    void floor1_up() {

        //The journey begins...open the door.
        System.out.println("OUTPUT: OPEN_DOOR\n");

        if (CAR_FLOOR3) {
            System.out.println("INPUT: CAR_FLOOR3");
            System.out.println("OUTPUT: MOVE_UP_FAST");
        }
        if (CAR_FLOOR2) {
            System.out.println("INPUT: CAR_FLOOR2");
            System.out.println("OUTPUT: MOVE_UP_SLOW");
        }

        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");

    }

    //Floor Sensors
    void floor2_up() {

        //The journey begins...open the door.
        System.out.println("OUTPUT: OPEN_DOOR\n");

        if (CAR_FLOOR3) {
            System.out.println("INPUT: CAR_FLOOR3");
            System.out.println("OUTPUT: MOVE_UP_SLOW");
        }

        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");


    }

    void floor2_down() {

        //The journey begins...open the door.
        System.out.println("OUTPUT: OPEN_DOOR\n");

        if (CAR_FLOOR1) {
            System.out.println("INPUT: CAR_FLOOR1");
            System.out.println("OUTPUT: MOVE_DOWN_SLOW");
        }

        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");

    }

    void floor3_down() {

        //The journey begins...open the door.
        System.out.println("OUTPUT: OPEN_DOOR\n");

        if (CAR_FLOOR1) {
            System.out.println("INPUT: CAR_FLOOR1");
            System.out.println("OUTPUT: MOVE_DOWN_FAST");
        }
        if (CAR_FLOOR2) {
            System.out.println("INPUT: CAR_FLOOR2");
            System.out.println("OUTPUT: MOVE_DOWN_SLOW");
        }

        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");



    }



    //Elevator Car Buttons
    void car_floor1() {

        if (CAR_FLOOR3) {
            System.out.println("INPUT: CAR_FLOOR3");
            System.out.println("OUTPUT: MOVE_UP_FAST");
        }
        if (CAR_FLOOR2) {
            System.out.println("INPUT: CAR_FLOOR2");
            System.out.println("OUTPUT: MOVE_UP_SLOW");
        }

        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");
    }

    void car_floor2() {

        if (CAR_FLOOR3) {
            System.out.println("INPUT: CAR_FLOOR3");
            System.out.println("OUTPUT: MOVE_UP_SLOW");
        }
        if (CAR_FLOOR1) {
            System.out.println("INPUT: CAR_FLOOR1");
            System.out.println("OUTPUT: MOVE_UP_SLOW");
        }
        //output CLOSE_DOOR
        System.out.println("CLOSE_DOOR\n");
    }

    void car_floor3() {

        if (CAR_FLOOR2) {
            System.out.println("INPUT: CAR_FLOOR2");
            System.out.println("OUTPUT: MOVE_DOWN_SLOW");
        }
        if (CAR_FLOOR1) {
            System.out.println("INPUT: CAR_FLOOR1");
            System.out.println("OUTPUT: MOVE_DOWN_FAST");
        }
        //output CLOSE_DOOR
        System.out.println("OUTPUT: CLOSE_DOOR\n");

    }


    //Midpoint Sensors

    void BETWEEN_1_2() {

        if (MOVE_DOWN_FAST) {
            System.out.println("INPUT: BETWEEN_1_2");
            System.out.println("OUTPUT: MOVE_DOWN_SLOW");
            MOVE_DOWN_FAST = false;
        }

    }

    void BETWEEN_2_3() {

        if (MOVE_UP_FAST) {
            System.out.println("INPUT: BETWEEN_2_3");
            System.out.println("OUTPUT: MOVE_UP_SLOW");
            MOVE_UP_FAST = false;
        }

    }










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