// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class jtb
extends gmv {
    public jtb() {
        super(0);
        this.hdM = SFStateObjectConstants$StateObjectTypes.ANNOTATION_MANAGER;
    }

    @Override
    public void a(cps cps2, int n2) {
        switch (cps2.caC()) {
            case 12052: {
                this.a((gsy)cps2, n2);
                break;
            }
            default: {
                dkh.c(5, "SFAnnotationManagerStateObject", "handleUpdateMessage() Invalid updatemessage provided: " + cps2.getClass().getName());
                return;
            }
        }
    }

    @Override
    public void nb(int n2) {
        fui fui2 = this.wE(n2);
        if (fui2 == null) {
            dkh.c(5, "SFAnnotationManagerStateObject", "notifyEventPropertyTimerTimedOut() EventProperty " + n2 + " was not found.");
            return;
        }
        this.b(fui2);
        this.e(n2);
    }

    private boolean a(int n2, SFVector3 sFVector3, String string, int n3, boolean bl2, int n4) {
        assert (n2 > 0);
        assert (sFVector3 != null);
        assert (string != null);
        assert (n3 > 0);
        flq flq2 = this.FP(n2);
        if (flq2 != null) {
            flq2.Position = sFVector3;
            flq2.bD = string;
            flq2.ResourceType = n3;
            flq2.dCB = bl2;
            flq2.bd(2, this.baS());
            this.a(flq2.aWz(), (Integer)n4);
            if (this.aFA.O(this.getGUID(), flq2.aPj())) {
                this.aFA.b(this, flq2.aPj());
            } else {
                dkh.c(5, "SFAnnotationManagerStateObject", "createAnnotationProperty() Could not find eventpropertytimer for annotation " + flq2.ID);
                assert (false);
            }
            return true;
        }
        flq2 = new flq();
        flq2.th(this.bgn());
        flq2.ID = n2;
        flq2.Position = sFVector3;
        flq2.bD = string;
        flq2.ResourceType = n3;
        flq2.dCB = bl2;
        flq2.bd(1, this.baS());
        this.a(flq2);
        this.a(flq2.aWz(), (Integer)n4);
        return true;
    }

    private flq FP(int n2) {
        for (fui fui2 : this.hub.values()) {
            if (!(fui2 instanceof flq)) continue;
            flq flq2 = (flq)fui2;
            if (flq2.ID != n2) continue;
            return flq2;
        }
        return null;
    }

    private boolean bN(int n2, int n3) {
        assert (n2 > 0);
        flq flq2 = this.FP(n2);
        if (flq2 == null) {
            dkh.c(5, "SFAnnotationManagerStateObject", "removeAnnotationProperty() Annotationproperty for annotation " + n2 + " was not found.");
            return false;
        }
        flq2.bd(4, this.baS());
        this.a(flq2.aWz(), (Integer)n3);
        this.aFA.c(this, flq2.aPj());
        return true;
    }

    private void a(gsy gsy2, int n2) {
        boolean bl2 = false;
        if ((gsy2.aGI & 1) != 0) {
            bl2 = this.a(gsy2.ggu, gsy2.Position, gsy2.bD, gsy2.ResourceType, gsy2.dCB, n2);
        }
        if ((gsy2.aGI & 4) != 0) {
            bl2 = this.bN(gsy2.ggu, n2);
        }
        if (bl2) {
            this.baU();
        }
    }
}

