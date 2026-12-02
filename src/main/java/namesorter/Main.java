package namesorter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Main {

    private static final Path OUTPUT_FILE = Path.of("sorted-names-list.txt");

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("usage: name-sorter <unsorted-names-file>");
            System.exit(1);
        }

        List<Name> names = Files.readAllLines(Path.of(args[0])).stream()
                .filter(line -> !line.isBlank())
                .map(Name::parse)
                .toList();

        List<String> sorted = new NameSorter().sort(names).stream()
                .map(Name::toString)
                .toList();

        sorted.forEach(System.out::println);
        Files.write(OUTPUT_FILE, sorted);
    }
}
