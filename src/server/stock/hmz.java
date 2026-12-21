// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;

public class hmz
extends hxy {
    public String Value;

    public String toString() {
        return "SFChatFilterPropertyString[Name=" + (Object)((Object)this.iFz.fY) + ", Value=" + (this.Value == null ? "null" : this.Value) + ", ReadOnly=" + this.iFz.ga + "]";
    }

    public hmz(dq dq2, String string) {
        super(dq2);
        assert (dq2.fZ == SFChatFilterPropertyType.String);
        this.Value = string;
    }

    @Override
    public boolean iA() {
        return this.Value != null;
    }

    @Override
    public void set(Object object) {
        assert (object == null || object instanceof String);
        this.Value = (String)object;
    }

    @Override
    public Object get() {
        return this.Value;
    }

    public void lX(String string) {
        if (string.isEmpty()) {
            return;
        }
        if (string.charAt(0) == '/' && string.length() > 3 && string.charAt(string.length() - 1) == '/' && string.indexOf(47, 1) < string.length() - 1) {
            int n2 = string.indexOf(47, 1);
            String string2 = string.substring(1, n2);
            String string3 = string.substring(n2 + 1, string.length() - 1);
            this.Value = this.Value.replaceAll(string2, string3);
        } else if (string.indexOf(124) >= 0) {
            int n3 = string.indexOf(124);
            String string4 = string.substring(0, n3).toLowerCase();
            String string5 = string.substring(n3 + 1);
            String string6 = this.Value.toLowerCase();
            for (n3 = 0; n3 < string6.length() && (n3 = string6.indexOf(string4, n3)) >= 0; n3 += string4.length()) {
                this.Value = this.Value.substring(0, n3) + string5 + this.Value.substring(n3 + string4.length());
                string6 = string6.substring(0, n3) + string5 + string6.substring(n3 + string4.length());
            }
        }
    }
}

