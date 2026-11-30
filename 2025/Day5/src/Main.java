import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    static class NumberRange {
        long from;
        long to;

        NumberRange(long from, long to) {
            this.from = from;
            this.to = to;
        }
    }
    public static void main(String[] args) {
        //Path filePath = Paths.get("Day5/src/example.txt");
        Path filePath = Paths.get("Day5/src/input.txt");
        List<String> lines = Utils.readFile(filePath);

        List<String> freshRange = new ArrayList<>();
        List<Long> ids = new ArrayList<>();

        lines.forEach(line -> {
            if (line.contains("-")) {
                freshRange.add(line);
            }
            if (!line.contains("-") && !line.isEmpty()) {
                ids.add(Long.parseLong(line));
            }
        });

        List<NumberRange> ranges = new ArrayList<>();

        for (int i = 0; i < freshRange.size(); i++) {
            long rangeFrom = Long.parseLong(freshRange.get(i).split("-")[0]);
            long rangeTo = Long.parseLong(freshRange.get(i).split("-")[1]);

            ranges.add(new NumberRange(rangeFrom, rangeTo));
        }

        ranges.sort(Comparator.comparingLong(r -> r.from));

        List<NumberRange> merged = new ArrayList<>();

        long counter = 0;

        for (NumberRange current : ranges) {

            if (merged.isEmpty()) {
                merged.add(current);
                continue;
            }

            NumberRange previous = merged.get(merged.size() - 1);

            if (current.from <= previous.to ||
                    (previous.to != Long.MAX_VALUE && current.from == previous.to + 1)) {

                previous.to = Math.max(previous.to, current.to);

            } else {
                merged.add(current);
            }

        }

        for (NumberRange current : merged) {
            counter += current.to - current.from + 1;
        }

        System.out.println("part 2 " + counter);
    }
}