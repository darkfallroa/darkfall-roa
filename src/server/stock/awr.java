// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class awr {
    private static final xr bK = xr.Xf;
    private static final String[] bmY = new String[0];
    private static final String[] bmZ = new String[]{"SFNeutral", "SFEnglish", "SFGerman"};
    public static final int bna = 0;
    public static final int bnb = 1;
    public static final int bnc = 2;
    private int bnd = 0;
    private final String bne;
    private Map bnf;

    public awr(String string) {
        this.bne = string;
        this.go(0);
    }

    public final void go(int n2) {
        assert (this.bne != null);
        if (this.bnd == n2) {
            return;
        }
        this.bnd = n2;
        switch (this.bnd) {
            case 0: {
                this.bnf = null;
                break;
            }
            case 1: 
            case 2: {
                this.bnf = new HashMap();
                buy buy2 = new buy();
                try {
                    buy2.a(this.bne, bmZ[this.bnd], this.bnf);
                }
                catch (Exception exception) {
                    bK.error("failed to load the language mapping file: " + exception);
                }
                break;
            }
            default: {
                assert (false) : this.bnd;
                break;
            }
        }
    }

    public final int FT() {
        assert (this.bne != null);
        return this.bnd;
    }

    public final String translate(String string) {
        return this.a(string, bmY);
    }

    public final String a(String string, String[] stringArray) {
        assert (this.bne != null);
        assert (string != null);
        String string2 = string;
        List list = this.a(string2, '%');
        StringBuilder stringBuilder = new StringBuilder();
        if (list.size() > 0) {
            stringBuilder.append((String)list.get(0));
        }
        int n2 = 0;
        for (int i2 = 1; i2 < list.size(); ++i2) {
            String string3 = (String)list.get(i2);
            if (string3.length() == 0) {
                stringBuilder.append('%');
                continue;
            }
            char c2 = string3.charAt(0);
            if (c2 < '1' || c2 > '9') {
                stringBuilder.append('%');
                stringBuilder.append(string3);
                continue;
            }
            int n3 = c2 - 49;
            if (n3 >= stringArray.length) {
                stringBuilder.append('%');
                stringBuilder.append(string3);
                continue;
            }
            if (n3 > n2) {
                n2 = n3;
            }
            stringBuilder.append(stringArray[n3]);
            stringBuilder.append(string3.substring(1));
        }
        return ivk.ox(stringBuilder.toString());
    }

    private List a(String string, char c2) {
        String string2;
        ArrayList<String> arrayList = new ArrayList<String>();
        int n2 = 0;
        while (true) {
            int n3;
            if ((n3 = string.indexOf(c2, n2)) == -1) break;
            string2 = string.substring(n2, n3);
            arrayList.add(string2);
            n2 = n3 + 1;
        }
        string2 = string.substring(n2, string.length());
        arrayList.add(string2);
        return arrayList;
    }
}

