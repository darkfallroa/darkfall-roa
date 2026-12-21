// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;

public class jlz
extends gxo {
    private azt WI = null;
    private azt WJ = null;
    private ldt jKm = null;
    private ldt jKn = new ldt();
    private boolean hkt;

    public jlz(era era2) {
        super(era2);
    }

    @Override
    public final azt pg() {
        return this.WI;
    }

    public final ldt bSp() {
        return this.jKm;
    }

    public final void b(ldt ldt2) {
        this.jKn = this.jKm;
        this.jKm = ldt2;
        this.hMH.bOy();
    }

    public final ldt bSq() {
        return this.jKn;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WI = new azt();
    }

    @Override
    public void a(keb keb2, boolean bl2) {
        super.a(keb2, bl2);
        this.hMG.aty().a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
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
        this.hMH.bOy();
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

