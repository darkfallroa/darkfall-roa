// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import spenefett.gui.darkfall.managers.SFManagerForParty$LinkRole;

class qqh
implements ndf {
    final /* synthetic */ jpo cvlg;

    qqh(jpo jpo2) {
        this.cvlg = jpo2;
    }

    public void aaa(gfv gfv2) {
        if (this.cvlg.avjk == null) {
            return;
        }
        if (!this.cvlg.avjk.equals(gfv2.aej())) {
            return;
        }
        this.cvlg.avjk = null;
        this.cvlg.avjl.clear();
        this.cvlg.cvkq.clear();
        this.cvlg.cvlb = 0;
        this.cvlg.cnsh = false;
        this.cvlg.cvld.clear();
        this.cvlg.cqxp = 0;
        this.cvlg.cvle.clear();
        this.cvlg.cnry = false;
        this.cvlg.cnrz = 0;
        this.cvlg.cnsa = 0;
        this.cvlg.cnsb = "";
        this.cvlg.fxu = null;
        this.cvlg.ckpp = null;
        this.cvlg.chcd.clear();
        this.cvlg.cgvo = null;
        this.cvlg.chce = null;
        this.cvlg.cgvp = 0;
        this.cvlg.cgvn = false;
        this.cvlg.cvkz = false;
        this.cvlg.cvla.clear();
        this.cvlg.ymq();
        this.cvlg.chck = Collections.emptyList();
        this.cvlg.chcl = SFManagerForParty$LinkRole.NONE;
        this.cvlg.avjg.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((gfv)object);
    }
}

