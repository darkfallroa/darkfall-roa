// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ggs
extends gga {
    public static final int cqxx = 0;
    public static final int cqxy = 1;
    public static final float cqxz = -9000000.0f;
    public boolean agtj = false;
    public SFVector3 gta = null;
    public int ccrg = 0;
    public SFGUID stv = null;

    public static boolean bgj(float f) {
        return f < -8000000.0f;
    }

    public static float bgk(float f) {
        return f - -9000000.0f;
    }

    ggs() {
        super(17945);
    }
}

