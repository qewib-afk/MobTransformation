package net.qewib.mobtransformation.client;

public final class ClientFormState {
    private static volatile String current="human";
    private ClientFormState() {}
    public static void set(String form) { current=form; }
    public static String form() { return current; }
}
