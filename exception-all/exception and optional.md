first we have to understand the **checked** and **unchecked** exceptions



checked are those handled at compile time using extends Exception



class A extends Exception{

&nbsp;	public void getme() throws Exception{

&nbsp;	throw new Exception("yo");

&nbsp;	}

}

when we call this method we have to use the try catch







----------------------

unchecked are those handled at compile time using extends RuntimeException

But here we declare the @RestCopntrollerAdvice so Springboot handles it



see the code

------------------------



Optional

it can be of any type
Optional<User> opt=user.findById(1);



opt.isPresemt(0 -> gives true or false

opt.get() -> gives the value



Optional<User> optUser = repo.findById(id);



User user = optUser.orElseThrow(

&nbsp;   () -> new UserNotFoundException(id)

);



defined in GlobalException





