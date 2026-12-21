// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class jdh
extends esw
implements lct {
    private Map jww = kvs.cgz();

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26369: {
                this.a((kwu)sFMessageBase);
                break;
            }
            case 26371: {
                this.a((lwj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kwu kwu2) {
        gmo gmo2 = (gmo)this.MessageDelegator.a(26370, this.getGUID(), kwu2.cC());
        this.MessageDelegator.a(kwu2, gmo2);
        iwp iwp2 = (iwp)hsj.bvW().get(kwu2.ahJ);
        if (iwp2 == null) {
            assert (false);
            gmo2.cW = 2;
            this.MessageDelegator.w(gmo2);
            return;
        }
        if (iwp2.bKW() <= 0) {
            gmo2.cW = 3;
            this.MessageDelegator.w(gmo2);
            return;
        }
        String string = hip.ca(kwu2.kOx);
        if (string == null) {
            assert (false);
            gmo2.cW = 1;
            this.MessageDelegator.w(gmo2);
            return;
        }
        gms gms2 = new gms(string, kwu2.ahJ);
        lth lth2 = (lth)this.jww.get(gms2);
        if (lth2 == null) {
            lth2 = new lth(0);
            this.jww.put(gms2, lth2);
        }
        if (lth2.intValue() >= iwp2.bKW()) {
            gmo2.cW = 1;
            this.MessageDelegator.w(gmo2);
            return;
        }
        lth2.setValue(lth2.intValue() + 1);
        gmo2.cW = 3;
        this.MessageDelegator.w(gmo2);
    }

    private void a(lwj lwj2) {
        String string = hip.ca(lwj2.kOx);
        if (string == null) {
            assert (false);
            return;
        }
        gms gms2 = new gms(string, lwj2.ahJ);
        lth lth2 = (lth)this.jww.get(gms2);
        if (lth2 == null) {
            assert (false);
            return;
        }
        lth2.setValue(lth2.intValue() - 1);
        if (lth2.intValue() < 0) {
            assert (false);
            lth2.setValue(0);
        }
    }
}

