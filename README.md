# File Duplicate Finder

A Java application that recursively scans a directory and identifies duplicate files by comparing their sizes and SHA-256 content hashes.

The project is a practical exercise in Java OOP, file I/O, collections, exception handling, and parallel programming.

## How it works

1. Recursively scan the selected directory, skipping encountered symbolic links.
2. Group regular files by size using a `HashMap<Long, List<Path>>`.
3. Hash only files belonging to size groups with at least two entries.
4. Read each file in reusable 8 KiB chunks and calculate its SHA-256 hash.
5. Group files by hash using a `HashMap<String, List<Path>>`.
6. Print groups containing at least two matching files.

The size filter avoids unnecessary hashing, while buffered reading avoids loading entire files into memory.

## Project structure

| Class | Responsibility |
| --- | --- |
| `App` | Entry point; selects the directory and runs the finder. |
| `DirectoryScanner` | Traverses directories, groups files by size and hash, and displays duplicate groups. |
| `FileHasher` | Reads a file and returns its SHA-256 hash as a hexadecimal string. |

## Requirements

- Java 25 (the development version used)
- Maven

## Running locally

Set the directory path in `App.java` to a test directory of your choice:

```java
Path path = Path.of("/path/to/TestDirectory");
```

From the project root, run:

```sh
mvn compile
java -cp target/classes com.example.App
```

## Example

Given these files:

| File | Contents |
| --- | --- |
| a.txt | hello |
| b.txt | hello |
| c.txt | world |
| d.txt | banana |

The finder reports `a.txt` and `b.txt` as duplicates. Files with the same size but different contents are separated by their hashes.

The application currently reports duplicates only. It does not delete or modify files. Matching hashes are treated as duplicate candidates; byte-for-byte verification is not yet implemented.

## Roadmap

- [x] Recursive directory traversal
- [x] Size-based candidate filtering
- [x] Buffered SHA-256 hashing
- [x] Sequential duplicate detection
- [ ] Parallel hashing with Java threads and ExecutorService
- [ ] Thread-safe result aggregation
- [ ] Benchmark sequential and parallel execution time
- [ ] Byte-for-byte verification and automated tests
