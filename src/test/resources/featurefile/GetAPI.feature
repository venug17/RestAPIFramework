Feature: Get call using RestAssured
	@regression
	Scenario: Trigger a GET call and check the Status
	Given: Do a Get call with url
	
	| call	 	| status	|
	| /users	| 200		|
	| /users/2 	| 200		|
	


