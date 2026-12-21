// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class hho {
    private static final hhq akxn = hhq.akxy;
    private static final String[] akxo = new String[0];
    private static final String[] akxp = new String[]{"SFNeutral", "SFEnglish", "SFGerman"};
    public static final int akxq = 0;
    public static final int akxr = 1;
    public static final int akxs = 2;
    private int akxt = 0;
    private final String akxu;
    private Map akxv;

    public hho(String string) {
        this.akxu = string;
        this.cwk(0);
    }

    public final void cwk(int n) {
        assert (this.akxu != null);
        if (this.akxt == n) {
            return;
        }
        this.akxt = n;
        switch (this.akxt) {
            case 0: {
                this.akxv = null;
                break;
            }
            case 1: 
            case 2: {
                this.akxv = new HashMap();
                lrm lrm2 = new lrm();
                try {
                    lrm2.aaa(this.akxu, akxp[this.akxt], this.akxv);
                }
                catch (Exception exception) {
                    akxn.bro("failed to load the language mapping file: " + String.valueOf(exception));
                }
                break;
            }
            default: {
                assert (false) : this.akxt;
                break;
            }
        }
    }

    public final int lwn() {
        assert (this.akxu != null);
        return this.akxt;
    }

    public final String ayf(String string) {
        return this.aaa(string, akxo);
    }

    public final String aaa(String string, String[] stringArray) {
        assert (this.akxu != null);
        assert (string != null);
        String string2 = ntu.bus(string);
        if (string2 == null) {
            string2 = ntu.cse(string);
        }
        if (string2 == null) {
            string2 = string;
        }
        List list = this.aaa(string2, '%');
        StringBuilder stringBuilder = new StringBuilder();
        if (list.size() > 0) {
            stringBuilder.append((String)list.get(0));
        }
        int n = 0;
        for (int i = 1; i < list.size(); ++i) {
            String string3 = (String)list.get(i);
            if (string3.length() == 0) {
                stringBuilder.append('%');
                continue;
            }
            char c = string3.charAt(0);
            if (c < '1' || c > '9') {
                stringBuilder.append('%');
                stringBuilder.append(string3);
                continue;
            }
            int n2 = c - 49;
            if (n2 >= stringArray.length) {
                stringBuilder.append('%');
                stringBuilder.append(string3);
                continue;
            }
            if (n2 > n) {
                n = n2;
            }
            stringBuilder.append(stringArray[n2]);
            stringBuilder.append(string3.substring(1));
        }
        return njy.bta(stringBuilder.toString());
    }

    private List aaa(String string, char c) {
        String string2;
        ArrayList<String> arrayList = new ArrayList<String>();
        int n = 0;
        while (true) {
            int n2;
            if ((n2 = string.indexOf(c, n)) == -1) break;
            string2 = string.substring(n, n2);
            arrayList.add(string2);
            n = n2 + 1;
        }
        string2 = string.substring(n, string.length());
        arrayList.add(string2);
        return arrayList;
    }
}

