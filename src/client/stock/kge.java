// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kge
extends kay {
    private List ayag = new ArrayList();

    public kge(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String[] stringArray, String[] stringArray2, int n) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n2 = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            kgf kgf2 = new kgf(this, sFGuiDarkfall, null, new SFPoint(n2, 0), new SFSize(n, sFSize.H), sFGuiDarkfall.annq, stringArray[i], stringArray2[i], sFGuiDarkfall.axba);
            this.ayag.add(kgf2);
            this.aal(kgf2);
            n2 += n;
        }
        this.ddw(n2 + n + 100);
    }

    public kge(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String[] stringArray, String[] stringArray2, int[] nArray) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            kgf kgf2 = new kgf(this, sFGuiDarkfall, null, new SFPoint(n, 0), new SFSize(nArray[i], sFSize.H), sFGuiDarkfall.annq, stringArray[i], stringArray2[i], sFGuiDarkfall.axba);
            this.ayag.add(kgf2);
            this.aal(kgf2);
            n += nArray[i];
        }
        this.ddw(n + 100);
    }

    public List peo() {
        return this.ayag;
    }

    public void aaa(kgf kgf2) {
        for (kgf kgf3 : this.ayag) {
            if (kgf3 == kgf2) continue;
            kgf3.auv("");
        }
    }

    public void chm(String string) {
        for (kgf kgf2 : this.ayag) {
            if (!kgf2.pep().equalsIgnoreCase(string)) continue;
            kgf2.bvq(true);
            return;
        }
    }

    public void abl(String string, boolean bl) {
        for (kgf kgf2 : this.ayag) {
            if (!kgf2.pep().equalsIgnoreCase(string)) continue;
            kgf2.bvr(bl);
            return;
        }
    }

    public void aeu(String string, String string2) {
        for (kgf kgf2 : this.ayag) {
            if (!kgf2.pep().equalsIgnoreCase(string)) continue;
            this.aaa(kgf2);
            kgf2.auv(string2);
            return;
        }
    }
}

