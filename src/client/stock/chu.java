// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class chu
extends cgf
implements cgj {
    private Map pec = ner.rzk();
    private Set ped = ner.rzl();
    private Set pee = ner.rzl();
    private Set cnlz = ner.rzl();
    private boolean cnma = false;
    private boolean cnmb = false;
    private double cnmc = 0.0;
    private static final double cnmd = 1.0;
    private int cnme = 0;
    private boolean cnmf = false;
    private int cnmg = 0;
    private static chu cnmh = null;

    public chu() {
        cnmh = this;
    }

    public static String bvh(SFGUID sFGUID) {
        chu chu2 = cnmh;
        if (chu2 == null || sFGUID == null) {
            return null;
        }
        try {
            for (cza cza2 : chu2.pec.values()) {
                boolean bl;
                if (cza2 == null || !(bl = sFGUID.equals(cza2.getGUID()) || cza2.hvf() != null && sFGUID.equals(cza2.hvf().getGUID()))) continue;
                afm afm2 = cza2.gvy() == null ? null : cza2.gvy().acx(1328);
                return afm2 instanceof agi ? ((agi)afm2).aqc() : null;
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        return null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.cnmc) {
            this.cnmc = sFGameTime.TotalTime + 1.0;
            this.wwq();
            this.wwp();
            this.wwo();
        }
        if (!this.pec.isEmpty() && SFDarkfallConfig.bpii) {
            for (cza cza2 : this.pec.values()) {
                if (cza2 == null) continue;
                if (cza2.uuo()) {
                    cza2.uun();
                }
                if (cza2.uus()) {
                    cza2.uur();
                }
                if (cza2.uuw()) {
                    cza2.uuv();
                }
                if (!cza2.vjw()) continue;
                cza2.vkc();
            }
        }
        if (this.ped.isEmpty()) {
            return;
        }
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        Iterator<Object> iterator = this.ped.iterator();
        while (iterator.hasNext()) {
            cza cza2;
            cza2 = (cza)iterator.next();
            if (cza2 == null || cza2.gdz() == null || cza2.gdz().gaw() == null) continue;
            iterator.remove();
            String string = "";
            afm afm2 = cza2.gvy().acx(1328);
            if (afm2 != null && afm2 instanceof agi) {
                agi agi2 = (agi)afm2;
                string = agi2.aqc();
                if (bzt.ckq(string)) continue;
                if (string.contains("Mage")) {
                    string = "map_marker_vendor_Mage";
                } else if (string.contains("Fighter")) {
                    string = "map_marker_vendor_Fighter";
                } else if (string.contains("Merchant")) {
                    string = "map_marker_vendor_Merchant";
                } else if (string.contains("Arcanist")) {
                    string = "map_marker_vendor_Arcanist";
                } else if (string.contains("Blacksmith")) {
                    string = "map_marker_vendor_Blacksmith";
                } else if (string.contains("Councillor")) {
                    string = "map_marker_vendor_Councillor";
                }
            }
            this.aaa(cza2.getGUID(), cza2.gdz().gav(), new nmc(string).fjh());
        }
    }

    public void aaa(cza cza2) {
        this.pec.put(cza2.getGUID(), cza2);
        this.ped.add(cza2);
        if (this.aad(cza2)) {
            cza2.bxd(true);
        }
        if (this.aae(cza2)) {
            cza2.bxb(true);
        }
        if (this.cnlz.contains(cza2.getGUID()) || this.aac(cza2)) {
            cza2.btg(true);
        }
        if (this.cnmb && this.aad(cza2)) {
            cza2.bxa(true);
        }
        if (this.aae(cza2)) {
            cza2.bxc(this.cnmf);
        }
    }

    private boolean aac(cza cza2) {
        if (!this.cnma || cza2 == null) {
            return false;
        }
        return this.aad(cza2) || this.aae(cza2);
    }

    private boolean aad(cza cza2) {
        if (cza2 == null) {
            return false;
        }
        if (this.cnme == 0 && SFGamelogicInfo.sby() != null) {
            int n = SFGamelogicInfo.sby().arm("r_NPC Ork Slayer Master");
            this.cnme = n > 0 ? n : -1;
        }
        return this.cnme > 0 && cza2.getResourceType() == this.cnme;
    }

    private boolean aae(cza cza2) {
        if (cza2 == null) {
            return false;
        }
        if (this.cnmg == 0 && SFGamelogicInfo.sby() != null) {
            int n = SFGamelogicInfo.sby().arm("r_Slayer Contract Board");
            this.cnmg = n > 0 ? n : -1;
        }
        return this.cnmg > 0 && cza2.getResourceType() == this.cnmg;
    }

    private void wwo() {
        boolean bl = rva.abc(SFGuiManagerDarkfall.aoff);
        if (bl == this.cnmf) {
            return;
        }
        this.cnmf = bl;
        for (cza cza2 : this.pec.values()) {
            if (!this.aae(cza2)) continue;
            cza2.bxc(bl);
        }
    }

    private void wwp() {
        boolean bl = rva.aba(SFGuiManagerDarkfall.aoff);
        if (bl == this.cnmb) {
            return;
        }
        this.cnmb = bl;
        for (cza cza2 : this.pec.values()) {
            if (!this.aad(cza2)) continue;
            cza2.bxa(bl);
        }
    }

    private void wwq() {
        Object object;
        boolean bl = false;
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aofz != null && sFGuiManagerDarkfall.aofz.auoo != null && (object = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh)) instanceof nrt) {
            bl = rnv.cma(((nrt)object).suf());
        }
        if (bl == this.cnma) {
            return;
        }
        this.cnma = bl;
        for (cza cza2 : this.pec.values()) {
            if (!this.aad(cza2) && !this.aae(cza2)) continue;
            cza2.btg(this.cnlz.contains(cza2.getGUID()) || this.aac(cza2));
        }
    }

    public void wwr() {
        this.cnlz.clear();
        this.cnma = false;
    }

    public void aab(cza cza2) {
        this.pec.remove(cza2.getGUID());
        this.ped.remove(cza2);
        if (this.pee.contains(cza2.getGUID())) {
            this.auf(cza2.getGUID());
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 10274: {
                this.aaa((qei)sFMessageBase);
                break;
            }
            case 10243: {
                this.aab((gmo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(qei qei2) {
        this.ach(qei2.lrg(), qei2.cqx());
    }

    private void aab(gmo gmo2) {
        this.ach(gmo2.llf(), gmo2.lko() == 1);
    }

    private void ach(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return;
        }
        if (bl) {
            this.cnlz.add(sFGUID);
        } else {
            this.cnlz.remove(sFGUID);
        }
        cza cza2 = (cza)this.pec.get(sFGUID);
        if (cza2 == null) {
            return;
        }
        cza2.btg(bl || this.aac(cza2));
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, String string) {
        if (this.pee.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxs = new nly(string);
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.uor;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pee.add(sFGUID);
    }

    private void auf(SFGUID sFGUID) {
        if (!this.pee.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pee.remove(sFGUID);
    }
}

