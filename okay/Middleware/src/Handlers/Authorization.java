package Handlers;

import DTO.RequestDTO;

public class Authorization implements Handler {
	public final Handler nextHandler;

	public Authorization(Handler nexHandler){
		this.nextHandler = nexHandler;
	}

	@Override
	public void handle(RequestDTO req) {
		System.err.println("Authorization");
		this.nextHandler.handle(req);
	}

}
