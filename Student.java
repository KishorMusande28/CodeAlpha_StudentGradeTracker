public class Student {

    private String name;
    private int roll_num;
    private int[] marks;

    public Student(String name, int roll_num, int[] marks) {
        this.name = name;
        this.roll_num = roll_num;
        this.marks = marks;
    }

    public double getAverage() {
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }
        return (double) sum / marks.length;
    }

    public int getHighest() {
        int high = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > high) {
                high = marks[i];
            }
        }
        return high;
    }

    public int getLowest() {
        int low = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < low) {
                low = marks[i];
            }
        }
        return low;
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 75) {
            return "B";
        } else if (avg >= 60) {
            return "C";
        } else {
            return "Fail";
        }
    }

    public String getName() {
        return name;
    }

    public int getRollNum() {
        return roll_num;
    }

}