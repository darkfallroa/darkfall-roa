// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFGUID;

public class acd
extends ido {
    private SFGUID aez = null;
    private boolean le = false;
    private int lf = 0;
    private SFGUID aeA = null;
    private List aeB = null;

    public acd() {
        super(false);
    }

    public void aN(SFGUID sFGUID) {
        this.aez = sFGUID;
    }

    public void r(boolean bl2) {
        this.le = bl2;
    }

    public void ac(int n2) {
        assert (this.aeA == null);
        this.lf = n2;
        this.aeA = bvd.j(this.GUID, this.lf);
    }

    @Override
    protected void a(cqi cqi2) {
        assert (this.le);
        if (this.aLj != 1) {
            return;
        }
        if (cqi2.dTp) {
            this.BJ(cqi2.UL);
        } else {
            this.bBG();
        }
        cqi2.l(this.GUID);
        cqi2.hD(this.aeA);
        this.MessageDelegator.w(cqi2);
    }

    @Override
    protected void a(yd yd2) {
        if (this.le && yd2.caC() != 13334) {
            yd2.l(this.GUID);
            yd2.hD(this.aez);
            this.MessageDelegator.w(yd2);
        } else {
            yd2.l(this.GUID);
            yd2.hD(this.aeA);
            this.MessageDelegator.w(yd2);
        }
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                this.BI(((kyx)enm2).Value);
                if (this.aez != null) {
                    this.aO(this.aez);
                }
                if (this.le) break;
                this.sb();
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    private final void aO(SFGUID sFGUID) {
        keb keb2 = new keb();
        keb2.GM(this.aLj);
        liw liw2 = (liw)this.MessageDelegator.a(12805, this.GUID, sFGUID);
        liw2.aYI = keb2;
        this.MessageDelegator.w(liw2);
    }

    @Override
    public void a(mq mq2) {
        exx exx2 = (exx)this.MessageDelegator.a(20483, this.GUID, this.aeA);
        exx2.aQa = mq2;
        this.MessageDelegator.d(exx2);
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }

    private void a(ijo ijo2) {
        if (this.aeB == null) {
            this.aeB = kvs.Il(1);
        }
        ct ct2 = new ct(this, ijo2.cC());
        this.aeB.add(ct2);
    }

    private void a(hpk hpk2) {
        if (this.aeB == null) {
            dkh.c(5, "SFWildlifeObjectClient", "handleLifeModeListenerUnregisterMessage() No lifemode listener is registered.");
            dkh.c(5, "SFWildlifeObjectClient", "handleLifeModeListenerUnregisterMessage() NotifyObjectGUID=" + hpk2.cC());
            return;
        }
        Iterator iterator = this.aeB.iterator();
        while (iterator.hasNext()) {
            ct ct2 = (ct)iterator.next();
            if (!ct2.dD.equals(hpk2.cC())) continue;
            iterator.remove();
        }
        if (this.aeB.isEmpty()) {
            this.aeB = null;
        }
    }

    private void sb() {
        if (this.aeB == null) {
            return;
        }
        int n2 = this.aeB.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ((ct)this.aeB.get(i2)).w(this.aLj);
        }
    }
}

