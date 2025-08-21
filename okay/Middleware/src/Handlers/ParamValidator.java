package Handlers;

import DTO.RequestDTO;

public class ParamValidator implements Handler {
	public final Handler nextHandler;

	public ParamValidator(Handler nextHandler){
		this.nextHandler = nextHandler;
	}

	@Override
	public void handle(RequestDTO req) {
		// TODO Auto-generated method stub/
		System.out.println("ParamValidator");
		// throw new UnsupportedOperationException("Unimplemented method 'handle'");

		this.nextHandler.handle(req);
	}

}
