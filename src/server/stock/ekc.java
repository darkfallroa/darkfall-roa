// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public abstract class ekc
extends bga
implements od {
    protected final bni fpW;

    public ekc(bni bni2) {
        assert (bni2 != null);
        this.fpW = bni2;
    }

    @Override
    public final jcn pW() {
        return null;
    }

    @Override
    public final gcu pY() {
        return this.fpW;
    }

    @Override
    public final void a(int n2, boolean[] blArray) {
        if (n2 <= 0) {
            return;
        }
        if (blArray == null) {
            return;
        }
        boolean bl2 = false;
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            if (!blArray[i2]) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        assert (this.aYJ.length == blArray.length);
        if (this.cpr != n2) {
            this.cpr = n2;
            this.b(blArray);
            this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STARTED);
        }
    }

    @Override
    public final void bz(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.cpr == n2) {
            this.cpr = 0;
            this.b(new boolean[6]);
            this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STOPPED);
        }
    }

    @Override
    public final void a(keb keb2, boolean bl2) {
        this.fpW.b(keb2, bl2);
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                break;
            }
            case HANDLE_WATERCONTACTMODE_CHANGED: {
                break;
            }
            case UPDATE_MAXCONTACTVELOCITY: {
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }
}

