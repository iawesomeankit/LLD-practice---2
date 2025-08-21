package Controllers;

import DTO.RequestDTO;
import RequestHandleFactory.RequestFactory;
import Schema.Todo;

public class createTodos {
	public Todo createTodo(RequestDTO req){

		RequestFactory.createTODOHandler().handle(req);
		// Handle initial handlers
		// Handler handler = new Requestvalidator(
		// 	new ParamValidator(
		// 		new Authetication(
		// 			new Finishing()
		// 		)
		// 	)
		// );
		return new Todo();
	}

	public Todo updateTodo(RequestDTO req){

		RequestFactory.updateTODOHandler().handle(req);
		// Handle initial handlers
		// Handler handler = new Requestvalidator(
		// 	new ParamValidator(
		// 		new Authetication(
		// 			new Finishing()
		// 		)
		// 	)
		// );
		return new Todo();
	}
}
