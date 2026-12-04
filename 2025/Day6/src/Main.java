import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class Main {
    static class Problem {
        List<Long> numbers = new ArrayList<>();
        String operation;
    }

    public static void main(String[] args) {
        //Path filePath = Paths.get("Day6/src/example.txt");
        Path filePath = Paths.get("Day6/src/input.txt");
        List<String> lines = Utils.readFile(filePath);

        List<Problem> problems = new ArrayList<>();

        // parsing for loop
        for (int i = 0; i < lines.size(); i++) {
            if (i == 0) {
                List<String> numbers = Arrays.asList(lines.get(i).split(" "));

                numbers.forEach(number -> {
                    if (!Objects.equals(number, "")) {
                        Problem problem = new Problem();
                        problem.numbers.add(Long.parseLong(number));
                        problems.add(problem);
                    }
                });
            }

            if (i > 0 && i < lines.size() - 1) {
                List<String> numbers = Arrays.asList(lines.get(i).split(" "));

                List<String> numbersToAdd = new  ArrayList<>();

                numbers.forEach(number -> {
                    if (!Objects.equals(number, "")) {
                        numbersToAdd.add(number);
                    }
                });

                for (int j = 0; j < numbersToAdd.size(); j++) {
                    problems.get(j).numbers.add(Long.parseLong(numbersToAdd.get(j)));
                }
            }

            else if (i == lines.size() - 1) {
                List<String> operations = Arrays.asList(lines.get(i).split(" "));
                List<String> operationsToAdd = new ArrayList<>();
                operations.forEach(operation -> {
                   if (!Objects.equals(operation, "")) {
                       operationsToAdd.add(operation);
                   }
                });

                for (int j = 0; j <operationsToAdd.size(); j++) {
                    problems.get(j).operation = operationsToAdd.get(j);
                }
            }

        }

        // todo: problems su spremni, sada ih samo treba zbrojiti
        long part1 = 0;
        for (Problem problem : problems) {
            AtomicLong sum = new AtomicLong();
            if (problem.operation.equals("*")) {
                sum.set(1);
                problem.numbers.forEach(number -> {
                    sum.set((sum.get() * number));
                });
            }
            else if (problem.operation.equals("+")) {
                sum.set(0);
                problem.numbers.forEach(number -> {
                    sum.set(sum.get() + number);
                });
            }
            System.out.println("sum " + sum);
            part1 += sum.longValue();
        }

        System.out.println("part1 " + part1);

    }

}