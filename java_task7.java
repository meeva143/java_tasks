/*
 * Program: Grade book
 * Name: Merva
 */
public class Task7 {

    static int[][] scores = {
        {80, 85, 88},
        {70, 72, 73},
        {90, 90, 90},
        {60, 65, 70}
    };

    public static double studentAverage(int[][] scores, int student) {
        int sum = 0;

        for (int j = 0; j < scores[student].length; j++) {
            sum += scores[student][j];
        }

        return (double) sum / scores[student].length;
    }

    public static double subjectAverage(int[][] scores, int subject) {
        int sum = 0;

        for (int i = 0; i < scores.length; i++) {
            sum += scores[i][subject];
        }

        return (double) sum / scores.length;
    }

    public static void main(String[] args) {
        int bestStudent = 0;
        int hardestSubject = 0;

        System.out.print("Student averages: ");
        for (int i = 0; i < scores.length; i++) {
            double avg = studentAverage(scores, i);
            System.out.printf("%.1f ", avg);

            if (avg > studentAverage(scores, bestStudent)) {
                bestStudent = i;
            }
        }

        System.out.println();

        System.out.print("Subject averages: ");
        for (int j = 0; j < scores[0].length; j++) {
            double avg = subjectAverage(scores, j);
            System.out.printf("%.1f ", avg);

            if (avg < subjectAverage(scores, hardestSubject)) {
                hardestSubject = j;
            }
        }

        System.out.println();
        System.out.println("Best student: " + (bestStudent + 1));
        System.out.println("Hardest subject: " + (hardestSubject + 1));
    }
}
