// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;
import spenefett.util.jni.SFJNIUtils;

public abstract class lmn
extends ag {
    private boolean jOL = true;
    private final isd jOM = new fbk(this);

    protected void initialize() {
        String string = SFJNIUtils.getBasePath();
        if (!string.endsWith("\\")) {
            string = string + "/";
        }
        hip.igS = string + "dfdata" + "/";
        hip.igT = string + "dfdata" + "/";
    }

    @Override
    public boolean a(SFGameTime sFGameTime) {
        this.d(sFGameTime);
        return this.isRunning();
    }

    @Override
    public void s() {
        this.d(null);
    }

    @Override
    public boolean b(SFGameTime sFGameTime) {
        return super.b(sFGameTime);
    }

    protected final boolean isRunning() {
        return this.jOL;
    }

    public final isd bTW() {
        return this.jOM;
    }

    private void bTX() {
        this.jOL = false;
    }

    static /* synthetic */ void a(lmn lmn2) {
        lmn2.bTX();
    }
}

