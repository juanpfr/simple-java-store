package exception;

public class OrderProductListIsEmptyException extends RuntimeException{
    public OrderProductListIsEmptyException(String msg){
        super(msg);
    }
}