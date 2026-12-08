
import java.util.*;

public class Main19 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> questions = new ArrayList<>();
        HashMap<Integer, Integer> scores = new HashMap<>();
        HashSet<Integer> registered = new HashSet<>();
        Queue<Integer> waitingList = new LinkedList<>();
        TreeMap<Integer, Integer> rankings = new TreeMap<>();

        while (true) {
            System.out.println("\n1. Register Student");
            System.out.println("2. Add Question");
            System.out.println("3. Display Questions");
            System.out.println("4. Take Exam");
            System.out.println("5. Display Results");
            System.out.println("6. Display All Students");
            System.out.println("7. Display Waiting List");
            System.out.println("8. Close");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (registered.add(id)) {
                        waitingList.add(id);
                        System.out.println("Student registered successfully!");
                    } else {
                        System.out.println("Student already registered!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Question: ");
                    String q = sc.nextLine();

                    questions.add(q);
                    System.out.println("Question added!");
                    break;

                case 3:
                    if (questions.isEmpty()) {
                        System.out.println("No questions available!");
                    } else {
                        System.out.println("Examination Questions:");
                        for (int i = 0; i < questions.size(); i++) {
                            System.out.println((i + 1) + ". " + questions.get(i));
                        }
                    }
                    break;

                case 4:
                    if (waitingList.isEmpty()) {
                        System.out.println("No students waiting!");
                    } else if (questions.isEmpty()) {
                        System.out.println("Add questions before starting the exam!");
                    } else {
                        id = waitingList.poll();
                        int score = 0;

                        System.out.println("Exam started for Student ID: " + id);

                        for (String question : questions) {
                            System.out.println(question);
                            System.out.print("Enter 1 for correct, 0 for wrong: ");
                            int answer = sc.nextInt();

                            if (answer == 1) {
                                score++;
                            }
                        }

                        scores.put(id, score);
                        rankings.put(id, score);

                        System.out.println("Exam completed!");
                        System.out.println("Your Score: " + score + "/" + questions.size());
                    }
                    break;

                case 5:
                    if (scores.isEmpty()) {
                        System.out.println("No examination results available!");
                    } else {
                        System.out.println("Examination Results:");
                        for (Map.Entry<Integer, Integer> s : scores.entrySet()) {
                            System.out.println("Student ID: " + s.getKey()
                                    + " Score: " + s.getValue());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Registered Students and Scores:");
                    for (int studentId : registered) {
                        System.out.println("Student ID: " + studentId
                                + " Score: " + scores.getOrDefault(studentId, 0));
                    }
                    break;

                case 7:
                    System.out.println("Waiting List: " + waitingList);
                    break;

                case 8:
                    System.out.println("Program Closed!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
