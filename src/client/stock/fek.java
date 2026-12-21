// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fek
extends fei {
    public static final int ahag = 1;
    public static final int ahah = 2;
    public static final int ahai = 3;
    public static final int cqth = 4;
    public static final int cqti = 5;
    public static final int cqtj = 6;
    public static final int cqtk = 7;
    public static final int cqtl = 8;
    public static final int cqtm = 9;
    public static final int cqtn = 10;
    public static final int cqto = 11;
    public static final int cqtp = 12;
    public int rjq = 0;
    public String dqb = null;
    public SFGUID dqd = null;
    public int dfe = 0;

    fek() {
        super(16646);
    }

    @Override
    public String toString() {
        return super.toString() + ", OperationType=" + this.rjq + ", PlayerNnme=" + this.dqb + ", PlayerGUID=" + String.valueOf(this.dqd) + ", CharacterID=" + this.dfe + ", FromGUID=" + String.valueOf(this.aok) + ", ToGUID=" + String.valueOf(this.ssa);
    }
}

