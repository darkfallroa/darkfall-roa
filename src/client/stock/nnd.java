// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class nnd
implements Cloneable {
    private List bugs = ner.rzj();

    public List soc() {
        return this.bugs;
    }

    public void aaa(nnb nnb2) {
        this.bugs.add(nnb2);
    }

    public String[] sod() {
        String[] stringArray = null;
        stringArray = new String[this.bugs.size()];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = ((nnb)this.bugs.get(i)).ral();
        }
        return stringArray;
    }

    public int btp(String string) {
        String string2 = null;
        for (int i = 0; i < this.bugs.size(); ++i) {
            string2 = ((nnb)this.bugs.get(i)).ral();
            if (!string2.equals(string)) continue;
            return i;
        }
        return 0;
    }

    public nnb btq(String string) {
        nnb nnb2 = null;
        for (int i = 0; i < this.bugs.size(); ++i) {
            nnb2 = (nnb)this.bugs.get(i);
            if (!nnb2.ral().equals(string)) continue;
            return nnb2;
        }
        return null;
    }

    public final Object clone() {
        nnd nnd2 = (nnd)super.clone();
        nnd2.bugs = this.afk(this.bugs);
        return nnd2;
    }

    private List afk(List list) {
        ArrayList arrayList = ner.rzj();
        nnb nnb2 = null;
        for (nnb nnb3 : list) {
            try {
                nnb2 = (nnb)nnb3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nnb3) + "]");
            }
            arrayList.add(nnb2);
        }
        return arrayList;
    }
}

