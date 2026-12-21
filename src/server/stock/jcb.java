// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class jcb {
    public static final int yg = 1;
    public static final int juU = 2;
    private String drW = "n/a";
    private int juV = 0;
    private int juW;
    private int dvo = this.juW = 0;
    private hhc bA = null;
    private Map juX = kvs.cgz();
    private Map juY = kvs.cgz();

    public void setVersion(int n2, int n3) {
        this.bA = new hhc(n2, n3);
    }

    public int getVersion() {
        if (this.bA != null) {
            return this.bA.getVersion();
        }
        return -1;
    }

    public void setName(String string) {
        this.drW = string;
    }

    public String getName() {
        return this.drW;
    }

    public void EM(int n2) {
        this.juV = n2;
    }

    public int bOr() {
        return this.juV;
    }

    public void a(int n2, bzy bzy2) {
        if (this.juX.containsKey(new Integer(n2))) {
            List list = (List)this.juX.get(new Integer(n2));
            list.add(bzy2);
        } else {
            ArrayList arrayList = kvs.cgy();
            arrayList.add(bzy2);
            this.juX.put(new Integer(n2), arrayList);
        }
    }

    public Map bOs() {
        return this.juX;
    }

    public void bK(int n2, int n3) {
        if (this.juY.containsKey(new Integer(n2))) {
            List list = (List)this.juY.get(new Integer(n2));
            list.add(new Integer(n3));
        } else {
            ArrayList arrayList = kvs.cgy();
            arrayList.add(new Integer(n3));
            this.juY.put(new Integer(n2), arrayList);
        }
    }

    public Map bOt() {
        return this.juY;
    }

    public void setLevel(int n2) {
        this.dvo = n2;
    }

    public int getLevel() {
        return this.dvo;
    }
}

