// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.util.SFMainWindowState;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;

public class lxe
extends esw
implements lct {
    final gzu hIb;
    private boolean lAr = false;
    private SFMainWindowState lAs = SFMainWindowState.MINIMIZED;
    private SFRectangle lAt = new SFRectangle(0, 0, 0, 0);

    lxe() {
        this.hIb = gzu.bmC();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.crL();
        this.crM();
        this.crN();
    }

    public final boolean isApplicationActive() {
        return this.lAr;
    }

    public final boolean cr(int n2, int n3) {
        return this.lAt.contains(n2, n3);
    }

    public final SFRectangle crK() {
        return new SFRectangle(this.lAt);
    }

    private final void crL() {
        boolean bl2 = kbq.isApplicationActive();
        if (this.lAr != bl2) {
            this.lAr = bl2;
            if (this.lAr) {
                this.hIb.bmE();
            } else {
                this.hIb.bmF();
            }
        }
    }

    private final void crM() {
        SFMainWindowState sFMainWindowState = kbq.bWv();
        if (this.lAs != sFMainWindowState) {
            SFMainWindowState sFMainWindowState2 = this.lAs;
            this.lAs = sFMainWindowState;
            this.hIb.a(sFMainWindowState2, this.lAs);
        }
    }

    private final void crN() {
        SFRectangle sFRectangle = kbq.getClientRect();
        if (!sFRectangle.equals(this.lAt)) {
            SFRectangle sFRectangle2 = this.lAt;
            this.lAt = sFRectangle;
            this.hIb.a(sFRectangle2, this.lAt);
        }
    }

    public final void setCursorVisible(boolean bl2) {
        kbq.setCursorVisible(bl2);
    }

    public final void setCursorType(int n2) {
        kbq.setCursorType(n2);
    }
}

