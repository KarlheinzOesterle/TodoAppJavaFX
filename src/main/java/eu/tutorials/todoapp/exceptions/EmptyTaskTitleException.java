package eu.tutorials.todoapp.exceptions;

public class EmptyTaskTitleException extends RuntimeException {
    public EmptyTaskTitleException(String message) {
        super(message);
    }
}
