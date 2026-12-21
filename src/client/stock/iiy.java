// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class iiy
extends ahh {
    private static final jul cfix = new iiz();
    private static final jtd cfiy = new jtd(SFResourceConstants.vgc, cfix);

    public iiy(SFGUID sFGUID, float f) {
        super(sFGUID, f, 4096, 4096);
    }

    @Override
    protected boolean emk(int n) {
        return cfiy.emm(n);
    }

    @Override
    protected boolean gxn() {
        return jtd.mpy();
    }

    @Override
    public boolean jdg() {
        return false;
    }
}

