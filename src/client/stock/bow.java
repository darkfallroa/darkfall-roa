// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bow
extends cgf {
    private bnl lje = null;
    private bol lno = null;
    private bou ltt = null;
    private bpb lxe = null;
    private double lxf = 0.0;
    private double lxg = 0.0;
    private Map lxh = null;
    private Map lxi = null;
    private Map lxj = null;
    private Map lxk = null;
    private Set lxl = null;
    private double lxm = 0.0;

    public bow(bnl bnl2) {
        this.lje = bnl2;
        this.lno = new bol(this.lje, this);
        this.ltt = new bou(this.lje, this);
        this.lxe = new bpb(this.lje, this);
        this.lxh = ner.rzk();
        this.lxi = ner.rzk();
        this.lxj = ner.rzk();
        this.lxk = ner.rzk();
        this.lxl = ner.rzl();
    }

    public boolean ekp() {
        return this.lno.ekp() || this.ltt.ekp();
    }

    public void epw() {
        this.lno.eks();
    }

    public void epx() {
        this.ltt.eks();
    }

    public double epy() {
        return this.lxf;
    }

    public void epz() {
        this.lxf = SFClanConquestConfig.emf();
    }

    public double eqa() {
        return this.lxg;
    }

    public void eqb() {
        this.lxg = SFClanConquestConfig.emg();
    }

    public double anh(SFGUID sFGUID) {
        return this.lxh.containsKey(sFGUID) ? (Double)this.lxh.get(sFGUID) : 0.0;
    }

    public void aad(SFGUID sFGUID, double d) {
        this.lxh.put(sFGUID, d);
    }

    public boolean ekq() {
        return this.lno.ekq() || this.ltt.ekq();
    }

    public boolean eqc() {
        return this.lno.ekq();
    }

    public boolean eqd() {
        return this.ltt.ekq();
    }

    public boolean amp(SFGUID sFGUID) {
        return this.lno.amp(sFGUID) || this.ltt.amp(sFGUID);
    }

    public boolean ani(SFGUID sFGUID) {
        return this.ltt.amp(sFGUID);
    }

    public boolean anj(SFGUID sFGUID) {
        return this.lno.amp(sFGUID);
    }

    public boolean ang(SFGUID sFGUID) {
        boolean bl = false;
        for (SFGUID sFGUID2 : this.lje.eey().eie()) {
            if (!sFGUID2.equals(sFGUID)) continue;
            bl = true;
            break;
        }
        return bl && (this.lno.eiw() || this.ltt.amr(sFGUID));
    }

    public boolean ank(SFGUID sFGUID) {
        if (this.lxl.contains(sFGUID)) {
            return false;
        }
        return this.ani(sFGUID);
    }

    public void anl(SFGUID sFGUID) {
        this.lxl.add(sFGUID);
    }

    public void anm(SFGUID sFGUID) {
        this.lxl.remove(sFGUID);
    }

    private int awo(int n) {
        if (n <= 0) {
            return 0;
        }
        int n2 = n - (int)((double)n * (double)SFClanConquestConfig.enk());
        return nhd.aad(n2, 0, n);
    }

    public int ace(int n, int n2) {
        int n3 = n2 - this.awo(n);
        return n3 > SFClanConquestConfig.enl() ? SFClanConquestConfig.enl() : n3;
    }

    public boolean eqe() {
        return this.lxm <= 0.0;
    }

    public void eqf() {
        this.lxm = SFClanConquestConfig.emm();
    }

    public double emm() {
        return this.lxm;
    }

    public void aaa(bnv bnv2) {
        this.lno.aaa(bnv2);
        this.ltt.aaa(bnv2);
    }

    public void aab(bnv bnv2) {
        this.lno.aab(bnv2);
        this.ltt.aab(bnv2);
    }

    public void aae(bnv bnv2) {
        this.lno.aae(bnv2);
        this.ltt.aae(bnv2);
    }

    public void amn(SFGUID sFGUID) {
        this.lno.amn(sFGUID);
        this.ltt.amn(sFGUID);
    }

    public void ehj() {
        this.lno.ehj();
        this.ltt.ehj();
    }

    public void aky(SFGUID sFGUID) {
        this.lxi.remove(sFGUID);
        this.lxj.remove(sFGUID);
        this.lxk.remove(sFGUID);
        this.lno.aky(sFGUID);
    }

    public void akx(SFGUID sFGUID) {
        this.ltt.akx(sFGUID);
        this.aad(sFGUID, SFClanConquestConfig.emh());
    }

    @Deprecated
    public boolean ejz() {
        return false;
    }

    @Deprecated
    public double epu() {
        return 0.0;
    }

    @Deprecated
    public void adj(double d) {
    }

    @Override
    public void initialize() {
        this.lno.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lno);
        this.ltt.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ltt);
        this.lxe.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lxe);
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19969: {
                fgo fgo2 = (fgo)sFMessageBase;
                if (fgo2.hqo() == 0x7FFFFFFD) {
                    this.lxe.receiveMessage(sFMessageBase);
                    break;
                }
                this.lno.receiveMessage(sFMessageBase);
                break;
            }
            case 17417: 
            case 17428: 
            case 17430: 
            case 19981: 
            case 19983: {
                this.lno.receiveMessage(sFMessageBase);
                break;
            }
            case 19985: 
            case 19997: 
            case 20001: 
            case 20015: {
                this.ltt.receiveMessage(sFMessageBase);
                break;
            }
            case 12550: 
            case 19989: 
            case 20027: {
                this.lno.receiveMessage(sFMessageBase);
                this.ltt.receiveMessage(sFMessageBase);
                break;
            }
            case 19973: {
                if (this.ltt.aao(sFMessageBase)) {
                    this.ltt.receiveMessage(sFMessageBase);
                    break;
                }
                this.lno.receiveMessage(sFMessageBase);
                break;
            }
            case 20009: {
                this.aaa((ffm)sFMessageBase);
                break;
            }
            case 20011: {
                this.aaa((fgf)sFMessageBase);
                break;
            }
            case 20013: {
                this.aaa((fhh)sFMessageBase);
                break;
            }
            case 20018: {
                this.aaa((fgy)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 7192: {
                this.aab((gjh)sFMessageBase);
                break;
            }
            case 19994: {
                this.aab((ffl)sFMessageBase);
                break;
            }
            default: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "receiveMessage", "Unhandled message recieved! Message = " + sFMessageBase.toString());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aab(mbb mbb2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "fillInPersistenceData", "Generating persistence data for active challenges!");
        if (!(mbb2 instanceof mbu)) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "fillInPersistenceData", "Old system persistence storage object detected!");
            assert (false);
            return;
        }
        mbu mbu2 = (mbu)mbb2;
        mbu2.esz = this.lje.getGUID();
        mbu2.bjci = this.lxf;
        mbu2.bjcj = this.lxg;
        mbu2.ahdc = this.lxm;
        mbu2.bjck = this.lxh.isEmpty() ? null : new SFGUID[this.lxh.size()];
        mbu2.bjcl = this.lxh.isEmpty() ? null : new double[this.lxh.size()];
        int n = 0;
        for (Map.Entry entry : this.lxh.entrySet()) {
            mbu2.bjck[n] = (SFGUID)entry.getKey();
            mbu2.bjcl[n++] = (Double)entry.getValue();
        }
        int n2 = this.lno.ekr();
        int n3 = n2 + this.ltt.ekr();
        if (n3 > 0) {
            mbu2.bjch = new mbt[n3];
            this.lno.aaa(mbu2, 0);
            this.ltt.aaa(mbu2, n2);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.lxm > 0.0) {
            this.lxm -= sFGameTime.FrameTime;
            if (this.lxm < 0.0) {
                this.lxm = 0.0;
            }
        }
        this.lno.doTick(sFGameTime);
        this.ltt.doTick(sFGameTime);
        this.lxe.doTick(sFGameTime);
        if (this.lxf > 0.0) {
            this.lxf -= sFGameTime.FrameTime;
            if (this.lxf < 0.0) {
                this.lxf = 0.0;
            }
        }
        if (this.lxg > 0.0) {
            this.lxg -= sFGameTime.FrameTime;
            if (this.lxg < 0.0) {
                this.lxg = 0.0;
            }
        }
        if (!this.lxh.isEmpty()) {
            Iterator iterator = this.lxh.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                double d = (Double)entry.getValue() - sFGameTime.FrameTime;
                if (d <= 0.0) {
                    iterator.remove();
                    continue;
                }
                entry.setValue(d);
            }
        }
    }

    public void aal(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        Integer n = (Integer)this.lxi.remove(sFGUID);
        int n2 = n == null ? 0 : n;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityVulnerabilityUpdateMessage", "City vulnerability update request received for city " + String.valueOf(sFGUID) + ", requested vulnerable state = " + bl + ", Block-counter value = " + n2);
        if ((n2 += bl ? 1 : -1) > 0) {
            this.lxi.put(sFGUID, n2);
        }
        if (n2 > 1) {
            return;
        }
        exw exw2 = (exw)this.MessageDelegator.aap(18698, this.GUID, sFGUID);
        exw2.ahp(this.lje.getGUID());
        exw2.aig(bl);
        this.MessageDelegator.abd(exw2);
    }

    public void aam(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        Integer n = (Integer)this.lxj.remove(sFGUID);
        int n2 = n == null ? 0 : n;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityAllowBuildingUpdateMessage", "City allowed to build update request received for city " + String.valueOf(sFGUID) + ", requested allowed to build state = " + bl + ", Block-counter value = " + n2);
        if ((n2 += bl ? 1 : -1) < 0) {
            this.lxj.put(sFGUID, n2);
        }
        if (n2 < -1) {
            return;
        }
        evk evk2 = (evk)this.MessageDelegator.aap(18732, this.GUID, sFGUID);
        evk2.esz = this.lje.getGUID();
        evk2.ageg = bl;
        this.MessageDelegator.abd(evk2);
    }

    public void aan(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        Integer n = (Integer)this.lxk.remove(sFGUID);
        int n2 = n == null ? 0 : n;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityIgnoreMaintenanceUpdateMessage", "City ignore maintenance update request received for city " + String.valueOf(sFGUID) + ", requested ignore maintenance state = " + bl + ", Block-counter value = " + n2);
        if ((n2 += bl ? 1 : -1) < 0) {
            this.lxk.put(sFGUID, n2);
        }
        if (n2 < -1) {
            return;
        }
        ewk ewk2 = (ewk)this.MessageDelegator.aap(18754, this.GUID, sFGUID);
        ewk2.esz = this.lje.getGUID();
        ewk2.lba = bl;
        this.MessageDelegator.abd(ewk2);
    }

    private void aab(ffl ffl2) {
        assert (ffl2 != null);
        SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeAbortResponseMessage", "Old System Abort Message received, sending failure response to sender... GUID = " + String.valueOf(ffl2.aej()));
        ffn ffn2 = (ffn)this.MessageDelegator.aap(19995, this.lje.getGUID(), ffl2.aej());
        this.MessageDelegator.aab(ffl2, ffn2);
        ffn2.cib(0);
        this.MessageDelegator.abd(ffn2);
    }

    private void aaa(ffm ffm2, int n) {
        assert (ffm2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeAbortResponseMessage", "Sending abort response message to " + String.valueOf(ffm2.aej()) + ", Result = " + n);
        ffo ffo2 = (ffo)this.MessageDelegator.aap(20010, this.lje.getGUID(), ffm2.aej());
        this.MessageDelegator.aab(ffm2, ffo2);
        ffo2.cib(n);
        this.MessageDelegator.abd(ffo2);
    }

    private void aaa(fgf fgf2, int n) {
        assert (fgf2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestGUIMonitorResponseMessage", "Sending GUI monitor response message to " + String.valueOf(fgf2.aej()) + ", Result = " + n);
        fgg fgg2 = (fgg)this.MessageDelegator.aap(20012, this.lje.getGUID(), fgf2.aej());
        this.MessageDelegator.aab(fgf2, fgg2);
        fgg2.cib(n);
        this.MessageDelegator.abd(fgg2);
    }

    private void aaa(fhh fhh2, bon[] bonArray) {
        assert (fhh2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestStatusResponseMessage", "Sending status response message to " + String.valueOf(fhh2.aej()));
        fhi fhi2 = (fhi)this.MessageDelegator.aap(20014, this.lje.getGUID(), fhh2.aej());
        this.MessageDelegator.aab(fhh2, fhi2);
        fhi2.aaa(bonArray);
        this.MessageDelegator.abd(fhi2);
    }

    private void aaa(fgy fgy2, int n, double d) {
        assert (fgy2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSetGracePeriodResponseMessage", "Sending set grace period response message to " + String.valueOf(fgy2.aej()));
        fgz fgz2 = (fgz)this.MessageDelegator.aap(20019, this.lje.getGUID(), fgy2.aej());
        this.MessageDelegator.aab(fgy2, fgz2);
        fgz2.cib(n);
        fgz2.agk(d);
        this.MessageDelegator.abd(fgz2);
    }

    private void aaa(ghb ghb2, boolean bl) {
        assert (ghb2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendPersistenceManagerApplyDataResponseMessage", "Sending persistence apply data response message to " + String.valueOf(ghb2.aej()) + ", Success = " + bl);
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.GUID, ghb2.aej());
        ghc2.nhn = ghb2.nhn;
        ghc2.eer = this.GUID;
        ghc2.fid = ghb2.fid;
        ghc2.agf = bl;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(ffm ffm2) {
        int n = 0;
        if (!this.ekq()) {
            n = 1;
        } else if (ffm2.bod() != null) {
            if (this.lno.amr(ffm2.bod())) {
                this.lno.amt(ffm2.bod());
                n = 3;
            } else if (this.ltt.amr(ffm2.bod())) {
                this.ltt.amt(ffm2.bod());
                n = 3;
            } else {
                n = 2;
            }
        } else {
            this.lno.amt(null);
            this.ltt.amt(null);
            n = 3;
        }
        this.aaa(ffm2, n);
    }

    private void aaa(fgf fgf2) {
        int n = 0;
        if (!this.ekq()) {
            n = 1;
        } else if (fgf2.bod() != null) {
            n = this.lno.amr(fgf2.bod()) ? (this.lno.aaa(fgf2.bod(), fgf2.axt(), fgf2.kzb()) ? 5 : (fgf2.kzb() ? 0 : 4)) : (this.ltt.amr(fgf2.bod()) ? (this.ltt.aaa(fgf2.bod(), fgf2.axt(), fgf2.kzb()) ? 5 : (fgf2.kzb() ? 0 : 4)) : 2);
        } else {
            boolean bl = false;
            bl |= this.lno.aaa(null, fgf2.axt(), fgf2.kzb());
            n = (bl |= this.ltt.aaa(null, fgf2.axt(), fgf2.kzb())) ? 5 : (fgf2.kzb() ? 0 : 3);
        }
        this.aaa(fgf2, n);
    }

    private void aaa(fhh fhh2) {
        if (!this.ekq()) {
            this.aaa(fhh2, new bon[0]);
            return;
        }
        if (fhh2.bod() != null) {
            this.aaa(fhh2, this.ltt.ams(fhh2.bod()));
        } else {
            bon[] bonArray = this.lno.ams(null);
            bon[] bonArray2 = this.ltt.ams(null);
            bon[] bonArray3 = new bon[bonArray.length + bonArray2.length];
            for (int i = 0; i < bonArray3.length; ++i) {
                bonArray3[i] = i < bonArray.length ? bonArray[i] : bonArray2[i - bonArray.length];
            }
            this.aaa(fhh2, bonArray3);
        }
    }

    private void aaa(fgy fgy2) {
        if (!this.lje.eey().akw(fgy2.bod())) {
            this.aaa(fgy2, 0, 0.0);
            return;
        }
        if (this.ltt.amr(fgy2.bod())) {
            this.aaa(fgy2, 2, 0.0);
            return;
        }
        if (this.ltt.ekp()) {
            this.aaa(fgy2, 3, 0.0);
            return;
        }
        if (fgy2.kxf() != null) {
            bnv bnv2 = this.lje.aks(fgy2.kxf());
            if (bnv2 == null) {
                this.aaa(fgy2, 4, 0.0);
                return;
            }
            if (!bnv2.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
                this.aaa(fgy2, 5, 0.0);
                return;
            }
            if (this.lxh.containsKey(fgy2.bod())) {
                this.aaa(fgy2, 6, (Double)this.lxh.get(fgy2.bod()));
                return;
            }
            if (this.lxm > 0.0) {
                this.aaa(fgy2, 7, this.lxm);
                return;
            }
            this.lxm = SFClanConquestConfig.emm();
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONQUEST_CLAN_PROTECTION_SHARD_ACTIVATED, bnv2.egq(), bnv2.egw(), this.lje.eey().amb(fgy2.bod()), new nmc(SFClanConquestConfig.adg(fgy2.kzo())));
        }
        this.lxh.put(fgy2.bod(), fgy2.kzo());
        this.aaa(fgy2, 8, 0.0);
    }

    private void aaa(ghb ghb2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handlePersistenceManagerApplyDataRequestMessage", "Persistence manager apply data request message received from " + String.valueOf(ghb2.aej()));
        if (!(ghb2.fus instanceof mbu)) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handlePersistenceManagerApplyDataRequestMessage", "Received old-system persistence storage data!");
            this.aaa(ghb2, false);
            assert (false);
            return;
        }
        mbu mbu2 = (mbu)ghb2.fus;
        this.lxh.clear();
        this.lxf = mbu2.bjci;
        this.lxg = mbu2.bjcj;
        this.lxm = mbu2.ahdc;
        if (mbu2.bjck != null && mbu2.bjcl != null && mbu2.bjck.length == mbu2.bjcl.length) {
            for (int i = 0; i < mbu2.bjck.length; ++i) {
                this.lxh.put(mbu2.bjck[i], mbu2.bjcl[i]);
            }
        }
        if (mbu2.bjch == null || mbu2.bjch.length == 0) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handlePersistenceManagerApplyDataRequestMessage", "Nothing to restore, success (I suppose!)...");
            this.aaa(ghb2, true);
            return;
        }
        for (mbt mbt2 : mbu2.bjch) {
            if (mbt2.bjcd == 0) {
                this.lno.aaa(mbt2);
                continue;
            }
            if (mbt2.bjcd != 1) continue;
            this.ltt.aaa(mbt2);
        }
        this.aaa(ghb2, true);
    }

    private void aab(gjh gjh2) {
        if (gjh2.agf) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handlePersistenceManagerStoreObjectResponseMessage", "Store object response received, result = success!");
        } else {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handlePersistenceManagerStoreObjectResponseMessage", "Store object response received, result = failure!!!... Message = " + String.valueOf(gjh2));
        }
    }

    @Override
    public String toString() {
        String string = "Clan = " + this.lje.awc() + " " + String.valueOf(this.lje.getGUID());
        String string2 = "Active Challenges = " + this.lno.ekr() + " Attack / " + this.ltt.ekr() + " Defence";
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2;
    }
}

