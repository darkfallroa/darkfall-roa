// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFKeyboardTextures;
import spenefett.gui.darkfall.SFKeyboardTextures$KEYS;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iqj
extends iif {
    private static final kuw armm = new kuw(nfb.bqla);
    private static final kuw armn = new kuw(nfb.bqlb, true);
    private static final kuw armo = new kuw(nfb.bqlc);
    private final ndk armp = new iqk(this);
    private final lmh armq = new iql(this);
    private final ActionObservers armr = new iqm(this);
    private SFKeyboardTextures arms = new SFKeyboardTextures();
    private lmr armt;
    private Map armu = ner.rzk();
    private boolean Initialized = false;
    private SFGuiDarkfall amkp;
    private int armv = 0;

    public iqj(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string);
        this.amkp = sFGuiDarkfall;
        this.nhe();
        this.armt = new lmr(this.amkp.mfz().aohh);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (!this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    void aaa(iqn iqn2) {
        Collection collection = this.armt.aaa((lmm)null);
        String string = "Keyboard:" + iqn2.arnb.KeyName;
        for (lmi lmi2 : collection) {
            if (lmi2 != null && lmi2.bdjy != null && !lmi2.bdjy.equals(string)) continue;
        }
    }

    void aab(iqn iqn2) {
        if (iqn2.arnc) {
            iqn2.armz.arml.abn(new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f));
        } else {
            iqn2.armz.arml.abn(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        }
    }

    private void nhd() {
        lml lml2 = lll.bdck;
        lmi lmi2 = this.armt.beo(lml2.bdjx);
        if (lmi2 == null) {
            return;
        }
        lmn lmn2 = this.armt.aaj(lmi2);
        iqo iqo2 = (iqo)this.armu.get(lmn2.qgx().fjh());
        iqo2.arnd.arnc = !this.amkp.anru.mfm();
        iqo2.nhf();
    }

    void aaa(lmi lmi2, boolean bl) {
        int n = this.amkp.axkj.ryl();
        if (n < this.armv + 2) {
            return;
        }
        this.armv = n;
        lmn lmn2 = this.armt.aaj(lmi2);
        if (lmn2 == null) {
            return;
        }
        ((iqo)this.armu.get((Object)lmn2.qgx().fjh())).arnd.arnc = this.aae(lmi2);
        ((iqo)this.armu.get(lmn2.qgx().fjh())).nhf();
    }

    private boolean aae(lmi lmi2) {
        if (lmi2.bdjx.equals(lll.bdbt.bdjx)) {
            return this.amkp.mgd();
        }
        if (lmi2.bdjx.equals(lll.bddi.bdjx)) {
            return this.amkp.ante.mfm();
        }
        if (lmi2.bdjx.equals(lll.bdck.bdjx)) {
            return !this.amkp.anru.mfm();
        }
        if (lmi2.bdjx.equals(lll.bddc.bdjx)) {
            return this.amkp.anst.mfm();
        }
        return false;
    }

    private void nhe() {
        this.aaj(0, 0, SFDarkfallConfig.sab(), SFDarkfallConfig.sac());
        SFRectangle sFRectangle = this.ovw();
        int n = sFRectangle.W / 2 - 519;
        lfe lfe2 = new lfe(this.amkp.awyv, this.amkp.awtk.awjo);
        for (int i = 0; i < 21; ++i) {
            for (int j = 0; j < 6; ++j) {
                SFKeyboardTextures$KEYS sFKeyboardTextures$KEYS = this.arms.agc(j, i);
                if (sFKeyboardTextures$KEYS == null) continue;
                nkh nkh2 = new nkh(128, 128, sFKeyboardTextures$KEYS.FileName, true, true);
                int n2 = i * 48 + n;
                if (i > 13) {
                    n2 += 15;
                }
                if (i > 16) {
                    n2 += 15;
                }
                int n3 = j * 48 + 150;
                if (j > 0) {
                    n3 += 15;
                }
                SFSize sFSize = new SFSize(48, 48);
                if (j == 2 && i == 20 || j == 4 && i == 20) {
                    nkh2 = new nkh(64, 128, sFKeyboardTextures$KEYS.FileName, true, true);
                    sFSize = new SFSize(48, 96);
                }
                if (j == 4 && i == 0 || j == 4 && i == 12 || j == 3 && i == 12 || j == 5 && i == 17) {
                    nkh2 = new nkh(128, 64, sFKeyboardTextures$KEYS.FileName, true, true);
                    sFSize = new SFSize(96, 48);
                }
                if (j == 5 && i == 3) {
                    nkh2 = new nkh(896, 128, sFKeyboardTextures$KEYS.FileName, true, true);
                    sFSize = new SFSize(336, 48);
                }
                iqi iqi2 = new iqi((kbr)this.amkp, null, new SFPoint(n2, n3), sFSize, SFControlButton$Mode.Click, lfe2, nkh2);
                this.nal().anux.aal(iqi2);
                iqi2.armk = sFKeyboardTextures$KEYS.FileName;
                iqn iqn2 = new iqn(this);
                iqn2.armz = iqi2;
                iqn2.arnb = sFKeyboardTextures$KEYS;
                iqi2.arml = new kau(null);
                this.armu.put(sFKeyboardTextures$KEYS.KeyName, new iqo(this, iqn2));
                iqi2.pti().aaa(true, (ndk)this.armu.get(sFKeyboardTextures$KEYS.KeyName));
                iqi2.aab(true, iqi2.arml);
            }
        }
    }

    private void bay(String string) {
        this.nal().aaa(string, null, new kuw[]{armo}, null, armo, armo, this.armp);
    }

    private void bal(boolean bl) {
    }
}

