module service.provider {
	requires service.type;
	provides com.example.services.GreetingService
	with com.example.impl.HelloGreetingService;
}