// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.instrument.SFInstrumentType;

public class lnp
extends cgf {
    private final nfg bdyj = new nfg();
    private final njj bdyk;
    private loh anmh;
    private SFGUID eiy = null;
    private int cxdz = 0;
    private double cxea = -10.0;
    private static final double cxeb = 2.5;
    private SFInstrumentType cxec = null;
    private double cxed = -10.0;
    private static final double cxee = 4.0;
    private double cxef = -10.0;
    private static final double cxeg = 0.5;
    private final smw cxeh = new smw();
    private final sni cxei = new sni(this.cxeh);
    private final List cxej = new ArrayList();
    private final snj cxek = new lnq(this);
    private final sno cxel = new sno();
    private final lmh bdyl = new lnr(this);
    private final lmh bdym = new lns(this);
    private final lmh bdyn = new lnt(this);
    private final lmh bdyo = new lnu(this);
    private final lmh bdyp = new lnv(this);
    private final lmh cxem = new lnw(this);
    private final lmh cxen = this.frz(0);
    private final lmh cxeo = this.frz(1);
    private final lmh cxep = this.frz(2);
    private final lmh cxeq = this.frz(3);
    private final lmh cxer = this.frz(4);
    private final lmh cxes = this.frz(5);
    private final lmh cxet = this.frz(6);
    private final lmh cxeu = this.frz(7);
    private final lmh cxev = new smi(this);
    private final lmh cxew = new smj(this);
    private final ndj bdyq = new smg(this);
    private final ndf bdyr = new smh(this);

    public lnp() {
        this.bdyk = new njj(this.bdyj.bsyj, this.bdyq, this.bdyr);
    }

    public boolean acg(SFMessageBase sFMessageBase) {
        return this.bdyj.abs(sFMessageBase);
    }

    @Override
    public void initialize() {
        if (SFDarkfallConfig.saf()) {
            return;
        }
        this.anmh = new loh(net.boyt, this.bdyk);
        this.bcy(true);
    }

    private void bcy(boolean bl) {
        lmc lmc2 = this.anmh.becc;
        lmc2.aaa(bl, lll.bdgu, this.bdyl);
        lmc2.aaa(bl, lll.bdgv, this.bdym);
        lmc2.aaa(bl, lll.bdgw, this.bdyn);
        lmc2.aaa(bl, lll.bdgx, this.bdyo);
        lmc2.aaa(bl, lll.bdgy, this.bdyp);
        lmc2.aaa(bl, lll.cxdc, this.cxem);
        lmc2.aaa(bl, lll.cxdd, this.cxen);
        lmc2.aaa(bl, lll.cxde, this.cxeo);
        lmc2.aaa(bl, lll.cxdf, this.cxep);
        lmc2.aaa(bl, lll.cxdg, this.cxeq);
        lmc2.aaa(bl, lll.cxdh, this.cxer);
        lmc2.aaa(bl, lll.cxdi, this.cxes);
        lmc2.aaa(bl, lll.cxdj, this.cxet);
        lmc2.aaa(bl, lll.cxdk, this.cxeu);
        lmc2.aaa(bl, lll.cxdl, this.cxev);
        lmc2.aaa(bl, lll.cxdm, this.cxew);
    }

    void bes(String string) {
        this.bdyk.btqb.aah(eua.aaa(this.bdyk.btqa, net.bpda, string, null, null));
    }

    private void asa(int n, int n2) {
        if (this.eiy == null) {
            return;
        }
        rsl rsl2 = (rsl)this.MessageDelegator.aap(16662, this.GUID, this.eiy);
        rsl2.InstrumentId = n2;
        rsl2.NoteIndex = n;
        rsl2.agvm = true;
        this.MessageDelegator.abd(rsl2);
    }

    public void yrb() {
        double d = this.MessageDelegator.fcs().TotalTime;
        if (d < this.cxef + 0.5) {
            return;
        }
        this.cxef = d;
        cuv cuv2 = this.yrc();
        nhv.aav(0, "SFExtraActionHandler", "toggleInstrumentReady() PlayerObjectGUID=" + String.valueOf(this.eiy) + " Player=" + String.valueOf(cuv2));
        if (cuv2 == null) {
            return;
        }
        cmg cmg2 = this.aar(cuv2);
        SFInstrumentType sFInstrumentType = cmg2.wxn();
        if (sFInstrumentType == null) {
            return;
        }
        this.cxdz = 0;
        this.cxea = -10.0;
        if (cmg2.wxj() == null) {
            this.asa(-1, sFInstrumentType.smp());
        } else {
            this.asa(-2, 0);
        }
    }

    private lmh frz(int n) {
        return new smf(this, n);
    }

    private cuv yrc() {
        if (this.eiy == null) {
            return null;
        }
        cgf cgf2 = (cgf)((dxg)this.MessageDelegator).kbs().aad(this.eiy);
        if (cgf2 == null || !(cgf2 instanceof cuv)) {
            return null;
        }
        return (cuv)cgf2;
    }

    private cmg aar(cuv cuv2) {
        return cuv2.hfk().gps();
    }

    void fsa(int n) {
        cuv cuv2 = this.yrc();
        if (cuv2 == null) {
            return;
        }
        SFInstrumentType sFInstrumentType = this.aar(cuv2).wxj();
        if (sFInstrumentType == null) {
            return;
        }
        int n2 = sng.aaa(sFInstrumentType, n, this.cxdz);
        if (n2 < 0) {
            return;
        }
        this.aac(sFInstrumentType, n2);
    }

    private void aac(SFInstrumentType sFInstrumentType, int n) {
        if (!this.cxel.aot(this.MessageDelegator.fcs().TotalTime)) {
            return;
        }
        rsl rsl2 = (rsl)this.MessageDelegator.aap(16662, this.GUID, this.eiy);
        rsl2.InstrumentId = sFInstrumentType.smp();
        rsl2.NoteIndex = n;
        rsl2.agvm = true;
        this.MessageDelegator.abd(rsl2);
        if (this.MessageDelegator.fcs().TotalTime > this.cxea + 2.5) {
            this.aac(sFInstrumentType);
        }
    }

    public void yrd() {
        smw.ysf();
        cuv cuv2 = this.yrc();
        cmg cmg2 = cuv2 == null ? null : this.aar(cuv2);
        SFInstrumentType sFInstrumentType = cmg2 == null ? null : cmg2.wxj();
        double d = this.MessageDelegator.fcs().TotalTime;
        if (sFInstrumentType == null) {
            this.cxec = null;
        } else if (lnp.aaa(sFInstrumentType, this.cxec, d, this.cxea, this.cxed) && this.fsc(sFInstrumentType.getHoldAnimState())) {
            this.cxec = sFInstrumentType;
            this.cxed = d;
        }
        boolean bl = sFInstrumentType != null && snn.cyny.isEnabled();
        this.cxei.aaa(bl, snn.cyny.xkd(), snn.cyny.ysr(), d, this.cxek);
        this.cxej.clear();
        this.cxeh.ajm(this.cxej);
        if (!bl) {
            return;
        }
        for (int i = 0; i < this.cxej.size(); ++i) {
            int n = sng.aad(sFInstrumentType, (Integer)this.cxej.get(i));
            if (n < 0) continue;
            this.aac(sFInstrumentType, n);
        }
    }

    static String ajj(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list.size(); ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append((String)list.get(i));
        }
        return stringBuilder.toString();
    }

    void aas(nlg nlg2) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nlg2};
        this.MessageDelegator.abd(euj2);
    }

    void fsb(int n) {
        cuv cuv2 = this.yrc();
        if (cuv2 == null) {
            return;
        }
        SFInstrumentType sFInstrumentType = this.aar(cuv2).wxj();
        if (sFInstrumentType == null || sFInstrumentType.isPercussion()) {
            return;
        }
        this.cxdz = n > 0 ? Math.min(1, this.cxdz + 1) : Math.max(-1, this.cxdz - 1);
    }

    private void aac(SFInstrumentType sFInstrumentType) {
        if (sFInstrumentType == null) {
            return;
        }
        int n = sFInstrumentType.getPlayAnimState();
        if (n <= 0) {
            nhv.aav(0, "SFExtraActionHandler", "startPerformanceAnimation() No play animation state for " + String.valueOf((Object)sFInstrumentType) + "; skipping.");
            return;
        }
        if (this.eiy == null) {
            nhv.aav(5, "SFExtraActionHandler", "startPerformanceAnimation() PlayerObjectGUID is null.");
            return;
        }
        this.fsc(n);
        this.cxea = this.MessageDelegator.fcs().TotalTime;
        this.cxec = null;
    }

    public static boolean aaa(SFInstrumentType sFInstrumentType, SFInstrumentType sFInstrumentType2, double d, double d2, double d3) {
        if (sFInstrumentType == null || d < d2 + 2.5) {
            return false;
        }
        return sFInstrumentType != sFInstrumentType2 || d >= d3 + 4.0;
    }

    private boolean fsc(int n) {
        if (n <= 0 || this.eiy == null) {
            return false;
        }
        fdz fdz2 = (fdz)this.MessageDelegator.aap(16643, this.GUID, this.eiy);
        fdz2.glg = n;
        fdz2.agvm = true;
        this.MessageDelegator.abd(fdz2);
        return true;
    }

    public void aip(SFGUID sFGUID) {
        this.eiy = sFGUID;
    }

    void atp(int n) {
        if (this.eiy == null) {
            nhv.aav(5, "SFExtraActionHandler", "sendCommandEmoteAnimationMessage() PlayerObjectGUID is null.");
            return;
        }
        fdz fdz2 = (fdz)this.MessageDelegator.aap(16643, this.GUID, this.eiy);
        fdz2.glg = n;
        nhv.aav(0, "SFExtraActionHandler", "sendCommandEmoteAnimationMessage() Sending message to " + String.valueOf(fdz2.ess()));
        this.MessageDelegator.abd(fdz2);
    }

    static /* synthetic */ ekm aaa(lnp lnp2) {
        return lnp2.MessageDelegator;
    }

    static /* synthetic */ ekm aab(lnp lnp2) {
        return lnp2.MessageDelegator;
    }

    static /* synthetic */ ekm aac(lnp lnp2) {
        return lnp2.MessageDelegator;
    }
}

