// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class fcp
extends ko {
    private int fWo = 0;
    private int ekm = 0;
    private boolean fWp = false;
    private SFVector3 DeltaPos = null;
    private jei DeltaRot = null;

    public fcp() {
        super(9);
        this.hdM = SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION;
    }

    public void sA(int n2) {
        this.fWo = n2;
    }

    public void sB(int n2) {
        this.ekm = n2;
    }

    public void setCollider(boolean bl2) {
        this.fWp = bl2;
    }

    public void setDeltaPos(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public void setDeltaRot(jei jei2) {
        this.DeltaRot = jei2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 4: {
                return "CreateRequestType";
            }
            case 5: {
                return "ModifyRequestType";
            }
            case 6: {
                return "Collider";
            }
            case 7: {
                return "DeltaPos";
            }
            case 8: {
                return "DeltaRot";
            }
        }
        return super.av(n2);
    }

    @Override
    public final void a(cps cps2, int n2) {
        if (cps2.caC() != 12047) {
            return;
        }
        dac dac2 = (dac)cps2;
        boolean bl2 = false;
        if ((dac2.RV & 1) > 0) {
            if (dac2.ekm == 0) {
                return;
            }
            this.ekm = dac2.ekm;
            this.bg(5, n2);
            bl2 = true;
        }
        if ((dac2.RV & 2) > 0) {
            if (dac2.DeltaPos == null) {
                return;
            }
            if (!this.DeltaPos.equals(dac2.DeltaPos)) {
                this.DeltaPos = dac2.DeltaPos;
                this.bg(7, n2);
                bl2 = true;
            }
        }
        if ((dac2.RV & 4) > 0) {
            if (dac2.DeltaRot == null) {
                return;
            }
            if (!this.DeltaRot.equals(dac2.DeltaRot)) {
                this.DeltaRot = dac2.DeltaRot;
                this.bg(8, n2);
                this.bg(5, n2);
                bl2 = true;
            }
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 4: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.fWo;
                return kyx2;
            }
            case 5: {
                kyx kyx3 = new kyx();
                kyx3.tj = n2;
                kyx3.Value = this.ekm;
                return kyx3;
            }
            case 6: {
                hkz hkz2 = new hkz();
                hkz2.tj = n2;
                hkz2.dYy = this.fWp;
                return hkz2;
            }
            case 7: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = this.DeltaPos;
                return gne2;
            }
            case 8: {
                bhw bhw2 = new bhw();
                bhw2.tj = n2;
                bhw2.ctt = this.DeltaRot;
                return bhw2;
            }
        }
        return super.h(n2, n3);
    }
}

