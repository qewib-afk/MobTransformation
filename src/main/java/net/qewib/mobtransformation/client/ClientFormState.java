package net.qewib.mobtransformation.client;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public final class ClientFormState {
    private static final Map<Integer, String> FORMS = new ConcurrentHashMap<>();
    private ClientFormState() {}
    public static void set(int entityId, String form) {
        if (form == null || form.equals("human")) FORMS.remove(entityId);
        else FORMS.put(entityId, form);
    }
    public static String form(int entityId) {
        return FORMS.getOrDefault(entityId, "human");
    }
}
