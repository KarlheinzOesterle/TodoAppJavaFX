package eu.tutorials.todoapp.exceptions;

public class InvalidTaskTitleException extends RuntimeException {
    public InvalidTaskTitleException(String message) {
        super(message);
    }
}
