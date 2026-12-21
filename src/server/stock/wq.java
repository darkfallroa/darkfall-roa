// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class wq
extends lef {
    private int cl = 0;

    public wq() {
        super(6);
        this.hdM = SFStateObjectConstants$StateObjectTypes.GROUNDED_MONSTER;
    }

    public void cp(int n2) {
        this.cl = n2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 5: {
                return "CollisionSchemeID";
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
        if (cps2.caC() != 12058) {
            dkh.c(5, "SFGroundedMonsterStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        boolean bl2 = false;
        bjf bjf2 = (bjf)cps2;
        if ((bjf2.RV & 1) > 0) {
            if (bjf2.cl <= 0) {
                dkh.c(5, "SFGroundedMonsterStateObject", "handleUpdateMessage() CollisionSchemeID is invalid.");
                return;
            }
            if (this.cl == bjf2.cl) {
                return;
            }
            this.cl = bjf2.cl;
            this.bg(5, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        } else {
            dkh.c(5, "SFGroundedMonsterStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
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
        }
        return super.h(n2, n3);
    }
}

