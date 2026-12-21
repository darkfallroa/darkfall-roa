// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;

public class iyb
implements Cloneable {
    private int jlP;
    private String[] jlQ;
    private String Name = "No Name";
    private String Filename = "";
    private String jlR = "";
    private Map jlS;
    private String aIW;

    public int bLI() {
        return this.jlP;
    }

    public void Ev(int n2) {
        this.jlP = n2;
    }

    public String[] bLJ() {
        return this.jlQ;
    }

    public void z(String[] stringArray) {
        this.jlQ = stringArray;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String ms() {
        return this.Filename;
    }

    public void aL(String string) {
        this.Filename = string;
    }

    public final String bLK() {
        return this.jlR;
    }

    public final void oR(String string) {
        this.jlR = string;
    }

    public final Map bLL() {
        return this.jlS;
    }

    public final void w(Map map2) {
        this.jlS = map2;
    }

    public final Object clone() {
        iyb iyb2 = (iyb)super.clone();
        iyb2.jlS = this.b(this.jlS);
        iyb2.jlQ = (String[])this.jlQ.clone();
        return iyb2;
    }

    private Map b(Map map2) {
        Map map3 = kvs.cgz();
        Object object = null;
        for (Map.Entry entry : map2.entrySet()) {
            object = ((ArrayList)entry.getValue()).clone();
            map3.put(entry.getKey(), object);
        }
        return map3;
    }

    public String getDirectory() {
        return this.aIW;
    }

    public void setDirectory(String string) {
        this.aIW = string;
    }
}

