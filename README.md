# name-sorter

Sorts a list of names by last name, then by each given name in turn. Prints the result and
writes it to `sorted-names-list.txt` in the working directory.

## Usage

```sh
docker build -t name-sorter .
./name-sorter ./unsorted-names-list.txt
```

`name-sorter` is a one-line wrapper around `docker run` that mounts the current directory.  Without Docker, `mvn package` then
`java -jar target/name-sorter.jar ./unsorted-names-list.txt` does the same thing.

## Tests

```sh
docker run --rm -v "$PWD":/app -w /app maven:3.9-eclipse-temurin-21 mvn -B test
```

CI runs the tests, packages the jar, then builds the image on every push ([.github/workflows/ci.yml](.github/workflows/ci.yml)).

## Design

Three classes, one job each:

| | |
|---|---|
| `Name` | parses a line into given names + last name, and validates it |
| `NameSorter` | holds the ordering |
| `Main` | reads the file, prints, writes |

The ordering lives in a `NameSorter` rather than on `Name` itself — a name doesn't have one
natural order, and keeping it separate means a second ordering wouldn't touch the type.

## Decisions worth flagging

- **Last token is the last name.** The input format gives no better signal, so
  "Hunter Uriah Mathew Clarke" is three given names and `Clarke`.
- **Comparison is case-insensitive.** A case-sensitive sort would file `alvarez` after `Yoder`,
  which isn't what anyone means by alphabetical.
- **Shorter name first on a tie.** `Ada Smith` precedes `Ada Bea Smith`.
- **Bad input fails loudly.** A line with no given name, or more than three, throws rather than
  being skipped — silently dropping a name from a list you were asked to sort is worse than stopping.
- **Blank lines are ignored**, so a trailing newline is not an error.
