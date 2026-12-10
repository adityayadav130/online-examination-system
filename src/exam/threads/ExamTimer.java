
package exam.threads;

public class ExamTimer extends Thread {

    private int remainingSeconds;
    private volatile boolean timeExpired = false;
    private volatile boolean cancelled = false;

    public ExamTimer(int durationMinutes) {
        this.remainingSeconds = durationMinutes * 60;
    }

    @Override
    public void run() {

        try {
            while (remainingSeconds > 0 && !cancelled) {

                System.out.println(
                    "Time Remaining: " + remainingSeconds + " seconds"
                );

                Thread.sleep(1000);
                remainingSeconds--;
            }

            if (!cancelled) {
                timeExpired = true;
                System.out.println(
                    "\nTime is up! Exam submitted automatically."
                );
            }

        } catch (InterruptedException e) {

            if (!cancelled) {
                System.out.println("Exam timer interrupted.");
                Thread.currentThread().interrupt();
            }
        }
    }

    public boolean isTimeExpired() {
        return timeExpired;
    }

    public void cancelTimer() {
        cancelled = true;
        interrupt();
    }
}
