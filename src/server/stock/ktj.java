// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;

public class ktj
extends frc {
    private int fyb;
    public boolean hxu = true;

    public ktj() {
        super(7187);
    }

    public void a(SFPersistenceSaveAllPhase sFPersistenceSaveAllPhase) {
        this.fyb = sFPersistenceSaveAllPhase.ordinal();
    }

    public SFPersistenceSaveAllPhase aNi() {
        if (this.fyb >= 0 && this.fyb <= SFPersistenceSaveAllPhase.SAVEALL_PHASE_FINALIZE.ordinal()) {
            return SFPersistenceSaveAllPhase.VALUES[this.fyb];
        }
        return null;
    }
}

