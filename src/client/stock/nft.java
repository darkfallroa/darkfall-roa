// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nft {
    public final String[] bszt;
    public final String bszu;
    public int arxk;

    public nft(String[] stringArray, int n, String object) {
        this.bszt = stringArray;
        if (object != null && !((String)object).isEmpty() && Character.isLowerCase(((String)object).charAt(0))) {
            object = ((String)object).substring(0, 1).toUpperCase() + ((String)object).substring(1);
        }
        this.bszu = object;
        this.arxk = n;
    }
}

