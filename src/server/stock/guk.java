// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.hid.gui.util.SFGUICursor;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;

public class guk
extends esw {
    public final gzu hIb;
    public final buc hIc;
    public final dpi deI;
    public final aoc hId;
    private Set hIe = kvs.cgA();
    private Set hIf = kvs.cgA();
    private Set hIg = kvs.cgA();
    private Set hIh = kvs.cgA();
    private ikd hIi;
    private dsf hIj;
    private ri hIk;
    private boolean hIl = false;
    private boolean hIm = false;
    private SFGUICursor hIn = SFGUICursor.DEFAULT;

    public guk() {
        this.hIb = gzu.bmC();
        this.hIc = new buc();
        this.deI = new dpi();
        this.hIk = new ri(this);
        this.hId = new aoc();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hIc.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hIc);
        this.deI.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.deI);
        this.hId.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.hId);
        this.hIj = new dsf();
        this.hIj.setVisible(false);
        this.hIj.n(0.8f, 0.8f, 0.8f);
        this.bjH();
    }

    @Override
    public void cleanUp() {
        this.MessageDelegator.bv(this.hIc.getGUID());
        this.MessageDelegator.bv(this.deI.getGUID());
        this.MessageDelegator.bv(this.hId.getGUID());
        super.cleanUp();
    }

    public dsf bjG() {
        return this.hIj;
    }

    public final void bjH() {
        SFRectangle sFRectangle = this.hIb.hPz.crK();
        this.hIj.d(0.0f, 0.0f, sFRectangle.W, sFRectangle.H);
    }

    public final void bjI() {
    }

    public final void bjJ() {
        switch (this.hIb.bmD()) {
            case DISABLED: {
                this.hIj.setVisible(false);
                this.hIb.hPz.setCursorVisible(false);
                break;
            }
            case GAME_MODE: {
                float f2 = 1.0f;
                if (this.hIi != null) {
                    f2 = this.hIi.bFD();
                    if (this.hIi.bUr()) {
                        this.hIj.b(this.hIi);
                    }
                }
                this.hIi = new ikd(f2, 0.0f, 1.0, false);
                this.hIj.a(this.hIi);
                this.hIj.setVisible(true);
                this.hIb.hPz.setCursorVisible(false);
                break;
            }
            case CHAT_MODE: {
                this.hIj.setVisible(true);
                this.hIb.hPz.setCursorVisible(false);
                break;
            }
            case BINDING_MODE: {
                this.hIj.setVisible(true);
                this.hIb.hPz.setCursorVisible(true);
                break;
            }
            case GUI_MODE: {
                float f3 = 0.0f;
                if (this.hIi != null) {
                    f3 = this.hIi.bFD();
                    if (this.hIi.bUr()) {
                        this.hIj.b(this.hIi);
                    }
                }
                this.hIi = new ikd(f3, 1.0f, 1.0, true);
                this.hIj.a(this.hIi);
                this.hIj.setVisible(true);
                this.hIb.hPz.setCursorVisible(true);
                break;
            }
        }
    }

    public final void bjK() {
        this.hIl = true;
    }

    private final void bjL() {
        this.hIl = false;
        SFGUICursor sFGUICursor = this.mp().bDr();
        if (sFGUICursor == this.hIn) {
            return;
        }
        this.hIn = sFGUICursor;
        this.hIb.hPz.setCursorType(this.hIn.toNativeType());
        this.hIb.hPz.setCursorType(this.hIn.toNativeType());
    }

    private final void bjM() {
        if (this.hIj != null) {
            this.hIj.iO(0);
        }
    }

    public final void bjN() {
        this.bjK();
    }

    public final ify mp() {
        return this.hIk.mp();
    }

    public final ify bp(int n2, int n3) {
        return this.hIj.k(n2, n3);
    }

    public final void f(int n2, int n3, int n4) {
        this.hIk.f(n2, n3, n4);
        ify ify2 = this.bp(n3, n4);
        if (ify2 != null) {
            ify2.v(n2, n3, n4);
        }
    }

    public final boolean e(ify ify2) {
        return this.hIk.a(ify2);
    }

    public void tick(SFGameTime sFGameTime) {
        this.deI.cY();
        if (!this.hIe.isEmpty()) {
            Set set = this.hIe;
            this.hIe = this.hIf;
            this.hIf = set;
            for (hog hog2 : this.hIf) {
                hog2.tick(sFGameTime);
            }
            this.hIf.clear();
        }
        if (!this.hIg.isEmpty()) {
            if (this.hIh.isEmpty()) {
                this.hIh.addAll(this.hIg);
            }
            for (Object object : this.hIh) {
                ((hmr)object).tick(sFGameTime);
            }
        }
        this.hIk.tick(sFGameTime);
        this.hId.tick(sFGameTime);
        if (this.hIl) {
            this.bjL();
        }
        if (this.hIm) {
            this.bjM();
        }
    }

    public void a(hog hog2) {
        this.hIg.remove(hog2);
        this.hIh.clear();
    }

    public void a(hog hog2, boolean bl2) {
        if (bl2) {
            this.hIe.add(hog2);
        } else {
            this.hIg.add(hog2);
            this.hIh.clear();
        }
    }

    public void bjO() {
        this.hIk.mr();
        this.hIm = true;
    }

    public void bjP() {
        this.hIk.mr();
    }
}

