// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;

public class gjf
extends gic {
    private int lrz = 0;
    public int ajfb = 0;
    public boolean agf;

    gjf() {
        super(7178);
    }

    public void aac(SFPersistenceStartupPhase sFPersistenceStartupPhase) {
        this.lrz = sFPersistenceStartupPhase.ordinal();
    }

    public SFPersistenceStartupPhase lit() {
        return SFPersistenceStartupPhase.VALUES[this.lrz];
    }
}

