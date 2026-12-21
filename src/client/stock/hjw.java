// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.TreeMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.jni.SFJNStub;

public class hjw {
    public final SFGuiDarkfall alkg;
    private final TreeMap alkh = new TreeMap();
    private final HashMap alki = new HashMap();

    public hjw(SFGuiDarkfall sFGuiDarkfall) {
        this.alkg = sFGuiDarkfall;
    }

    public kbp aaa(String string, int n, int n2, boolean bl) {
        TreeMap treeMap = null;
        TreeMap treeMap2 = null;
        TreeMap<Boolean, kbp> treeMap3 = null;
        kbp kbp2 = null;
        treeMap = (TreeMap)this.alkh.get(string);
        if (treeMap == null) {
            treeMap = new TreeMap();
            this.alkh.put(string, treeMap);
        }
        if ((treeMap2 = (TreeMap)treeMap.get(n)) == null) {
            treeMap2 = new TreeMap();
            treeMap.put(n, treeMap2);
        }
        if ((treeMap3 = (TreeMap<Boolean, kbp>)treeMap2.get(n2)) == null) {
            treeMap3 = new TreeMap<Boolean, kbp>();
            treeMap2.put(n2, treeMap3);
        }
        if ((kbp2 = (kbp)treeMap3.get(bl)) == null) {
            kbp2 = new kbp(string, n, n2, bl);
            treeMap3.put(bl, kbp2);
        }
        return kbp2;
    }

    public float aaa(kbp kbp2, char c) {
        String string = "" + c;
        float[] fArray = SFJNStub.getSinglelineTextSize(kbp2, string);
        return fArray[0];
    }

    public float aab(kbp kbp2, char c) {
        String string = "" + c;
        float[] fArray = SFJNStub.getSinglelineTextSize(kbp2, string);
        return fArray[0];
    }

    public int aaa(kbp kbp2) {
        hjx hjx2 = (hjx)this.alki.get(kbp2);
        if (hjx2 == null) {
            hjx2 = new hjx(this, kbp2);
            this.alki.put(kbp2, hjx2);
        }
        return hjx2.alkk;
    }

    public int aab(kbp kbp2) {
        kbp kbp3 = this.aaa(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd);
        return this.aaa(kbp3);
    }
}

