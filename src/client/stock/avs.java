// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class avs
extends auo {
    private int gsu = 0;
    private int gsv = 0;
    private boolean gsw = false;
    private SFVector3 DeltaPos = null;
    private nir DeltaRot = null;

    public avs() {
        super(9);
        this.gyt = SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION;
    }

    public void amo(int n) {
        this.gsu = n;
    }

    public void amp(int n) {
        this.gsv = n;
    }

    public void afd(boolean bl) {
        this.gsw = bl;
    }

    public void abu(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public void aac(nir nir2) {
        this.DeltaRot = nir2;
    }

    @Override
    public String ald(int n) {
        switch (n) {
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
        return super.ald(n);
    }

    @Override
    public final void aaa(hec hec2, int n) {
        if (hec2.kor() != 12047) {
            return;
        }
        hel hel2 = (hel)hec2;
        boolean bl = false;
        if ((hel2.afnn & 1) > 0) {
            if (hel2.gsv == 0) {
                return;
            }
            this.gsv = hel2.gsv;
            this.abo(5, n);
            bl = true;
        }
        if ((hel2.afnn & 2) > 0) {
            if (hel2.DeltaPos == null) {
                return;
            }
            if (!this.DeltaPos.equals(hel2.DeltaPos)) {
                this.DeltaPos = hel2.DeltaPos;
                this.abo(7, n);
                bl = true;
            }
        }
        if ((hel2.afnn & 4) > 0) {
            if (hel2.DeltaRot == null) {
                return;
            }
            if (!this.DeltaRot.equals(hel2.DeltaRot)) {
                this.DeltaRot = hel2.DeltaRot;
                this.abo(8, n);
                this.abo(5, n);
                bl = true;
            }
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 4: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.gsu;
                return asn2;
            }
            case 5: {
                asn asn3 = new asn();
                asn3.dhv = n;
                asn3.Value = this.gsv;
                return asn3;
            }
            case 6: {
                asf asf2 = new asf();
                asf2.dhv = n;
                asf2.cxf = this.gsw;
                return asf2;
            }
            case 7: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = this.DeltaPos;
                return asw2;
            }
            case 8: {
                ass ass2 = new ass();
                ass2.dhv = n;
                ass2.gnn = this.DeltaRot;
                return ass2;
            }
        }
        return super.abi(n, n2);
    }
}

