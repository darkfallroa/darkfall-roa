// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.util.SFVector3;

public class gxm
extends gxv {
    private int akbq = -1;
    public SFVector3 Position = null;
    public int ahvf = 0;
    public boolean akbr = false;

    gxm() {
        super(11052);
    }

    public SFSessionObjectPlayer$LimboStates lou() {
        if (!SFSessionObjectPlayer$LimboStates.isValidOrdinal(this.akbq)) {
            return null;
        }
        return SFSessionObjectPlayer$LimboStates.getValueByOrdinal(this.akbq);
    }

    public void aaa(SFSessionObjectPlayer$LimboStates sFSessionObjectPlayer$LimboStates) {
        this.akbq = sFSessionObjectPlayer$LimboStates.ordinal();
    }
}

