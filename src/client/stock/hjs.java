// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class hjs
extends hju {
    public final hzc alik;
    private SFChatHighlightLevel alil = SFChatHighlightLevel.LEVEL_NONE;
    private String[] cewt;
    private ndk[] cewu;
    private boolean alim = false;
    private float alin = 1.0f;
    private boolean alio;
    private double alip = 0.0;
    private static final float aliq = 0.25f;
    private static final float alir = 0.99f;
    private static final float alis = 1.5f;
    private final ndk alit = new hjt(this);
    private ndk[] cqzt;

    public hjs(hzc hzc2, lfo lfo2) {
        super(hzc2.apeq.apde, null, (kag)hzc2, lfo2, hzc2.apes, true);
        this.alik = hzc2;
        this.axgw = true;
    }

    @Override
    protected void lzk() {
        this.alik.lyl();
    }

    @Override
    protected void lzl() {
        this.alik.mti();
    }

    public void xrs() {
        String[] stringArray = this.uxi();
        this.axfv.aaa(stringArray, this.uxj());
    }

    @Override
    protected String[] uxi() {
        this.uxk();
        ArrayList<String> arrayList = new ArrayList<String>(Arrays.asList(this.cewt));
        ArrayList<ndk> arrayList2 = new ArrayList<ndk>(Arrays.asList(this.cewu));
        new SFHideBackgroundBinding(this.alik.apeq.apde, SFDocumentOptionsGui$HideBackgroundWindow.Chat).aan(arrayList, arrayList2);
        this.cqzt = arrayList2.toArray(new ndk[arrayList2.size()]);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    @Override
    protected ndk[] uxj() {
        this.uxk();
        return this.cqzt != null ? this.cqzt : this.cewu;
    }

    private void uxk() {
        if (this.cewt != null) {
            return;
        }
        if (this.bbtr) {
            this.cewt = new String[]{nfb.cgnp.fjh(), nfb.clin.fjh(), nfb.cgnr.fjh(), nfb.cgns.fjh()};
            this.cewu = new ndk[]{new qhk(this), new qhl(this), new qhm(this), new qhn(this)};
        } else {
            this.cewt = new String[]{nfb.cgnp.fjh(), nfb.clin.fjh()};
            this.cewu = new ndk[]{new qho(this), new qhp(this)};
        }
    }

    void tick() {
        if (!this.alim) {
            return;
        }
        if (this.alik.apeq.apde.axkj.ryj() - this.alip > 0.75) {
            this.alin = this.alio ? 0.99f : 0.25f;
        } else {
            double d = (this.alik.apeq.apde.axkj.ryj() - this.alip) / 0.75;
            double d2 = d * (double)0.74f;
            if (d2 < 0.0) {
                nhv.aav(5, "SFButtonTabChat", "tick(): Val=" + d2 + " Frac=" + d);
                d2 = 0.0;
            }
            if (this.alio) {
                this.alin = (float)((double)this.alin + d2);
                if (this.alin > 0.99f) {
                    this.alio = false;
                    this.alin = 0.99f;
                }
            } else {
                this.alin = (float)((double)this.alin - d2);
                if (this.alin < 0.25f) {
                    this.alio = true;
                    this.alin = 0.25f;
                }
            }
        }
        this.alin = Math.min(0.99f, Math.max(0.25f, this.alin));
        this.alip = this.alik.apeq.apde.axkj.ryj();
        this.acc(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.alin));
    }

    public void aaa(SFChatHighlightLevel sFChatHighlightLevel) {
        if (this.alil == sFChatHighlightLevel) {
            return;
        }
        this.alil = sFChatHighlightLevel;
        if (this.alim && this.alil == SFChatHighlightLevel.LEVEL_NONE) {
            this.alik.apeq.apde.axkj.rym().aaa(false, this.alit);
            this.alim = false;
            this.aad(this.bbtq.bbtw.bbug);
            this.acc(SFColorRGBA.COLORSHIFT_NEUTRAL);
        } else if (!this.alim && this.alil != SFChatHighlightLevel.LEVEL_NONE) {
            this.alim = true;
            this.alik.apeq.apde.axkj.rym().aaa(true, this.alit);
            this.alin = 1.0f;
            this.alio = false;
            this.alip = this.alik.apeq.apde.axkj.ryj();
            this.aad(new kxa(this.bbtq.bbtw.bbug.bapz, this.alik.apeq.apdf.aab(this.alil), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE));
        }
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (kay2 instanceof ixo) {
            ixo ixo2 = (ixo)kay2;
            boolean bl2 = ixo2.asot.apfm.equalsIgnoreCase(this.alik.mtd());
            if (!this.alik.apet && !bl2) {
                return false;
            }
            if (bl) {
                return true;
            }
            int n = ixo2.aau(ixo2.ovk());
            ixo2.asot.aab(this.alik, n);
            return false;
        }
        if (kay2 instanceof kom) {
            if (!this.alik.apet) {
                return false;
            }
            if (bl) {
                return true;
            }
            this.alik.aaj(this.alik.apeq.apde.pah());
            return false;
        }
        return false;
    }
}

