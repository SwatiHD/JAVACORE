package exceptionhandling6;

public class InsuffiecientBalException extends RuntimeException{
	InsuffiecientBalException(String msg){
		super(msg);
	}
}
// if you change RuntimeException to Exception u need to throw InsuffiecientBalException in caller