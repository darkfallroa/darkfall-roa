// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.jni.SFJNIUtils;

public abstract class aav
extends aar {
    private boolean ado = true;
    private final abh aeb = new aaw(this);

    protected void initialize() {
        Object object = SFJNIUtils.getBasePath();
        if (!((String)object).endsWith("\\")) {
            object = (String)object + "/";
        }
        SFDarkfallConfig.bprg = (String)object + "dfdata/";
        SFDarkfallConfig.bprh = (String)object + "dfdata/";
    }

    @Override
    public boolean aaa(SFGameTime sFGameTime) {
        aav.aax();
        this.aad(sFGameTime);
        return this.abc();
    }

    @Override
    public void aat() {
        this.aad(null);
    }

    @Override
    public boolean aab(SFGameTime sFGameTime) {
        return super.aab(sFGameTime);
    }

    protected final boolean abc() {
        return this.ado;
    }

    public final abh abd() {
        return this.aeb;
    }

    void aba() {
        this.ado = false;
    }
}

