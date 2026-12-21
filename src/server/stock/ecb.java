// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFVector3;

public class ecb
extends bph {
    private mq[] fdN = new mq[3];
    private int fdO = 0;
    private mq fdP = null;
    public int fdQ = -1;
    private int acs = 0;

    public ecb() {
        super(6);
        this.hdM = SFStateObjectConstants$StateObjectTypes.STREAMING_MESH;
        this.hdT = 5;
    }

    public ecb(int n2) {
        super(n2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.STREAMING_MESH;
        this.hdT = 5;
    }

    public mq[] azX() {
        return this.fdN;
    }

    public int azY() {
        return this.fdO;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 5: {
                return "PositionalData";
            }
        }
        return super.av(n2);
    }

    public final enm azZ() {
        if (this.fdP == null) {
            return this.h(5, -1);
        }
        ckd ckd2 = new ckd();
        ckd2.tj = 5;
        ckd2.dHj = this.fdP;
        return ckd2;
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2.caC() != 12041) {
            dkh.c(5, "SFStreamingMeshStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        aqz aqz2 = (aqz)cps2;
        boolean bl2 = false;
        if ((aqz2.RV & 4) > 0) {
            assert (aqz2.aQa != null);
            mq mq2 = aqz2.aQa;
            mq2.wb = n2;
            if (mq2.vS <= this.acs) {
                dkh.c(5, "SFStreamingMeshStateObject", "handleUpdateMessage(): LastPhysicsStep=" + this.acs + " Update PS=" + mq2.vS);
            }
            this.acs = mq2.vS;
            this.fdN[this.fdO++] = mq2;
            if (this.fdO == 3) {
                this.fdO = 0;
            }
            this.bg(5, n2);
            this.fdP = mq2;
            bl2 = true;
        }
        if ((aqz2.RV & 1) > 0) {
            dkh.c(5, "SFStreamingMeshStateObject", "handleUpdateMessage() Should not update position or rotation properties.");
            dkh.c(5, "SFStreamingMeshStateObject", "handleUpdateMessage() FileName='" + this.FileName + "'");
            super.a(cps2, n2);
        }
        if ((aqz2.RV & 2) > 0) {
            super.a(cps2, n2);
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    protected SFVector3 pB() {
        if (this.fdP == null) {
            return super.pB();
        }
        return this.fdP.jH();
    }

    @Override
    protected jei Pc() {
        if (this.fdP == null) {
            return super.Pc();
        }
        return this.fdP.jJ();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 5: {
                ckd ckd2 = new ckd();
                ckd2.tj = n2;
                if (this.fdP != null) {
                    if (this.fdP.wb <= n3) {
                        return null;
                    }
                    ckd2.dHj = this.fdP;
                }
                return ckd2;
            }
        }
        return super.h(n2, n3);
    }
}

