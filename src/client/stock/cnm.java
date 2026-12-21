// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.util.SFGameTime;

public class cnm
extends cnk {
    private cod qer = null;
    private cod qes = null;
    private float qft = 0.0f;

    public cnm(ctl ctl2) {
        super(ctl2);
        this.qjn = new cnv(this);
    }

    @Override
    public final cod gmk() {
        return this.qer;
    }

    public final void aac(cod cod2) {
        this.qer = cod2;
        this.qes = cod2;
    }

    @Override
    public void gmy() {
        float f = this.gow();
        if (this.qft == f) {
            return;
        }
        this.qft = f;
        boolean bl = this.qjj.goy().gof();
        this.qfp.haq().aac(this.qft, bl);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qjn.gmz()) {
            assert (this.qfp.gdz() != null);
            assert (this.qjn != null);
            this.qjn.gnf();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qer = new cod();
    }

    @Override
    public void aaa(cnw cnw2, boolean bl) {
        super.aaa(cnw2, bl);
        this.qfp.had().aab(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    @Override
    public final void aab(cod cod2) {
        assert (cod2 != null);
        if (this.qer.equals(cod2)) {
            return;
        }
        this.qes = this.qer;
        this.qer = cod2;
        if (this.qes.qkl != this.qer.qkl) {
            switch (this.qer.qkl) {
                case 0: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                    break;
                }
                case 1: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_WADING);
                    break;
                }
                case 2: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_SWIMMING);
                    break;
                }
                case 3: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIVED);
                    break;
                }
            }
        }
        boolean bl = this.qer.gpm();
        boolean bl2 = this.qes.gpm();
        if (this.qer.qkh != this.qes.qkh) {
            if (this.qer.qkh) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.qer.qki != this.qes.qki) {
            if (this.qer.qki) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_CLIMBING);
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_CLIMBING);
            }
        }
        if (this.qer.qkj != this.qes.qkj && !this.qes.qkj) {
            this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    @Override
    public void gmn() {
        super.gmn();
        this.qer = new cod();
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        if (sFObjectStateConstants$OperationTypes == SFObjectStateConstants$OperationTypes.HANDLE_LIFEMODE_CHANGED) {
            ((ctf)this.qfp.hap()).bij(coa2.qjt);
        }
        super.aaa(sFObjectStateConstants$OperationTypes, coa2);
    }

    @Override
    protected void aaa(coa coa2) {
        assert (this.qjn != null);
        if (!this.goy().fnf()) {
            return;
        }
        this.qjn.adc(coa2.qjs, coa2.qjt);
    }
}

