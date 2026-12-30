
package corejava.multithreading;

public class FoodOrdering {

    boolean foodPrepared = false;
    int waitingCount = 0;
    int turn = 1;

    synchronized void waitingFood(int id) {
        try {
            System.out.println("Waiter " + id + " is waiting");

            waitingCount++;
            notifyAll();

            while (waitingCount < 3 || !foodPrepared || turn != id) {
                wait();
            }

            System.out.println("Waiter " + id + " received food");

            turn++;
            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void preparingFood() {
        try {
            while (waitingCount < 3) {
                wait();
            }

            System.out.println("Chef prepared food");

            foodPrepared = true;
            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        FoodOrdering fo = new FoodOrdering();

        for (int i = 1; i <= 3; i++) {
            final int id = i;

            Thread waiter = new Thread(() -> {
                fo.waitingFood(id);
            });

            waiter.start();
        }

        Thread chef = new Thread(() -> {
            fo.preparingFood();
        });

        chef.start();
    }
}
