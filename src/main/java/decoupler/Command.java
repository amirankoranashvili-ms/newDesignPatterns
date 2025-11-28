package decoupler;

import java.util.ArrayDeque;
import java.util.Queue;

public class Command {

    public static void main(String[] args) throws InterruptedException {

        HouseCommand doorLockCommand = () -> System.out.println("Door locked");
        HouseCommand doorUnlockCommand = () -> System.out.println("Door unlocked");
        HouseCommand lightOnCommand = () -> System.out.println("Lights On");
        HouseCommand lightOffCommand = () -> System.out.println("Lights Off");

        HouseCommandScheduler scheduler = new HouseCommandScheduler();

        scheduler.schedule(doorLockCommand);
        scheduler.schedule(doorUnlockCommand);
        scheduler.schedule(lightOnCommand);
        scheduler.schedule(lightOffCommand);

        scheduler.execute();
        Thread.sleep(2000);
        scheduler.executeAll();

    }

    interface HouseCommand {
        void execute();
    }

    static class HouseCommandScheduler {
        private final Queue<HouseCommand> commandQueue = new ArrayDeque<>();

        public boolean schedule(HouseCommand command) {
            return commandQueue.offer(command);
        }

        public void execute() {
            if (!commandQueue.isEmpty()) commandQueue.poll().execute();
        }

        public void executeAll() {
            while (!commandQueue.isEmpty()) commandQueue.poll().execute();
        }

    }

}
