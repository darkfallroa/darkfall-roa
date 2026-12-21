// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cqh
extends cgf
implements cgj {
    public static final int qsm = 15;
    private Map qsn = ner.rzk();
    private int dah = 1;

    public void aaa(cqf cqf2) {
        this.MessageDelegator.aoi(cqf2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17921: {
                this.aaa((gfn)sFMessageBase);
                break;
            }
            case 18946: {
                this.aaa((fyl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fyl fyl2) {
        if (fyl2.nhn == -1) {
            return;
        }
        if (fyl2.eic == null) {
            return;
        }
        assert (fyl2.eic.dmd == 3);
        gfn gfn2 = (gfn)this.qsn.remove(fyl2.nhn);
        if (gfn2 == null) {
            return;
        }
        this.aaa(fyl2.eic, gfn2);
    }

    private void aaa(gfn gfn2) {
        int n = this.dah++;
        this.qsn.put(n, gfn2);
        fyk fyk2 = (fyk)this.MessageDelegator.aap(18945, this.GUID, net.bozp);
        fyk2.nhn = n;
        fyk2.ehv = 3;
        this.MessageDelegator.abd(fyk2);
    }

    private void aaa(ahv ahv2, gfn gfn2) {
        assert (ahv2 != null);
        assert (gfn2 != null);
        cqi cqi2 = new cqi();
        cqi2.aem(this.MessageDelegator.fcs().TotalTime);
        cqi2.ali(gfn2.aej());
        cqi2.aam(gfn2.aom);
        cqi2.avw(gfn2.qsp);
        cqi2.afb(gfn2.dak);
        cqi2.agl(gfn2.pye);
        cqi2.agm(gfn2.aglh);
        cqi2.acw(gfn2.dqz);
        cqi2.acx(gfn2.dra);
        cqi2.dcl = gfn2.dcl;
        cqn cqn2 = new cqn(this, cqi2, gfn2.qtn, gfn2.fxx);
        cqn2.setGUID(this.MessageDelegator.kbu());
        cqn2.bhg(15);
        cqn2.aag(ahv2);
        this.MessageDelegator.aaa(cqn2);
        gfo gfo2 = (gfo)this.MessageDelegator.aap(17922, this.getGUID(), gfn2.aej());
        this.MessageDelegator.aab(gfn2, gfo2);
        gfo2.ajar = 0;
        gfo2.jik = cqn2.getGUID();
        this.MessageDelegator.abc(gfo2);
        ggk ggk2 = (ggk)this.MessageDelegator.aap(17930, this.getGUID(), gfn2.aej());
        ggk2.jik = cqn2.getGUID();
        ggk2.fxo = 15;
        ggk2.fxn = 1;
        ggk2.qtn = gfn2.qtn;
        ggk2.fxx = gfn2.fxx;
        this.MessageDelegator.abd(ggk2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }
}

