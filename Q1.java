class Student {
    String name;
    int rollNo;
}

class BCAStudent extends Student {
    int semester;
}

class Assignment {
    public static void main(String[] args) {

        BCAStudent arr[] = new BCAStudent[3];

        // Initializing objects + values
        arr[0] = new BCAStudent();
        arr[0].name = "Rohan";
        arr[0].rollNo = 1;
        arr[0].semester = 2;

        arr[1] = new BCAStudent();
        arr[1].name = "Aman";
        arr[1].rollNo = 2;
        arr[1].semester = 3;

        arr[2] = new BCAStudent();
        arr[2].name = "Priya";
        arr[2].rollNo = 3;
        arr[2].semester = 1;

        // Printing all students
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].name + " " + arr[i].rollNo + " " + arr[i].semester);
        }

        // Exception handling example
        try {
            arr[5].semester = 4;  // wrong index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: " + e);
        }

        try {
            int num = Integer.parseInt("abc"); // invalid number
        } catch (NumberFormatException e) {
            System.out.println("Error: " + e);
        }
    }
}
