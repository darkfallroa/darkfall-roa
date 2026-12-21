// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class avc
extends aur {
    private int grs = 0;

    public avc() {
        super(6);
        this.gyt = SFStateObjectConstants$StateObjectTypes.GROUNDED_MONSTER;
    }

    public void amf(int n) {
        this.grs = n;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 5: {
                return "CollisionSchemeID";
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
        if (hec2 instanceof hds) {
            super.aaa(hec2, n);
            return;
        }
        if (hec2.kor() != 12058) {
            nhv.aav(5, "SFGroundedMonsterStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        boolean bl = false;
        hdx hdx2 = (hdx)hec2;
        if ((hdx2.afnn & 1) > 0) {
            if (hdx2.grs <= 0) {
                nhv.aav(5, "SFGroundedMonsterStateObject", "handleUpdateMessage() CollisionSchemeID is invalid.");
                return;
            }
            if (this.grs == hdx2.grs) {
                return;
            }
            this.grs = hdx2.grs;
            this.abo(5, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        } else {
            nhv.aav(5, "SFGroundedMonsterStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 5: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.grs;
                return asn2;
            }
        }
        return super.abi(n, n2);
    }
}

