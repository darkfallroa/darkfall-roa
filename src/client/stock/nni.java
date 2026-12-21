// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFDarkfallConfig;

public class nni
implements Cloneable {
    private Map buhr = ner.rzk();
    private List buhs;
    private String Name;
    private String Filename;
    private nnh buht = null;

    public nni() {
        if (SFDarkfallConfig.bpli) {
            this.buhs = ner.rzj();
        }
    }

    public void aab(nnh nnh2) {
        if (!SFDarkfallConfig.bpli) {
            this.buhr.put(new Integer(nnh2.soi()), nnh2);
        } else {
            this.buhs.add(nnh2);
        }
    }

    public void dzb(int n) {
        if (!SFDarkfallConfig.bpli) {
            this.buhr.remove(new Integer(n));
        } else {
            nnh nnh2 = null;
            for (int i = 0; i < this.buhs.size(); ++i) {
                nnh2 = (nnh)this.buhs.get(i);
                if (nnh2.soi() != n) continue;
                this.buhs.remove(nnh2);
                break;
            }
        }
    }

    private nnh sov() {
        if (this.buht != null) {
            return this.buht;
        }
        this.buht = new nnh();
        this.buht.setLooping(true);
        this.buht.setSetName("DISABLE_PARTIAL_STATE");
        this.buht.dyy(396);
        return this.buht;
    }

    public ArrayList dzc(int n) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.buhr.entrySet()) {
            nnh nnh2 = (nnh)entry.getValue();
            int n2 = nnk.dzg(nnh2.soi());
            if (n2 != n) continue;
            arrayList.add(nnh2.getSetName());
        }
        return arrayList;
    }

    public ArrayList abe(Set set2) {
        ArrayList arrayList = ner.rzj();
        Iterator iterator = this.buhr.entrySet().iterator();
        Integer n = new Integer(0);
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            nnh nnh2 = (nnh)entry.getValue();
            n = nnh2.soi();
            if (!set2.contains(n)) continue;
            arrayList.add(nnh2.getSetName());
        }
        return arrayList;
    }

    public nnh dzd(int n) {
        if (n == 396) {
            return this.sov();
        }
        if (n > 65535) {
            n &= 0xFFFF;
        }
        nnh nnh2 = null;
        if (!SFDarkfallConfig.bpli) {
            nnh2 = (nnh)this.buhr.get(new Integer(n));
        } else {
            nnh nnh3 = null;
            for (int i = 0; i < this.buhs.size(); ++i) {
                nnh3 = (nnh)this.buhs.get(i);
                if (nnh3.soi() != n) continue;
                nnh2 = nnh3;
                break;
            }
        }
        return nnh2;
    }

    public List sow() {
        if (SFDarkfallConfig.bpli) {
            return this.buhs;
        }
        return new ArrayList(this.buhr.values());
    }

    public String lfj() {
        return this.Filename;
    }

    public void avo(String string) {
        this.Filename = string;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public double dze(int n) {
        nnh nnh2 = this.dzd(n);
        if (nnh2 == null) {
            return 0.0;
        }
        return nnh2.sok();
    }

    public String toString() {
        if (!SFDarkfallConfig.bpli) {
            return "AnimationState. NrOf. states [" + this.buhr.size() + "], name [" + this.Name + "], Filename [" + this.Filename + "]";
        }
        return "AnimationState. NrOf. states [" + this.buhs.size() + "], name [" + this.Name + "], Filename [" + this.Filename + "]";
    }

    public final Object clone() {
        nni nni2 = (nni)super.clone();
        if (SFDarkfallConfig.bpli) {
            nni2.buhs = this.afk(this.buhs);
        }
        nni2.buhr = this.abj(this.buhr);
        return nni2;
    }

    private List afk(List list) {
        ArrayList arrayList = ner.rzj();
        nnh nnh2 = null;
        for (nnh nnh3 : list) {
            try {
                nnh2 = (nnh)nnh3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nnh3) + "]");
            }
            arrayList.add(nnh2);
        }
        return arrayList;
    }

    private Map abj(Map map2) {
        Map map3 = ner.rzk();
        nnh nnh2 = null;
        for (nnh nnh3 : map2.values()) {
            try {
                nnh2 = (nnh)nnh3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nnh3) + "]");
                throw new acr(cloneNotSupportedException);
            }
            map3.put(new Integer(nnh2.soi()), nnh2);
        }
        return map3;
    }
}

