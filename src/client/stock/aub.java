// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class aub
extends auo {
    private int gpt = 0;
    private String bgz = null;
    private SFVector3 gpu = null;
    private SFVector3 gpv = null;
    private boolean gpw = false;

    public aub() {
        super(9);
        this.gyt = SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    public void aby(String string) {
        this.bgz = string;
    }

    public void abq(SFVector3 sFVector3) {
        this.gpu = sFVector3;
    }

    public void abr(SFVector3 sFVector3) {
        this.gpv = sFVector3;
    }

    public void aev(boolean bl) {
        this.gpw = bl;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 4: {
                return "SubsetID";
            }
            case 5: {
                return "FrameName";
            }
            case 6: {
                return "InitialTranslation";
            }
            case 7: {
                return "InitialRotation";
            }
            case 8: {
                return "AllowCollision";
            }
        }
        return super.ald(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 4: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.gpt;
                return asn2;
            }
            case 5: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.bgz;
                return asu2;
            }
            case 6: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = this.gpu;
                return asw2;
            }
            case 7: {
                asw asw3 = new asw();
                asw3.dhv = n;
                asw3.czi = this.gpv;
                return asw3;
            }
            case 8: {
                asf asf2 = new asf();
                asf2.dhv = n;
                asf2.cxf = this.gpw;
                return asf2;
            }
        }
        return super.abi(n, n2);
    }
}

