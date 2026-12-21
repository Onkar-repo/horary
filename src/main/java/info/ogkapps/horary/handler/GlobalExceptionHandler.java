package info.ogkapps.horary.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<String> masterHandle(RuntimeException re){
		return new ResponseEntity<String>(re.getMessage(), HttpStatus.UNPROCESSABLE_CONTENT);
	}
}
