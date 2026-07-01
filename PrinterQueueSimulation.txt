class Printer {
    synchronized void printDocument(String userName, int pages) {
        System.out.println(userName + " started printing");

        for (int i = 1; i <= pages; i++) {
            System.out.println(userName + " printing page " + i);
            try {
                Thread.sleep(500); // simulate printing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(userName + " finished printing\n");
    }
}

class User extends Thread {
    Printer printer;
    String userName;
    int pages;

    User(Printer printer, String userName, int pages) {
        this.printer = printer;
        this.userName = userName;
        this.pages = pages;
    }

    public void run() {
        printer.printDocument(userName, pages);
    }
}

public class PrinterQueueSimulation {
    public static void main(String[] args) {

        Printer printer = new Printer(); // shared printer

        User u1 = new User(printer, "User1", 3);
        User u2 = new User(printer, "User2", 4);
        User u3 = new User(printer, "User3", 2);

        u1.start();
        u2.start();
        u3.start();
    }
}