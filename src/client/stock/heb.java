// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class heb
extends hec {
    public static final int akkg = 1;
    public static final int akkh = 2;
    public static final int akki = 4;
    public static final int chzh = 8;
    public SFVector3 Position = null;
    public nir Rotation = null;
    public int ResourceType = 0;
    public nip pql = null;
    public SFGUID chzf = null;
    public nip chzg = null;

    heb() {
        super(12041);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(super.toString());
        stringBuilder.append(" UpdateType=");
        stringBuilder.append(this.afnn);
        return stringBuilder.toString();
    }
}

