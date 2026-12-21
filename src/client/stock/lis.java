// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.util.SFMainWindowState;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;

public class lis
extends cgf
implements cgj {
    final lio bcew;
    private boolean bcex = false;
    private SFMainWindowState bcey = SFMainWindowState.MINIMIZED;
    private SFRectangle bcez = new SFRectangle(0, 0, 0, 0);

    lis() {
        this.bcew = lio.pzf();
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
        this.pzo();
        this.pzp();
        this.pzq();
    }

    public final boolean pzm() {
        return this.bcex;
    }

    public final boolean aiv(int n, int n2) {
        return this.bcez.contains(n, n2);
    }

    public final SFRectangle pzn() {
        return new SFRectangle(this.bcez);
    }

    private final void pzo() {
        boolean bl = lir.isApplicationActive();
        if (this.bcex != bl) {
            this.bcex = bl;
            if (this.bcex) {
                this.bcew.pzh();
            } else {
                this.bcew.pzi();
            }
        }
    }

    private final void pzp() {
        SFMainWindowState sFMainWindowState = lir.pzl();
        if (this.bcey != sFMainWindowState) {
            SFMainWindowState sFMainWindowState2 = this.bcey;
            this.bcey = sFMainWindowState;
            this.bcew.aaa(sFMainWindowState2, this.bcey);
        }
    }

    private final void pzq() {
        SFRectangle sFRectangle = lir.getClientRect();
        if (!sFRectangle.equals(this.bcez)) {
            SFRectangle sFRectangle2 = this.bcez;
            this.bcez = sFRectangle;
            this.bcew.aaa(sFRectangle2, this.bcez);
        }
    }

    public final void bho(boolean bl) {
        lir.setCursorVisible(bl);
    }

    public final void djn(int n) {
        lir.setCursorType(n);
    }
}

