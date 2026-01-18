package coffee.order;

public record Order(int number, String clientName) {

//    public class OrderNotFoundException extends RuntimeException {
//        public OrderNotFoundException(String message) {
//            super(message);
//        }

        @Override
        public String toString() {
            return number + " | " + clientName;
        }
    }
