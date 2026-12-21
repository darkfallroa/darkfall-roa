// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class lqy
extends ekc {
    private static final boolean Xi = false;
    private azt WI = null;
    private azt WJ = null;

    public lqy(bni bni2) {
        super(bni2);
    }

    @Override
    public azt pg() {
        return this.WI;
    }

    @Override
    public boolean isServerObject() {
        return false;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WI = new azt();
    }

    @Override
    public final void c(azt azt2) {
        assert (azt2 != null);
        if (this.WI.equals(azt2)) {
            return;
        }
        this.WJ = this.WI;
        this.WI = azt2;
        if (this.WJ.brS != this.WI.brS) {
            switch (this.WI.brS) {
                case 0: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                    break;
                }
                case 1: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_WADING);
                    break;
                }
                case 2: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_SWIMMING);
                    break;
                }
                case 3: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIVED);
                    break;
                }
            }
        }
        if (this.WI.brO != this.WJ.brO) {
            if (this.WI.brO) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.WI.brQ != this.WJ.brQ && !this.WJ.brQ) {
            this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    public final void Vu() {
        this.cpp.LI().setDefaultValues();
        this.WI = new azt();
        this.WJ = null;
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case UPDATE_MAXCONTACTVELOCITY: {
                float f2 = this.LL();
                this.fpW.K(f2);
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    @Override
    protected void c(int n2, String string, String string2) {
    }

    private float LL() {
        return 10.0f;
    }
}

