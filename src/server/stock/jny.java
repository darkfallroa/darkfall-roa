// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class jny
implements Cloneable {
    private Map jMm = kvs.cgz();
    private List jMn;
    private String Name;
    private String Filename;
    private hb jMo = null;

    public jny() {
        if (hip.iep) {
            this.jMn = kvs.cgy();
        }
    }

    public void e(hb hb2) {
        if (!hip.iep) {
            this.jMm.put(new Integer(hb2.fk()), hb2);
        } else {
            this.jMn.add(hb2);
        }
    }

    public void FD(int n2) {
        if (!hip.iep) {
            this.jMm.remove(new Integer(n2));
        } else {
            hb hb2 = null;
            for (int i2 = 0; i2 < this.jMn.size(); ++i2) {
                hb2 = (hb)this.jMn.get(i2);
                if (hb2.fk() != n2) continue;
                this.jMn.remove(hb2);
                break;
            }
        }
    }

    private hb bSP() {
        if (this.jMo != null) {
            return this.jMo;
        }
        this.jMo = new hb();
        this.jMo.setLooping(true);
        this.jMo.setSetName("DISABLE_PARTIAL_STATE");
        this.jMo.ae(396);
        return this.jMo;
    }

    public ArrayList FE(int n2) {
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : this.jMm.entrySet()) {
            hb hb2 = (hb)entry.getValue();
            int n3 = byg.kq(hb2.fk());
            if (n3 != n2) continue;
            arrayList.add(hb2.getSetName());
        }
        return arrayList;
    }

    public ArrayList v(Set set) {
        ArrayList arrayList = kvs.cgy();
        Iterator iterator = this.jMm.entrySet().iterator();
        Integer n2 = new Integer(0);
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            hb hb2 = (hb)entry.getValue();
            n2 = hb2.fk();
            if (!set.contains(n2)) continue;
            arrayList.add(hb2.getSetName());
        }
        return arrayList;
    }

    public hb FF(int n2) {
        if (n2 == 396) {
            return this.bSP();
        }
        if (n2 > 65535) {
            n2 &= 0xFFFF;
        }
        hb hb2 = null;
        if (!hip.iep) {
            hb2 = (hb)this.jMm.get(new Integer(n2));
        } else {
            hb hb3 = null;
            for (int i2 = 0; i2 < this.jMn.size(); ++i2) {
                hb3 = (hb)this.jMn.get(i2);
                if (hb3.fk() != n2) continue;
                hb2 = hb3;
                break;
            }
        }
        return hb2;
    }

    public List bSQ() {
        if (hip.iep) {
            return this.jMn;
        }
        return new ArrayList(this.jMm.values());
    }

    public String ms() {
        return this.Filename;
    }

    public void aL(String string) {
        this.Filename = string;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public double FG(int n2) {
        hb hb2 = this.FF(n2);
        if (hb2 == null) {
            return 0.0;
        }
        return hb2.fl();
    }

    public String toString() {
        if (!hip.iep) {
            return "AnimationState. NrOf. states [" + this.jMm.size() + "], name [" + this.Name + "], Filename [" + this.Filename + "]";
        }
        return "AnimationState. NrOf. states [" + this.jMn.size() + "], name [" + this.Name + "], Filename [" + this.Filename + "]";
    }

    public final Object clone() {
        jny jny2 = (jny)super.clone();
        if (hip.iep) {
            jny2.jMn = this.n(this.jMn);
        }
        jny2.jMm = this.b(this.jMm);
        return jny2;
    }

    private List n(List list) {
        ArrayList arrayList = kvs.cgy();
        hb hb2 = null;
        for (hb hb3 : list) {
            try {
                hb2 = (hb)hb3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + hb3 + "]");
            }
            arrayList.add(hb2);
        }
        return arrayList;
    }

    private Map b(Map map2) {
        Map map3 = kvs.cgz();
        hb hb2 = null;
        for (hb hb3 : map2.values()) {
            try {
                hb2 = (hb)hb3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + hb3 + "]");
                throw new haf(cloneNotSupportedException);
            }
            map3.put(new Integer(hb2.fk()), hb2);
        }
        return map3;
    }
}

