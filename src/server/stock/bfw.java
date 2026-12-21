// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class bfw
extends djb {
    private int aLj = 1;

    public bfw() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.WILDLIFE_OBJECT;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "LifeMode";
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
        if (!(cps2 instanceof eqj)) {
            dkh.c(5, "SFWildlifeObjectStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        boolean bl2 = false;
        eqj eqj2 = (eqj)cps2;
        if ((eqj2.RV & 1) > 0) {
            if (eqj2.aLj < 0) {
                dkh.c(5, "SFWildlifeObjectStateObject", "handleUpdateMessage() LifeMode is invalid.");
                return;
            }
            if (this.aLj == eqj2.aLj) {
                return;
            }
            this.aLj = eqj2.aLj;
            this.bg(3, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        } else {
            dkh.c(5, "SFWildlifeObjectStateObject", "handleUpdateMessage() Nothing has changed for stateobject " + this.GUID);
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.aLj;
                return kyx2;
            }
        }
        return super.h(n2, n3);
    }
}

