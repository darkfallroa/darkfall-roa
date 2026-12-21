// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class acj
extends lef {
    private int cl = 0;
    private float cm = 0.0f;

    public acj() {
        super(7);
        this.hdM = SFStateObjectConstants$StateObjectTypes.PLAYER_OBJECT;
    }

    public void cp(int n2) {
        this.cl = n2;
    }

    public void aD(float f2) {
        this.cm = f2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 5: {
                return "CollisionSchemeID";
            }
            case 6: {
                return "ViewUpDownRotation";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2 instanceof awd) {
            super.a(cps2, n2);
            return;
        }
        if (cps2 instanceof avi) {
            super.a(cps2, n2);
            return;
        }
        if (cps2.caC() != 12046) {
            dkh.c(5, "SFPlayerObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        boolean bl2 = false;
        bh bh2 = (bh)cps2;
        if ((bh2.RV & 1) > 0) {
            if (bh2.cl < 0) {
                dkh.c(5, "SFPlayerObjectStateObject", "handleUpdateMessage() CollisionSchemeID is invalid.");
                return;
            }
            if (this.cl == bh2.cl) {
                return;
            }
            this.cl = bh2.cl;
            this.bg(5, n2);
            bl2 = true;
        }
        if ((bh2.RV & 2) > 0) {
            if (bh2.cm == this.cm) {
                return;
            }
            this.cm = bh2.cm;
            this.bg(6, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        } else {
            dkh.c(5, "SFPlayerObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 5: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.cl;
                return kyx2;
            }
            case 6: {
                fmq fmq2 = new fmq();
                fmq2.tj = n2;
                fmq2.ake = this.cm;
                return fmq2;
            }
        }
        return super.h(n2, n3);
    }
}

