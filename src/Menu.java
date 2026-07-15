public class Menu {

    public Menu() {
    }

    public void startMenu() {
        System.out.println("\n1) Survey");
        System.out.println("2) Test");
        System.out.println("3) Exit\n");
        System.out.println("Please enter 1, 2, or 3");

        int enteredNumber = Input.readIntInRange(1,3);
        Driver driver = new Driver();
        switch (enteredNumber) {
            case 1:
                driver.beginSurveyDriver();
                break;
            case 2:
                driver.beginTestDriver();
                break;
            case 3:
                System.exit(0);
                break;
        }
    }
}
