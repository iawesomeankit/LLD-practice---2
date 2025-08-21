package Handlers;

import DTO.RequestDTO;

public class Requestvalidator implements Handler {
	public final Handler nextHandler;

	public Requestvalidator(Handler nextHandler){
		this.nextHandler = nextHandler;
	}

	@Override
	public void handle(RequestDTO req) {
		// TODO Auto-generated method stub
		// throw new UnsupportedOperationException("Unimplemented method 'handle'");
		System.out.println("Requestvalidator");
		this.nextHandler.handle(req);
	}
	

}
