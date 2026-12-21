// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public abstract class cnk
extends cnx {
    private static final boolean qfn = false;
    private static final boolean qfo = false;
    protected final ctk qfp;
    protected cmd qfq = null;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public cnk(ctk ctk2) {
        assert (ctk2 != null);
        this.qfp = ctk2;
    }

    public final ctk gmw() {
        return this.qfp;
    }

    @Override
    public final clz gme() {
        return this.qfq;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.aoi(this.qfq.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        this.qfq.bgf();
    }

    public final cmd gmx() {
        return this.qfq;
    }

    @Override
    public final SFPhysicalObject gmj() {
        return this.qfp;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qfq = new cmd(this);
        this.qfq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qfq);
    }

    @Override
    public final boolean ano() {
        return this.qfp.gvu();
    }

    @Override
    public void aaa(cnw cnw2, boolean bl) {
        this.qfq.glb();
        this.qfp.aab(cnw2, bl);
    }

    @Override
    public final void aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector32.x != 0.0f) {
            double d = (double)sFVector32.x / (Math.PI * 2);
            ((SFAnimatedMeshObjectClient)this.qfp.gdz()).aeg(d);
        }
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            this.qfp.gdz().adr(sFVector3);
            if (this.qjj.goy().gnl() == 1) {
                // empty if block
            }
        }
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
        int n2 = blArray.length;
        for (int i = 0; i < n2; ++i) {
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
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                this.qfq.glb();
                break;
            }
            case HANDLE_FLYINGMODE_CHANGED: {
                this.aaa(coa2);
                break;
            }
            case HANDLE_LEANINGMODE_CHANGED: {
                this.qfq.ada(coa2.qjs, coa2.qjt);
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.adb(coa2.qjs, coa2.qjt);
                break;
            }
            case HANDLE_POSTUREMODE_CHANGED: {
                this.aac(coa2);
                break;
            }
            case HANDLE_WEAPONMODE_CHANGED: {
                this.aad(coa2);
                break;
            }
            case START_FLYING_ANIMATION: {
                this.aae(coa2);
                break;
            }
            case STOP_CLIMBING: {
                this.aaf(coa2);
                break;
            }
            case STOP_CURRENT_MOVEMENTSKILL: {
                this.aab(coa2);
                break;
            }
            default: {
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
            }
        }
    }

    protected abstract void aaa(coa var1);

    private void aac(coa coa2) {
        switch (coa2.qjt) {
            case 3: {
                if (!this.ano()) break;
                this.qfp.hap().bik(coa2.qjt);
                break;
            }
            case 6: {
                if (this.ano()) {
                    if (coa2.qjs != 3) break;
                    this.qfp.hap().bik(coa2.qjt);
                    break;
                }
                if (coa2.qjs != 7) break;
                this.qfp.haq().bil(1);
                break;
            }
            case 7: {
                if (this.ano()) break;
                break;
            }
            default: {
                return;
            }
        }
        if (!(this.ano() || coa2.qjs != 1 && coa2.qjs != 4)) {
            this.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
        }
    }

    private void aad(coa coa2) {
        assert (coa2.hdp == 7);
        switch (coa2.qjt) {
            case 2: 
            case 4: {
                this.qfq.glk();
            }
        }
    }

    private void aae(coa coa2) {
        assert (coa2.hdp == 1);
        switch (coa2.qjt) {
            case 1: {
                if (this.qjj.goy().goe()) break;
                this.qfq.bff(589905);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                switch (coa2.qjs) {
                    case 1: 
                    case 2: 
                    case 5: {
                        if (this.qjj.goy().goe()) break;
                        this.qfq.bff(590123);
                    }
                }
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                if (this.qjj.goy().goe()) {
                    this.qfq.bff(262383);
                    break;
                }
                this.qfq.bff(590134);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaf(coa coa2) {
        assert (!this.ano());
        switch (coa2.qjt) {
            case 3: 
            case 6: {
                this.qfp.haq().bil(1);
                break;
            }
        }
    }

    @Override
    protected final void aah(int n, String string, String string2) {
    }

    private void bfm(int n) {
        if (n == SFSkillConstants.vyz) {
            n = SFSkillConstants.vyx;
        }
        this.qfp.had().aaa(n, (grj)null);
    }

    private void adb(int n, int n2) {
        block0 : switch (n2) {
            case 1: {
                if (n == 2) {
                    if (this.qfp.gdz() == null) {
                        return;
                    }
                    this.qfq.bff(196686);
                    this.qfp.hbs();
                    break;
                }
                if (n != 4) break;
                this.gmn();
                this.qfp.hbr();
                break;
            }
            case 3: {
                if (n == 1) {
                    this.qfq.bff(1442110);
                    this.qfp.aol(true);
                    break;
                }
                this.qfq.bff(1442189);
                this.qfp.aol(false);
                break;
            }
            case 4: {
                switch (n) {
                    case 2: {
                        this.qfp.hbp();
                        break;
                    }
                    case 3: {
                        this.qfp.hbp();
                        if (!this.ano()) break block0;
                        this.gna();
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

    private void aab(coa coa2) {
        cnw cnw2 = this.goy();
        block0 : switch (cnw2.gnm()) {
            case 3: {
                switch (coa2.qjs) {
                    case 2: {
                        this.bfm(SFSkillConstants.vyk);
                        break block0;
                    }
                    case 3: {
                        this.bfm(SFSkillConstants.vyx);
                        break block0;
                    }
                }
                return;
            }
            case 6: {
                switch (coa2.qjs) {
                    case 2: {
                        this.bfm(SFSkillConstants.vzc);
                        break block0;
                    }
                    case 3: {
                        this.bfm(SFSkillConstants.vyx);
                        break block0;
                    }
                    case 4: {
                        this.bfm(SFSkillConstants.vyz);
                        break block0;
                    }
                }
                return;
            }
            case 7: {
                break;
            }
            default: {
                return;
            }
        }
    }
}

