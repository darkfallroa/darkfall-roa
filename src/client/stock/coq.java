// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;

public abstract class coq
extends cnx
implements cnf {
    protected final SFGunTank qlw;
    protected boolean qlx = false;
    protected boolean qly = false;

    public coq(SFGunTank sFGunTank) {
        assert (sFGunTank != null);
        this.qlw = sFGunTank;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public final clz gme() {
        return null;
    }

    @Override
    public final SFPhysicalObject gmj() {
        return this.qlw;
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
        this.qlw.aab(cnw2, bl);
    }

    protected abstract void aaa(coa var1);

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                break;
            }
            case HANDLE_FLYINGMODE_CHANGED: {
                this.aaa(coa2);
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.adb(coa2.qjs, coa2.qjt);
                break;
            }
            case HANDLE_WATERCONTACTMODE_CHANGED: {
                if (this.ano()) break;
                ((cym)this.qlw).bly(coa2.qjt);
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

    private void adb(int n, int n2) {
        block0 : switch (n2) {
            case 3: {
                assert (n == 1);
                break;
            }
            case 4: {
                switch (n) {
                    case 3: {
                        if (!this.ano() || !this.qlx) break block0;
                        this.qly = true;
                        break;
                    }
                }
                break;
            }
            default: {
                return;
            }
        }
    }
}

