// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStartupPhase;

public class kbf
extends frc {
    private int fyb = 0;
    public int jYl = 0;
    public boolean fm;

    kbf() {
        super(7178);
    }

    public void c(SFPersistenceStartupPhase sFPersistenceStartupPhase) {
        this.fyb = sFPersistenceStartupPhase.ordinal();
    }

    public SFPersistenceStartupPhase aHv() {
        return SFPersistenceStartupPhase.VALUES[this.fyb];
    }
}

