// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class bhp {
    public static final int jnp = 1;
    public static final int jnq = 2;
    private Map jnr;
    private Map jns = new TreeMap();

    public void dru() {
        if (this.jnr == null) {
            this.jnr = new TreeMap();
        }
        this.jns = new TreeMap();
    }

    public Object clone() {
        bhp bhp2 = new bhp();
        bhp2.jnr = this.jnr;
        return bhp2;
    }

    public boolean drv() {
        return this.jnr != null && !this.jnr.isEmpty();
    }

    public void aag(int n, String string, String string2) {
        if (this.jnr == null) {
            this.jnr = new TreeMap();
        }
        assert (!this.jnr.containsKey(string));
        this.jnr.put(string, new bhq(this, n, string2));
    }

    public void aao(String string, String string2) {
        if (this.jnr == null) {
            this.jnr = new TreeMap();
        }
        assert (this.jnr.containsKey(string));
        string2 = string2.replace("\"", "\\\"").replace("'", "\\'");
        this.jns.put(string, string2);
    }

    public String drw() {
        if (this.jnr == null) {
            this.jnr = new TreeMap();
        }
        Object object = null;
        for (String string : this.jnr.keySet()) {
            if (object == null) {
                object = string;
                continue;
            }
            object = (String)object + ", " + string;
        }
        assert (object != null);
        return object;
    }

    public String drx() {
        if (this.jnr == null) {
            this.jnr = new TreeMap();
        }
        Object object = null;
        Iterator iterator = this.jnr.keySet().iterator();
        while (iterator.hasNext()) {
            Object object2 = null;
            String string = (String)iterator.next();
            bhq bhq2 = (bhq)this.jnr.get(string);
            object2 = this.jns.containsKey(string) ? (String)this.jns.get(string) : bhq2.jnv;
            switch (bhq2.jnu) {
                case 2: {
                    if (object2 == null) {
                        object2 = "NULL";
                        break;
                    }
                    object2 = "'" + (String)object2 + "'";
                    break;
                }
                case 1: {
                    if (object2 != null) break;
                    object2 = "NULL";
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            if (object == null) {
                object = object2;
                continue;
            }
            object = (String)object + ", " + (String)object2;
        }
        return object;
    }
}

