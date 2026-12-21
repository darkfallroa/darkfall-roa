// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cri
extends esw {
    private final hdb bwS;
    private List dWm = kvs.Il(2);

    public cri(hdb hdb2) {
        this.bwS = hdb2;
    }

    public void a(evc evc2, SFGUID sFGUID) {
        if (evc2 == null) {
            return;
        }
        if (evc2.ba() == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        kmc kmc2 = this.eL(sFGUID);
        if (kmc2 != null) {
            return;
        }
        kmc2 = new kmc();
        kmc2.kAa = evc2;
        kmc2.dE = sFGUID;
        this.dWm.add(kmc2);
        this.b(kmc2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 514: {
                this.a((fnh)sFMessageBase);
                break;
            }
            case 516: {
                this.a((pm)sFMessageBase);
                break;
            }
            case 517: {
                this.a((agm)sFMessageBase);
                break;
            }
            case 519: {
                this.a((eoh)sFMessageBase);
                break;
            }
            case 520: {
                this.a((bdi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void b(evc evc2, SFGUID sFGUID) {
        if (evc2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        kmc kmc2 = this.eL(sFGUID);
        if (kmc2 == null) {
            return;
        }
        if (kmc2.ab != null) {
            this.c(kmc2);
        }
    }

    private kmc eL(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n2 = this.dWm.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            kmc kmc2 = (kmc)this.dWm.get(i2);
            if (!kmc2.dE.equals(sFGUID)) continue;
            return kmc2;
        }
        return null;
    }

    private kmc eM(SFGUID sFGUID) {
        assert (sFGUID != null);
        int n2 = this.dWm.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            kmc kmc2 = (kmc)this.dWm.get(i2);
            if (!kmc2.ab.equals(sFGUID)) continue;
            return kmc2;
        }
        return null;
    }

    private void a(fnh fnh2) {
        if (fnh2.awO < 0) {
            return;
        }
        if (fnh2.dE == null) {
            return;
        }
        if (fnh2.ab == null) {
            return;
        }
        kmc kmc2 = this.eL(fnh2.dE);
        if (kmc2 == null) {
            return;
        }
        kmc2.ab = fnh2.ab;
    }

    private void a(eoh eoh2) {
        if (eoh2.JK <= 0) {
            return;
        }
        if (eoh2.NF <= 0) {
            return;
        }
        kmc kmc2 = this.eM(eoh2.cC());
        if (kmc2 == null) {
            return;
        }
        kmc2.kAa.la(eoh2.NF);
    }

    private void a(bdi bdi2) {
        kmc kmc2 = this.eM(bdi2.cC());
        if (kmc2 == null) {
            return;
        }
        kmc2.kAa.bd();
    }

    private void a(pm pm2) {
        kmc kmc2 = this.eM(pm2.cC());
        if (kmc2 == null) {
            return;
        }
        this.a(kmc2);
    }

    private void a(agm agm2) {
        kmc kmc2 = this.eM(agm2.cC());
        if (kmc2 == null) {
            return;
        }
        kmc2.kAa.acf();
    }

    private void a(kmc kmc2) {
        assert (kmc2 != null);
        Iterator iterator = this.dWm.iterator();
        while (iterator.hasNext()) {
            kmc kmc3 = (kmc)iterator.next();
            if (!kmc3.dE.equals(kmc2.dE) || !kmc3.ab.equals(kmc2.ab)) continue;
            iterator.remove();
            return;
        }
    }

    private void b(kmc kmc2) {
        assert (kmc2 != null);
        assert (kmc2.kAa != null);
        assert (kmc2.dE != null);
        assert (kmc2.ab == null);
        jkg jkg2 = (jkg)this.MessageDelegator.a(513, this.GUID, kmc2.dE.getOSGUID());
        jkg2.awO = kmc2.kAa.ba().ordinal();
        jkg2.dE = kmc2.dE;
        this.MessageDelegator.w(jkg2);
    }

    private void c(kmc kmc2) {
        assert (kmc2 != null);
        assert (kmc2.ab != null);
        jdp jdp2 = (jdp)this.MessageDelegator.a(515, this.GUID, kmc2.ab);
        jdp2.awP = true;
        this.MessageDelegator.w(jdp2);
    }
}

