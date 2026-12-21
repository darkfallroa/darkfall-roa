// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$CheckTypes;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public abstract class lfn {
    protected SFConstraintConstants$ConstraintTypes kXG = null;
    private SFConstraintConstants$CheckTypes kXH = null;
    private boolean kXI = false;
    protected loa ezX = null;
    protected SFChatConstants$ChatNotificationType bG = null;
    protected hbe[] bH = null;

    public final SFConstraintConstants$ConstraintTypes ckS() {
        return this.kXG;
    }

    public final SFConstraintConstants$CheckTypes ckT() {
        return this.kXH;
    }

    public final void a(SFConstraintConstants$CheckTypes sFConstraintConstants$CheckTypes) {
        this.kXH = sFConstraintConstants$CheckTypes;
    }

    public final boolean ckU() {
        return this.kXI;
    }

    public final void oE(boolean bl2) {
        this.kXI = bl2;
    }

    public final loa ckV() {
        return this.ezX;
    }

    public final void n(loa loa2) {
        this.ezX = loa2;
    }

    public final SFChatConstants$ChatNotificationType Ch() {
        return this.bG;
    }

    public final hbe[] ckW() {
        return this.bH;
    }

    public final lfn ckX() {
        lfn lfn2;
        block2: {
            lfn2 = null;
            try {
                Class<?> clazz = this.getClass();
                lfn2 = (lfn)clazz.newInstance();
                this.a(lfn2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFConstraintBase", "createCopy() Unable to create copy of constraint.");
                dkh.c(5, "SFConstraintBase", "createCopy() Exception: " + exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return lfn2;
    }

    public final String ckY() {
        return this.kXH.name();
    }

    public final boolean ckZ() {
        switch (this.kXH) {
            case CHECK_INITIAL: 
            case CHECK_INITIAL_AND_PERFORMING: {
                return true;
            }
            case CHECK_PERFORMING: {
                return false;
            }
        }
        dkh.c(5, "SFConstraintBase", "isCheckInitially() Constraint has invalid checktype: '" + this.ckY() + "'");
        return false;
    }

    public final boolean cla() {
        switch (this.kXH) {
            case CHECK_INITIAL: {
                return false;
            }
            case CHECK_INITIAL_AND_PERFORMING: 
            case CHECK_PERFORMING: {
                return true;
            }
        }
        dkh.c(5, "SFConstraintBase", "isCheckPerforming() Constraint has invalid checktype: '" + this.ckY() + "'");
        return false;
    }

    public final boolean clb() {
        if (this.kXI) {
            return this.aLC();
        }
        return this.o();
    }

    public boolean clc() {
        return SFConstraintConstants$ConstraintTypes.isSupportPerformingCheck(this.kXG);
    }

    public void reset() {
        this.bG = null;
        this.bH = null;
    }

    public String toString() {
        if (this.ezX == null) {
            return this.kXG.name();
        }
        if (this.ezX.cdE()) {
            return this.kXG.name() + " (S) ";
        }
        return this.kXG.name() + " (C) ";
    }

    protected abstract boolean o();

    protected boolean aLC() {
        dkh.c(5, "SFConstraintBase", "checkInvertedConstraint() Constraint '" + this.kXG.name() + "' should override this method.");
        return false;
    }

    protected void a(lfn lfn2) {
        lfn2.a(this.kXH);
        lfn2.oE(this.kXI);
    }
}

