// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class avy
extends aur {
    private int grs = 0;
    private float gte = 0.0f;

    public avy() {
        super(7);
        this.gyt = SFStateObjectConstants$StateObjectTypes.PLAYER_OBJECT;
    }

    public void amf(int n) {
        this.grs = n;
    }

    public void abw(float f) {
        this.gte = f;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 5: {
                return "CollisionSchemeID";
            }
            case 6: {
                return "ViewUpDownRotation";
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
        if (hec2.kor() != 12046) {
            nhv.aav(5, "SFPlayerObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        boolean bl = false;
        hek hek2 = (hek)hec2;
        if ((hek2.afnn & 1) > 0) {
            if (hek2.grs < 0) {
                nhv.aav(5, "SFPlayerObjectStateObject", "handleUpdateMessage() CollisionSchemeID is invalid.");
                return;
            }
            if (this.grs == hek2.grs) {
                return;
            }
            this.grs = hek2.grs;
            this.abo(5, n);
            bl = true;
        }
        if ((hek2.afnn & 2) > 0) {
            if (hek2.gte == this.gte) {
                return;
            }
            this.gte = hek2.gte;
            this.abo(6, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        } else {
            nhv.aav(5, "SFPlayerObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + String.valueOf(this.GUID));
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
            case 6: {
                ask ask2 = new ask();
                ask2.dhv = n;
                ask2.cxp = this.gte;
                return ask2;
            }
        }
        return super.abi(n, n2);
    }
}

