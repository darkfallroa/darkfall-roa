// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class blh
extends blc {
    public String Value;

    public String toString() {
        return "SFChatFilterPropertyString[Name=" + String.valueOf((Object)this.kty.kuc) + ", Value=" + (this.Value == null ? "null" : this.Value) + ", ReadOnly=" + this.kty.kue + "]";
    }

    public blh(ble ble2, String string) {
        super(ble2);
        assert (ble2.kud == SFChatFilterPropertyType.String);
        this.Value = string;
    }

    @Override
    public boolean dws() {
        return this.Value != null;
    }

    @Override
    public void set(Object object) {
        assert (object == null || object instanceof String);
        this.Value = (String)object;
    }

    @Override
    public Object dwt() {
        return this.Value;
    }

    public void ajd(String string) {
        if (string.isEmpty()) {
            return;
        }
        if (string.charAt(0) == '/' && string.length() > 3 && string.charAt(string.length() - 1) == '/' && string.indexOf(47, 1) < string.length() - 1) {
            int n = string.indexOf(47, 1);
            String string2 = string.substring(1, n);
            String string3 = string.substring(n + 1, string.length() - 1);
            this.Value = this.Value.replaceAll(string2, string3);
        } else if (string.indexOf(124) >= 0) {
            int n = string.indexOf(124);
            String string4 = string.substring(0, n).toLowerCase();
            String string5 = string.substring(n + 1);
            Object object = this.Value.toLowerCase();
            for (n = 0; n < ((String)object).length() && (n = ((String)object).indexOf(string4, n)) >= 0; n += string4.length()) {
                this.Value = this.Value.substring(0, n) + string5 + this.Value.substring(n + string4.length());
                object = ((String)object).substring(0, n) + string5 + ((String)object).substring(n + string4.length());
            }
        }
    }
}

