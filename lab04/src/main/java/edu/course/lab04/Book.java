package edu.course.lab04;

public final class Book {
    private final String isbn;
    private final String title;

    public Book(String isbn, String title) {
        if (isbn == null || isbn.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] ISBN must not be null or empty");
        }
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] title must not be null or empty");
        }

        this.isbn = isbn.strip();
        this.title = title.strip();
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book)) {
            return false;
        }

        Book other = (Book) obj;
        return this.isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}
