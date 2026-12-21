// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.components.NewWindowComponents.journal.quests.SFControllerJournalQuests;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjk
extends kay {
    private final kay aysq;
    private final Set cius = ner.rzl();
    private List ayss = ner.rzj();
    private SFControllerJournalQuests ayst;
    private are[] cenb = null;
    private arg[] cenc = null;
    private String cend = "";

    public kjk(kbr kbr2, SFPoint sFPoint, SFSize sFSize, kay kay2, SFControllerJournalQuests sFControllerJournalQuests) {
        super(kbr2, null, sFPoint, sFSize);
        this.aysq = kay2;
        this.ayst = sFControllerJournalQuests;
    }

    public void aab(are[] areArray) {
        this.cenb = areArray;
        this.cenc = null;
        this.uwo();
    }

    public void aab(arg[] argArray) {
        this.cenc = argArray;
        this.cenb = null;
        this.uwo();
    }

    public void cbw(String string) {
        this.cend = string == null ? "" : string.trim().toLowerCase();
        this.uwo();
    }

    private void uwo() {
        this.mxo();
        if (this.cenb != null) {
            for (int i = 0; i < this.cenb.length; ++i) {
                if (!this.cbx(this.cenb[i].gcs)) continue;
                this.aaa(this.cenb[i]);
            }
        } else if (this.cenc != null) {
            for (int i = 0; i < this.cenc.length; ++i) {
                if (!this.cbx(this.cenc[i].gcs)) continue;
                this.aaa(this.cenc[i]);
            }
        }
        this.vmp();
        this.phj();
    }

    private void vmp() {
        for (kjl kjl2 : this.ayss) {
            if (this.cius.contains(kjl2.lkb())) {
                kjl2.php();
                continue;
            }
            kjl2.pho();
        }
    }

    private boolean cbx(String string) {
        if (this.cend.length() == 0) {
            return true;
        }
        if (string == null) {
            return false;
        }
        String string2 = new nmc(string).fjh();
        return string2 != null && string2.toLowerCase().contains(this.cend);
    }

    private void phj() {
        int n = 0;
        for (kjl kjl2 : this.ayss) {
            kjl2.ddv(n);
            n += kjl2.ovu();
        }
        this.ddx(n);
        this.aysq.ddx(n);
    }

    private void aaa(are are2) {
        kjl kjl2 = new kjl(this.axfv, null, SFPoint.ZERO, this.ovt(), are2, this);
        this.aal(kjl2);
        this.ayss.add(kjl2);
    }

    private void aaa(arg arg2) {
        kjl kjl2 = new kjl(this.axfv, null, SFPoint.ZERO, this.ovt(), arg2, this);
        this.aal(kjl2);
        this.ayss.add(kjl2);
    }

    private void mxo() {
        for (kjl kjl2 : this.ayss) {
            kjl2.ous();
        }
        this.ayss = ner.rzj();
    }

    public void aaa(kjl kjl2) {
        Integer n = kjl2.lkb();
        if (this.cius.contains(n)) {
            this.cius.remove(n);
            kjl2.pho();
        } else {
            this.cius.add(n);
            kjl2.php();
        }
        this.phj();
    }

    public void ahx(int n, int n2) {
        this.ayst.ahx(n, n2);
    }

    public void dfh(int n) {
        this.ayst.dfh(n);
    }

    @Override
    public void mug() {
        this.aysq.owt();
        super.mug();
    }
}

