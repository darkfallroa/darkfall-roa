// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class lid {
    public static final int ljK = 1;
    public static final int ljL = 2;
    private Map ljM;
    private Map ljN = new TreeMap();

    public void clQ() {
        if (this.ljM == null) {
            this.ljM = new TreeMap();
        }
        this.ljN = new TreeMap();
    }

    public Object clone() {
        lid lid2 = new lid();
        lid2.ljM = this.ljM;
        return lid2;
    }

    public boolean clR() {
        return this.ljM != null && !this.ljM.isEmpty();
    }

    public void i(int n2, String string, String string2) {
        if (this.ljM == null) {
            this.ljM = new TreeMap();
        }
        assert (!this.ljM.containsKey(string));
        this.ljM.put(string, new ews(this, n2, string2));
    }

    public void ag(String string, String string2) {
        if (this.ljM == null) {
            this.ljM = new TreeMap();
        }
        assert (this.ljM.containsKey(string));
        string2 = string2.replace("\"", "\\\"").replace("'", "\\'");
        this.ljN.put(string, string2);
    }

    public String clS() {
        if (this.ljM == null) {
            this.ljM = new TreeMap();
        }
        String string = null;
        for (String string2 : this.ljM.keySet()) {
            if (string == null) {
                string = string2;
                continue;
            }
            string = string + ", " + string2;
        }
        assert (string != null);
        return string;
    }

    public String clT() {
        if (this.ljM == null) {
            this.ljM = new TreeMap();
        }
        String string = null;
        Iterator iterator = this.ljM.keySet().iterator();
        while (iterator.hasNext()) {
            String string2 = null;
            String string3 = (String)iterator.next();
            ews ews2 = (ews)this.ljM.get(string3);
            string2 = this.ljN.containsKey(string3) ? (String)this.ljN.get(string3) : ews2.fGb;
            switch (ews2.fGa) {
                case 2: {
                    if (string2 == null) {
                        string2 = "NULL";
                        break;
                    }
                    string2 = "'" + string2 + "'";
                    break;
                }
                case 1: {
                    if (string2 != null) break;
                    string2 = "NULL";
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            if (string == null) {
                string = string2;
                continue;
            }
            string = string + ", " + string2;
        }
        return string;
    }
}

