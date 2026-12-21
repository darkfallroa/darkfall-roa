// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.util.SFVector3;

public class bts
extends lnv {
    private int cQs = -1;
    public SFVector3 Position = null;
    public int bkv = 0;
    public boolean cQt = false;

    bts() {
        super(11052);
    }

    public SFSessionObjectPlayer$LimboStates Wh() {
        if (!SFSessionObjectPlayer$LimboStates.isValidOrdinal(this.cQs)) {
            return null;
        }
        return SFSessionObjectPlayer$LimboStates.getValueByOrdinal(this.cQs);
    }

    public void a(SFSessionObjectPlayer$LimboStates sFSessionObjectPlayer$LimboStates) {
        this.cQs = sFSessionObjectPlayer$LimboStates.ordinal();
    }
}

