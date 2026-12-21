// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentVitalstats$TextType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hoe
extends kpb {
    private static final int amcx = 22;
    private static final int amcy = 8;
    private static final int amcz = 30;
    private static final int amda = 150;
    private static final int amdb = 40;
    private static final int amdc = 150;
    private static final int amdd = 400;
    private static final int amde = 22;
    public static final int amdf = 360;
    private static final int crei = 70;
    private final kpe amdg;
    private hop amdh = null;
    private static final int crej = 5;
    private static final SFComponentVitalstats$TextType[] crek = new SFComponentVitalstats$TextType[]{SFComponentVitalstats$TextType.Blank, SFComponentVitalstats$TextType.ValueOnly, SFComponentVitalstats$TextType.PercentageOnly, SFComponentVitalstats$TextType.ValueAndPercentage, SFComponentVitalstats$TextType.ValueOverMax};

    public hoe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, hop hop2) {
        this(sFGuiDarkfall, string, sFPoint, n, hop2, false);
    }

    public hoe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, hop hop2, boolean bl) {
        this(sFGuiDarkfall, string, sFPoint, new SFSize(n, 360 + (bl ? 120 : 0)), sFGuiDarkfall.axau, hop2, bl);
    }

    @Override
    public void cne() {
        super.cne();
    }

    public hoe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, hop hop2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, kpe2, hop2, false);
    }

    public hoe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, hop hop2, boolean bl) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kpe2);
        this.amdh = hop2;
        this.amdg = kpe2;
        int n = this.amdg.aznh.X;
        int n2 = this.amdg.aznh.Y;
        this.aaa("DisplayCharacterName", n, n2, this.amdh.mel(), nfb.bqvl);
        this.aab("NamePosition", n + this.amdg.aznh.X * 2 + this.mbw(), n2, this.amdh.xtk(), nfb.cxvy);
        n2 += 30;
        if (bl) {
            this.aaa("DisplayPortrait", n, n2, this.amdh.vwa(), nfb.ckia);
            n2 += 30;
        }
        this.aae(n, n2, nfb.brwl.fjh());
        this.aaa("DisplayHealthBar", n += this.amdg.aznh.X * 2, n2 += 30, this.amdh.mem(), nfb.bqvm);
        this.aaa("TextTypeHealth", n += this.mbw(), n2, this.amdh.meq(), nfb.bqvq, crek);
        n = this.amdg.aznh.X;
        this.aae(n, n2 += 30, nfb.brwm.fjh());
        this.aaa("DisplayStaminaBar", n += this.amdg.aznh.X * 2, n2 += 30, this.amdh.men(), nfb.bqvn);
        this.aaa("TextTypeStamina", n += this.mbw(), n2, this.amdh.mer(), nfb.bqvq, crek);
        n = this.amdg.aznh.X;
        this.aae(n, n2 += 30, nfb.brwn.fjh());
        this.aaa("DisplayManaBar", n += this.amdg.aznh.X * 2, n2 += 30, this.amdh.meo(), nfb.bqvo);
        this.aaa("TextTypeMana", n += this.mbw(), n2, this.amdh.mes(), nfb.bqvq, crek);
        if (!bl) {
            n = this.amdg.aznh.X;
            this.aae(n, n2 += 30, nfb.brwo.fjh());
            this.aaa("DisplayAlignmentBar", n += this.amdg.aznh.X * 2, n2 += 30, this.amdh.mep(), nfb.bqvp);
            this.aab("TextTypeAlignment", n += this.mbw(), n2, this.amdh.met(), nfb.bqvq);
        }
        if (bl) {
            n = this.amdg.aznh.X;
            this.aae(n, n2 += 30, nfb.cxvo.fjh());
            int n3 = Math.max(this.mbv(), sFSize.W - (n += this.amdg.aznh.X * 2) - this.amdg.aznh.X);
            this.aaa("DisplayWaypointIcon", n, n2 += 30, this.amdh.xtl(), nfb.cxvq, n3);
            n = this.amdg.aznh.X;
            this.aae(n, n2 += 30, nfb.cxvp.fjh());
            int n4 = this.mbv() + 70;
            this.aaa("FlashLowHealth", n += this.amdg.aznh.X * 2, n2 += 30, this.amdh.xtm(), nfb.cxvr, n4);
            this.aaa(n + n4 + this.amdg.azni.X, n2, this.amdh.xtn());
            this.aaa("ShowLowHealthThresholdMarker", n, n2 += 30, this.amdh.xto(), nfb.cxvt, n3);
        }
        n = this.amdg.aznh.X;
        this.aae(n, n2 += 30, nfb.brwp.fjh());
        this.aaa(n += this.amdg.aznh.X * 2, n2 += 30, nfb.bqvr);
    }

    private ldh aab(String string, int n, int n2, nqk nqk2, nlg nlg2) {
        return this.aaa(string, n, n2, nqk2, nlg2, null);
    }

    private ldh aaa(String string, int n, int n2, nqk nqk2, nlg nlg2, SFComponentVitalstats$TextType[] sFComponentVitalstats$TextTypeArray) {
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(150, 22), this.lyt().awvu, nlg2.fjh());
        this.aal(sFComponentText);
        ldh ldh2 = sFComponentVitalstats$TextTypeArray == null ? new ldh(this.axfv, null, new SFPoint(n, n2), new SFSize(150, 22), this.lyt().axcm, this.lyt().axci, 150, nqk2) : new ldh(this.axfv, null, new SFPoint(n += this.amdg.aznh.X + 50 + this.amdg.azni.X, n2), new SFSize(150, 22), this.lyt().axcm, this.lyt().axci, 150, nqk2, sFComponentVitalstats$TextTypeArray);
        this.aal(ldh2);
        return ldh2;
    }

    private SFComponentText aae(int n, int n2, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(150, 22), this.lyt().awvx, string);
        this.aal(sFComponentText);
        return sFComponentText;
    }

    private SFComponentText aaa(int n, int n2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(400, 22), this.lyt().awvu, nlg2.fjh());
        this.aal(sFComponentText);
        return sFComponentText;
    }

    private lfb aaa(String string, int n, int n2, npu npu2, nlg nlg2) {
        return this.aaa(string, n, n2, npu2, nlg2, this.mbv());
    }

    private lfb aaa(String string, int n, int n2, npu npu2, nlg nlg2, int n3) {
        lfb lfb2 = new lfb(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, 22), this.lyt().awys, npu2, nlg2.fjh());
        this.aal(lfb2);
        return lfb2;
    }

    private lee aaa(String string, int n, int n2, nra nra2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(150, 22), this.lyt().awvu, nlg2.fjh());
        this.aal(sFComponentText);
        lee lee2 = new lee(this.axfv, null, new SFPoint(n += this.amdg.aznh.X + 40 + this.amdg.azni.X, n2), new SFSize(150, 22), this.lyt().axca, nra2, false);
        this.aal(lee2);
        return lee2;
    }

    private void aaa(int n, int n2, nra nra2) {
        lee lee2 = new lee(this.axfv, null, new SFPoint(n, n2), new SFSize(150, 22), this.lyt().axca, nra2, false);
        this.aal(lee2);
        this.aal(new rtq(this, this.axfv, null, new SFPoint(n + 150 + this.amdg.azni.X, n2), new SFSize(50, 22), this.lyt().awvu, hoe.fla(nra2.sti()), nra2));
    }

    static String fla(int n) {
        return nfb.cxvs.aad(new nls(n)).fjh();
    }

    private int mbv() {
        return this.lyt().awys.bbse.btyc.W + this.lyt().awys.bbsf + 150;
    }

    private int mbw() {
        return this.mbv() + 40;
    }

    private int mbx() {
        return 150 + this.amdg.aznh.X + 80;
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

