// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNStub;

public class cnq
implements lxj {
    private SFGUID dOg = null;
    private final bcs aK;
    private SFSize dOh;
    private final eys dOi = new eys();
    private String dOj = "";
    private fxf dOk = null;
    private final hcz hz = new hne(this);

    @Override
    public void a(fxf fxf2) {
        this.dOk = fxf2;
    }

    private static int ft(String string) {
        if (string.startsWith("http://") || string.startsWith("https://")) {
            return 1;
        }
        return 0;
    }

    @Override
    public gve aia() {
        return this.dOi;
    }

    public SFGUID Fd() {
        return this.dOg;
    }

    private void cY() {
        if (this.dOg != null) {
            long l2 = SFJNStub.browserGetDocumentSize(this.dOg.getGUID());
            int n2 = (int)(l2 >> 32);
            int n3 = (int)(l2 & 0xFFFFFFFFFFFFFFFFL);
            String string = SFJNStub.browserGetStatusText(this.dOg.getGUID());
            if (!string.equals(this.dOj)) {
                this.dOj = string;
                if (string.length() > 0) {
                    int n4 = Integer.parseInt(string.trim());
                    if (this.dOk != null) {
                        this.dOk.lY(n4 / 120);
                    }
                }
            }
            if (this.dOh == null || n2 != this.dOh.W || n3 != this.dOh.H) {
                if (n2 == 0) {
                    n2 = 1;
                }
                if (n3 == 0) {
                    n3 = 1;
                }
                this.dOh = new SFSize(n2, n3);
                this.dOi.aKM();
            }
        }
    }

    public cnq(bcs bcs2) {
        this.aK = bcs2;
    }

    public void dispose() {
        this.setOpen(false);
    }

    @Override
    public SFSize aib() {
        assert (this.dOg != null);
        if (this.dOh == null) {
            this.cY();
        }
        return this.dOh;
    }

    public final boolean isOpen() {
        return this.dOg != null;
    }

    @Override
    public int getCursorType() {
        return SFJNStub.browserGetCursorType(this.dOg.getGUID());
    }

    @Override
    public void b(ami ami2) {
        assert (this.dOg != null);
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), ami2.aIJ, ami2.WParam, ami2.LParam);
    }

    @Override
    public void dK(boolean bl2) {
    }

    public void setOpen(boolean bl2) {
        if (this.dOg != null != bl2) {
            if (bl2) {
                this.dOg = new SFGUID(SFJNStub.browserCreate());
                this.aK.cN().JP.aun().a(true, this.hz);
            } else {
                this.aK.cN().JP.aun().a(false, this.hz);
                SFJNStub.browserDelete(this.dOg.getGUID());
                this.dOg = null;
            }
        }
    }

    @Override
    public void fu(String string) {
        assert (this.dOg != null);
        SFJNStub.browserNavigate(this.dOg.getGUID(), string);
    }

    @Override
    public void g(SFRectangle sFRectangle) {
        assert (this.dOg != null);
        SFJNStub.browserSetViewport(this.dOg.getGUID(), sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    @Override
    public void a(char c2) {
        assert (this.dOg != null);
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 258, c2, 0);
    }

    @Override
    public void i(SFPoint sFPoint) {
        assert (this.dOg != null);
        int n2 = sFPoint.X | sFPoint.Y << 16;
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 513, 0, n2);
    }

    @Override
    public void j(SFPoint sFPoint) {
        assert (this.dOg != null);
        int n2 = sFPoint.X | sFPoint.Y << 16;
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 514, 0, n2);
    }

    @Override
    public void a(SFPoint sFPoint, int n2) {
        assert (this.dOg != null);
        int n3 = sFPoint.X | sFPoint.Y << 16;
        int n4 = n2 << 16;
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 522, n4, n3);
    }

    @Override
    public void k(SFPoint sFPoint) {
        assert (this.dOg != null);
        int n2 = sFPoint.X | sFPoint.Y << 16;
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 512, 0, n2);
    }

    @Override
    public void a(SFPoint sFPoint, int n2, boolean bl2) {
        assert (this.dOg != null);
        int n3 = n2;
        int n4 = (bl2 ? 1 : 0) << 30;
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 256, n3, n4);
    }

    @Override
    public void b(SFPoint sFPoint, int n2) {
        assert (this.dOg != null);
        int n3 = n2;
        SFJNStub.browserSynthesizeMessage(this.dOg.getGUID(), 257, n3, 0);
    }

    static /* synthetic */ void a(cnq cnq2) {
        cnq2.cY();
    }
}

