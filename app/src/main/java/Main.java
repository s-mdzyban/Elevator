import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public Main() throws IOException {
    }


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


    enum Status {
        AT_FLOOR1,
        AT_FLOOR2,
        AT_FLOOR3,
        MOVE_UP_FAST,
        MOVE_UP_SLOW,
        MOVE_DOWN_FAST,
        MOVE_DOWN_SLOW
    }


    static Status currentStatus = Status.AT_FLOOR1;

    static BufferedWriter writer;

    static {
        try {
            writer = new BufferedWriter(new FileWriter("Output.txt"));
            writer.write("ztest\n");

            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

/////////////////////////////////////////////////////
//////////AT FLOOR STATUS FUNCTIONS//////////////////
/////////////////////////////////////////////////////


    static void AT_FLOOR1() {
        switch(currentStatus) {
            case Status.MOVE_DOWN_SLOW:
                // Arrive at 1 - FROM 2 or 3-Post Sensor
                currentStatus = Status.AT_FLOOR1;
                System.out.println("OUTPUT: STOP\n");
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: STOP\n");
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                  //  writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.MOVE_DOWN_FAST:
                // Arrive at 1
                currentStatus = Status.AT_FLOOR1;
                System.out.println("OUTPUT: STOP?\n");
                System.out.println("OUTPUT: OPEN_DOOR?\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: STOP?\n");
                    writer.write("zOUTPUT: OPEN_DOOR?\n");
                  //  writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }

    }




    static void AT_FLOOR2() {
        switch(currentStatus) {
            case Status.MOVE_DOWN_SLOW:
                // Arrive at 2 - FROM 3
                currentStatus = Status.AT_FLOOR2;
                System.out.println("OUTPUT: STOP\n");
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: STOP\n");
                    writer.write("zOUTPUT: OPEN_DOOR\n");
              //      writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.MOVE_UP_SLOW:
                // Arrive at 2 - FROM 1
                currentStatus = Status.AT_FLOOR2;
                System.out.println("OUTPUT: STOP\n");
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: STOP\n");
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                  //  writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
        }

    }



static void AT_FLOOR3() {
    switch(currentStatus) {
        case Status.MOVE_UP_SLOW:
            // Arrive at 3
            currentStatus = Status.AT_FLOOR3;
            System.out.println("OUTPUT: STOP\n");
            System.out.println("OUTPUT: OPEN_DOOR\n");

            //Writing to File
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt", true));
                writer.write("zOUTPUT: STOP\n");
                writer.write("zOUTPUT: OPEN_DOOR\n");
                writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            break;
        case Status.MOVE_DOWN_FAST:
            // Go to 1
            //currentStatus = Status.AT_FLOOR3;
            System.out.println("OUTPUT: MOVE_DOWN_FAST???\n");
            System.out.println("OUTPUT: CLOSE_DOOR???\n");

            //Write Output to file
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt"));
                writer.write("zMOVE_DOWN_FAST???\n");
                writer.write("zOUTPUT: CLOSE_DOOR???\n");
                //writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            break;
    }

}


////////////////////////////////////////////////END//
//////////END AT FLOOR STATUS FUNCTIONS//////////////
//END////////////////////////////////////////////////





///////////Midpoint Sensors///////////

    static void BETWEEN_1_2() {

        if (currentStatus == Status.MOVE_DOWN_FAST) {
                currentStatus = Status.MOVE_DOWN_SLOW;
                System.out.println("INPUT: BETWEEN_1_2");
                System.out.println("OUTPUT: MOVE_DOWN_SLOW");
                System.out.println("OUTPUT: TO_FLOOR1");

            //Write Output to file
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt"));
                writer.write("zINPUT: BETWEEN_1_2");
                writer.write("zOUTPUT: MOVE_DOWN_SLOW");
                writer.write("zOUTPUT: TO_FLOOR1");
                //writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

        }
    }

    static void BETWEEN_2_3() {

        //writing to screen
        if (currentStatus == Status.MOVE_UP_FAST) {
            currentStatus = Status.MOVE_UP_SLOW;
            System.out.println("INPUT: BETWEEN_2_3");
            System.out.println("OUTPUT: MOVE_UP_SLOW");

            //Writing to File
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zINPUT: BETWEEN_2_3\n");
                    writer.write("zOUTPUT: MOVE_UP_SLOW\n");
                    writer.write("zOUTPUT: TO_FLOOR3\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

            }
        }


///////////END Midpoint Sensors///////////





/////////////////////////////////////////////////////
/////////////INSIDE ELEVATOR CAR/////////////////////
/////////////////////////////////////////////////////

    static void CAR_FLOOR1(){
        switch(currentStatus) {
            case Status.AT_FLOOR1:
                // In car at 1 -> pressed 1
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                 //   writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // In car at 2 -> pressed 1
                currentStatus = Status.MOVE_DOWN_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR\n");
                System.out.println("OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR");
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            case Status.AT_FLOOR3:
                // In car at 3 -> pressed 1
                currentStatus = Status.MOVE_DOWN_FAST;
                System.out.println("OUTPUT: CLOSE_DOOR\n");
                System.out.println("OUTPUT: MOVE_DOWN_FAST\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR");
                    writer.write("zOUTPUT: MOVE_DOWN_FAST");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }

    static void CAR_FLOOR2() {
        switch (currentStatus) {
            case Status.AT_FLOOR1:
                // In car at 1 -> pressed 2
                currentStatus = Status.MOVE_UP_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR\n");
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR");
                    writer.write("zOUTPUT: MOVE_UP_SLOW");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // In car at 2 -> pressed 2
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }


                break;
            case Status.AT_FLOOR3:
                // In car at 3 -> pressed 2
                currentStatus = Status.MOVE_DOWN_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR\n");
                System.out.println("OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR");
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }


    static void CAR_FLOOR3() {
        switch (currentStatus) {
            case Status.AT_FLOOR1:
                // In car at 1 -> pressed 3
                currentStatus = Status.MOVE_UP_FAST;
                System.out.println("OUTPUT: CLOSE_DOOR\n");
                System.out.println("OUTPUT: MOVE_UP_FAST\n");
                //System.out.println(currentStatus);  //testing change of move speed

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR");
                    writer.write("zOUTPUT: MOVE_UP_FAST");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                currentStatus = Status.MOVE_UP_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR\n");
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR");
                    writer.write("zOUTPUT: MOVE_UP_SLOW");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                System.out.println("OUTPUT: OPEN_DOOR\n");

                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }



                break;
        }
    }


///END///////////////////////////////////////////////
//////////////END INSIDE ELEVATOR CAR////////////////
///////////////////////////////////////////////END///



/////////////////////////////////////////////////////
/////////////HALLWAY CALL BUTTONS////////////////////
/////////////////////////////////////////////////////



    ////////UP BUTTONS////////

    static void FLOOR1_UP(){
        switch(currentStatus) {
            case Status.AT_FLOOR1:
                // @ Hall at 1 -> pressed UP - CAR @ 1
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 1 -> pressed UP - CAR @ 2
                System.out.println("OUTPUT: MOVE_DOWN_SLOW\n");   //change status?

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW");
                  //  writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 1  -> pressed UP - CAR @ 3
                System.out.println("OUTPUT: MOVE_UP_FAST\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_UP_FAST");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }


    static void FLOOR2_UP(){
        switch(currentStatus) {
            case Status.AT_FLOOR1:
                // @ Hall at 2 -> pressed UP - CAR @ 1
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_UP_SLOW");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 2 -> pressed UP - CAR @ 2
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 2  -> pressed UP - CAR @ 3
                System.out.println("OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }


    //NOTE: Can't go UP from FLOOR3


    ////////DOWN BUTTONS////////


    //NOTE: Can't go down from FLOOR1

    static void FLOOR2_DOWN(){
        switch(currentStatus) {
            case Status.AT_FLOOR1:
                // @ Hall at 2 -> pressed DOWN - CAR @ 1
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_UP_SLOW");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 2 -> pressed DOWN - CAR @ 2
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 2  -> pressed DOWN - CAR @ 3
                System.out.println("OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }


    static void FLOOR3_DOWN(){
        switch(currentStatus) {
            case Status.AT_FLOOR1:
                // @ Hall at 3 -> pressed DOWN - CAR @ 1
                System.out.println("OUTPUT: MOVE_UP_FAST\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_UP_FAST");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 3 -> pressed DOWN - CAR @ 2
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: MOVE_UP_SLOW");
                   // writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 3  -> pressed DOWN - CAR @ 3
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR");
                    //writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }



//END////////////////////////////////////////////////
///////////END HALLWAY CALL BUTTONS//////////////////
////////////////////////////////////////////////END//



//    static boolean onFloor1 = true;   //no idea how to use this one without breaking the rules.
//    static boolean onFloor2 = false;
//    boolean motion = false;
//    boolean activeRequest = false;
//    boolean doorOpen = false;
//
//    boolean CAR_FLOOR1 = false;
//    boolean CAR_FLOOR2 = false;
//    boolean CAR_FLOOR3 = false;
//
//    static boolean MOVE_DOWN_FAST = true;
//    static boolean MOVE_UP_FAST = true;

    //Hallway Call Buttons
//    static void inHallway(String lineRead){
//
//        String switchTest = lineRead;
//
//        switch(switchTest) {
//            case "FLOOR1_UP":
//                // going to floor 2
//                System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                System.out.println("!!! INPUT: CAR_FLOOR2");
//                System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
//                System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                onFloor1 = false;
//                onFloor2 = true;  //Correct - but should be at floor sensor (temporary)
//                MOVE_UP_FAST = false;
//                break;
//            case "FLOOR3_UP":
//                // from 1 to 3
//                if (onFloor1){
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!!! INPUT: CAR_FLOOR3");
//                    System.out.println("!!! OUTPUT: MOVE_UP_FAST");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    MOVE_UP_FAST = true;
//                    onFloor1 = false;
//                }
//                else {
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!!! INPUT: CAR_FLOOR3");
//                    System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    MOVE_UP_FAST = false;
//                }
//                break;
//            case "FLOOR2_UP":
//                // from 1 to 2    or 2 to 3
//                if (onFloor1){
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!!! INPUT: CAR_FLOOR2");
//                    System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    MOVE_UP_FAST = false;
//                    onFloor1 = false;
//                }
//                else {
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!!! INPUT: CAR_FLOOR3");
//                    System.out.println("!!! OUTPUT: MOVE_UP_SLOW");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    MOVE_UP_FAST = false;
//
//                }
//                break;
//            case "FLOOR1_DOWN":
//                // from 2 to 1
//                if (onFloor2){
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("INPUT: CAR_FLOOR1");
//                    System.out.println("!!! OUTPUT: MOVE_DOWN_SLOW");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    MOVE_DOWN_FAST = false;
//                    onFloor1 = false;
//                }
//                else {  //?or 3 to 1?-not yet
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!?! INPUT: CAR_FLOOR1");
//                    System.out.println("!!! OUTPUT: MOVE_DOWN_FAST");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    System.out.println(switchTest + " this is matched to Floor1_DOWN");
//                    MOVE_DOWN_FAST = true;
//
//                }
//                break;
//            case "FLOOR2_DOWN":
//                // from 2 to 1
//                if (onFloor2){
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!!! INPUT: CAR_FLOOR1");
//                    System.out.println("!!! OUTPUT: MOVE_DOWN_SLOW");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    onFloor1 = false;
//                }
//                else {  //or 3 to 2
//                    System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                    System.out.println("!!! INPUT: CAR_FLOOR2");
//                    System.out.println("!!! OUTPUT: MOVE_DOWN_SLOW");
//                    System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                    MOVE_DOWN_FAST = false;
//
//                }
//                break;
//            case "FLOOR3_DOWN":
//                // from 3 to 1
//                System.out.println("!!! OUTPUT: OPEN_DOOR\n");
//                System.out.println("!!! INPUT: CAR_FLOOR1");
//                System.out.println("!!! OUTPUT: MOVE_DOWN_FAST");
//                System.out.println("!!! OUTPUT: CLOSE_DOOR\n");
//                MOVE_DOWN_FAST = true;
//                break;
//            default:
//                // Nothing to see here...
//        }
//
//    }




//    //Elevator Car Buttons  (INSIDE)
//    static void inCar(String lineRead){
//
//        String switchTest = lineRead;
//
//        switch(switchTest) {
//            case "CAR_FLOOR1":
//                // from 2 to 1    or 3 to 1
//                if (onFloor2){
//                    System.out.println("&&& INPUT: CAR_FLOOR1");
//                    System.out.println("&&& OUTPUT: MOVE_DOWN_SLOW");
//                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
//                    onFloor2 = false;   //temp - put on sensor
//                }
//                else {
//                    System.out.println("&&& INPUT: CAR_FLOOR1");
//                    System.out.println("&&& OUTPUT: MOVE_DOWN_FAST");
//                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
//                    MOVE_DOWN_FAST = true;
//                }
//                break;
//            case "CAR_FLOOR2":
//                // from 1 to 2
//                if (onFloor1){
//                    System.out.println("&&& INPUT: CAR_FLOOR2");
//                    System.out.println("&&& OUTPUT: MOVE_UP_SLOW");
//                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
//                    onFloor1 = false;
//                }
//                else {  //3 to 2
//                    System.out.println("&&& INPUT: CAR_FLOOR2");
//                    System.out.println("&&& OUTPUT: MOVE_DOWN_SLOW");
//                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
//                    onFloor2 = true;  //Correct - but should be at floor sensor (temporary)
//                }
//                break;
//            case "CAR_FLOOR3":
//                // from 1 to 3    or 2 to 3
//                if (onFloor1){
//                    System.out.println("&&& INPUT: CAR_FLOOR3");
//                    System.out.println("&&& OUTPUT: MOVE_UP_FAST");
//                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
//                    MOVE_UP_FAST = true;
//                    onFloor1 = false;
//                }
//                else {  // 2 to 3
//                    System.out.println("&&& INPUT: CAR_FLOOR3");
//                    System.out.println("&&& OUTPUT: MOVE_UP_SLOW");
//                    System.out.println("&&& OUTPUT: CLOSE_DOOR\n");
//                    onFloor2 = false;  //Correct - but should be at floor sensor (temporary)
//                }
//                break;
//            default:
//                // Nothing to see here...
//        }
//
//    }







//    //Floor Sensors
//    void floorSensor() {
//
//        //The journey begins...open the door.
//        System.out.println("OUTPUT: OPEN_DOOR\n");
//
//        if (CAR_FLOOR3) {
//            System.out.println("INPUT: CAR_FLOOR3");
//            System.out.println("OUTPUT: MOVE_UP_SLOW");
//        }
//
//        //output CLOSE_DOOR
//        System.out.println("CLOSE_DOOR\n");
//
//
//    }





//    //Midpoint Sensors
//
//    static void BETWEEN_1_2(String line ,boolean moveUpFast) {
//
//        if (line.equals("BETWEEN_1_2")) {
//            if (MOVE_DOWN_FAST){
//            System.out.println("INPUT: BETWEEN_1_2");
//            System.out.println("OUTPUT: CAR_FLOOR1");
//            System.out.println("OUTPUT: MOVE_DOWN_SLOW");
//            MOVE_DOWN_FAST = false;
//        }
//       }
//    }
//
//    void BETWEEN_2_3(String line ,boolean moveUpFast) {
//
//        if (line.equals("BETWEEN_2_3")) {
//            if (MOVE_DOWN_FAST) {
//                System.out.println("INPUT: BETWEEN_2_3");
//                System.out.println("OUTPUT: CAR_FLOOR3");
//                System.out.println("OUTPUT: MOVE_UP_SLOW");
//                MOVE_UP_FAST = false;
//            }
//
//        }
//    }

    public static void main(String[] args) {

//        String outputCommands[] = {"INPUT: CAR_FLOOR2", "OUTPUT: MOVE_DOWN_SLOW", "OUTPUT: CLOSE_DOOR\n"};
//
//
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Output.txt"))) {
//            writer.write("Testing testing test...\n");
//            writer.write("Testing testing too...\n");
//
//            for (String item : outputCommands) {
//
//                writer.write("\n" + item);
//
//            }
//
//            writer.close();
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        try (BufferedReader reader = new BufferedReader(new FileReader("InputSample04.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                //inCar(line);  //inHallway(line);  //BETWEEN_1_2(line, MOVE_UP_FAST); //car_floor1(line) //System.out.println(line);

                switch (line) {
                    case "AT_FLOOR1":
                        // Arriving at 1 - Calling floor 1 function
                        AT_FLOOR1();
                        break;
                    case "AT_FLOOR2":
                        // Arriving at 2 - Calling floor 2 function
                        AT_FLOOR2();
                        break;
                    case "AT_FLOOR3":
                        // Arriving at 3 - Calling floor 3 function
                        AT_FLOOR3();
                        break;
                    case "BETWEEN_1_2":
                        // Mid-Floor SENSOR - 1-to-2
                        BETWEEN_1_2();
                        break;
                    case "BETWEEN_2_3":
                        // Mid-Floor SENSOR - 2-to-3
                        BETWEEN_2_3();
                        break;
                    case "CAR_FlOOR1":
                        // Button 1 Pressed - INSIDE CAR
                        CAR_FLOOR1();
                        break;
                    case "CAR_FLOOR2":
                        // Button 2 Pressed - INSIDE CAR
                        CAR_FLOOR2();
                        break;
                    case "CAR_FLOOR3":
                        // Button 3 Pressed - INSIDE CAR
                        CAR_FLOOR3();
                        break;
                    case "FlOOR1_UP":
                        // Hall UP Button Pressed - @ 1
                        FLOOR1_UP();
                        break;
                    case "FlOOR2_UP":
                        // Hall UP Button Pressed - @ 2
                        FLOOR2_UP();
                        break;
                    case "FlOOR2_DOWN":
                        // Hall DOWN Button Pressed - @ 2
                        FLOOR2_DOWN();
                    case "FlOOR3_DOWN":
                        // Hall DOWN Button Pressed - @ 3
                        FLOOR3_DOWN();
                        break;
                }
            }
           // reader.close();    //apparently this is no longer needed with a try block.

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}