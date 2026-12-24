package com.qa.context;

public final class TicketContext {
    private static final ThreadLocal<String> LAST_TICKET_ID = new ThreadLocal<>();
    private static final ThreadLocal<String> LAST_TICKET_TITLE = new ThreadLocal<>();

    private TicketContext() {
    }

    public static void setLastTicket(String ticketId, String title) {
        LAST_TICKET_ID.set(ticketId);
        LAST_TICKET_TITLE.set(title);
    }

    public static String getLastTicketId() {
        return LAST_TICKET_ID.get();
    }

    public static String getLastTicketTitle() {
        return LAST_TICKET_TITLE.get();
    }

    public static void clear() {
        LAST_TICKET_ID.remove();
        LAST_TICKET_TITLE.remove();
    }
}
