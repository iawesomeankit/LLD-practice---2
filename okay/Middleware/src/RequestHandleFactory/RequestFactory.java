package RequestHandleFactory;

// import java.util.logging.Handler;

import Handlers.Handler;
import Handlers.Authetication;
import Handlers.Finishing;
import Handlers.ParamValidator;
import Handlers.Requestvalidator;

public class RequestFactory {

	public static Handler createTODOHandler(){
			return  new Requestvalidator(
				new ParamValidator(
					new Authetication(
						new Finishing()
					)
				)
			);
	}

	public static Handler updateTODOHandler(){
		return  new ParamValidator(
			new Requestvalidator(
				new Authetication(
					new Finishing()
				)
			)
		);
	}

}
