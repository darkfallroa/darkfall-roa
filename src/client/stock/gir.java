// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceSaveAllPhase;

public class gir
extends gic {
    private int lrz;
    public boolean agf;
    public int ajeq;

    public void aac(SFPersistenceSaveAllPhase sFPersistenceSaveAllPhase) {
        this.lrz = sFPersistenceSaveAllPhase.ordinal();
    }

    public SFPersistenceSaveAllPhase lis() {
        if (this.lrz >= 0 && this.lrz <= SFPersistenceSaveAllPhase.SAVEALL_PHASE_FINALIZE.ordinal()) {
            return SFPersistenceSaveAllPhase.VALUES[this.lrz];
        }
        return null;
    }

    public gir() {
        super(7188);
    }
}

