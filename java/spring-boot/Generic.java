import java.util.*;

class ApiResponse<T> {
    private int statusCode;
    private String message;
    private T data;

    ApiResponse(int statuscode, String msg, T data){
        this.statusCode = statuscode;
        this.message = msg;
        this.data = data;
    }

    public int getStatusCode(){
        return this.statusCode;
    }

    public String getMessage(){
        return this.message;
    }

    public T getData(){
        return this.data;
    }

    public void displayResponse(){
        System.out.println("{" + statusCode + ", " + message + ", Data- {" + data + "}}");
    }
}



public class Generic {

    public static void main(String[] args){
        System.out.println("welcome to Generics topic ...");

        ApiResponse<String> response = new ApiResponse<>(200, "Success", "User created");
        response.displayResponse();

        ApiResponse<Integer> response2 = new ApiResponse<>(200, "Success", 101);
        response2.displayResponse();

        ApiResponse<List<Integer>> response3 = new ApiResponse<>(200, "Success", List.of(1,2,3,7));
        response3.displayResponse();
    }
}