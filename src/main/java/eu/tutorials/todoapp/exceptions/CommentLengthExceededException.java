package eu.tutorials.todoapp.exceptions;

public class CommentLengthExceededException extends RuntimeException {
    public CommentLengthExceededException(String message) {
        super(message);
    }
}
