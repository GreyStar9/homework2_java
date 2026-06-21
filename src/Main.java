import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {

    static class Book {
        String title;
        String author;
        int year;
        int pages;

        Book(String title, String author, int year, int pages) {
            this.title = title;
            this.author = author;
            this.year = year;
            this.pages = pages;
        }

        int getYear() {
            return year;
        }

        int getPages() {
            return pages;
        }

        @Override
        public String toString() {
            return title + " (" + author + ", " + year + ") - " + pages + " стр.";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Book book = (Book) obj;
            return year == book.year &&
                    pages == book.pages &&
                    title.equals(book.title) &&
                    author.equals(book.author);
        }

        @Override
        public int hashCode() {
            int result = title.hashCode();
            result = 31 * result + author.hashCode();
            result = 31 * result + year;
            result = 31 * result + pages;
            return result;
        }
    }

    static class Student {
        String name;
        List<Book> books;

        Student(String name, List<Book> books) {
            this.name = name;
            this.books = books;
        }

        List<Book> getBooks() {
            return books;
        }

        @Override
        public String toString() {
            return name + " (книг: " + books.size() + ")";
        }
    }

    public static void main(String[] args) throws IOException {
        List<Student> students = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader("students.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] parts = line.split(";");
            String name = parts[0].trim();
            String[] bookTokens = parts[1].split("\\|");

            List<Book> books = new ArrayList<>();
            for (String token : bookTokens) {
                String[] data = token.split(",");
                String title = data[0].trim();
                String author = data[1].trim();
                int year = Integer.parseInt(data[2].trim());
                int pages = Integer.parseInt(data[3].trim());
                books.add(new Book(title, author, year, pages));
            }

            students.add(new Student(name, books));
        }
        reader.close();

        Optional<Integer> optionalYear = students.stream()
                .peek(student -> System.out.println(student))
                .flatMap(student -> student.getBooks().stream())
                .sorted((b1, b2) -> b1.getPages() - b2.getPages())
                .distinct()
                .filter(book -> book.getYear() > 2000)
                .limit(3)
                .map(book -> book.getYear())
                .findFirst();

        if (optionalYear.isPresent()) {
            System.out.println("Год найденной книги: " + optionalYear.get());
        } else {
            System.out.println("Книга, выпущенная после 2000 года, не найдена");
        }
    }
}