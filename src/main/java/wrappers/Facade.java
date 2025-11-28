package wrappers;

public class Facade {

    public static void main(String[] args) {
        CheckoutFacade cf = new CheckoutFacade();
        String product = "TV";
        String number = "5443 1234 1234 9876";

        cf.checkout(product, number);
    }

    static class CheckoutFacade {
        static InventoryService inventoryService = new InventoryService();
        static PaymentService paymentService = new PaymentService();
        static ShippingService shippingService = new ShippingService();

        void checkout(String product, String cardNumber) {
            if (!inventoryService.isInStock(product)) {
                System.out.println("No stock");
                return;
            }
            System.out.println("Product Available");


            if (!paymentService.chargeCard(cardNumber)) {
                System.out.println("Payment unsuccessful");
            }
            System.out.println("Payment Successful");

            shippingService.ship();
        }
    }

    static class InventoryService {
        boolean isInStock(String product) {
            return true;
        }
    }

    static class PaymentService {
        boolean chargeCard(String number) {
            return true;
        }
    }

    static class ShippingService {
        void ship() {
            System.out.println("Shipping process started");
        }
    }
}
