package Handlers;

import DTO.RequestDTO;

public class Authetication implements Handler {
	public final Handler nextHandler;

	public Authetication(Handler nextHandler){
		this.nextHandler = nextHandler;
	}

	@Override
	public void handle(RequestDTO req) {
		System.out.println("Authetication");


		// once everything is done we call next middleware;
		this.nextHandler.handle(req);
	}
}
