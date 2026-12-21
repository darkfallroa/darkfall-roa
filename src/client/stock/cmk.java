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

public abstract class cmk
extends cnx {
    private static final boolean qej = false;
    protected final csy qek;
    protected cmb qel = null;
    protected boolean qem = false;
    protected boolean qen = false;
    private SFVector3 qeo = null;
    private SFVector3 cyx = null;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public cmk(csy csy2) {
        assert (csy2 != null);
        this.qek = csy2;
    }

    public final csy gmd() {
        return this.qek;
    }

    @Override
    public final clz gme() {
        return this.qel;
    }

    public final boolean gmf() {
        return this.qem;
    }

    public final SFVector3 gmg() {
        return this.qeo;
    }

    public final SFVector3 gmh() {
        return this.cyx;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.aoi(this.qel.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.ano()) {
            this.qel.aek(sFGameTime.TotalTime);
        }
    }

    public final cmb gmi() {
        return this.qel;
    }

    @Override
    public final SFPhysicalObject gmj() {
        return this.qek;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qel = new cmb(this);
        this.qel.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qel);
    }

    @Override
    public final boolean ano() {
        return this.qek.gvu();
    }

    @Override
    public void aaa(cnw cnw2, boolean bl) {
        this.qel.glb();
        this.qek.aab(cnw2, bl);
    }

    @Override
    public final void aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (sFVector32.x != 0.0f) {
            double d = (double)sFVector32.x / (Math.PI * 2);
            ((SFAnimatedMeshObjectClient)this.qek.gdz()).aeg(d);
        }
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            this.qek.gdz().adr(sFVector3);
            if (this.qjj.goy().gnl() == 1) {
                // empty if block
            }
        }
    }

    @Override
    public final void bfk(int n) {
        if (n <= 0) {
            return;
        }
        if (this.qjm != n) {
            this.qjm = n;
            this.aab(SFObjectStateConstants$EventTypes.EVENT_FLYINGSKILL_STARTED);
        }
    }

    @Override
    public final void bfl(int n) {
        if (n <= 0) {
            return;
        }
        if (this.qjm == n) {
            this.qjm = 0;
            this.aab(SFObjectStateConstants$EventTypes.EVENT_FLYINGSKILL_STOPPED);
        }
    }

    public final void aeh(SFVector3 sFVector3) {
        this.qeo = this.cyx;
        this.cyx = sFVector3;
        this.qel.glb();
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_FLYINGMODE_CHANGED: {
                this.aaa(coa2);
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.adb(coa2.qjs, coa2.qjt);
                break;
            }
            default: {
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
            }
        }
    }

    protected abstract void aaa(coa var1);

    @Override
    protected final void aah(int n, String string, String string2) {
    }

    private void bfm(int n) {
        this.qek.had().aaa(n, (grj)null);
    }

    private void adb(int n, int n2) {
        block0 : switch (n2) {
            case 1: {
                if (n == 2) {
                    if (this.qek.gdz() == null) {
                        return;
                    }
                    this.qel.bff(196686);
                    this.qek.hbs();
                    break;
                }
                if (n != 4) break;
                this.gmn();
                this.qek.hbr();
                break;
            }
            case 3: {
                if (n == 1) {
                    this.qel.bff(1442110);
                    this.qek.aol(true);
                    break;
                }
                this.qel.bff(1442189);
                this.qek.aol(false);
                break;
            }
            case 4: {
                switch (n) {
                    case 2: {
                        this.qek.hbp();
                        break;
                    }
                    case 3: {
                        this.qek.hbp();
                        if (!this.ano() || !this.qem) break block0;
                        this.qen = true;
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
            default: {
                return;
            }
        }
    }
}

