package example;

/**
 * Order status: values of orders.status.
 */
public final class OrderStatus {

    /** New: created, not paid */
    public static final int NEW = 1;

    /** Paid: payment received, awaiting shipment */
    public static final int PAID = 2;

    /** Shipped: handed over for delivery */
    public static final int SHIPPED = 3;

    // Cancelled: cancelled by the customer or the shop
    public static final int CANCELLED = 4;

    private OrderStatus() {
    }

}
