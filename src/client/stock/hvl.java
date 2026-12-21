// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class hvl
extends kdw {
    final nkm aosm;
    final SFColorRGBA aosn;
    private final ndk aoso = new hvm(this);
    private boolean Initialized;
    static final /* synthetic */ boolean aosp;

    public hvl(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kee kee2, SFColorRGBA sFColorRGBA) {
        super(kbr2, string, sFPoint, sFSize, kee2, new kea[0]);
        this.aosn = sFColorRGBA;
        this.aosm = new nkm(kbr2.axkj);
        SFComponentText sFComponentText = new SFComponentText(kbr2, null, SFPoint.ZERO, SFSize.btwg, ((jzh)kbr2).awub, "");
        this.aaz(sFComponentText);
    }

    @Override
    public void cnd() {
        if (!aosp && this.Initialized) {
            throw new AssertionError();
        }
        super.cnd();
        this.Initialized = true;
        this.aosm.skj();
        this.bal(true);
    }

    @Override
    public void cne() {
        if (!aosp && !this.Initialized) {
            throw new AssertionError();
        }
        this.bal(false);
        this.aosm.skk();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected boolean lzx() {
        return false;
    }

    private void bal(boolean bl) {
        this.aosm.skh().aaa(bl, this.aoso);
    }

    static {
        aosp = !hvg.class.desiredAssertionStatus();
    }
}

