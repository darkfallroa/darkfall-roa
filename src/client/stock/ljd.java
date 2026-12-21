// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.hid.gui.util.SFGUICursor;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;

public class ljd
extends cgf {
    public final lio bcft;
    public final lkh bcfu;
    public final ljv bcfv;
    public final ljq bcfw;
    private Set bcfx = ner.rzl();
    private Set bcfy = ner.rzl();
    private Set bcfz = ner.rzl();
    private Set bcga = ner.rzl();
    private ljp bcgb;
    private ljk bcgc;
    private ljf bcgd;
    private boolean bcge = false;
    private boolean bcgf = false;
    private SFGUICursor bcgg = SFGUICursor.DEFAULT;

    public ljd() {
        this.bcft = lio.pzf();
        this.bcfu = new lkh();
        this.bcfv = new ljv();
        this.bcgd = new ljf(this);
        this.bcfw = new ljq();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bcfu.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcfu);
        this.bcfv.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcfv);
        this.bcfw.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bcfw);
        this.bcgc = new ljk();
        this.bcgc.bhq(false);
        this.bcgc.aar(0.8f, 0.8f, 0.8f);
        this.pzx();
    }

    @Override
    public void cleanUp() {
        this.MessageDelegator.aoi(this.bcfu.getGUID());
        this.MessageDelegator.aoi(this.bcfv.getGUID());
        this.MessageDelegator.aoi(this.bcfw.getGUID());
        super.cleanUp();
    }

    public ljk pzw() {
        return this.bcgc;
    }

    public final void pzx() {
        SFRectangle sFRectangle = this.bcft.bcek.pzn();
        this.bcgc.aae(0.0f, 0.0f, sFRectangle.W, sFRectangle.H);
    }

    public final void pzy() {
    }

    public final void pzz() {
        switch (this.bcft.pzg()) {
            case DISABLED: {
                this.bcgc.bhq(false);
                this.bcft.bcek.bho(false);
                break;
            }
            case GAME_MODE: {
                float f = 1.0f;
                if (this.bcgb != null) {
                    f = this.bcgb.bcw();
                    if (this.bcgb.qco()) {
                        this.bcgc.aab(this.bcgb);
                    }
                }
                this.bcgb = new ljp(f, 0.0f, 1.0, false);
                this.bcgc.aaa(this.bcgb);
                this.bcgc.bhq(true);
                this.bcft.bcek.bho(false);
                break;
            }
            case CHAT_MODE: {
                this.bcgc.bhq(true);
                this.bcft.bcek.bho(false);
                break;
            }
            case BINDING_MODE: {
                this.bcgc.bhq(true);
                this.bcft.bcek.bho(true);
                break;
            }
            case GUI_MODE: {
                float f = 0.0f;
                if (this.bcgb != null) {
                    f = this.bcgb.bcw();
                    if (this.bcgb.qco()) {
                        this.bcgc.aab(this.bcgb);
                    }
                }
                this.bcgb = new ljp(f, 1.0f, 1.0, true);
                this.bcgc.aaa(this.bcgb);
                this.bcgc.bhq(true);
                this.bcft.bcek.bho(true);
                break;
            }
        }
    }

    public final void qaa() {
        this.bcge = true;
    }

    private final void qab() {
        this.bcge = false;
        SFGUICursor sFGUICursor = this.qae().qbw();
        if (sFGUICursor == this.bcgg) {
            return;
        }
        this.bcgg = sFGUICursor;
        this.bcft.bcek.djn(this.bcgg.toNativeType());
        this.bcft.bcek.djn(this.bcgg.toNativeType());
    }

    private final void qac() {
        if (this.bcgc != null) {
            this.bcgc.djq(0);
        }
    }

    public final void qad() {
        this.qaa();
    }

    public final ljh qae() {
        return this.bcgd.qae();
    }

    public final ljh aiw(int n, int n2) {
        return this.bcgc.abm(n, n2);
    }

    public final void abc(int n, int n2, int n3) {
        this.bcgd.aaz(n, n2, n3);
        ljh ljh2 = this.aiw(n2, n3);
        if (ljh2 != null) {
            ljh2.abe(n, n2, n3);
        }
    }

    public final boolean aaa(ljh ljh2) {
        return this.bcgd.aab(ljh2);
    }

    public void tick(SFGameTime sFGameTime) {
        this.bcfv.qdj();
        if (!this.bcfx.isEmpty()) {
            Set set2 = this.bcfx;
            this.bcfx = this.bcfy;
            this.bcfy = set2;
            for (ljg ljg2 : this.bcfy) {
                ljg2.tick(sFGameTime);
            }
            this.bcfy.clear();
        }
        if (!this.bcfz.isEmpty()) {
            if (this.bcga.isEmpty()) {
                this.bcga.addAll(this.bcfz);
            }
            for (Object object : this.bcga) {
                ((liq)object).tick(sFGameTime);
            }
        }
        this.bcgd.tick(sFGameTime);
        this.bcfw.tick(sFGameTime);
        if (this.bcge) {
            this.qab();
        }
        if (this.bcgf) {
            this.qac();
        }
    }

    public void aaa(ljg ljg2) {
        this.bcfz.remove(ljg2);
        this.bcga.clear();
    }

    public void aaa(ljg ljg2, boolean bl) {
        if (bl) {
            this.bcfx.add(ljg2);
        } else {
            this.bcfz.add(ljg2);
            this.bcga.clear();
        }
    }

    public void qaf() {
        this.bcgd.qai();
        this.bcgf = true;
    }

    public void qag() {
        this.bcgd.qai();
    }
}

