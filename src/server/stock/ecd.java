// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ecd {
    public final String[] fdT;
    public final String DisplayName;
    public int awL;

    public ecd(String[] stringArray, int n2, String string) {
        this.fdT = stringArray;
        if (string != null && !string.isEmpty() && Character.isLowerCase(string.charAt(0))) {
            string = string.substring(0, 1).toUpperCase() + string.substring(1);
        }
        this.DisplayName = string;
        this.awL = n2;
    }
}

