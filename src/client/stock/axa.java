// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class axa
extends avx {
    private int haw = 1;

    public axa() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.WILDLIFE_OBJECT;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "LifeMode";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2 instanceof hej) {
            super.aaa(hec2, n);
            return;
        }
        if (!(hec2 instanceof heq)) {
            nhv.aav(5, "SFWildlifeObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        boolean bl = false;
        heq heq2 = (heq)hec2;
        if ((heq2.afnn & 1) > 0) {
            if (heq2.haw < 0) {
                nhv.aav(5, "SFWildlifeObjectStateObject", "handleUpdateMessage() LifeMode is invalid.");
                return;
            }
            if (this.haw == heq2.haw) {
                return;
            }
            this.haw = heq2.haw;
            this.abo(3, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        } else {
            nhv.aav(5, "SFWildlifeObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.haw;
                return asn2;
            }
        }
        return super.abi(n, n2);
    }
}

