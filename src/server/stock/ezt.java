// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus$States;

public class ezt {
    private static ezt fTe;
    private SFGamelogicServerStatus$States fTf = SFGamelogicServerStatus$States.INITIALIZED;

    private ezt() {
    }

    public static ezt aLm() {
        if (fTe == null) {
            fTe = new ezt();
        }
        return fTe;
    }

    public boolean aLn() {
        return this.fTf == SFGamelogicServerStatus$States.PERSISTENCE_LOADED;
    }

    public void a(SFGamelogicServerStatus$States sFGamelogicServerStatus$States) {
        if (sFGamelogicServerStatus$States == null) {
            String string = "State is null.";
            assert (false) : "State is null.";
            dkh.c(5, this.getClass().getSimpleName(), "setState() : State is null.");
            return;
        }
        if (this.fTf != null && sFGamelogicServerStatus$States.ordinal() < this.fTf.ordinal()) {
            String string = "NewState [" + (Object)((Object)sFGamelogicServerStatus$States) + "] has a lower ordinal than current state [" + (Object)((Object)this.fTf) + "]";
            assert (false) : string;
            dkh.c(5, this.getClass().getSimpleName(), "setState() : " + string);
            return;
        }
        this.fTf = sFGamelogicServerStatus$States;
    }
}

