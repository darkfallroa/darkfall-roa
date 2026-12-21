// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.util.SFGameTime;

public class xi
extends xt {
    private azt WI = null;
    private azt WJ = null;
    private float WK = 0.0f;

    public xi(aun aun2) {
        super(aun2);
        this.cpt = new iod(this);
    }

    @Override
    public final azt pg() {
        return this.WI;
    }

    public final void b(azt azt2) {
        this.WI = azt2;
        this.WJ = azt2;
    }

    @Override
    public void ph() {
        float f2 = this.LG();
        if (this.WK == f2) {
            return;
        }
        this.WK = f2;
        boolean bl2 = this.cpp.LI().bXZ();
        this.Xj.atF().b(this.WK, bl2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cpt.LJ()) {
            assert (this.Xj.bu() != null);
            assert (this.cpt != null);
            this.cpt.bHS();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WI = new azt();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        super.a(keb2, bl2);
        this.Xj.aty().a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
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
        boolean bl2 = this.WI.Hh();
        boolean bl3 = this.WJ.Hh();
        if (this.WI.brO != this.WJ.brO) {
            if (this.WI.brO) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.WI.brP != this.WJ.brP) {
            if (this.WI.brP) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_CLIMBING);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_CLIMBING);
            }
        }
        if (this.WI.brQ != this.WJ.brQ && !this.WJ.brQ) {
            this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    @Override
    public void pi() {
        super.pi();
        this.WI = new azt();
    }

    @Override
    protected void a(ikp ikp2) {
        assert (this.cpt != null);
        if (!this.LI().isAlive()) {
            return;
        }
        this.cpt.bI(ikp2.aOE, ikp2.JL);
    }
}

