package exception;

public class OrderWithoutCustomerException extends RuntimeException{
    public OrderWithoutCustomerException(String msg){
        super(msg);
    }
}
