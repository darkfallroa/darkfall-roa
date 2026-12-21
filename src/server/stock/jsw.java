// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class jsw
extends ko {
    private int lh = 0;
    private String li = null;
    private SFVector3 lj = null;
    private SFVector3 lk = null;
    private boolean ll = false;

    public jsw() {
        super(9);
        this.hdM = SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION;
    }

    public void dK(int n2) {
        this.lh = n2;
    }

    public void bd(String string) {
        this.li = string;
    }

    public void bT(SFVector3 sFVector3) {
        this.lj = sFVector3;
    }

    public void bU(SFVector3 sFVector3) {
        this.lk = sFVector3;
    }

    public void ac(boolean bl2) {
        this.ll = bl2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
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
        return super.av(n2);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 4: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.lh;
                return kyx2;
            }
            case 5: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.li;
                return cho2;
            }
            case 6: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = this.lj;
                return gne2;
            }
            case 7: {
                gne gne3 = new gne();
                gne3.tj = n2;
                gne3.blw = this.lk;
                return gne3;
            }
            case 8: {
                hkz hkz2 = new hkz();
                hkz2.tj = n2;
                hkz2.dYy = this.ll;
                return hkz2;
            }
        }
        return super.h(n2, n3);
    }
}

