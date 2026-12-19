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
            writer.write("ztest - Setting up Output doc\n");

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
                System.out.println("OUTPUT: STOP");
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt",true));
                    writer.write("zOUTPUT: STOP\n");
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.MOVE_DOWN_FAST:
                // Arrive at 1
                currentStatus = Status.AT_FLOOR1;
                System.out.println("OUTPUT: STOP?");
                System.out.println("OUTPUT: OPEN_DOOR?\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: STOP?\n");
                    writer.write("zOUTPUT: OPEN_DOOR?\n");
                    writer.close();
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
                System.out.println("OUTPUT: STOP");
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: STOP\n");
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.MOVE_UP_SLOW:
                // Arrive at 2 - FROM 1
                currentStatus = Status.AT_FLOOR2;
                System.out.println("OUTPUT: STOP");
                System.out.println("OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: STOP\n");
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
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
            System.out.println("OUTPUT: STOP");
            System.out.println("xOUTPUT: OPEN_DOOR\n");

            //Writing to File
            try {
                //System.out.println("Are you working...AT_FLOOR3?");   //try block test
                writer = new BufferedWriter(new FileWriter("Output.txt", true)); //leave true???
                writer.write("zOUTPUT: STOP\n");
                writer.write("zOUTPUT: OPEN_DOOR\n");
                writer.close();
            } catch (IOException e) {
                e.printStackTrace();
            }

            break;
        case Status.MOVE_DOWN_FAST:  //This scenario should NEVER happen...
            // Go to 1
            //currentStatus = Status.AT_FLOOR3;
            System.out.println("OUTPUT: MOVE_DOWN_FAST???");
            System.out.println("OUTPUT: CLOSE_DOOR???\n");

            //Write Output to file
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt", true));
                writer.write("zMOVE_DOWN_FAST???\n");
                writer.write("zOUTPUT: CLOSE_DOOR???\n");
                writer.close();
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
                System.out.println("4OUTPUT: MOVE_DOWN_SLOW");
                System.out.println("OUTPUT: TO_FLOOR1\n");

            //Write Output to file
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt", true));
                writer.write("zINPUT: BETWEEN_1_2\n");
                writer.write("zOUTPUT: MOVE_DOWN_SLOW\n");
                writer.write("zOUTPUT: TO_FLOOR1\n");
                writer.close();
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
            System.out.println("OUTPUT: MOVE_UP_SLOW\n");

            //Writing to File
            try {
                writer = new BufferedWriter(new FileWriter("Output.txt", true));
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
                System.out.println("2OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // In car at 2 -> pressed 1
                currentStatus = Status.MOVE_DOWN_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("5OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            case Status.AT_FLOOR3:
                // In car at 3 -> pressed 1
                currentStatus = Status.MOVE_DOWN_FAST;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_DOWN_FAST\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_DOWN_FAST\n");
                    writer.close();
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
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    //System.out.println("Is CAR_FLOOR2 Working? (FROM 1)\n");  //try block testing too
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_UP_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // In car at 2 -> pressed 2
                System.out.println("3OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }


                break;
            case Status.AT_FLOOR3:
                // In car at 3 -> pressed 2
                currentStatus = Status.MOVE_DOWN_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("6OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW\n");
                    writer.close();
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
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_UP_FAST\n");
                System.out.println("Current enum state: "+ currentStatus);  //testing change of move speed

                //Writing to File
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_UP_FAST\n");
                    writer.close();

                    currentStatus = Status.MOVE_UP_FAST;
                    //System.out.println("Current enum state: "+ currentStatus);  //testing change of move speed
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                currentStatus = Status.MOVE_UP_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_UP_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                System.out.println("4OUTPUT: OPEN_DOOR\n");

                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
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
                System.out.println("5OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 1 -> pressed UP - CAR @ 2
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("1OUTPUT: MOVE_DOWN_SLOW\n");   //change status?

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 1  -> pressed UP - CAR @ 3
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_DOWN_FAST\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_DOWN_FAST\n");
                    writer.close();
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
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: MOVE_UP_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 2 -> pressed UP - CAR @ 2
                System.out.println("6OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 2  -> pressed UP - CAR @ 3
                System.out.println("2OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW\n");
                    writer.close();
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

        //System.out.println("Enum status: " + currentStatus);  //Testing status recording in FLOOR2_DOWN function
        switch(currentStatus) {
            case Status.AT_FLOOR1:
                // @ Hall at 2 -> pressed DOWN - CAR @ 1
                currentStatus = Status.MOVE_UP_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_UP_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:
                // @ Hall at 2 -> pressed DOWN - CAR @ 2
                System.out.println("7OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt"));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 2  -> pressed DOWN - CAR @ 3
                currentStatus = Status.MOVE_DOWN_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("3OUTPUT: MOVE_DOWN_SLOW\n");

                //Write Output to file
                try {
                    //System.out.println("Is the try block working?");  //testing try block
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_DOWN_SLOW\n");
                    writer.close();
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
                currentStatus = Status.MOVE_DOWN_FAST;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_UP_FAST\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_UP_FAST\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR2:

                // @ Hall at 3 -> pressed DOWN - CAR @ 2
                currentStatus = Status.MOVE_UP_SLOW;
                System.out.println("OUTPUT: CLOSE_DOOR");
                System.out.println("OUTPUT: MOVE_UP_SLOW\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: CLOSE_DOOR\n");
                    writer.write("zOUTPUT: MOVE_UP_SLOW\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
            case Status.AT_FLOOR3:
                // @ Hall at 3  -> pressed DOWN - CAR @ 3
                System.out.println("1OUTPUT: OPEN_DOOR\n");

                //Write Output to file
                try {
                    writer = new BufferedWriter(new FileWriter("Output.txt", true));
                    writer.write("zOUTPUT: OPEN_DOOR\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                break;
        }
    }



//END////////////////////////////////////////////////
///////////END HALLWAY CALL BUTTONS//////////////////
////////////////////////////////////////////////END//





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

        try (BufferedReader reader = new BufferedReader(new FileReader("InputSample02.txt"))) {

            String line;

            while((line=reader.readLine())!=null){
              // System.out.println("Value of current line read (B4 Switch) is: " + line); //testing line read input value

                // while ((line = reader.readLine()) != null) {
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
                    case "CAR_FLOOR1":
                        // Button 1 Pressed - INSIDE CAR
                        CAR_FLOOR1();
                        break;
                    case "CAR_FLOOR2":
                        // Button 2 Pressed - INSIDE CAR
                        CAR_FLOOR2();
                        break;
                    case "CAR_FLOOR3":
                        // Button 3 Pressed - INSIDE CAR
                        System.out.println("Value of current line INSIDE SWITCH read is: " + line);  //testing switc
                        CAR_FLOOR3();
                        break;
                    case "FLOOR1_UP":
                        // Hall UP Button Pressed - @ 1
                        FLOOR1_UP();
                        break;
                    case "FlOOR2_UP":
                        // Hall UP Button Pressed - @ 2
                        FLOOR2_UP();
                        break;
                    case "FLOOR2_DOWN":
                        //System.out.println("Value of current line INSIDE SWITCH read is: " + line);  //testing switch
                        // Hall DOWN Button Pressed - @ 2
                        FLOOR2_DOWN();
                        break;
                    case "FLOOR3_DOWN":
                        // Hall DOWN Button Pressed - @ 3
                        FLOOR3_DOWN();
                        break;
                }

               // System.out.println("Value of current line read is: " + line);
            }

           // reader.close();    //apparently this is no longer needed with a try block.

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}