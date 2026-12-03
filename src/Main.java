import java.io.*;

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
    static boolean onFloor1 = true;   //no idea how to use this one without breaking the rules.
    static boolean onFloor2 = false;
    boolean motion = false;
    boolean activeRequest = false;
    boolean doorOpen = false;

    boolean CAR_FLOOR1 = false;
    boolean CAR_FLOOR2 = false;
    boolean CAR_FLOOR3 = false;

    boolean MOVE_DOWN_FAST = true;
    boolean MOVE_UP_FAST = true;

    //Hallway Call Buttons
    static void inHallway(String lineRead){

        String switchTest = lineRead;

        switch(switchTest) {
            case "FLOOR1_UP":
                // going to floor 2
                System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                System.out.println("!!! INPUT: CAR_FLOOR2");
                System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
                System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                onFloor1 = false;
                onFloor2 = true;  //Correct - but should be at floor sensor (temporary)
                break;
            case "FLOOR3_UP":
                // from 1 to 3
                if (onFloor1){
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!!! INPUT: CAR_FLOOR3");
                    System.out.println("!!! OUTPUT: MOVE_UP_FAST");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                    onFloor1 = false;
                }
                else {
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!!! INPUT: CAR_FLOOR3");
                    System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                }
                break;
            case "FLOOR2_UP":
                // from 1 to 2    or 2 to 3
                if (onFloor1){
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!!! INPUT: CAR_FLOOR2");
                    System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                    onFloor1 = false;
                }
                else {
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!!! INPUT: CAR_FLOOR3");
                    System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");

                }
                break;
            case "FLOOR1_DOWN":
                // from 2 to 1
                if (onFloor2){
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("INPUT: CAR_FLOOR1");
                    System.out.println("!!! OUTPUT: MOVE_DOWN_SLOW");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                    onFloor1 = false;
                }
                else {  //?or 3 to 1?-not yet
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!?! INPUT: CAR_FLOOR1");
                    System.out.println("!!! OUTPUT: MOVE_DOWN_FAST");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                    System.out.println(switchTest + " this is matched to Floor1_DOWN");

                }
                break;
            case "FLOOR2_DOWN":
                // from 2 to 1
                if (onFloor2){
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!!! INPUT: CAR_FLOOR1");
                    System.out.println("!!! OUTPUT: MOVE_DOWN_SLOW");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                    onFloor1 = false;
                }
                else {  //or 3 to 2
                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                    System.out.println("!!! INPUT: CAR_FLOOR2");
                    System.out.println("!!! OUTPUT: MOVE_DOWN_SLOW");
                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");

                }
                break;
            case "FLOOR3_DOWN":
                // from 3 to 1
                System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                System.out.println("!!! INPUT: CAR_FLOOR1");
                System.out.println("!!! OUTPUT: MOVE_DOWN_FAST");
                System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                break;
            default:
                // Nothing to see here...
        }

    }




    //Elevator Car Buttons  (INSIDE)
    static void inCar(String lineRead){

        String switchTest = lineRead;

        switch(switchTest) {
            case "CAR_FLOOR1":
                // from 2 to 1    or 3 to 1
                if (onFloor2){
                    System.out.println("&&& INPUT: CAR_FLOOR1");
                    System.out.println("&&& OUTPUT: MOVE_DOWN_SLOW");
                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
                    onFloor2 = false;   //temp - put on sensor
                }
                else {
                    System.out.println("&&& INPUT: CAR_FLOOR1");
                    System.out.println("&&& OUTPUT: MOVE_DOWN_FAST");
                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");

                }
                break;
            case "CAR_FLOOR2":
                // from 1 to 2
                if (onFloor1){
                    System.out.println("&&& INPUT: CAR_FLOOR2");
                    System.out.println("&&& OUTPUT: MOVE_UP_SLOW");
                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
                    onFloor1 = false;
                }
                else {  //3 to 2
                    System.out.println("&&& INPUT: CAR_FLOOR2");
                    System.out.println("&&& OUTPUT: MOVE_DOWN_SLOW");
                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
                    onFloor2 = true;  //Correct - but should be at floor sensor (temporary)
                }
                break;
            case "CAR_FLOOR3":
                // from 1 to 3    or 2 to 3
                if (onFloor1){
                    System.out.println("&&& INPUT: CAR_FLOOR3");
                    System.out.println("&&& OUTPUT: MOVE_UP_FAST");
                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
                    onFloor1 = false;
                }
                else {  // 2 to 3
                    System.out.println("&&& INPUT: CAR_FLOOR3");
                    System.out.println("&&& OUTPUT: MOVE_UP_SLOW");
                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
                    onFloor2 = false;  //Correct - but should be at floor sensor (temporary)
                }
                break;
            default:
                // Nothing to see here...
        }

    }









    void floor1_up(String x) {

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


    ////CAR_FLOOR1
     //       CAR_FLOOR2
   // CAR_FLOOR3

    //Elevator Car Buttons
    static void car_floor1(String line) {

        if (line.equals("CAR_FLOOR3")) {
            if (onFloor1){
                System.out.println("!!! OUTPUT: OPEN_DOOR\n");
                System.out.println("!!! INPUT: CAR_FLOOR3");
                System.out.println("!!! OUTPUT: MOVE_UP_FAST");
                System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
                onFloor1 = false;
            }
        }
        if (line == "INPUT: CAR_FLOOR2") {
            System.out.println("??INPUT: CAR_FLOOR2");
            System.out.println("??OUTPUT: MOVE_UP_SLOW");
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

        String outputCommands[] = {"INPUT: CAR_FLOOR2", "OUTPUT: MOVE_DOWN_SLOW", "OUTPUT: CLOSE_DOOR\n"};


        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Output.txt"))) {
            writer.write("Testing testing test...\n");
            writer.write("Testing testing too...\n");

            for (String item : outputCommands) {

                writer.write("\n" + item);

            }

            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("InputSample01.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                inCar(line);
                inHallway(line);
                //car_floor1(line);

                //System.out.println(line);
            }
            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}