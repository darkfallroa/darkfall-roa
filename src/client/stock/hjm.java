// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Objects;
import org.cef.CefApp;
import org.cef.CefSettings;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNStub;

public class hjm
implements lgt {
    protected hyd alhr;
    protected static hyh alhs;
    protected static ArrayList alht;
    protected String alhu;
    protected SFGUID alhv = null;
    protected final SFGuiDarkfall alhw;
    protected SFSize alhx;
    protected final nfo alhy = new nfo();
    protected String alhz = "";
    protected lgu alia = null;
    public static boolean alib;
    public static final boolean alic = false;
    protected final ndk alid = new hjn(this);

    @Override
    public void aaa(lgu lgu2) {
        this.alia = lgu2;
    }

    protected static int aym(String string) {
        if (string.startsWith("http://") || string.startsWith("https://")) {
            return 1;
        }
        return 0;
    }

    @Override
    public ndi lzc() {
        return this.alhy;
    }

    public SFGUID ehf() {
        return this.alhv;
    }

    protected void tick() {
        if (this.alhv != null) {
            long l = SFJNStub.browserGetDocumentSize(this.alhv.getGUID());
            int n = (int)(l >> 32);
            int n2 = (int)(l & 0xFFFFFFFFFFFFFFFFL);
            String string = SFJNStub.browserGetStatusText(this.alhv.getGUID());
            if (!string.equals(this.alhz)) {
                this.alhz = string;
                if (string.length() > 0) {
                    int n3 = Integer.parseInt(string.trim());
                    if (this.alia != null) {
                        this.alia.cwy(n3 / 120);
                    }
                }
            }
            if (this.alhx == null || n != this.alhx.W || n2 != this.alhx.H) {
                if (n == 0) {
                    n = 1;
                }
                if (n2 == 0) {
                    n2 = 1;
                }
                this.alhx = new SFSize(n, n2);
                this.alhy.say();
            }
        }
    }

    public hjm(SFGuiDarkfall sFGuiDarkfall) {
        this.alhw = sFGuiDarkfall;
    }

    protected void lzd() {
        CefApp cefApp;
        if (alhs != null) {
            return;
        }
        if (CefApp.getState() != CefApp.CefAppState.INITIALIZED) {
            CefApp.addAppHandler(new hjo(this, null));
            CefSettings cefSettings = new CefSettings();
            cefSettings.windowless_rendering_enabled = true;
            cefSettings.log_file = "./cef_debug.log";
            CefSettings cefSettings2 = cefSettings;
            Objects.requireNonNull(cefSettings2);
            cefSettings.background_color = new CefSettings.ColorType(cefSettings2, 100, 255, 242, 211);
            cefApp = CefApp.getInstance(cefSettings);
            CefApp.CefVersion cefVersion = cefApp.getVersion();
            nhv.acv("SFBrowser", "Using:" + String.valueOf(cefVersion));
        } else {
            cefApp = CefApp.getInstance();
        }
        alhs = (hyh)cefApp.createClient(hyh.class);
    }

    protected void lze() {
    }

    public void dispose() {
        this.aed(false);
        if (!alib) {
            return;
        }
        if (alhs != null) {
            alhs.dispose();
            CefApp.getInstance().dispose();
            alhs = null;
        }
    }

    @Override
    public SFSize lzf() {
        assert (this.alhv != null);
        if (this.alhx == null) {
            this.tick();
        }
        return this.alhx;
    }

    public final boolean lzg() {
        return this.alhv != null;
    }

    @Override
    public int getCursorType() {
        return SFJNStub.browserGetCursorType(this.alhv.getGUID());
    }

    @Override
    public void aaa(lni lni2) {
        assert (this.alhv != null);
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), lni2.bdtm, lni2.bdtn, lni2.bdto);
    }

    @Override
    public void bar(boolean bl) {
        if (this.alhr == null) {
            return;
        }
        this.alhr.setFocus(bl);
    }

    public void aed(boolean bl) {
        if (this.alhv != null != bl) {
            if (bl) {
                this.alhv = new SFGUID(SFJNStub.browserCreate());
                if (this.alhu != null) {
                    SFJNStub.browserNavigate(this.alhv.getGUID(), this.alhu);
                }
                this.alhw.mfz().bcal.rym().aaa(true, this.alid);
            } else {
                this.alhw.mfz().bcal.rym().aaa(false, this.alid);
                SFJNStub.browserDelete(this.alhv.getGUID());
                this.alhv = null;
            }
        }
    }

    @Override
    public void ayn(String string) {
        this.alhu = string;
        if (this.alhv != null) {
            SFJNStub.browserNavigate(this.alhv.getGUID(), string);
        }
    }

    @Override
    public void aaa(SFRectangle sFRectangle) {
        assert (this.alhv != null);
        SFJNStub.browserSetViewport(this.alhv.getGUID(), sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    @Override
    public void aaa(char c) {
        assert (this.alhv != null);
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 258, c, 0);
    }

    @Override
    public void aad(SFPoint sFPoint) {
        assert (this.alhv != null);
        int n = sFPoint.X | sFPoint.Y << 16;
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 513, 0, n);
    }

    @Override
    public void aae(SFPoint sFPoint) {
        assert (this.alhv != null);
        int n = sFPoint.X | sFPoint.Y << 16;
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 514, 0, n);
    }

    @Override
    public void aaa(SFPoint sFPoint, int n) {
        assert (this.alhv != null);
        int n2 = sFPoint.X | sFPoint.Y << 16;
        int n3 = n << 16;
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 522, n3, n2);
    }

    @Override
    public void aaf(SFPoint sFPoint) {
        assert (this.alhv != null);
        int n = sFPoint.X | sFPoint.Y << 16;
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 512, 0, n);
    }

    @Override
    public void aaa(SFPoint sFPoint, int n, boolean bl) {
        assert (this.alhv != null);
        int n2 = n;
        int n3 = (bl ? 1 : 0) << 30;
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 256, n2, n3);
    }

    @Override
    public void aab(SFPoint sFPoint, int n) {
        assert (this.alhv != null);
        int n2 = n;
        SFJNStub.browserSynthesizeMessage(this.alhv.getGUID(), 257, n2, 0);
    }

    static {
        alht = new ArrayList();
        alib = false;
    }
}

