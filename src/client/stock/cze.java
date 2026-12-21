// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFGUID;

public class cze
extends czd {
    private SFGUID svo = null;
    private boolean res = false;
    private int adp = 0;
    private SFGUID svp = null;
    private List rdc = null;

    public cze() {
        super(false);
    }

    public void ayz(SFGUID sFGUID) {
        this.svo = sFGUID;
    }

    public void aom(boolean bl) {
        this.res = bl;
    }

    public void amh(int n) {
        assert (this.svp == null);
        this.adp = n;
        this.svp = net.acv(this.GUID, this.adp);
    }

    @Override
    protected void aaa(ekz ekz2) {
        assert (this.res);
        if (this.haw != 1) {
            return;
        }
        if (ekz2.afms) {
            this.bmg(ekz2.glg);
        } else {
            this.hvi();
        }
        ekz2.aal(this.GUID);
        ekz2.bfa(this.svp);
        this.MessageDelegator.abd(ekz2);
    }

    @Override
    protected void aab(eli eli2) {
        if (this.res && eli2.kor() != 13334) {
            eli2.aal(this.GUID);
            eli2.bfa(this.svo);
            this.MessageDelegator.abd(eli2);
        } else {
            eli2.aal(this.GUID);
            eli2.bfa(this.svp);
            this.MessageDelegator.abd(eli2);
        }
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                this.bmf(((asn)asq2).Value);
                if (this.svo != null) {
                    this.aza(this.svo);
                }
                if (this.res) break;
                this.hvj();
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    private final void aza(SFGUID sFGUID) {
        cnw cnw2 = new cnw();
        cnw2.bfr(this.haw);
        esc esc2 = (esc)this.MessageDelegator.aap(12806, this.GUID, sFGUID);
        esc2.qlu = cnw2;
        this.MessageDelegator.abd(esc2);
    }

    @Override
    public void aae(nip nip2) {
        gck gck2 = (gck)this.MessageDelegator.aap(20483, this.GUID, this.svp);
        gck2.pql = nip2;
        this.MessageDelegator.abc(gck2);
        afm afm2 = this.gvx().acx(1488);
        if (afm2 != null) {
            this.gvx().aaa(2, afm2);
        }
    }

    private void aab(fiy fiy2) {
        if (this.rdc == null) {
            this.rdc = ner.dwb(1);
        }
        czc czc2 = new czc(this, fiy2.aej());
        this.rdc.add(czc2);
    }

    private void aab(fiz fiz2) {
        if (this.rdc == null) {
            nhv.aav(5, "SFWildlifeObjectClient", "handleLifeModeListenerUnregisterMessage() No lifemode listener is registered.");
            nhv.aav(5, "SFWildlifeObjectClient", "handleLifeModeListenerUnregisterMessage() NotifyObjectGUID=" + String.valueOf(fiz2.aej()));
            return;
        }
        Iterator iterator = this.rdc.iterator();
        while (iterator.hasNext()) {
            czc czc2 = (czc)iterator.next();
            if (!czc2.svm.equals(fiz2.aej())) continue;
            iterator.remove();
        }
        if (this.rdc.isEmpty()) {
            this.rdc = null;
        }
    }

    private void hvj() {
        if (this.rdc == null) {
            return;
        }
        int n = this.rdc.size();
        for (int i = 0; i < n; ++i) {
            ((czc)this.rdc.get(i)).bij(this.haw);
        }
    }
}

