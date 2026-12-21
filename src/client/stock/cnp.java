// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class cnp
extends cnx
implements cnf {
    protected final cyp qfw;
    private cmf qfx = null;

    public cnp(cyp cyp2) {
        assert (cyp2 != null);
        this.qfw = cyp2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.aoi(this.qfx.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.qfw != null);
        this.qfx.bgf();
    }

    @Override
    public final clz gme() {
        return this.qfx;
    }

    @Override
    public final SFPhysicalObject gmj() {
        return this.qfw;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qfx = new cmf(this);
        this.qfx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qfx);
    }

    @Override
    public final boolean ano() {
        return this.qfw.gvu();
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
        this.qfx.glb();
        this.qfw.aab(cnw2, bl);
    }

    protected abstract void aaa(coa var1);

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                this.qfx.glb();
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
            case HANDLE_POSTUREMODE_CHANGED: {
                break;
            }
            case START_FLYING_ANIMATION: {
                this.aae(coa2);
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
        switch (n2) {
            case 4: {
                this.qfw.hsu();
                if (!this.ano()) break;
                this.gna();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aae(coa coa2) {
        assert (coa2.hdp == 1);
        switch (coa2.qjt) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                switch (coa2.qjs) {
                    case 1: 
                    case 2: 
                    case 5: {
                        if (this.qjj.goy().goe()) break;
                        this.qfx.bff(262494);
                    }
                }
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                this.qfx.bff(262493);
                break;
            }
            default: {
                return;
            }
        }
    }
}

