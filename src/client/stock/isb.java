// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;

public class isb
extends irm
implements bbb {
    public static int artf = 3;
    private static final float ctwg = 800.0f;
    private static final int ctwh = 128;
    private static final float ctwi = 20.0f;
    private final ndk artg = new isc(this);
    private final ndk arth = new isd(this);
    boolean Initialized;
    private bbc arti;
    private SFColorRGBA artj = new SFColorRGBA(0.7f, 1.0f, 0.7f);
    private SFColorRGBA[] artk = new SFColorRGBA[]{new SFColorRGBA(0.7f, 1.0f, 0.7f), new SFColorRGBA(1.0f, 0.4f, 0.4f)};
    private double artl = 1.0;
    private double artm = 0.0;
    private boolean apie = false;
    private SFGUID dhk;
    private boolean artn = false;
    private boolean arto = false;
    private Set artp = ner.rzl();
    private sey ctwj;

    public isb(SFGuiDarkfall sFGuiDarkfall, String string, float f, ncs ncs2) {
        super(sFGuiDarkfall, string, new SFVector2(SFDarkfallConfig.bpki.x - SFDarkfallConfig.bpkg.x * (float)artf, SFDarkfallConfig.bpki.z - SFDarkfallConfig.bpkg.z * (float)artf), new SFVector2(SFDarkfallConfig.bpkj.x + SFDarkfallConfig.bpkg.x * (float)artf, SFDarkfallConfig.bpkj.z + SFDarkfallConfig.bpkg.z * (float)artf), f, ncs2, true, sFGuiDarkfall.anvb.mcw(), false);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        if (this.ctwj == null) {
            this.ctwj = new sey(this.njo(), this, true);
            this.aal(this.ctwj);
        }
        this.ctwj.ykk();
        this.Initialized = true;
    }

    @Override
    protected boolean yga() {
        return true;
    }

    @Override
    protected void ygd() {
        if (this.ctwj != null) {
            this.ctwj.ykk();
        }
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected float yfz() {
        kay kay2 = this.ovj();
        float f = (float)this.ovt() / this.arqh.x;
        if (kay2 == null || kay2.ovt() <= 0 || kay2.ovu() <= 0 || f <= 0.0f) {
            return 800.0f;
        }
        float f2 = (float)Math.hypot(kay2.ovt(), kay2.ovu()) / 2.0f;
        float f3 = (f2 + 128.0f) / f + 20.0f;
        return Math.min(f3, 800.0f);
    }

    @Override
    protected void nhq() {
        super.nhq();
        this.yft();
    }

    @Override
    protected SFColorRGBA aat(SFPoint sFPoint) {
        String string;
        if (!this.artn) {
            return null;
        }
        if (this.artp.isEmpty()) {
            for (int i = 0; i < amj.ezy.length; ++i) {
                this.artp.add(amj.ezy[i].toLowerCase());
            }
        }
        if (this.artp.contains(string = SFDarkfallConfig.aag(new ngk(sFPoint.X - 3, sFPoint.Y - 3)).toLowerCase())) {
            return this.nkj();
        }
        return null;
    }

    private SFColorRGBA nkj() {
        double d;
        if (!this.apie) {
            return this.artj;
        }
        double d2 = this.axfv.axkj.ryj();
        for (d = d2 - this.artm; d > this.artl; d -= this.artl) {
        }
        float f = d <= this.artl / 2.0 ? (float)(d / (this.artl / 2.0)) : 1.0f - (float)((d - this.artl / 2.0) / (this.artl / 2.0));
        float f2 = Math.min(Math.max((this.artk[1].r - this.artk[0].r) * f + this.artk[0].r, 0.0f), 1.0f);
        float f3 = Math.min(Math.max((this.artk[1].g - this.artk[0].g) * f + this.artk[0].g, 0.0f), 1.0f);
        float f4 = Math.min(Math.max((this.artk[1].b - this.artk[0].b) * f + this.artk[0].b, 0.0f), 1.0f);
        float f5 = Math.min(Math.max((this.artk[1].a - this.artk[0].a) * f + this.artk[0].a, 0.0f), 1.0f);
        return new SFColorRGBA(f2, f3, f4, f5);
    }

    private void bal(boolean bl) {
        if (bl) {
            this.arti = new bbc(this);
            this.arti.ckr();
            this.eyy();
        } else {
            if (this.apie) {
                this.axfv.axkj.rym().aaa(false, this.artg);
                this.artm = 0.0;
                this.apie = false;
            }
            this.nkk();
            this.arti.cks();
            this.arti = null;
        }
        this.njo().anvb.mcw().mek().sqw().aaa(bl, this.arth);
    }

    void tick() {
        this.nke();
    }

    private void eyy() {
        gpc gpc2 = (gpc)this.arti.getMessageDelegator().aap(521, this.arti.getGUID(), net.bpfc);
        gpc2.dhk = this.dhk = this.arti.getMessageDelegator().kbu();
        gpc2.aft = 1;
        this.arti.getMessageDelegator().abc(gpc2);
    }

    private void nkk() {
        gpc gpc2 = (gpc)this.arti.getMessageDelegator().aap(521, this.arti.getGUID(), net.bpfc);
        gpc2.dhk = this.dhk;
        gpc2.aft = 2;
        this.arti.getMessageDelegator().abc(gpc2);
        this.arti.getMessageDelegator().bel(this.dhk);
        this.dhk = null;
    }

    private void aab(gpd gpd2) {
        this.artn = gpd2.ajnn;
        this.arto = gpd2.ezw;
        if (this.arto && !this.apie) {
            this.axfv.axkj.rym().aaa(true, this.artg);
            this.artm = this.axfv.axkj.ryk();
            this.apie = true;
        } else if (this.apie && !this.arto) {
            this.axfv.axkj.rym().aaa(false, this.artg);
            this.artm = 0.0;
            this.apie = false;
        }
        this.nke();
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 522: {
                this.aab((gpd)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }

    @Override
    protected void aam(List list, List list2) {
        new SFHideBackgroundBinding(this.njo(), SFDocumentOptionsGui$HideBackgroundWindow.Minimap).aan(list, list2);
    }
}

