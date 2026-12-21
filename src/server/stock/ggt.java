// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;

public class ggt
extends fzz {
    private azt WI = null;
    private azt WJ = null;
    private ldt hkr = null;
    private ldt hks = new ldt();
    private boolean hkt;

    public ggt(gn gn2) {
        super(gn2);
    }

    @Override
    public final azt pg() {
        return this.WI;
    }

    public final ldt bdT() {
        return this.hkr;
    }

    public final void a(ldt ldt2) {
        this.hks = this.hkr;
        this.hkr = ldt2;
        this.hbL.bOy();
    }

    public ldt bdU() {
        return this.hks;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WI = new azt();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        super.a(keb2, bl2);
        this.hbK.aty().a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    @Override
    public final void c(azt azt2) {
        assert (azt2 != null);
        if (this.WI.equals(azt2)) {
            return;
        }
        this.WJ = this.WI;
        this.WI = azt2;
        if (this.WI.brO != this.WJ.brO) {
            if (this.WI.brO) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        this.hbL.bOy();
    }

    @Override
    public void pi() {
        super.pi();
        this.WI = new azt();
    }

    @Override
    protected void a(ikp ikp2) {
        if (!this.LI().isAlive()) {
            return;
        }
        switch (ikp2.JL) {
            case 5: {
                this.cRA = true;
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                this.cRA = false;
                break;
            }
            default: {
                return;
            }
        }
    }
}

