// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoResolutionOptions;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowQualityEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowSmoothingEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureAnisotropyLevelEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoTextureOptions$TextureFilteringEnum;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hnf
extends kpb {
    private static final int alzm = 31;
    private static final int alzn = 8;
    private static final int alzo = 39;
    private static final int alzp = 140;
    private static final int alzq = 1794;
    private final SFGuiDarkfall alzr;
    private final kpe alzs;
    private dbk alzt = null;
    ldc alzu = null;
    private static final int ckjw = 0;
    private static final int ckjx = 1;
    private static final int ckjy = 2;
    private static final int ckjz = 3;
    private static final int ckka = 4;
    private static final int ckkb = 5;
    private static final int ckkc = 5000;
    private final SFControlButton[] ckkd = new SFControlButton[5];
    private final List ckke = ner.rzj();
    private final Map ckkf = ner.rzk();
    private int ciah = 0;
    private final ndk alzv = new hng(this);
    private final List alzw = ner.rzj();
    private final List alzx = ner.rzj();
    private final List alzy = ner.rzj();
    private final List ccfo = ner.rzj();
    private static final int creb = 0;
    private static final int crec = 1;
    private static final int cred = 2;
    private static final int cree = 58;

    static nlg eel(int n) {
        switch (n) {
            case 0: {
                return nfb.ccgm;
            }
            case 1: {
                return nfb.ccgn;
            }
            case 2: {
                return nfb.ccgo;
            }
        }
        return nfb.ccgp;
    }

    public hnf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, dbk dbk2) {
        this(sFGuiDarkfall, string, sFPoint, new SFSize(n, 1794), sFGuiDarkfall.axau, dbk2);
    }

    @Override
    public void cne() {
        this.alzt.ibi().sqw().aaa(false, this.alzv);
        for (ndk ndk2 : this.alzw) {
            ((hnj)ndk2).mab();
        }
        this.alzw.clear();
        for (ndk ndk2 : this.alzx) {
            ((hnh)ndk2).mab();
        }
        this.alzx.clear();
        for (ndk ndk2 : this.alzy) {
            ((hni)ndk2).mab();
        }
        this.alzy.clear();
        for (ndk ndk2 : this.ccfo) {
            ((pzh)ndk2).mab();
        }
        this.ccfo.clear();
        super.cne();
    }

    public hnf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, dbk dbk2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kpe2);
        int n;
        this.alzt = dbk2;
        this.alzr = sFGuiDarkfall;
        this.alzs = kpe2;
        int n2 = kpe2.aznh.Y;
        dbk2.ibi().sqw().aaa(true, this.alzv);
        for (int i = 0; i < 5; ++i) {
            this.ckke.add(ner.rzj());
        }
        String[] stringArray = new String[]{nfb.ckku.fjh(), nfb.ckkv.fjh(), nfb.ckkw.fjh(), nfb.ckkx.fjh(), nfb.ckky.fjh()};
        int n3 = 16;
        int[] nArray = new int[5];
        int n4 = 0;
        for (n = 0; n < 5; ++n) {
            nArray[n] = this.axfv.aaa((kbp)sFGuiDarkfall.awyx.bbug.bapz, (String)stringArray[n]).W + 16;
            n4 += nArray[n];
        }
        n = sFSize.W - kpe2.aznh.X * 2 - kpe2.azni.X * 4;
        int n5 = n - n4;
        if (n5 > 0) {
            int n6 = 0;
            while (n6 < 5) {
                int n7 = n6++;
                nArray[n7] = nArray[n7] + n5 / 5;
            }
        }
        String[] stringArray2 = new String[]{nfb.cxnk.fjh(), nfb.cxnl.fjh(), nfb.cxnm.fjh()};
        int n8 = n + kpe2.azni.X * 4;
        int n9 = (n8 - kpe2.azni.X * (stringArray2.length - 1)) / stringArray2.length;
        int n10 = kpe2.aznh.X;
        for (int i = 0; i < stringArray2.length; ++i) {
            this.aab(stringArray2[i], n10, n2, n9, 31, i);
            n10 += n9 + kpe2.azni.X;
        }
        n2 += 39;
        int n11 = kpe2.aznh.X;
        for (n8 = 0; n8 < 5; ++n8) {
            this.ckkd[n8] = this.aaa(stringArray[n8], n11, n2, nArray[n8], 31, n8);
            n11 += nArray[n8] + kpe2.azni.X;
        }
        n8 = n2 += 39;
        this.ciah = 0;
        this.alzu = this.aaa("MEMBER_VIDEO_RESOLUTION", n2, dbk2.ibh(), dbk2.ibi(), nfb.bqqs);
        this.aaa("MEMBER_DISPLAY_MODE", n2 += 39, dbk2.ibj(), nfb.bqqp);
        this.aaa("MEMBER_GUI_SCALE", n2 += 39, dbk2.ibk(), nfb.bqqq);
        this.aaa("MEMBER_VIDEO_FOV", n2 += 39, dbk2.ibl(), 1, 0.1f, nfb.bqqr);
        this.aaa("MEMBER_LEGACY_THIRD_PERSON_CAMERA", n2 += 39, dbk2.xfd(), nfb.cxnj);
        this.ciah = 1;
        this.aaa("MEMBER_TEXTURE_QUALITY", n2 += 39, dbk2.ibe(), nfb.bqql);
        this.aaa("MEMBER_TEXTURE_FILTERING", n2 += 39, dbk2.ibf(), nfb.bqqm);
        this.aaa("MEMBER_TEXTURE_ANISOTROPY_LEVEL", n2 += 39, dbk2.ibg(), nfb.bqqn);
        this.ciah = 3;
        this.aaa("MEMBER_MAXNUMDYNAMICLIGHTS", n2 += 39, dbk2.iaf(), nfb.bqpk);
        this.ciah = 4;
        this.aaa("MEMBER_MAXNUMPARTICLES", n2 += 39, dbk2.iah(), nfb.bqpm);
        this.ciah = 2;
        this.aaa("MEMBER_VIEW_DISTANCE", n2 += 39, dbk2.wed(), nfb.clcn);
        this.aaa("MEMBER_AUTO_OPTIMIZE", n2 += 39, dbk2.ibo(), nfb.bqpn);
        this.aaa("MEMBER_AUTO_OPTIMIZE_TARGET_FPS", n2 += 39, dbk2.ibn(), nfb.bqpo);
        this.aaa("MEMBER_OBJECT_CLIPPING", n2 += 39, dbk2.iai(), nfb.bqpp);
        this.aaa("MEMBER_OBJECT_CLIPPING_MAX_SIZE_TO_CLIP", n2 += 39, dbk2.iaj(), 1, 0.5f, nfb.bqpq);
        this.aaa("MEMBER_OBJECT_CLIPPING_MAX_FUNCTION_VALUE", n2 += 39, dbk2.iak(), 1, 0.5f, nfb.bqpr);
        this.aaa("MEMBER_OBJECT_MIN_DISTANCE_TO_CLIP", n2 += 39, dbk2.ial(), 1, 0.5f, nfb.bqps);
        this.aaa("MEMBER_ENABLE_DISTANCE_ANIMATION_REDUCTION", n2 += 39, dbk2.iam(), nfb.bqpt);
        this.aaa("MEMBER_ANIMATION_DISTANCE_REDUCTION_START", n2 += 39, dbk2.ian(), 1, 1.0f, nfb.bqpu);
        this.aaa("MEMBER_ANIMATION_REDUCTION_PER_METER", n2 += 39, dbk2.iao(), 2, 0.01f, nfb.bqpv);
        this.aaa("MEMBER_BACKGROUND_FRAME_CAP", n2 += 39, dbk2.xfc(), nfb.cxni);
        this.ciah = 1;
        this.aaa("MEMBER_VEGETATION_AREA_SIZE", n2 += 39, dbk2.iap(), nfb.bqpw);
        this.aaa("MEMBER_VEGETATION_DENSITY", n2 += 39, dbk2.iaq(), nfb.bqpx);
        this.ciah = 0;
        this.aaa("MEMBER_ENABLE_TRIPLE_BUFFERING", n2 += 39, dbk2.iar(), nfb.bqpy);
        this.aaa("MEMBER_WAIT_FOR_VSYNC", n2 += 39, dbk2.ias(), nfb.bqpz);
        this.aaa("MEMBER_MAXFPS", n2 += 39, dbk2.iat(), nfb.bqqa);
        this.ciah = 4;
        this.aac("MEMBER_ANTIALIASING_QUALITY_V2", n2 += 39, dbk2.iav(), nfb.bqqc);
        this.aaa("MEMBER_ENABLE_FXAA", n2 += 39, dbk2.ujg(), nfb.ccgq);
        this.ciah = 0;
        this.aaa("MEMBER_GAMMA_CORRECTION", n2 += 39, dbk2.iaw(), 2, 0.05f, nfb.bqqd);
        this.ciah = 3;
        this.aaa("MEMBER_ENABLE_SHADOWS", n2 += 39, dbk2.iax(), nfb.bqqe);
        this.aaa("MEMBER_SHADOW_QUALITY", n2 += 39, dbk2.iba(), nfb.bqqh);
        this.aaa("MEMBER_SHADOW_SMOOTHING", n2 += 39, dbk2.ibb(), nfb.bqqi);
        this.aaa("MEMBER_ENABLE_SCENERY_SHADOWS", n2 += 39, dbk2.iay(), nfb.bqqf);
        this.aaa("MEMBER_ENABLE_CHARACTER_SHADOWS", n2 += 39, dbk2.iaz(), nfb.bqqg);
        this.aaa("MEMBER_ENABLE_DROP_SHADOWS", n2 += 39, dbk2.ibc(), nfb.bqqj);
        this.ciah = 4;
        this.aaa("MEMBER_ENABLE_POST_PROCESS_EFFECT_V2", n2 += 39, dbk2.ibm(), nfb.bqqo);
        this.aaa("MEMBER_ENABLE_SSAO", n2 += 39, dbk2.ujh(), nfb.ccgv);
        this.aaa("MEMBER_ENABLE_FILMIC_TONE", n2 += 39, dbk2.uji(), nfb.ccgw);
        this.aaa("MEMBER_FILMIC_TONE_STRENGTH", n2 += 39, dbk2.ujj(), nfb.ccgx);
        this.aaa("MEMBER_ENABLE_GODRAYS", n2 += 39, dbk2.ujk(), nfb.ccgy);
        this.aaa("MEMBER_GODRAY_INTENSITY", n2 += 39, dbk2.ujl(), 2, 0.05f, nfb.ccgz);
        n2 += 39;
        n9 = this.eqh(n8);
        this.ahm(this.ovt(), n9 + kpe2.aznh.Y);
        this.ekw(0);
    }

    private void abj(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.ckkf.put(sFComponent, sFComponent.ovm());
        ((List)this.ckke.get(this.ciah)).add(sFComponent);
    }

    private void xsk() {
        for (ndk ndk2 : this.alzw) {
            ((hnj)ndk2).observeEvent();
        }
        for (ndk ndk2 : this.alzx) {
            ((hnh)ndk2).observeEvent();
        }
        for (ndk ndk2 : this.alzy) {
            ((hni)ndk2).observeEvent();
        }
        for (ndk ndk2 : this.ccfo) {
            ((pzh)ndk2).observeEvent();
        }
    }

    private SFControlButton aab(String string, int n, int n2, int n3, int n4, int n5) {
        lfp lfp2 = new lfp(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), SFControlButton$Mode.Click, this.alzr.awyx, string);
        lfp2.pti().aaa(true, new qzm(this, n5));
        this.aal(lfp2);
        this.aaa((koc)lfp2, "options_video_preset_" + (n5 == 0 ? "minimum" : (n5 == 2 ? "max" : "medium")));
        return lfp2;
    }

    void fkz(int n) {
        if (this.alzt == null) {
            return;
        }
        boolean bl = n == 0;
        boolean bl2 = n == 2;
        this.alzt.iav().eag(0);
        this.alzt.ujg().bqe(true);
        this.alzt.iax().bqe(!bl);
        this.alzt.iay().bqe(!bl);
        this.alzt.iaz().bqe(!bl);
        this.alzt.iba().aaa(bl2 ? SFVideoShadowOptions$ShadowQualityEnum.Max : SFVideoShadowOptions$ShadowQualityEnum.Medium);
        this.alzt.ibb().aaa(bl2 ? SFVideoShadowOptions$ShadowSmoothingEnum.Max : SFVideoShadowOptions$ShadowSmoothingEnum.Medium);
        this.alzt.iaf().eag(bl ? 0 : (bl2 ? 48 : 24));
        this.alzt.iah().eag(bl ? 500 : (bl2 ? 2000 : 1000));
        this.alzt.ibm().bqe(!bl);
        this.alzt.ujh().bqe(!bl);
        this.alzt.uji().bqe(!bl);
        this.alzt.ujk().bqe(bl2);
        this.alzt.ibf().aaa(bl ? SFVideoTextureOptions$TextureFilteringEnum.Linear : SFVideoTextureOptions$TextureFilteringEnum.Anisotropic);
        this.alzt.ibg().aaa(bl ? SFVideoTextureOptions$TextureAnisotropyLevelEnum.Low : (bl2 ? SFVideoTextureOptions$TextureAnisotropyLevelEnum.High : SFVideoTextureOptions$TextureAnisotropyLevelEnum.Medium));
        this.alzt.wed().eag(bl ? 380 : (bl2 ? 760 : 570));
        this.alzt.iap().eag(bl ? 100 : 200);
        this.alzt.iaq().eag(bl ? 200000 : (bl2 ? 1200000 : 600000));
        this.alzt.iai().bqe(true);
        this.alzt.iak().ayr(bl ? 100.0f : (bl2 ? 400.0f : 200.0f));
        this.xsk();
    }

    private SFControlButton aaa(String string, int n, int n2, int n3, int n4, int n5) {
        lfp lfp2 = new lfp(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), SFControlButton$Mode.Toggle, this.alzr.awyx, string);
        lfp2.pti().aaa(true, new rtp(this, n5));
        this.aal(lfp2);
        return lfp2;
    }

    private int eqh(int n) {
        int n2 = n;
        for (int i = 0; i < 5; ++i) {
            Object object;
            ArrayList arrayList = ner.rzj();
            for (SFComponent sFComponent : (List)this.ckke.get(i)) {
                object = ((SFPoint)this.ckkf.get((Object)sFComponent)).Y;
                if (arrayList.contains(object)) continue;
                arrayList.add(object);
            }
            Collections.sort(arrayList);
            for (SFComponent sFComponent : (List)this.ckke.get(i)) {
                object = (SFPoint)this.ckkf.get(sFComponent);
                int n3 = arrayList.indexOf(((SFPoint)object).Y);
                SFPoint sFPoint = new SFPoint(((SFPoint)object).X, n + n3 * 39);
                this.ckkf.put(sFComponent, sFPoint);
                sFComponent.ahl(sFPoint.X, sFPoint.Y);
                n2 = Math.max(n2, sFPoint.Y + 39);
            }
        }
        return n2;
    }

    void ekw(int n) {
        int n2;
        if (n < 0 || n >= 5) {
            return;
        }
        for (n2 = 0; n2 < 5; ++n2) {
            boolean bl = n2 == n;
            for (SFComponent sFComponent : (List)this.ckke.get(n2)) {
                SFPoint sFPoint = (SFPoint)this.ckkf.get(sFComponent);
                if (sFPoint == null) continue;
                sFComponent.ahl(bl ? sFPoint.X : sFPoint.X - 5000, sFPoint.Y);
            }
        }
        for (n2 = 0; n2 < 5; ++n2) {
            if (this.ckkd[n2] == null) continue;
            this.ckkd[n2].bgn(n2 == n);
        }
        this.psm();
    }

    private int maa() {
        return this.ovt() - (this.alzs.aznh.X * 2 + 140 + this.alzs.azni.X);
    }

    private lee aaa(String string, int n, nra nra2, nhi nhi2) {
        lee lee2 = new lee(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axca, nra2, false);
        this.aaa((koc)lee2, this.aaa(nhi2));
        this.abj(lee2);
        int n2 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alzr.awvu, "");
        this.abj(sFComponentText);
        hnj hnj2 = new hnj(this, nra2, sFComponentText, nhi2);
        hnj2.observeEvent();
        this.alzw.add(hnj2);
        return lee2;
    }

    private lee aac(String string, int n, nra nra2, nhi nhi2) {
        lee lee2 = new lee(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axca, nra2, false);
        this.aaa((koc)lee2, this.aaa(nhi2));
        this.abj(lee2);
        int n2 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alzr.awvu, "");
        this.abj(sFComponentText);
        pzh pzh2 = new pzh(this, nra2, sFComponentText, nhi2);
        pzh2.observeEvent();
        this.ccfo.add(pzh2);
        return lee2;
    }

    private lea aaa(String string, int n, nqc nqc2, int n2, double d, nhi nhi2) {
        lea lea2 = new lea(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axca, nqc2, false, n2, d);
        this.aaa((koc)lea2, this.aaa(nhi2));
        this.abj(lea2);
        int n3 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n3, n), new SFSize(this.maa(), 31), this.alzr.awvu, "");
        this.abj(sFComponentText);
        hnh hnh2 = new hnh(this, nqc2, sFComponentText, nhi2);
        hnh2.observeEvent();
        this.alzx.add(hnh2);
        return lea2;
    }

    private lec aaa(String string, int n, nqs nqs2, int n2, float f, nhi nhi2) {
        lec lec2 = new lec(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axca, nqs2, false, n2, f);
        this.aaa((koc)lec2, this.aaa(nhi2));
        this.abj(lec2);
        int n3 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n3, n), new SFSize(this.maa(), 31), this.alzr.awvu, "");
        this.abj(sFComponentText);
        hni hni2 = new hni(this, nqs2, sFComponentText, nhi2);
        hni2.observeEvent();
        this.alzy.add(hni2);
        return lec2;
    }

    private lee aaa(String string, int n, nra nra2, nlg nlg2) {
        lee lee2 = new lee(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axca, nra2, false);
        this.aaa((koc)lee2, this.aao(nlg2));
        this.abj(lee2);
        int n2 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alzr.awvu, "");
        this.abj(sFComponentText);
        return lee2;
    }

    private ler aab(String string, int n, nra nra2, nhi nhi2) {
        ler ler2 = new ler(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axbz, nra2);
        this.aaa((koc)ler2, this.aaa(nhi2));
        this.abj(ler2);
        int n2 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alzr.awvu, "");
        this.abj(sFComponentText);
        hnj hnj2 = new hnj(this, nra2, sFComponentText, nhi2);
        hnj2.observeEvent();
        this.alzw.add(hnj2);
        return ler2;
    }

    private len aaa(String string, int n, nqc nqc2, int n2, double d, nlg nlg2) {
        len len2 = new len(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axbz, nqc2, n2, d);
        this.aaa((koc)len2, this.aao(nlg2));
        this.abj(len2);
        int n3 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n3, n), new SFSize(this.maa(), 31), this.alzr.awvu, nlg2.fjh());
        this.abj(sFComponentText);
        return len2;
    }

    private lep aaa(String string, int n, nqs nqs2, int n2, float f, nlg nlg2) {
        lep lep2 = new lep(this.axfv, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axbz, nqs2, n2, f);
        this.aaa((koc)lep2, this.aao(nlg2));
        this.abj(lep2);
        int n3 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n3, n), new SFSize(this.maa(), 31), this.alzr.awvu, nlg2.fjh());
        this.abj(sFComponentText);
        return lep2;
    }

    private lfb aaa(String string, int n, npu npu2, nlg nlg2) {
        lfb lfb2 = new lfb((kbr)this.alzr, null, new SFPoint(this.alzs.aznh.X + 140 - this.alzr.awys.bbse.btyc.W, n), new SFSize(this.alzr.awys.bbse.btyc.W + this.alzr.awys.bbsf + this.maa(), 31), this.alzr.awys, npu2, nlg2.fjh());
        this.aaa((koc)lfb2, this.aao(nlg2));
        this.abj(lfb2);
        return lfb2;
    }

    private void aaa(koc koc2, String string) {
        String string2;
        if (koc2 == null || string == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        this.aaa(arrayList, ntu.bus(string + "_tooltip"), this.alzr.axba);
        this.aaa(arrayList, ntu.bus(string + "_tooltip_perf"), this.alzr.axbg);
        for (int i = 2; i <= 9 && (string2 = ntu.bus(string + "_tooltip_" + i)) != null && !string2.isEmpty(); ++i) {
            this.aaa(arrayList, string2, this.alzr.axba);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        koc2.aaa(arrayList.toArray(new kdu[arrayList.size()]));
    }

    private void aaa(List list, String string, kdv kdv2) {
        if (string == null || string.isEmpty()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : string.split(" ")) {
            if (stringBuilder.length() > 0 && stringBuilder.length() + 1 + string2.length() > 58) {
                list.add(new kdu(kdv2, stringBuilder.toString()));
                stringBuilder.setLength(0);
            }
            if (stringBuilder.length() > 0) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(string2);
        }
        if (stringBuilder.length() > 0) {
            list.add(new kdu(kdv2, stringBuilder.toString()));
        }
    }

    private String aao(nlg nlg2) {
        return nlg2 instanceof nmc ? ((nmc)nlg2).ysb() : null;
    }

    private String aaa(nhi nhi2) {
        return nhi2 instanceof nhl ? ((nhl)nhi2).yrr() : null;
    }

    private ldh aaa(String string, int n, nqk nqk2, nlg nlg2) {
        ldh ldh2 = new ldh(this.alzr, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axcm, this.alzr.axci, 140, nqk2);
        this.aaa((koc)ldh2, this.aao(nlg2));
        this.abj(ldh2);
        int n2 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alzr.awvu, nlg2.fjh());
        this.abj(sFComponentText);
        return ldh2;
    }

    void mbf() {
        assert (this.alzu != null);
        assert (this.alzt != null);
        this.alzu.bbll.pwi();
        List list = SFVideoResolutionOptions.apt(this.alzt.ibi().suf());
        int n = SFVideoResolutionOptions.aaa(list, this.alzt.ibh().suf(), false);
        assert (!list.isEmpty());
        for (String string : list) {
            this.alzu.bbll.bef(string);
        }
        assert (n >= 0);
        if (n < 0) {
            n = 0;
        }
        this.alzu.bbks.dem(n);
    }

    private ldc aaa(String string, int n, nrt nrt2, nrt nrt3, nlg nlg2) {
        Object object2;
        ldc ldc2 = new ldc(this.alzr, null, new SFPoint(this.alzs.aznh.X, n), new SFSize(140, 31), this.alzr.axcm, this.alzr.axci, 140, new hnk(this, nrt2));
        List list = SFVideoResolutionOptions.apt(nrt3.suf());
        int n2 = SFVideoResolutionOptions.aaa(list, nrt2.suf(), false);
        if (n2 < 0) {
            n2 = 0;
        }
        assert (!list.isEmpty());
        for (Object object2 : list) {
            ldc2.bbll.bef((String)object2);
        }
        ldc2.bbks.dem(n2);
        this.abj(ldc2);
        int n3 = this.alzs.aznh.X + 140 + this.alzs.azni.X;
        object2 = new SFComponentText(this.axfv, null, new SFPoint(n3, n), new SFSize(this.maa(), 31), this.alzr.awvu, nlg2.fjh());
        this.abj((SFComponent)object2);
        return ldc2;
    }
}

