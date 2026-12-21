// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import spenefett.gamelogic.message.SFMessageBase;

public class byx
extends cgf {
    private boolean Initialized;
    private byy ntm;

    @Override
    public void initialize() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.ntm = new byy(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ntm);
    }

    public byy ffl() {
        assert (this.Initialized);
        return this.ntm;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        if (sFMessageBase instanceof geo) {
            this.aab((geo)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof fvm) {
            this.aaa((fvm)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof gqu) {
            this.aaa((gqu)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof esj) {
            this.aaa((esj)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof hfo) {
            this.aaa((hfo)sFMessageBase);
            return;
        }
        if (sFMessageBase instanceof fjf) {
            this.aab((fjf)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aab(geo geo2) {
        assert (nfe.ahn(geo2));
    }

    private void aaa(fvm fvm2) {
        fvn fvn2 = (fvn)this.MessageDelegator.aap(7945, this.GUID, fvm2.aej());
        fvn2.gpb = this.GUID;
        fvn2.aihm = 100.0f;
        fvn2.aihn = 90.0f;
        fvn2.aihl = new HashMap();
        this.MessageDelegator.abd(fvn2);
    }

    private void aaa(gqu gqu2) {
        gqv gqv2 = (gqv)this.MessageDelegator.aap(4614, this.GUID, gqu2.aej());
        gqv2.ajqd = new dhf[0];
        this.MessageDelegator.abd(gqv2);
    }

    private void aaa(esj esj2) {
        esk esk2 = (esk)this.MessageDelegator.aap(12802, this.GUID, esj2.aej());
        esk2.afyf = null;
        this.MessageDelegator.abd(esk2);
    }

    private void aaa(hfo hfo2) {
        assert (nfe.ahn(hfo2));
    }

    private void aab(fjf fjf2) {
        fjg fjg2 = (fjg)this.MessageDelegator.aap(23561, this.GUID, fjf2.aej());
        fjg2.ahna = new bab[0];
        this.MessageDelegator.abd(fjg2);
    }
}

