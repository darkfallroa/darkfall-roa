// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public abstract class cmo
extends cnx
implements cnf {
    protected final cya qex;

    public cmo(cya cya2) {
        assert (cya2 != null);
        this.qex = cya2;
    }

    @Override
    public final clz gme() {
        return null;
    }

    @Override
    public final SFPhysicalObject gmj() {
        return this.qex;
    }

    @Override
    public final void aaa(int n, boolean[] blArray) {
        if (n <= 0) {
            return;
        }
        if (blArray == null) {
            return;
        }
        boolean bl = false;
        for (int i = 0; i < blArray.length; ++i) {
            if (!blArray[i]) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return;
        }
        assert (this.qjl.length == blArray.length);
        if (this.qjm != n) {
            this.qjm = n;
            this.aad(blArray);
            this.aab(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STARTED);
        }
    }

    @Override
    public final void bfn(int n) {
        if (n <= 0) {
            return;
        }
        if (this.qjm == n) {
            this.qjm = 0;
            this.aad(new boolean[6]);
            this.aab(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STOPPED);
        }
    }

    @Override
    public final void aaa(cnw cnw2, boolean bl) {
        this.qex.aab(cnw2, bl);
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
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
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
            }
        }
    }
}

