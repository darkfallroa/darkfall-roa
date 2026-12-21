// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dut
extends cgf
implements cgj {
    private static final int zkm = 3;
    private final ddl zkn;
    private List zko;
    private final Map zkp = ner.rzk();
    private int zkq = -1;
    private mhp zkr;
    private double zks = 0.0;
    private int zkt = -1;
    private boolean Initialized = false;
    private static final SFVector3 zku = new SFVector3(0.0f, -1.0f, 0.0f);
    private static final float zkv = 3000.0f;
    private static final double zkw = 5.0;
    private static final double zkx = 10.0;
    private static final double zky = 30.0;
    private double zkz = 0.0;
    private static final double zla = 300.0;
    private double zlb = 0.0;
    private static final ConcurrentHashMap zlc = new ConcurrentHashMap();
    private static final ConcurrentHashMap zld = new ConcurrentHashMap();
    private static dut zle;
    private static final String[] zlf;
    private static final int ccov = 1000000;
    private int ccow = 1000000;
    private final Map ccox = ner.rzk();
    private final Map ccoy = ner.rzk();
    private static final float zlg = 200.0f;
    private static final SimpleDateFormat zlh;

    private static long bdh(SFGUID sFGUID) {
        return (long)sFGUID.getObjectSpaceGUID() << 32 | (long)sFGUID.getObjectGUID() & 0xFFFFFFFFL;
    }

    public static int bdi(SFGUID sFGUID) {
        if (sFGUID == null) {
            return -1;
        }
        long l = dut.bdh(sFGUID);
        Integer n = (Integer)zlc.get(l);
        if (n != null) {
            nhv.aav(0, "SFWorldEventManager", "getRegisteredHarvestCount() exact hit GUID=" + String.valueOf(sFGUID) + " -> " + n);
            return n;
        }
        for (int i = 1; i <= 3; ++i) {
            n = (Integer)zlc.get(l - (long)i);
            if (n != null) {
                nhv.aav(0, "SFWorldEventManager", "getRegisteredHarvestCount() hit at offset -" + i + " GUID=" + String.valueOf(sFGUID) + " -> " + n);
                return n;
            }
            n = (Integer)zlc.get(l + (long)i);
            if (n == null) continue;
            nhv.aav(0, "SFWorldEventManager", "getRegisteredHarvestCount() hit at offset +" + i + " GUID=" + String.valueOf(sFGUID) + " -> " + n);
            return n;
        }
        nhv.aav(0, "SFWorldEventManager", "getRegisteredHarvestCount() miss GUID=" + String.valueOf(sFGUID) + " baseKey=" + l + " registrySize=" + zlc.size());
        return -1;
    }

    private static void bdj(SFGUID sFGUID) {
        if (sFGUID != null) {
            zlc.remove(dut.bdh(sFGUID));
        }
    }

    private static void bdk(SFGUID sFGUID) {
        if (sFGUID != null) {
            zld.put(dut.bdh(sFGUID), Boolean.TRUE);
        }
    }

    private static void bdl(SFGUID sFGUID) {
        if (sFGUID != null) {
            zld.remove(dut.bdh(sFGUID));
        }
    }

    public static boolean bdm(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        long l = dut.bdh(sFGUID);
        if (zld.containsKey(l)) {
            return true;
        }
        for (int i = 1; i <= 3; ++i) {
            if (!zld.containsKey(l - (long)i) && !zld.containsKey(l + (long)i)) continue;
            return true;
        }
        return false;
    }

    public static void bdn(SFGUID sFGUID) {
        if (zle == null || sFGUID == null) {
            return;
        }
        if (zle.box(sFGUID)) {
            return;
        }
        int n = sFGUID.getObjectSpaceGUID();
        int n2 = sFGUID.getObjectGUID();
        for (duo duo2 : dut.zle.zko) {
            if (duo2.hcv() != 4 || duo2.jph() == null) continue;
            int n3 = duo2.jph().getObjectSpaceGUID();
            int n4 = duo2.jph().getObjectGUID();
            if (n3 != n || Math.abs(n4 - n2) > 3) continue;
            nhv.aav(0, "SFWorldEventManager", "notifyNodeDepleted() " + duo2.joy().jpp().getDisplayName() + " " + duo2.jpa().getDisplayName() + " fully harvested");
            zle.aad(duo2);
            zle.aag(duo2);
            dut.bdl(duo2.jph());
            dut.bdj(duo2.jph());
            dut.zle.zkp.remove(duo2.jph());
            duo2.bdf(null);
            duo2.cef(5);
            return;
        }
    }

    public dut(ddl ddl2) {
        this.zkn = ddl2;
        zle = this;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (!this.Initialized) {
            this.acf(sFGameTime);
            this.Initialized = true;
        }
        double d = sFGameTime.TotalTime;
        for (duo duo2 : this.zko) {
            switch (duo2.hcv()) {
                case 0: {
                    this.aaa(duo2, d);
                    break;
                }
                case 1: {
                    this.aab(duo2, d);
                    break;
                }
                case 2: {
                    this.aac(duo2, d);
                    break;
                }
                case 3: {
                    this.aad(duo2, d);
                    break;
                }
                case 4: {
                    this.aae(duo2, d);
                    break;
                }
                case 5: 
                case 6: {
                    if (duo2.jpj() != null && duo2.jpn() <= 0L) {
                        duo2.abh(System.currentTimeMillis());
                        duo2.arz(duo2.hcv() == 6 ? "expired" : "harvested");
                        this.aai(duo2);
                    }
                    duo2.afx(d);
                    nhv.aav(0, "SFWorldEventManager", "World event rescheduled: event[" + duo2.jow() + "] next trigger at " + duo2.joz() + " (current=" + d + ")");
                }
            }
        }
    }

    private void acf(SFGameTime sFGameTime) {
        List list = SFGamelogicInfo.sdr();
        if (list == null || list.isEmpty()) {
            this.zko = ner.rzj();
            return;
        }
        this.zko = ner.rzj();
        double d = sFGameTime.TotalTime;
        for (dup dup2 : list) {
            if (dup2.jpp() == null) continue;
            int n = dup2.jpp().ordinal();
            int n2 = n == 0 ? 3 : 1;
            for (int i = 0; i < n2; ++i) {
                duo duo2 = new duo(this.zko.size(), n, dup2);
                this.zko.add(duo2);
                duo2.afy(d);
            }
        }
    }

    private void aaa(duo duo2, double d) {
        if (!duo2.joy().isEnabled()) {
            return;
        }
        if (d >= duo2.joz()) {
            if (!duo2.joy().jql()) {
                return;
            }
            duu duu2 = duo2.joy().jqm();
            if (duu2 == null) {
                return;
            }
            duo2.aaa(duu2);
            duo2.ceg(duo2.joy().jqf());
            duo2.cef(1);
            nhv.aav(0, "SFWorldEventManager", "World event FINDING_POSITION: " + duo2.joy().jpp().getDisplayName() + " " + duu2.getDisplayName() + " loot=" + duo2.jpb() + " (range " + duo2.joy().jpq() + "-" + duo2.joy().jpr() + ") event[" + duo2.jow() + "] at time " + d);
        }
    }

    private void aab(duo duo2, double d) {
        if (this.zkq >= 0) {
            if (d > this.zks + 10.0) {
                this.zkq = -1;
                this.zkr = null;
            }
            return;
        }
        if (d < this.zlb + 5.0) {
            return;
        }
        this.zlb = d;
        this.aaa(duo2);
    }

    private void aac(duo duo2, double d) {
        if (duo2.jph() == null) {
            return;
        }
        if (d >= duo2.jpd()) {
            dut.bdl(duo2.jph());
            duo2.agc(d + duo2.joy().jpw());
            duo2.cef(4);
            duo2.abf(System.currentTimeMillis());
            this.aai(duo2);
            nhv.aav(0, "SFWorldEventManager", "World event LIVE: " + duo2.joy().jpp().getDisplayName() + " " + duo2.jpa().getDisplayName() + " at " + String.valueOf(duo2.cvt()) + " harvestCount=" + duo2.jpb() + " GUID=" + String.valueOf(duo2.jph()));
        }
    }

    private void aad(duo duo2, double d) {
        if (d > this.zkz + 30.0) {
            nhv.aav(5, "SFWorldEventManager", "World event SPAWN TIMEOUT: event[" + duo2.jow() + "] create response not received after 30.0s, rescheduling");
            this.zkt = -1;
            if (duo2.jpj() != null && duo2.jpn() <= 0L) {
                duo2.abh(System.currentTimeMillis());
                duo2.arz("spawn_failed");
                this.aai(duo2);
            }
            duo2.afx(d);
        }
    }

    private void aae(duo duo2, double d) {
        if (d >= duo2.jpe()) {
            nhv.aav(0, "SFWorldEventManager", "World event EXPIRED: " + duo2.joy().jpp().getDisplayName() + " event[" + duo2.jow() + "] at time " + d);
            this.aac(duo2);
            this.aah(duo2);
            this.aag(duo2);
            duo2.cef(6);
        }
    }

    private void aaa(duo duo2) {
        dup dup2 = duo2.joy();
        duu duu2 = duo2.jpa();
        float f = dup2.jpy();
        float f2 = dup2.jpz();
        float f3 = dup2.jqa();
        float f4 = dup2.jqb();
        if (duu2 != null && duu2.jqr()) {
            f = duu2.jpy();
            f2 = duu2.jpz();
            f3 = duu2.jqa();
            f4 = duu2.jqb();
        }
        float f5 = nhd.lerp(f, f2, (float)Math.random());
        float f6 = nhd.lerp(f3, f4, (float)Math.random());
        SFVector3 sFVector3 = new SFVector3(f5, 1000.0f, f6);
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(zku);
        mhp2.setLength(3000.0f);
        this.MessageDelegator.aaa(mhp2);
        this.zkr = mhp2;
        this.zkq = duo2.jow();
        this.zks = this.MessageDelegator.fcs().TotalTime;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        if (this.zkq < 0 || this.zkq >= this.zko.size()) {
            return;
        }
        duo duo2 = (duo)this.zko.get(this.zkq);
        String string = duo2.joy().jpp().getDisplayName();
        this.zkr = null;
        this.zkq = -1;
        if (mrn2.ResourceTypes == null || mrn2.ResourceTypes.length <= 0) {
            return;
        }
        if (mrn2.aghs == null) {
            return;
        }
        int n = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk) continue;
            n = i;
            break;
        }
        if (n < 0) {
            return;
        }
        if (mrn2.bldl != null && mrn2.bldl.length == mrn2.ResourceTypes.length) {
            float f = mrn2.bldl[n];
            for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
                if (mrn2.ResourceTypes[i] != SFResourceConstants.vbm || !(mrn2.bldl[i] < f)) continue;
                return;
            }
        }
        SFVector3 sFVector3 = mrn2.aghs[n];
        dup dup2 = duo2.joy();
        duu duu2 = duo2.jpa();
        int n2 = dup2.jqc();
        float f = dup2.jqd();
        float f2 = dup2.jqe();
        if (duu2 != null && duu2.jqr()) {
            n2 = duu2.jqc();
            f = duu2.jqd();
            f2 = duu2.jqe();
        }
        if (mrn2.bncw == null || n >= mrn2.bncw.length) {
            nhv.aav(0, "SFWorldEventManager", "handleLineContainmentResponse() " + string + " no surface angle data, rejecting position");
            return;
        }
        float f3 = mrn2.bncw[n];
        if (f3 > (float)n2) {
            return;
        }
        if (sFVector3.y < f || sFVector3.y > f2) {
            return;
        }
        String string2 = this.agc(sFVector3);
        if (string2 != null) {
            return;
        }
        nhv.aav(0, "SFWorldEventManager", "handleLineContainmentResponse() " + string + " ACCEPTED pos=(" + (int)sFVector3.x + "," + (int)sFVector3.y + "," + (int)sFVector3.z + ") angle=" + f3 + " (max=" + n2 + ") elev=" + (int)sFVector3.y + " [" + (int)f + "-" + (int)f2 + "]");
        duo2.aea(sFVector3);
        double d = dup2.jqh();
        double d2 = d / 60.0;
        int n3 = Math.max(1, (int)Math.round(d2));
        d2 = this.MessageDelegator.fcs().TotalTime;
        duo2.agb(d2 + d);
        duo2.ceh(n3);
        String string3 = this.agb(sFVector3);
        duo2.arx(string3);
        this.aab(duo2);
        long l = System.currentTimeMillis();
        long l2 = l + (long)(d * 1000.0) + (long)(dup2.jpw() * 1000.0);
        duo2.ary(l + "-" + duo2.jow());
        duo2.abe(l);
        duo2.abg(l2);
        duo2.abf(0L);
        duo2.abh(0L);
        duo2.arz(null);
        this.aai(duo2);
        nhv.aav(0, "SFWorldEventManager", "World event announced: " + dup2.jpp().getDisplayName() + " " + duo2.jpa().getDisplayName() + " at " + String.valueOf(sFVector3) + " (live in " + n3 + " min)");
        this.aae(duo2);
    }

    private void aab(duo duo2) {
        if (duo2.joy() == null || duo2.joy().jpp() == null || duo2.jpa() == null) {
            return;
        }
        String string = duo2.joy().jpp().getDisplayName();
        String string2 = string != null && !string.isEmpty() ? string.substring(0, 1).toUpperCase() + string.substring(1) : string;
        String string3 = duo2.jpa().getDisplayName();
        int n = duo2.jpg();
        String string4 = duo2.jpf();
        String string5 = "A " + string2 + " " + string3 + " will be ready for harvest in " + n + " minutes " + string4 + ".";
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_WORLD_EVENT_ANNOUNCEMENT);
        etw2.agbe = new nlg[]{new nmc(string5)};
        this.MessageDelegator.abd(etw2);
    }

    private void aac(duo duo2) {
        this.aaa(duo2, "has expired");
    }

    private void aad(duo duo2) {
        this.aaa(duo2, "has been harvested");
    }

    private void aaa(duo duo2, String string) {
        if (duo2.joy() == null || duo2.joy().jpp() == null || duo2.jpa() == null) {
            return;
        }
        String string2 = duo2.joy().jpp().getDisplayName();
        String string3 = string2 != null && !string2.isEmpty() ? string2.substring(0, 1).toUpperCase() + string2.substring(1) : string2;
        String string4 = duo2.jpa().getDisplayName();
        String string5 = duo2.jpf();
        String string6 = "A " + string3 + " " + string4 + " " + string5 + " " + string + ".";
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_WORLD_EVENT_ANNOUNCEMENT);
        etw2.agbe = new nlg[]{new nmc(string6)};
        this.MessageDelegator.abd(etw2);
    }

    private String agb(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return "in the wilderness";
        }
        String string = SFDarkfallConfig.ajk(sFVector3);
        if (string == null) {
            string = "the wilderness";
        }
        String string2 = dus.aga(sFVector3);
        return "in the tile of " + string + ", to the " + string2;
    }

    private void aae(duo duo2) {
        SFGUID sFGUID;
        boolean bl;
        if (duo2.jpa() == null || duo2.cvt() == null) {
            return;
        }
        boolean bl2 = bl = SFDarkfallConfig.sah() || this.zkn.ifd().isEmpty();
        if (bl) {
            sFGUID = net.bpaz;
        } else {
            int n = this.zkn.bsb();
            duo2.cei(n);
            sFGUID = net.acu(net.bpaz, n);
        }
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), sFGUID);
        fpa2.blt(duo2.jow());
        fpa2.col(duo2.jpa().jqo());
        SFVector3 sFVector3 = duo2.cvt();
        float f = duo2.jpa().jqs();
        if (f != 0.0f) {
            sFVector3 = new SFVector3(sFVector3.x, sFVector3.y + f, sFVector3.z);
        }
        fpa2.aha(sFVector3);
        float f2 = (float)(Math.PI * Math.random());
        fpa2.abw(new nir(new SFVector3(0.0f, f2, 0.0f)));
        fpa2.ars(1.0f);
        fpa2.aww(true);
        fpa2.bhj(null);
        this.MessageDelegator.abd(fpa2);
        this.zkt = duo2.jow();
        this.zkz = this.MessageDelegator.fcs().TotalTime;
        duo2.cef(3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aad((fpb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aad(fpb fpb2) {
        qab qab2 = (qab)this.ccox.remove(fpb2.hqo());
        if (qab2 != null) {
            this.aaa(qab2, fpb2);
            return;
        }
        int n = fpb2.hqo();
        this.zkt = -1;
        if (n < 0 || n >= this.zko.size()) {
            return;
        }
        duo duo2 = (duo)this.zko.get(n);
        if (duo2.joy() == null || duo2.jpa() == null) {
            return;
        }
        SFGUID sFGUID = fpb2.lcj();
        duo2.bdf(sFGUID);
        this.zkp.put(sFGUID, duo2);
        zlc.put(dut.bdh(sFGUID), duo2.jpb());
        dut.bdk(sFGUID);
        duo2.cef(2);
        nhv.aav(0, "SFWorldEventManager", "World event SPAWNED (locked): " + duo2.joy().jpp().getDisplayName() + " " + duo2.jpa().getDisplayName() + " at " + String.valueOf(duo2.cvt()) + " GUID=" + String.valueOf(sFGUID));
    }

    private void aaf(duo duo2) {
        SFGUID sFGUID = this.MessageDelegator.kbu();
        duo2.bdg(sFGUID);
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = duo2.cvt();
        gwk2.Duration = duo2.joy().jpw() / 1.0;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 0;
        gwk2.pjv = sFGUID;
        gwk2.DisplayName = duo2.jpa().getDisplayName();
        String string = duo2.jpa().getDisplayName().toLowerCase();
        gwk2.ResourceType = string.contains("mine") ? SFResourceConstants.upf : SFResourceConstants.upe;
        this.MessageDelegator.abd(gwk2);
    }

    private void aag(duo duo2) {
        if (duo2.fzv() == null) {
            return;
        }
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = duo2.cvt();
        gwk2.Duration = 0.0;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 1;
        gwk2.pjv = duo2.fzv();
        this.MessageDelegator.abd(gwk2);
        duo2.bdg(null);
    }

    public void ceo(int n) {
        if (this.zko == null || this.zko.isEmpty()) {
            return;
        }
        if (n >= 0) {
            duo duo2;
            int n2;
            ArrayList arrayList = ner.rzj();
            for (n2 = 0; n2 < this.zko.size(); ++n2) {
                duo2 = (duo)this.zko.get(n2);
                if (duo2.jox() != n || duo2.hcv() != 0 && duo2.hcv() != 5 && duo2.hcv() != 6) continue;
                arrayList.add(n2);
            }
            if (!arrayList.isEmpty()) {
                n2 = (Integer)arrayList.get((int)(Math.random() * (double)arrayList.size()));
                duo2 = (duo)this.zko.get(n2);
                duo2.afz(0.0);
                duo2.cef(0);
            }
            return;
        }
        if (n == -1) {
            duo duo3;
            int n3;
            ArrayList arrayList = ner.rzj();
            for (n3 = 0; n3 < this.zko.size(); ++n3) {
                duo3 = (duo)this.zko.get(n3);
                if (duo3.hcv() != 0 && duo3.hcv() != 5 && duo3.hcv() != 6) continue;
                arrayList.add(n3);
            }
            if (!arrayList.isEmpty()) {
                n3 = (Integer)arrayList.get((int)(Math.random() * (double)arrayList.size()));
                duo3 = (duo)this.zko.get(n3);
                duo3.afz(0.0);
                duo3.cef(0);
            }
        }
    }

    public boolean acy(int n, boolean bl) {
        if (this.zko == null) {
            return false;
        }
        boolean bl2 = false;
        double d = this.MessageDelegator.fcs().TotalTime;
        for (duo duo2 : this.zko) {
            if (duo2.jox() != n) continue;
            bl2 = true;
            if (duo2.joy() != null) {
                duo2.joy().setEnabled(bl);
            }
            if (!bl || duo2.hcv() != 0) continue;
            duo2.afx(d);
        }
        if (bl2) {
            nhv.aav(0, "SFWorldEventManager", "setTierEnabled() tier " + n + " -> " + (bl ? "ENABLED" : "DISABLED"));
        } else {
            nhv.aav(0, "SFWorldEventManager", "setTierEnabled() no events found for tier " + n);
        }
        return bl2;
    }

    public boolean bdo(SFGUID sFGUID) {
        boolean bl = this.zkp.containsKey(sFGUID);
        if (!bl && !this.zkp.isEmpty()) {
            nhv.aav(0, "SFWorldEventManager", "isWorldEventLoot() GUID miss: looking for " + String.valueOf(sFGUID) + ", map has " + String.valueOf(this.zkp.keySet()));
        }
        return bl;
    }

    private ddr[] aaa(duu duu2, int n) {
        if (duu2.jqw()) {
            ddr[] ddrArray = new ddr[2];
            ddrArray[0] = new ddr();
            ddrArray[0].ResourceType = duu2.jqp();
            ddrArray[0].gjm = n;
            ddrArray[1] = new ddr();
            ddrArray[1].ResourceType = duu2.jqt();
            ddrArray[1].gjm = duu2.jqx();
            return ddrArray;
        }
        ddr[] ddrArray = new ddr[]{new ddr()};
        ddrArray[0].ResourceType = duu2.jqp();
        ddrArray[0].gjm = n;
        return ddrArray;
    }

    public ddr[] bdp(SFGUID sFGUID) {
        duo duo2 = (duo)this.zkp.remove(sFGUID);
        if (duo2 == null) {
            return null;
        }
        if (duo2.jpa() == null) {
            return null;
        }
        ddr[] ddrArray = this.aaa(duo2.jpa(), duo2.jpb());
        String string = duo2.joy().jpp().getDisplayName();
        String string2 = duo2.jpa().getDisplayName();
        this.aad(duo2);
        this.aah(duo2);
        this.aag(duo2);
        duo2.cef(5);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("World event COMPLETED: ").append(string).append(" ").append(string2).append(" (gave");
        for (int i = 0; i < ddrArray.length; ++i) {
            stringBuilder.append(" ").append(ddrArray[i].gjm).append("x type ").append(ddrArray[i].ResourceType);
        }
        stringBuilder.append("). Event index ").append(duo2.jow());
        nhv.aav(0, "SFWorldEventManager", stringBuilder.toString());
        return ddrArray;
    }

    public ddr[] aay(int n, SFGUID sFGUID) {
        Object object;
        Object object2 = null;
        if (sFGUID != null) {
            for (Object object3 : this.zko) {
                if (((duo)object3).hcv() != 4 || ((duo)object3).jph() == null || !((duo)object3).jph().equals(sFGUID)) continue;
                object2 = object3;
                nhv.aav(0, "SFWorldEventManager", "openWorldEventLootByResourceType() matched by direct GUID comparison: " + String.valueOf(sFGUID));
                break;
            }
        }
        if (object2 == null) {
            for (Object object3 : this.zko) {
                if (((duo)object3).hcv() != 4 || ((duo)object3).jpa() == null || ((duo)object3).jpa().jqo() != n) continue;
                object2 = object3;
                nhv.aav(0, "SFWorldEventManager", "openWorldEventLootByResourceType() matched by resourceType: " + ((duo)object3).joy().jpp().getDisplayName() + " event[" + ((duo)object3).jow() + "]");
                break;
            }
        }
        if (object2 != null) {
            Object object3;
            object = this.aaa(((duo)object2).jpa(), ((duo)object2).jpb());
            object3 = ((duo)object2).joy().jpp().getDisplayName();
            String string = ((duo)object2).jpa().getDisplayName();
            this.aad((duo)object2);
            this.aah((duo)object2);
            this.aag((duo)object2);
            ((duo)object2).cef(5);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("World event COMPLETED (fallback): ").append((String)object3).append(" ").append(string).append(" (gave");
            for (int i = 0; i < ((ddr[])object).length; ++i) {
                stringBuilder.append(" ").append(object[i].gjm).append("x type ").append(object[i].ResourceType);
            }
            stringBuilder.append("). Event index ").append(((duo)object2).jow());
            nhv.aav(0, "SFWorldEventManager", stringBuilder.toString());
            return object;
        }
        object = SFGamelogicInfo.sdr();
        if (object != null) {
            for (int i = object.size() - 1; i >= 0; --i) {
                dup dup2 = (dup)object.get(i);
                for (duu duu2 : dup2.jpx()) {
                    if (duu2.jqo() != n) continue;
                    ddr[] ddrArray = this.aaa(duu2, dup2.jqf());
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("World event loot (config fallback, tier=").append(dup2.jpp().getDisplayName()).append("): ").append(duu2.getDisplayName()).append(" gave");
                    for (int j = 0; j < ddrArray.length; ++j) {
                        stringBuilder.append(" ").append(ddrArray[j].gjm).append("x type ").append(ddrArray[j].ResourceType);
                    }
                    nhv.aav(0, "SFWorldEventManager", stringBuilder.toString());
                    return ddrArray;
                }
            }
        }
        nhv.aav(0, "SFWorldEventManager", "openWorldEventLootByResourceType() no match found for resourceType=" + n + " chestGUID=" + String.valueOf(sFGUID));
        return null;
    }

    private void aah(duo duo2) {
        if (duo2.jph() == null) {
            return;
        }
        SFGUID sFGUID = SFDarkfallConfig.sah() ? net.bpaz : net.acu(net.bpaz, duo2.jpi());
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), sFGUID);
        fpe2.awx(false);
        fpe2.bhl(duo2.jph());
        this.MessageDelegator.abd(fpe2);
        dut.bdl(duo2.jph());
        dut.bdj(duo2.jph());
        this.zkp.remove(duo2.jph());
        duo2.bdf(null);
    }

    public void aaa(qam qam2) {
        SFGUID sFGUID;
        boolean bl;
        if (qam2.Position == null || qam2.zli <= 0 || qam2.gjm < 1) {
            nhv.aav(5, "SFWorldEventManager", "spawnVaultLoot() Invalid request for vault '" + qam2.ccoz + "': pos=" + String.valueOf(qam2.Position) + " spawnType=" + qam2.zli + " qty=" + qam2.gjm);
            return;
        }
        qab qab2 = new qab();
        qab2.ccoz = qam2.ccoz;
        qab2.zli = qam2.zli;
        qab2.zlj = qam2.zlj;
        qab2.gjm = qam2.gjm;
        qab2.ccpa = qam2.ccpa;
        qab2.ccpb = qam2.ccpb;
        qab2.Position = qam2.Position;
        qab2.ccpc = qam2.aej();
        boolean bl2 = bl = SFDarkfallConfig.sah() || this.zkn.ifd().isEmpty();
        if (bl) {
            sFGUID = net.bpaz;
        } else {
            qab2.vly = this.zkn.bsb();
            sFGUID = net.acu(net.bpaz, qab2.vly);
        }
        int n = this.ccow++;
        this.ccox.put(n, qab2);
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), sFGUID);
        fpa2.blt(n);
        fpa2.col(qab2.zli);
        fpa2.aha(qab2.Position);
        fpa2.abw(new nir(new SFVector3(0.0f, (float)(Math.PI * Math.random()), 0.0f)));
        fpa2.ars(1.0f);
        fpa2.aww(true);
        fpa2.bhj(null);
        this.MessageDelegator.abd(fpa2);
        nhv.aav(0, "SFWorldEventManager", "spawnVaultLoot() Vault '" + qab2.ccoz + "': requested " + qab2.gjm + "x pile (spawnType=" + qab2.zli + ") at " + String.valueOf(qab2.Position) + " tag=" + n);
    }

    private void aaa(qab qab2, fpb fpb2) {
        SFGUID sFGUID = fpb2.lcj();
        if (sFGUID == null) {
            nhv.aav(5, "SFWorldEventManager", "handleVaultLootSpawned() Null GPO GUID for vault '" + qab2.ccoz + "'");
            return;
        }
        qab2.eer = sFGUID;
        this.ccoy.put(sFGUID, qab2);
        zlc.put(dut.bdh(sFGUID), qab2.gjm);
        nhv.aav(0, "SFWorldEventManager", "handleVaultLootSpawned() Vault '" + qab2.ccoz + "' pile LIVE: " + qab2.gjm + "x at " + String.valueOf(qab2.Position) + " GUID=" + String.valueOf(sFGUID));
    }

    private boolean box(SFGUID sFGUID) {
        if (this.ccoy.isEmpty()) {
            return false;
        }
        int n = sFGUID.getObjectSpaceGUID();
        int n2 = sFGUID.getObjectGUID();
        for (qab qab2 : this.ccoy.values()) {
            if (qab2.eer == null || qab2.eer.getObjectSpaceGUID() != n || Math.abs(qab2.eer.getObjectGUID() - n2) > 3) continue;
            nhv.aav(0, "SFWorldEventManager", "checkVaultLootDepleted() Vault '" + qab2.ccoz + "' pile fully harvested");
            dut.bdj(qab2.eer);
            this.ccoy.remove(qab2.eer);
            this.aab(qab2);
            return true;
        }
        return false;
    }

    public boolean boy(SFGUID sFGUID) {
        return sFGUID != null && this.ccoy.containsKey(sFGUID);
    }

    public ddr[] boz(SFGUID sFGUID) {
        ddr ddr2;
        qab qab2 = (qab)this.ccoy.remove(sFGUID);
        if (qab2 == null) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        if (qab2.zlj > 0 && qab2.gjm > 0) {
            ddr2 = new ddr();
            ddr2.ResourceType = qab2.zlj;
            ddr2.gjm = qab2.gjm;
            arrayList.add(ddr2);
        }
        if (qab2.ccpa > 0 && qab2.ccpb > 0) {
            ddr2 = new ddr();
            ddr2.ResourceType = qab2.ccpa;
            ddr2.gjm = qab2.ccpb;
            arrayList.add(ddr2);
        }
        ddr2 = arrayList.isEmpty() ? null : arrayList.toArray(new ddr[arrayList.size()]);
        this.aaa(qab2);
        this.aab(qab2);
        nhv.aav(0, "SFWorldEventManager", "openVaultLoot() Vault '" + qab2.ccoz + "' pile opened for " + qab2.gjm + "x type " + qab2.zlj + (String)(qab2.ccpa > 0 ? " + " + qab2.ccpb + "x type " + qab2.ccpa : ""));
        return ddr2;
    }

    private void aaa(qab qab2) {
        if (qab2.eer == null) {
            return;
        }
        SFGUID sFGUID = SFDarkfallConfig.sah() ? net.bpaz : net.acu(net.bpaz, qab2.vly);
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), sFGUID);
        fpe2.awx(false);
        fpe2.bhl(qab2.eer);
        this.MessageDelegator.abd(fpe2);
        dut.bdj(qab2.eer);
        qab2.eer = null;
    }

    private void aab(qab qab2) {
        if (qab2.ccpc == null) {
            nhv.aav(5, "SFWorldEventManager", "notifyVaultLootDepleted() Vault '" + qab2.ccoz + "': no requester GUID stored -- cannot notify the vault manager (vault will fallback-reset)");
            return;
        }
        qan qan2 = (qan)this.MessageDelegator.aap(6171, this.getGUID(), qab2.ccpc);
        qan2.ccrn = "lootdepleted";
        qan2.ccoz = qab2.ccoz;
        this.MessageDelegator.abc(qan2);
    }

    public void cep(int n) {
        if (this.zko == null || this.zko.isEmpty()) {
            this.aar(n, "[WE] No world events initialized.");
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        this.aar(n, "[WE] === World Event Status (time=" + (int)d + ") ===");
        for (int i = 0; i < this.zko.size(); ++i) {
            duo duo2 = (duo)this.zko.get(i);
            String string = duo2.hcv() >= 0 && duo2.hcv() < zlf.length ? zlf[duo2.hcv()] : "UNKNOWN";
            String string2 = duo2.joy() != null && duo2.joy().jpp() != null ? duo2.joy().jpp().getDisplayName() : "?";
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[WE] #").append(i).append(" ").append(string2).append(" | ").append(string);
            switch (duo2.hcv()) {
                case 0: {
                    int n2 = (int)(duo2.joz() - d);
                    stringBuilder.append(" | triggers in ").append(n2).append("s");
                    break;
                }
                case 1: {
                    if (duo2.jpa() == null) break;
                    stringBuilder.append(" | seeking pos for ").append(duo2.jpa().getDisplayName());
                    break;
                }
                case 2: {
                    if (duo2.jpa() != null) {
                        stringBuilder.append(" | ").append(duo2.jpa().getDisplayName());
                    }
                    if (duo2.cvt() != null) {
                        this.aaa(stringBuilder, duo2.cvt());
                    }
                    if (duo2.jpf() != null) {
                        stringBuilder.append(" ").append(duo2.jpf());
                    }
                    int n3 = (int)(duo2.jpd() - d);
                    stringBuilder.append(" | spawns in ").append(n3).append("s");
                    break;
                }
                case 3: {
                    if (duo2.jpa() != null) {
                        stringBuilder.append(" | ").append(duo2.jpa().getDisplayName());
                    }
                    if (duo2.cvt() != null) {
                        this.aaa(stringBuilder, duo2.cvt());
                    }
                    stringBuilder.append(" | waiting for create response");
                    break;
                }
                case 4: {
                    if (duo2.jpa() != null) {
                        stringBuilder.append(" | ").append(duo2.jpa().getDisplayName());
                    }
                    if (duo2.cvt() != null) {
                        this.aaa(stringBuilder, duo2.cvt());
                    }
                    if (duo2.jpf() != null) {
                        stringBuilder.append(" ").append(duo2.jpf());
                    }
                    int n4 = (int)(duo2.jpe() - d);
                    stringBuilder.append(" | expires in ").append(n4).append("s");
                    break;
                }
                case 5: 
                case 6: {
                    stringBuilder.append(" | about to reschedule");
                }
            }
            this.aar(n, stringBuilder.toString());
        }
        this.aar(n, "[WE] === End ===");
    }

    private void aaa(StringBuilder stringBuilder, SFVector3 sFVector3) {
        stringBuilder.append(" @ [").append((int)sFVector3.x).append(", ").append((int)sFVector3.y).append(", ").append((int)sFVector3.z).append("]");
    }

    private void aar(int n, String string) {
        SFGUID sFGUID = net.acu(net.bpdb, n);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private String agc(SFVector3 sFVector3) {
        Map map2 = SFGamelogicInfo.seb();
        if (map2 == null) {
            return null;
        }
        for (bml bml2 : map2.values()) {
            float f;
            float f2;
            float f3;
            float f4;
            SFVector3 sFVector32 = bml2.dxc();
            if (sFVector32 == null || !((f4 = (f3 = sFVector3.x - sFVector32.x) * f3 + (f2 = sFVector3.z - sFVector32.z) * f2) < (f = bml2.dxb() + 200.0f) * f)) continue;
            return bml2.dxa();
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aai(duo duo2) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        if (duo2 == null) {
            return;
        }
        if (duo2.jpj() == null) {
            return;
        }
        if (duo2.joy() == null) {
            return;
        }
        if (duo2.joy().jpp() == null) {
            return;
        }
        if (duo2.jpa() == null) {
            return;
        }
        String string6 = duo2.jpj();
        String string7 = duo2.joy().jpp().getDisplayName();
        int n = duo2.jpa().jqo();
        String string8 = SFGamelogicInfo.sby().dww(n);
        String string9 = duo2.jpa().getDisplayName();
        String string10 = duo2.jpa().erb();
        SFVector3 sFVector3 = duo2.cvt();
        String string11 = duo2.jpf();
        int n2 = duo2.jpb();
        if (string8 == null || string9 == null || sFVector3 == null) {
            return;
        }
        Object object = zlh;
        synchronized (object) {
            string5 = zlh.format(new Date(duo2.jpk()));
            string4 = zlh.format(new Date(System.currentTimeMillis()));
            string3 = duo2.jpl() <= 0L ? "NULL" : "'" + zlh.format(new Date(duo2.jpl())) + "'";
            string2 = duo2.jpm() <= 0L ? "NULL" : "'" + zlh.format(new Date(duo2.jpm())) + "'";
            string = duo2.jpn() <= 0L ? "NULL" : "'" + zlh.format(new Date(duo2.jpn())) + "'";
        }
        object = duo2.jpo();
        String string12 = object == null ? "NULL" : "'" + ((String)object).replace("'", "''") + "'";
        String string13 = string6.replace("'", "''");
        String string14 = string8.replace("'", "''");
        String string15 = string9.replace("'", "''");
        String string16 = string10 == null ? "NULL" : "'" + string10.replace("'", "''") + "'";
        String string17 = string11 == null ? "NULL" : "'" + string11.replace("'", "''") + "'";
        String string18 = "INSERT INTO world_events (event_key, tier, resource_type, display_name, area_name, position_x, position_y, position_z, location_desc, loot_quantity, announced_at, live_at, expires_at, ended_at, end_reason, updated_at) VALUES ('" + string13 + "', '" + string7 + "', '" + string14 + "', '" + string15 + "', " + string16 + ", " + sFVector3.x + ", " + sFVector3.y + ", " + sFVector3.z + ", " + string17 + ", " + n2 + ", '" + string5 + "', " + string3 + ", " + string2 + ", " + string + ", " + string12 + ", '" + string4 + "') ON DUPLICATE KEY UPDATE tier = VALUES(tier), resource_type = VALUES(resource_type), display_name = VALUES(display_name), area_name = VALUES(area_name), position_x = VALUES(position_x), position_y = VALUES(position_y), position_z = VALUES(position_z), location_desc = VALUES(location_desc), loot_quantity = VALUES(loot_quantity), live_at = VALUES(live_at), expires_at = VALUES(expires_at), ended_at = VALUES(ended_at), end_reason = VALUES(end_reason), updated_at = VALUES(updated_at)";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string18);
        this.MessageDelegator.aab(mam2);
    }

    static {
        zlf = new String[]{"IDLE", "FINDING_POS", "ANNOUNCED", "SPAWNING", "LIVE", "COMPLETED", "EXPIRED"};
        zlh = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        zlh.setTimeZone(TimeZone.getTimeZone("UTC"));
    }
}

