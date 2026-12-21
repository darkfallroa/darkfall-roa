// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgj
extends jgg {
    private kyo atsx;
    private kvo atsy;
    private boolean agf;
    private final kau atsz;
    final /* synthetic */ jgg atta;

    public jgj(jgg jgg2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String string2, boolean bl) {
        this.atta = jgg2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atsz = new kau(null);
        this.agf = bl;
        this.atsy = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new nkh(400, 60, "gui/global_market/market_notificationbg.dds"));
        this.aal(this.atsy);
        this.atsx = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awvi, string2);
        this.aal(this.atsx);
        jgg2.arpo = new kbn(sFGuiDarkfall.axkj, this.atsz, 5.0f, 5.0f);
        this.atso = new jjj(2000L, false, this);
    }

    @Override
    public void nvm() {
        if (!this.Initialized) {
            this.aab(true, this.atsz);
            this.atta.arpo.bfc(false);
            this.Initialized = true;
            this.atso = new jjj(2000L, false, this);
        } else {
            this.atso = null;
            this.nvk().antn.atts.ntz();
        }
    }

    @Override
    public void cne() {
        super.cne();
        if (this.Initialized) {
            this.aab(false, this.atsz);
            this.Initialized = false;
            if (this.atso != null) {
                this.atso.nyf();
                this.atso = null;
            }
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        if (this.agf) {
            this.atsy.abw(new SFColorRGBA(0.0f, 1.5f, 0.0f, 0.8f));
            this.atsx.aaa(new SFColorRGBA(0.0f, 2.0f, 0.0f, 0.8f), new SFColorRGBA(0.0f, 0.2f, 0.0f, 0.8f));
        } else {
            this.atsy.abw(new SFColorRGBA(1.5f, 0.0f, 0.0f, 0.8f));
            this.atsx.aaa(new SFColorRGBA(2.0f, 0.0f, 0.0f, 0.8f), new SFColorRGBA(0.2f, 0.0f, 0.0f, 0.8f));
        }
    }
}

