Feature: Get call using RestAssured
	@smoke
	Scenario: Trigger a GET call and check the Status
	Given: Do a Get call with url and param
	
	| call	 	| param	|
	| /users	| 2		|

