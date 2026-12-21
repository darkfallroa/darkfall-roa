// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class dfg
extends cgf
implements cgj {
    private static final int vnk = 15;
    private static final int vnl = 30;
    private static final float vnm = 0.02f;
    private static final float vnn = 2.0f;
    private static final int vno = 1;
    private static final double coos = 60.0;
    private static final double vnt = 900.0;
    private static final double vnu = 600.0;
    private static final int chji = 45;
    private static final int chjj = 60;
    private static final int chjl = 90;
    private static final float clqd = 0.1f;
    private static final int vnv = 6;
    private static final int vnw = 30;
    private static final double vnx = 18000.0;
    private static final double vny = 6000.0;
    private final Map vnz = ner.rzk();
    private final double voa = 30.0;
    private final rnj coot = new rnj();
    private double coou = 0.0;
    private Map vob = ner.rzk();
    private Map voc = ner.rzk();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.vnz.isEmpty()) {
            Iterator iterator = this.vnz.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                if (!(sFGameTime.TotalTime >= (Double)entry.getValue())) continue;
                this.vob.remove(entry.getKey());
                iterator.remove();
            }
        }
        if (sFGameTime.TotalTime >= this.coou) {
            this.coot.amt(sFGameTime.TotalTime);
            this.coou = sFGameTime.TotalTime + 60.0;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8199: {
                this.aaa((hfp)sFMessageBase);
                break;
            }
            case 8200: {
                this.aaa((hft)sFMessageBase);
                break;
            }
            case 6168: {
                this.aaa((gof)sFMessageBase);
                break;
            }
            case 6157: {
                this.aaa((god)sFMessageBase);
                break;
            }
            case 6166: {
                this.aaa((gob)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gob gob2) {
        goc goc2 = (goc)this.MessageDelegator.aap(6167, this.getGUID(), gob2.aej());
        this.MessageDelegator.aab(gob2, goc2);
        goc2.ajmp = true;
        if (gob2.ajg == null || gob2.ResourceType == 0) {
            this.MessageDelegator.abd(goc2);
            return;
        }
        SFGUID sFGUID = new SFGUID(0, gob2.ajg.getObjectSpaceGUID(), gob2.ajg.getObjectGUID());
        goc2.ajmp = this.ace(sFGUID, gob2.ResourceType);
        this.MessageDelegator.abd(goc2);
    }

    private void aaa(god god2) {
        goe goe2 = (goe)this.MessageDelegator.aap(6158, this.getGUID(), god2.aej());
        this.MessageDelegator.aab(god2, goe2);
        goe2.ajmp = true;
        if (god2.ajg == null || god2.ResourceType == 0) {
            this.MessageDelegator.abd(goe2);
            return;
        }
        SFGUID sFGUID = new SFGUID(0, god2.ajg.getObjectSpaceGUID(), god2.ajg.getObjectGUID());
        if (god2.ResourceType == SFResourceConstants.vbm) {
            this.aaa(god2, sFGUID, goe2);
            return;
        }
        goe2.ajmp = this.aae(sFGUID, god2.ResourceType, god2.ajg);
        this.MessageDelegator.abd(goe2);
    }

    private void aaa(god god2, SFGUID sFGUID, goe goe2) {
        boolean bl;
        int n = god2.aej().getObjectSpaceGUID();
        double d = this.MessageDelegator.fcs().TotalTime;
        goe2.ajmp = bl = this.coot.aaa(sFGUID, n, d);
        this.MessageDelegator.abd(goe2);
    }

    private void aaa(hfp hfp2) {
        if (hfp2.ResourceType == SFResourceConstants.vbm) {
            return;
        }
        SFGUID sFGUID = new SFGUID(0, hfp2.dho.getObjectSpaceGUID(), hfp2.dho.getObjectGUID());
        dfh dfh2 = (dfh)this.vob.get(sFGUID);
        if (dfh2 == null) {
            dfh2 = this.acd(sFGUID, hfp2.ResourceType);
        }
        dfh2.bab(hfp2.aej());
    }

    private void aaa(hft hft2) {
        SFGUID sFGUID = new SFGUID(0, hft2.dho.getObjectSpaceGUID(), hft2.dho.getObjectGUID());
        dfh dfh2 = (dfh)this.vob.get(sFGUID);
        if (dfh2 == null) {
            return;
        }
        dfh2.bac(hft2.aej());
    }

    private void aaa(gof gof2) {
        SFGUID sFGUID = new SFGUID(0, gof2.ajg.getObjectSpaceGUID(), gof2.ajg.getObjectGUID());
        if (gof2.ResourceType == SFResourceConstants.vbm) {
            return;
        }
        dfh dfh2 = (dfh)this.vob.get(sFGUID);
        if (dfh2 == null) {
            dfh2 = this.acd(sFGUID, gof2.ResourceType);
        }
        dfh2.bab(gof2.aej());
    }

    private boolean aae(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        if (SFResourceConstants.bqv(n) && dut.bdm(sFGUID)) {
            return false;
        }
        dfh dfh2 = (dfh)this.vob.get(sFGUID);
        if (dfh2 == null) {
            dfh2 = this.acd(sFGUID, n);
        }
        if (dfh2.vog <= 0) {
            if (SFResourceConstants.bqu(n) || SFResourceConstants.bqv(n)) {
                this.avq(sFGUID2);
                this.vnz.put(sFGUID, this.MessageDelegator.fcs().TotalTime + 30.0);
                if (SFResourceConstants.bqv(n)) {
                    dut.bdn(sFGUID);
                }
                return false;
            }
            return this.aaa(dfh2, n);
        }
        --dfh2.vog;
        dfh2.voi = this.MessageDelegator.fcs().TotalTime;
        dfh2.iic();
        return true;
    }

    private void avq(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = net.acu(net.bpaz, sFGUID.getNodeID());
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), sFGUID2);
        fpe2.awx(false);
        fpe2.bhl(sFGUID);
        this.MessageDelegator.abd(fpe2);
    }

    private dfh acd(SFGUID sFGUID, int n) {
        double d = this.MessageDelegator.fcs().TotalTime;
        int n2 = SFGameTime.getNumberOfHours(d);
        int n3 = (int)Math.floor(n2);
        if (n3 > 12) {
            n3 = 12;
        }
        dfh dfh2 = new dfh(this, sFGUID);
        dfh2.ResourceType = n;
        int n4 = this.acf(sFGUID, n);
        if (!SFResourceConstants.bqu(n) && !SFResourceConstants.bqv(n)) {
            n4 += 1 * n3;
        }
        dfh2.voh = dfh2.vog = n4;
        dfh2.voi = d;
        this.vob.put(sFGUID, dfh2);
        return dfh2;
    }

    private boolean aaa(dfh dfh2, int n) {
        if (dfh2.voi + dfh2.voj < this.MessageDelegator.fcs().TotalTime) {
            dfh2.voi = this.MessageDelegator.fcs().TotalTime;
            dfh2.voh = dfh2.vog = this.acf(dfh2.vof, n);
            dfh2.iid();
            dfh2.iic();
            return true;
        }
        return false;
    }

    private void aaa(dfh dfh2) {
        double d = this.MessageDelegator.fcs().TotalTime - (dfh2.voi + 600.0);
        if (d > 0.0) {
            dfh2.vog += (int)(d / 600.0);
            if (dfh2.vog > dfh2.voh || dfh2.vog < 0) {
                dfh2.vog = dfh2.voh;
            }
        }
        dfh2.voi = this.MessageDelegator.fcs().TotalTime;
    }

    private boolean ace(SFGUID sFGUID, int n) {
        dfh dfh2 = (dfh)this.voc.get(sFGUID);
        if (dfh2 == null) {
            dfh2 = new dfh(this, sFGUID);
            dfh2.ResourceType = n;
            dfh2.vog = 30;
            this.voc.put(sFGUID, dfh2);
        }
        if (dfh2.vog <= 0) {
            if (dfh2.voi + 18000.0 < this.MessageDelegator.fcs().TotalTime) {
                dfh2.voi = this.MessageDelegator.fcs().TotalTime;
                dfh2.vog = 30;
                return true;
            }
            return false;
        }
        --dfh2.vog;
        double d = this.MessageDelegator.fcs().TotalTime - (dfh2.voi + 6000.0);
        if (d > 0.0) {
            dfh2.vog += (int)(d / 6000.0);
            if (dfh2.vog > 30 || dfh2.vog < 0) {
                dfh2.vog = 30;
            }
        }
        dfh2.voi = this.MessageDelegator.fcs().TotalTime;
        return true;
    }

    int acf(SFGUID sFGUID, int n) {
        if (SFResourceConstants.bqv(n)) {
            return this.acg(sFGUID, n);
        }
        if (SFResourceConstants.bqu(n)) {
            return niu.six().ajx(2, 4);
        }
        int n2 = niu.six().ajx(8, 12);
        boolean bl = niu.six().agu(0.02f);
        if (bl) {
            n2 = (int)((float)n2 * 2.0f);
            return n2;
        }
        return n2;
    }

    private int acg(SFGUID sFGUID, int n) {
        int n2 = dut.bdi(sFGUID);
        if (n2 > 0) {
            return n2;
        }
        List list = SFGamelogicInfo.sdr();
        if (list != null) {
            for (dup dup2 : list) {
                for (duu duu2 : dup2.jpx()) {
                    if (duu2.jqo() != n) continue;
                    int n3 = dup2.jqf();
                    nhv.aav(0, "SFGlobalResourceHarvestingManager", "getWorldEventLootQuantity() registry miss for " + String.valueOf(sFGUID) + ", config fallback -> " + n3 + " (tier " + dup2.jpp().getDisplayName() + ")");
                    return n3;
                }
            }
        }
        return niu.six().ajx(6, 8);
    }

    private int bvr(int n) {
        return 60;
    }

    static /* synthetic */ ekm aaa(dfg dfg2) {
        return dfg2.MessageDelegator;
    }

    static /* synthetic */ ekm aab(dfg dfg2) {
        return dfg2.MessageDelegator;
    }

    static /* synthetic */ ekm aac(dfg dfg2) {
        return dfg2.MessageDelegator;
    }

    static /* synthetic */ ekm aad(dfg dfg2) {
        return dfg2.MessageDelegator;
    }
}

