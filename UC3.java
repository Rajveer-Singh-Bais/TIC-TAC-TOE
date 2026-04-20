import java.util.Scanner;

public class UC3 {

    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        int slot = scanner.nextInt();
    
        return slot;
    }
}