// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;

public class jmc
implements ndf {
    ArrayList auvc = new ArrayList();
    njj eol;

    public void aaa(jmd jmd2) {
        this.auvc.add(jmd2);
    }

    public void aab(jmd jmd2) {
        this.auvc.remove(jmd2);
    }

    public void ofq() {
        if (this.auvc.size() == 0) {
            return;
        }
        euu euu2 = (euu)this.eol.btqa.atl(2327);
        euu2.bfa(net.bpdb);
        this.eol.btqb.aah(euu2);
    }

    public void dsw() {
        eue eue2 = (eue)this.eol.btqa.atl(2310);
        eue2.bfa(net.bpdb);
        this.eol.btqb.aah(eue2);
    }

    public jmc(njj njj2) {
        this.eol = njj2;
        this.eol.btpz.aab(true, etr.class, this);
    }

    public void dispose() {
        this.eol.btpz.aab(false, etr.class, this);
    }

    public void aaa(etr etr2) {
        for (jmd jmd2 : this.auvc) {
            jmd2.aaa(false, etr2.ktw);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((etr)object);
    }
}

