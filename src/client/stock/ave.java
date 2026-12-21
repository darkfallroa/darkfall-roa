// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class ave
extends awr {
    private int grt = 0;
    private float gru = 1.0f;
    private int adp = 0;

    public ave() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.INTERACTION_MANAGER;
    }

    public void amg(int n) {
        this.grt = n;
    }

    public void abq(float f) {
        this.gru = f;
    }

    public void amh(int n) {
        this.adp = n;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "InteractionBitmask";
            }
            case 2: {
                return "BuyAdjustmentValue";
            }
            case 3: {
                return "ServerNodeID";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2.kor() != 12039) {
            return;
        }
        hdy hdy2 = (hdy)hec2;
        boolean bl = false;
        if ((hdy2.afnn & 1) > 0 && this.grt != hdy2.grt) {
            this.grt = hdy2.grt;
            this.abo(1, n);
            bl = true;
        }
        if ((hdy2.afnn & 2) > 0 && this.gru != hdy2.gru) {
            this.gru = hdy2.gru;
            this.abo(2, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.grt;
                return asn2;
            }
            case 2: {
                ask ask2 = new ask();
                ask2.dhv = n;
                ask2.cxp = this.gru;
                return ask2;
            }
            case 3: {
                asn asn3 = new asn();
                asn3.dhv = n;
                asn3.Value = this.adp;
                return asn3;
            }
        }
        return super.abi(n, n2);
    }
}

