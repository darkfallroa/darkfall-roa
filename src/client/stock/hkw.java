// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFOpusVoiceNative;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hkw
extends kpb {
    private static final int alpc = 22;
    private static final int alpd = 8;
    private static final int alpe = 30;
    private static final int alpf = 100;
    private static final int alpg = 566;
    private static final int alph = 260;
    private static final int alpi = 28;
    final SFGuiDarkfall alpj;
    private final kpe alpk;
    private final bhb alpl;
    private final List alpm = ner.rzj();
    private static final int bdjg = 386;
    private hla bdji;

    public hkw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, bhb bhb2) {
        this(sFGuiDarkfall, string, sFPoint, new SFSize(n, 566), sFGuiDarkfall.axau, bhb2, false);
    }

    public static hkw aaa(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, bhb bhb2) {
        return new hkw(sFGuiDarkfall, string, sFPoint, new SFSize(n, 386), sFGuiDarkfall.axau, bhb2, true);
    }

    @Override
    public void cne() {
        for (hkz hkz2 : this.alpm) {
            hkz2.mab();
        }
        this.alpm.clear();
        super.cne();
    }

    public hkw(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, bhb bhb2, boolean bl) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kpe2);
        this.alpl = bhb2;
        this.alpj = sFGuiDarkfall;
        this.alpk = kpe2;
        int n = kpe2.aznh.Y;
        if (!bl) {
            this.aaa("MEMBER_MAX_NUM_3D_SOUNDS", n, bhb2.dqw(), nfb.bqqt);
            this.aaa("MEMBER_AMBIENCE_VOLUME", n += 30, bhb2.dqx(), nfb.bqqu);
            this.aaa("MEMBER_HITSOUND_ENABLED", n += 30, bhb2.dqy(), nfb.bqqv);
            this.aaa("MEMBER_PRIVATE_MESSAGE_SOUND_ENABLED", n += 30, bhb2.dqz(), nfb.bqqw);
            this.aaa("MEMBER_INSTRUMENT_SOUND_ENABLED", n += 30, bhb2.wpa(), nfb.cxnn);
            this.aaa("MEMBER_SOUND_VOLUME", n += 30, bhb2.dra(), nfb.bqqx);
            n += 30;
        }
        this.aaa("MEMBER_VOICE_ENABLED", n, bhb2.drb(), nfb.bqqy);
        this.aaa("MEMBER_VOICE_VOLUME", n += 30, bhb2.drc(), nfb.bqqz);
        this.aaa("MEMBER_VOICE_MIC_GAIN", n += 30, bhb2.drd(), nfb.bqra);
        this.aaa("MEMBER_VOICE_BITRATE", n += 30, bhb2.dre(), nfb.bqrb);
        this.aaa("MEMBER_VOICE_3D_POSITIONAL", n += 30, bhb2.drf(), nfb.bqrc);
        this.aaa("MEMBER_VOICE_MIC_DEVICE", n += 30, bhb2.drg(), nfb.bqrd);
        this.aaa("MEMBER_VOICE_PARTY_ACTIVATION", n += 30, bhb2.wpb(), nfb.cxno);
        this.aaa("MEMBER_VOICE_ACTIVATION_SENSITIVITY", n += 30, bhb2.wpc(), nfb.cxnp);
        this.cwz(n += 30);
        n += 36;
        if (bl) {
            this.erq(n);
            n += 36;
        }
    }

    private void erq(int n) {
        int n2 = this.ovt() - this.alpk.aznh.X * 2;
        lfp lfp2 = new lfp((kbr)this.alpj, null, new SFPoint(this.alpk.aznh.X, n), new SFSize(n2, 28), SFControlButton$Mode.Click, this.alpj.awyx, "Set Push To Talk");
        lfp2.pti().aaa(true, new hkx(this));
        this.aal(lfp2);
    }

    void wbv() {
        try {
            if (this.bdji == null) {
                this.bdji = new hla(this.alpj, null, SFPoint.ZERO, this.ovl(), SFGuiDarkfall.anuk, lll.bdbm, new hky(this));
                this.aal(this.bdji);
                this.bdji.bew(true);
            }
            this.bdji.aaa(lll.bdeh, (Boolean)true);
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFDialogOptionsAudio", "promptForPushToTalkKey() failed: " + String.valueOf(throwable));
        }
    }

    private void cwz(int n) {
        int n2 = this.ovt() - this.alpk.aznh.X * 2;
        lfp lfp2 = new lfp((kbr)this.alpj, null, new SFPoint(this.alpk.aznh.X, n), new SFSize(n2, 28), SFControlButton$Mode.Click, this.alpj.awyx, nfb.bqre.fjh());
        lfp2.pti().aaa(true, new ray(this));
        this.aal(lfp2);
    }

    private int maa() {
        return this.ovt() - (this.alpk.aznh.X * 2 + 100 + this.alpk.azni.X);
    }

    private lee aaa(String string, int n, nra nra2, nhi nhi2) {
        lee lee2 = new lee(this.axfv, null, new SFPoint(this.alpk.aznh.X, n), new SFSize(100, 22), this.alpj.axca, nra2, false);
        this.aal(lee2);
        int n2 = this.alpk.aznh.X + 100 + this.alpk.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 22), this.alpj.awvu, "");
        this.aal(sFComponentText);
        hkz hkz2 = new hkz(this, nra2, sFComponentText, nhi2);
        hkz2.observeEvent();
        this.alpm.add(hkz2);
        return lee2;
    }

    private ldc aaa(String string, int n, nrt nrt2, nlg nlg2) {
        Object object;
        int n2;
        ldc ldc2;
        String string2 = "System Default";
        ldc[] ldcArray = new ldc[1];
        raz raz2 = new raz(this, ldcArray, nrt2);
        ldcArray[0] = ldc2 = new ldc(this.alpj, null, new SFPoint(this.alpk.aznh.X, n), new SFSize(260, 22), this.alpj.axcm, this.alpj.axci, 260, raz2);
        ldc2.bbll.bef("System Default");
        int n3 = 1;
        int n4 = SFOpusVoiceNative.getRecordDeviceCount();
        int n5 = 0;
        String string3 = nrt2.suf();
        if (string3 == null) {
            string3 = "";
        }
        for (n2 = 0; n2 < n4; ++n2) {
            object = SFOpusVoiceNative.getRecordDeviceName(n2);
            if (object == null || ((String)object).length() == 0) continue;
            ldc2.bbll.bef((String)object);
            if (n5 == 0 && string3.equals(object)) {
                n5 = n3;
            }
            ++n3;
        }
        ldc2.bbks.dem(n5);
        this.aal(ldc2);
        n2 = this.alpk.aznh.X + 260 + this.alpk.azni.X;
        object = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.ovt() - n2 - this.alpk.aznh.X, 22), this.alpj.awvu, nlg2.fjh());
        this.aal((SFComponent)object);
        return ldc2;
    }

    private lfb aaa(String string, int n, npu npu2, nlg nlg2) {
        lfb lfb2 = new lfb((kbr)this.alpj, null, new SFPoint(this.alpk.aznh.X + 100 - this.alpj.awys.bbse.btyc.W, n), new SFSize(this.alpj.awys.bbse.btyc.W + this.alpj.awys.bbsf + this.maa(), 22), this.alpj.awys, npu2, nlg2.fjh());
        this.aal(lfb2);
        return lfb2;
    }
}

