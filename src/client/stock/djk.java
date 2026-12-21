// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class djk
extends cgf {
    private final djf xet;
    private List xeu = ner.dwb(2);

    public djk(djf djf2) {
        this.xet = djf2;
    }

    public void aaa(diq diq2, SFGUID sFGUID) {
        if (diq2 == null) {
            return;
        }
        if (diq2.cgn() == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        dip dip2 = this.bbg(sFGUID);
        if (dip2 != null) {
            return;
        }
        dip2 = new dip();
        dip2.xbm = diq2;
        dip2.vpn = sFGUID;
        this.xeu.add(dip2);
        this.aab(dip2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 514: {
                this.aaa((goz)sFMessageBase);
                break;
            }
            case 516: {
                this.aaa((gpm)sFMessageBase);
                break;
            }
            case 517: {
                this.aaa((gpn)sFMessageBase);
                break;
            }
            case 519: {
                this.aaa((gpg)sFMessageBase);
                break;
            }
            case 520: {
                this.aaa((gph)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aab(diq diq2, SFGUID sFGUID) {
        if (diq2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        dip dip2 = this.bbg(sFGUID);
        if (dip2 == null) {
            return;
        }
        if (dip2.dhk != null) {
            this.aac(dip2);
        }
    }

    private dip bbg(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n = this.xeu.size();
        for (int i = 0; i < n; ++i) {
            dip dip2 = (dip)this.xeu.get(i);
            if (!dip2.vpn.equals(sFGUID)) continue;
            return dip2;
        }
        return null;
    }

    private dip bbh(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n = this.xeu.size();
        for (int i = 0; i < n; ++i) {
            dip dip2 = (dip)this.xeu.get(i);
            if (!dip2.dhk.equals(sFGUID)) continue;
            return dip2;
        }
        return null;
    }

    private void aaa(goz goz2) {
        if (goz2.ajnd < 0) {
            return;
        }
        if (goz2.vpn == null) {
            return;
        }
        if (goz2.dhk == null) {
            return;
        }
        dip dip2 = this.bbg(goz2.vpn);
        if (dip2 == null) {
            return;
        }
        dip2.dhk = goz2.dhk;
    }

    private void aaa(gpg gpg2) {
        if (gpg2.hdp <= 0) {
            return;
        }
        if (gpg2.hdt <= 0) {
            return;
        }
        dip dip2 = this.bbh(gpg2.aej());
        if (dip2 == null) {
            return;
        }
        dip2.xbm.anz(gpg2.hdt);
    }

    private void aaa(gph gph2) {
        dip dip2 = this.bbh(gph2.aej());
        if (dip2 == null) {
            return;
        }
        dip2.xbm.cgp();
    }

    private void aaa(gpm gpm2) {
        dip dip2 = this.bbh(gpm2.aej());
        if (dip2 == null) {
            return;
        }
        this.aaa(dip2);
    }

    private void aaa(gpn gpn2) {
        dip dip2 = this.bbh(gpn2.aej());
        if (dip2 == null) {
            return;
        }
        dip2.xbm.cgq();
    }

    private void aaa(dip dip2) {
        assert (dip2 != null);
        Iterator iterator = this.xeu.iterator();
        while (iterator.hasNext()) {
            dip dip3 = (dip)iterator.next();
            if (!dip3.vpn.equals(dip2.vpn) || !dip3.dhk.equals(dip2.dhk)) continue;
            iterator.remove();
            return;
        }
    }

    private void aab(dip dip2) {
        assert (dip2 != null);
        assert (dip2.xbm != null);
        assert (dip2.vpn != null);
        assert (dip2.dhk == null);
        goy goy2 = (goy)this.MessageDelegator.aap(513, this.GUID, dip2.vpn.getOSGUID());
        goy2.ajnd = dip2.xbm.cgn().ordinal();
        goy2.vpn = dip2.vpn;
        this.MessageDelegator.abd(goy2);
    }

    private void aac(dip dip2) {
        assert (dip2 != null);
        assert (dip2.dhk != null);
        gpl gpl2 = (gpl)this.MessageDelegator.aap(515, this.GUID, dip2.dhk);
        gpl2.ajnu = true;
        this.MessageDelegator.abd(gpl2);
    }
}

