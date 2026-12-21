// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cgq
extends cgf
implements cgj {
    public static final int oyg = 0;
    public static final int oyh = 1;
    public static final int oyi = 2;
    public static final int oyj = 3;
    private Map oyk = ner.rzk();
    private cgp oyl = null;
    private Map oym = ner.rzk();
    private Map oyn = ner.rzk();
    private Set oyo = ner.rzl();
    private Set oyp = ner.rzl();
    private Set oyq = ner.rzl();
    private final SFGUID[] oyr = new SFGUID[6];
    private final SFVector3[] oys = new SFVector3[6];
    private final boolean[] oyt = new boolean[6];
    private final SFGUID[] oyu = new SFGUID[6];
    private final SFGUID[] oyv = new SFGUID[6];
    private final String[] cnls = new String[6];
    private Set oyw = ner.rzl();
    private Set oyx = ner.rzl();
    private double oyy = 0.1;
    private double cbd = Double.MIN_VALUE;
    private static final boolean oyz = false;
    private boolean oza = true;
    private npu aoxf = null;
    private final ndk cfvh = new hwj(this);

    boolean mqh() {
        if (!SFDarkfallConfig.bpii) {
            return true;
        }
        npu npu2 = SFGuiManagerDarkfall.aoff.mkz().anvb.whj();
        if (this.aoxf != npu2) {
            if (this.aoxf != null) {
                this.aoxf.sqw().aaa(false, this.cfvh);
            }
            npu2.sqw().aaa(true, this.cfvh);
            this.aoxf = npu2;
        }
        return npu2.sse();
    }

    public void bvo(boolean bl) {
        this.oza = bl;
        this.oym = this.aaa(this.oym, bl, false);
        this.oyn = this.aaa(this.oyn, bl, true);
    }

    private Map aaa(Map map2, boolean bl, boolean bl2) {
        if (map2 == null || map2.isEmpty()) {
            return map2;
        }
        Map map3 = ner.rzk();
        for (Map.Entry entry : map2.entrySet()) {
            if (!bl) {
                this.auh((SFGUID)entry.getValue());
                map3.put((cuv)entry.getKey(), null);
                continue;
            }
            if (entry.getValue() != null) {
                map3.put((cuv)entry.getKey(), (SFGUID)entry.getValue());
                continue;
            }
            map3.put((cuv)entry.getKey(), bl2 ? this.aad((cuv)entry.getKey()) : this.aac((cuv)entry.getKey()));
        }
        return map3;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13901: {
                this.aaa((ezk)sFMessageBase);
                break;
            }
            case 13906: {
                this.aaa((ezl)sFMessageBase);
                break;
            }
            case 13964: {
                this.aaa((fdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fdk fdk2) {
        int n = this.bdi(fdk2.agtk);
        if (!fdk2.agtj) {
            if (n >= 1) {
                this.oys[n] = null;
                this.cnls[n] = null;
                this.bdm(n);
                if (SFDarkfallConfig.bpii) {
                    this.bdo(n);
                }
            } else {
                this.fvm();
            }
            return;
        }
        if (n < 1 || fdk2.gta == null) {
            return;
        }
        this.oys[n] = new SFVector3(fdk2.gta);
        this.cnls[n] = fdk2.ceaa;
        this.bdm(n);
        this.bdj(n);
        if (SFDarkfallConfig.bpii) {
            this.bdn(n);
        }
    }

    private void aaa(ezk ezk2) {
    }

    private void aaa(ezl ezl2) {
        block11: {
            block13: {
                block12: {
                    block10: {
                        if (ezl2.afnn == 5) {
                            for (Map.Entry entry : this.oyn.entrySet()) {
                                if (entry.getValue() == null) continue;
                                this.auh((SFGUID)entry.getValue());
                            }
                            this.oyn.clear();
                            this.oyp.clear();
                            this.oyx.clear();
                            this.oyw.clear();
                            return;
                        }
                        if (ezl2.aghv == null) {
                            return;
                        }
                        if (ezl2.aghv.length == 0) {
                            return;
                        }
                        if (ezl2.afnn != 3) break block10;
                        for (int i = 0; i < ezl2.aghv.length; ++i) {
                            this.oyx.add(ezl2.aghv[i]);
                        }
                        break block11;
                    }
                    if (ezl2.afnn != 4) break block12;
                    for (int i = 0; i < ezl2.aghv.length; ++i) {
                        String string = ezl2.aghv[i];
                        this.oyx.remove(string);
                        cgp cgp2 = (cgp)this.oyk.get(string);
                        if (cgp2 == null) continue;
                        for (cuv cuv2 : cgp2.oyf) {
                            SFGUID sFGUID = (SFGUID)this.oyn.remove(cuv2);
                            if (sFGUID != null) {
                                this.auh(sFGUID);
                            }
                            this.oyp.remove(cuv2);
                        }
                    }
                    break block11;
                }
                if (ezl2.afnn != 1) break block13;
                for (int i = 0; i < ezl2.aghv.length; ++i) {
                    this.oyw.add(ezl2.aghv[i]);
                }
                break block11;
            }
            if (ezl2.afnn != 2) break block11;
            for (int i = 0; i < ezl2.aghv.length; ++i) {
                this.oyw.remove(ezl2.aghv[i]);
            }
        }
    }

    public int amj(String string) {
        if (string == null) {
            return 0;
        }
        if (this.oyw.contains(string)) {
            return 1;
        }
        if (this.oyx.contains(string)) {
            return 2;
        }
        if (this.oyl != null && string.equals(this.oyl.fjk)) {
            return 3;
        }
        return 0;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        cuv cuv22;
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        for (int i = 1; i <= 5; ++i) {
            if (this.oys[i] == null) continue;
            if (!this.oyt[i]) {
                this.bdn(i);
            }
            if (this.oyu[i] != null) continue;
            this.bdj(i);
        }
        if (this.cbd < this.MessageDelegator.fcs().TotalTime) {
            this.cbd = this.MessageDelegator.fcs().TotalTime + this.oyy;
            if (!this.oyq.isEmpty()) {
                for (cuv cuv22 : this.oyq) {
                    if (cuv22 == null || cuv22.gdz() == null) continue;
                    this.aag(cuv22.getGUID(), cuv22.gdz().gav());
                }
            }
        }
        if (!this.oyo.isEmpty()) {
            Iterator iterator = this.oyo.iterator();
            while (iterator.hasNext()) {
                cuv22 = (cuv)iterator.next();
                if (cuv22.isCleanedUp()) {
                    iterator.remove();
                    continue;
                }
                if (cuv22.gdz() == null || !cuv22.gdz().gas() || cuv22.gdz().gau() == null || cuv22.gdz().gaw() == null) continue;
                iterator.remove();
                assert (!this.oym.containsKey(cuv22));
                SFGUID sFGUID = this.aac(cuv22);
                this.oym.put(cuv22, sFGUID);
                if (!this.oyq.add(cuv22)) continue;
                this.aaf(cuv22.getGUID(), cuv22.gdz().gav());
            }
        }
        if (!this.oyp.isEmpty()) {
            Iterator iterator = this.oyp.iterator();
            while (iterator.hasNext()) {
                cuv22 = (cuv)iterator.next();
                if (cuv22.isCleanedUp()) {
                    iterator.remove();
                    continue;
                }
                boolean bl = cuv22.gdz() != null && cuv22.gdz().gas() && cuv22.gdz().gau() != null && cuv22.gdz().gaw() != null;
                if (!bl) continue;
                iterator.remove();
                if (this.oyn.containsKey(cuv22)) continue;
                SFGUID sFGUID = this.aad(cuv22);
                this.oyn.put(cuv22, sFGUID);
            }
        }
    }

    public void aaa(String string, cuv cuv2) {
        assert (string != null);
        assert (cuv2 != null);
        cgp cgp2 = (cgp)this.oyk.get(string);
        if (cgp2 == null) {
            cgp2 = new cgp();
            cgp2.fjk = string;
            this.oyk.put(string, cgp2);
        }
        if (cuv2.hal()) {
            assert (this.oyl == null);
            this.oyl = cgp2;
            for (cuv cuv3 : this.oyl.oyf) {
                this.oyo.add(cuv3);
            }
        } else {
            int n = this.amj(string);
            if (n == 3) {
                this.oyo.add(cuv2);
            } else if (n == 2) {
                this.oyp.add(cuv2);
            }
        }
        if (cgp2.oyf.contains(cuv2)) {
            return;
        }
        cgp2.oyf.add(cuv2);
    }

    public void aab(String string, cuv cuv2) {
        Object object;
        assert (string != null);
        assert (cuv2 != null);
        if (this.oym != null && this.oym.containsKey(cuv2) && (object = (SFGUID)this.oym.remove(cuv2)) != null) {
            this.auh((SFGUID)object);
        }
        if (this.oyn != null && this.oyn.containsKey(cuv2) && (object = (SFGUID)this.oyn.remove(cuv2)) != null) {
            this.auh((SFGUID)object);
        }
        this.oyp.remove(cuv2);
        if (this.oyq.remove(cuv2)) {
            this.auf(cuv2.getGUID());
        }
        this.oyo.remove(cuv2);
        if (cuv2.hal()) {
            this.aae(cuv2);
        }
        if ((object = (cgp)this.oyk.get(string)) == null) {
            return;
        }
        if (!((cgp)object).oyf.contains(cuv2)) {
            return;
        }
        ((cgp)object).oyf.remove(cuv2);
        if (((cgp)object).oyf.isEmpty()) {
            this.oyk.remove(string);
        }
    }

    public void aap(cuv cuv2) {
        if (this.oym != null && this.oym.containsKey(cuv2)) {
            this.auh((SFGUID)this.oym.remove(cuv2));
            this.oyo.add(cuv2);
        }
        if (this.oyn != null && this.oyn.containsKey(cuv2)) {
            this.auh((SFGUID)this.oyn.remove(cuv2));
            this.oyp.add(cuv2);
        }
    }

    public void aab(cuv cuv2) {
        Object object;
        if (this.oym != null && this.oym.containsKey(cuv2) && (object = (SFGUID)this.oym.remove(cuv2)) != null) {
            this.auh((SFGUID)object);
        }
        this.oyo.remove(cuv2);
        if (this.oyn != null && this.oyn.containsKey(cuv2)) {
            this.auh((SFGUID)this.oyn.remove(cuv2));
        }
        this.oyp.remove(cuv2);
        if (this.oyq.remove(cuv2)) {
            this.auf(cuv2.getGUID());
        }
        if (cuv2.hal()) {
            this.aae(cuv2);
        }
        for (cgp cgp2 : this.oyk.values()) {
            if (!cgp2.oyf.contains(cuv2)) continue;
            if (!cgp2.oyf.remove(cuv2)) {
                return;
            }
            if (cgp2.oyf.isEmpty()) {
                this.oyk.remove(cgp2.fjk);
            }
            return;
        }
    }

    private SFGUID aac(cuv cuv2) {
        if (!this.oza || !this.mqh()) {
            return null;
        }
        SFGUID sFGUID = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfu;
        gsk2.hjp = sFGUID;
        gsk2.ays(false);
        gsk2.ayt(false);
        gsk2.TargetObjectGUID = cuv2.gdz().getGUID();
        gsk2.TargetPosition = cuv2.gdz().gav();
        this.MessageDelegator.abd(gsk2);
        return sFGUID;
    }

    private SFGUID aad(cuv cuv2) {
        if (!this.oza || !this.mqh()) {
            return null;
        }
        SFGUID sFGUID = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.yfv;
        gsk2.hjp = sFGUID;
        gsk2.ays(false);
        gsk2.ayt(false);
        gsk2.TargetObjectGUID = cuv2.gdz().getGUID();
        gsk2.TargetPosition = cuv2.gdz().gav();
        this.MessageDelegator.abd(gsk2);
        return sFGUID;
    }

    private void auh(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.MessageDelegator.abd(gsm2);
    }

    private void aae(cuv cuv2) {
        if (cuv2.hal()) {
            if (this.oym != null) {
                for (Map.Entry object : this.oym.entrySet()) {
                    if (object.getValue() == null) continue;
                    this.auh((SFGUID)object.getValue());
                }
                this.oym.clear();
            }
            if (this.oyn != null) {
                for (Map.Entry entry : this.oyn.entrySet()) {
                    if (entry.getValue() == null) continue;
                    this.auh((SFGUID)entry.getValue());
                }
                this.oyn.clear();
                this.oyp.clear();
            }
            this.oyl = null;
            this.oyo.clear();
            for (cuv cuv3 : this.oyq) {
                if (cuv3 == null) continue;
                this.auf(cuv3.getGUID());
            }
            this.oyq.clear();
            this.fvm();
        }
    }

    private int bdi(int n) {
        if (n < 1 || n > 5) {
            return 0;
        }
        return n;
    }

    private void fvm() {
        for (int i = 1; i <= 5; ++i) {
            this.oys[i] = null;
            this.cnls[i] = null;
            this.bdo(i);
            this.bdm(i);
        }
    }

    private void bdj(int n) {
        if (n < 1 || n > 5 || this.oys[n] == null || this.oyu[n] != null) {
            return;
        }
        int n2 = this.bdk(n);
        if (n2 <= 0) {
            return;
        }
        this.oyu[n] = this.MessageDelegator.azx(net.bpfw);
        ron.aab(this.oyu[n], smv.fsm(n), this.eyx(n), null);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = n2;
        gsk2.hjp = this.oyu[n];
        gsk2.TargetPosition = this.oys[n];
        this.MessageDelegator.abd(gsk2);
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return;
        }
        if (!SFGuiManagerDarkfall.aoff.mkz().anvb.mee().sse()) {
            return;
        }
        int n3 = this.bdl(n);
        if (n3 <= 0) {
            return;
        }
        this.oyv[n] = this.MessageDelegator.azx(net.bpfw);
        ron.aab(this.oyv[n], smv.fsm(n), this.eyx(n), null);
        gsk gsk3 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk3.SpecialEffectType = n3;
        gsk3.hjp = this.oyv[n];
        gsk3.TargetPosition = this.oys[n];
        this.MessageDelegator.abd(gsk3);
    }

    private String eyx(int n) {
        String string = this.cnls[n];
        if (string == null || string.isEmpty()) {
            return "Clan Waypoint " + n;
        }
        return "Clan: " + string;
    }

    private int bdk(int n) {
        String[] stringArray;
        for (String string : stringArray = new String[]{"se_clan_waypoint_" + n, "se_clan_waypoint", "se_party_waypoint_" + n, "se_party_waypoint"}) {
            if (!SFSpecialEffectConstants.arl(string)) continue;
            return SFSpecialEffectConstants.ago(string);
        }
        return -1;
    }

    private int bdl(int n) {
        String[] stringArray;
        for (String string : stringArray = new String[]{"se_clan_goto_waypoint_" + n, "se_clan_goto_waypoint", "se_party_goto_waypoint_" + n, "se_party_goto_waypoint"}) {
            if (!SFSpecialEffectConstants.arl(string)) continue;
            return SFSpecialEffectConstants.ago(string);
        }
        return -1;
    }

    private void bdm(int n) {
        gsm gsm2;
        if (n < 1 || n > 5) {
            return;
        }
        ron.bwr(this.oyv[n]);
        ron.bwr(this.oyu[n]);
        if (this.oyv[n] != null) {
            gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
            gsm2.ajtn = 1;
            gsm2.hjp = this.oyv[n];
            this.MessageDelegator.abd(gsm2);
            this.oyv[n] = null;
        }
        if (this.oyu[n] == null) {
            return;
        }
        gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.oyu[n];
        this.MessageDelegator.abd(gsm2);
        this.oyu[n] = null;
    }

    private void bdn(int n) {
        if (n < 1 || n > 5 || this.oys[n] == null) {
            this.bdo(n);
            return;
        }
        if (this.oyr[n] == null) {
            this.oyr[n] = this.MessageDelegator.kbu();
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = this.oyt[n] ? SFGuiMarkerRequestMessage$OPERATION.MODIFY : SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = this.oyr[n];
        sFGuiMarkerRequestMessage.ahxs = new nly(this.eyx(n));
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uop;
        sFGuiMarkerRequestMessage.cquh = smv.fsm(n);
        sFGuiMarkerRequestMessage.ahxt = this.oys[n];
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.oyt[n] = true;
    }

    private void bdo(int n) {
        if (n < 1 || n > 5 || this.oyr[n] == null || !this.oyt[n]) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = this.oyr[n];
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.oyt[n] = false;
    }

    private void aaf(SFGUID sFGUID, SFVector3 sFVector3) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly("");
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.upw;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void aag(SFGUID sFGUID, SFVector3 sFVector3) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly("");
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.upw;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void auf(SFGUID sFGUID) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }
}

