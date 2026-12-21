// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public class dtv
implements dtt {
    private final Map zfv = ner.rzk();
    private final nfo zfw = new nfo();
    private rsa cqmp = null;
    private boolean cqmq = false;

    public void aaa(rsa rsa2) {
        this.cqmp = rsa2;
    }

    @Override
    public void aab(dtx dtx2) {
        dty dty2;
        Double d;
        if (!SFDarkfallAlignmentRules.aaa(dtx2)) {
            return;
        }
        if (this.cqmp != null) {
            this.cqmp.aaf(dtx2);
        }
        if ((d = (Double)this.zfv.get((Object)(dty2 = dtx2.jnz()).bbc())) == null) {
            this.zfv.put(dty2.bbc(), dtx2.jny());
        } else {
            this.zfv.put(dty2.bbc(), d + dtx2.jny());
        }
    }

    @Override
    public void aac(dtx dtx2) {
        if (!SFDarkfallAlignmentRules.aaa(dtx2)) {
            return;
        }
        dty dty2 = dtx2.jnz();
        Double d = (Double)this.zfv.get((Object)dty2.bbc());
        if (d == null) {
            this.zfv.put(dty2.bbc(), -dtx2.jny());
        } else {
            this.zfv.put(dty2.bbc(), d - dtx2.jny());
        }
    }

    @Override
    public void apw(boolean bl) {
        this.cqmq = bl;
        this.zfw.bpe(true);
    }

    public boolean xqt() {
        return this.cqmq;
    }

    public void aaa(ndk ndk2) {
        this.zfw.aaa(true, ndk2);
    }

    public void aab(ndk ndk2) {
        this.zfw.aaa(false, ndk2);
    }

    public SFRaceAlliance jnx() {
        ArrayList arrayList = new ArrayList(this.zfv.entrySet());
        if (arrayList.size() == 0) {
            return null;
        }
        Collections.sort(arrayList, new dtw(this));
        return (SFRaceAlliance)((Object)arrayList.get(0).getKey());
    }
}

