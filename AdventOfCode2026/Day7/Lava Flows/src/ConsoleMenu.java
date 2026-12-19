import java.util.Scanner;

public class ConsoleMenu {

    private final PuzzleRunner runner;
    private final Scanner scanner;

    public ConsoleMenu(PuzzleRunner runner, Scanner scanner) {
        this.runner = runner;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("Choose part 1 or 2:");
        String input = scanner.nextLine().strip();

        int part;
        try {
            part = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + input);
            return;
        }

        if (!runner.supports(part)) {
            System.out.println("Part " + part + " is not available.");
            return;
        }

        System.out.println("Result: " + runner.run(part));
    }
}