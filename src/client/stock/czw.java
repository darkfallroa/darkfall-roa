// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class czw
extends czu {
    public final int szt = 24;
    private Map szu = ner.rzk();
    private Map szv = ner.rzk();
    private Set szw = ner.rzl();
    private List szx;
    private Map szy;
    private Map szz = ner.rzk();

    public czw() {
        lvg lvg2 = new lvg();
        this.szx = lvg2.qop();
        this.szy = lvg2.qpm();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24321: {
                this.aaa((gkw)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 7190: {
                this.aaa((ghm)sFMessageBase);
                break;
            }
            case 24325: {
                this.aaa((gky)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean acf(SFGUID sFGUID, SFGUID sFGUID2) {
        for (czz czz2 : this.szv.values()) {
            if (czz2.getGUID().equals(sFGUID2)) continue;
            Map map2 = czz2.hya();
            for (SFGUID sFGUID3 : map2.keySet()) {
                if (!sFGUID3.equals(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    private void aaa(gkw gkw2) {
        gkx gkx2 = (gkx)this.MessageDelegator.aap(24322, this.getGUID(), gkw2.aej());
        gkx2.ahnl = gkw2.szn;
        this.MessageDelegator.aab(gkw2, gkx2);
        assert (gkw2.szn != null);
        if (gkw2.szn == null) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() VILLAGEFILENAME == null!");
            gkx2.agf = false;
            this.MessageDelegator.abd(gkx2);
            return;
        }
        lur lur2 = new lur();
        czt czt2 = lur2.bin(gkw2.szn);
        if (czt2 == null) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() Could not parse villagefile: " + gkw2.szn);
            assert (false);
            gkx2.agf = false;
            this.MessageDelegator.abd(gkx2);
            return;
        }
        if (this.szw.contains(czt2.hxo())) {
            gkx2.agf = false;
            this.MessageDelegator.abd(gkx2);
            return;
        }
        if (czt2.hxr().usesControlPlatformCapture()) {
            assert (czt2.hxi());
            if (!czt2.hxi()) {
                nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() Wrong number of control platforms in this village: " + gkw2.szn);
                gkx2.agf = false;
                this.MessageDelegator.abd(gkx2);
                return;
            }
        }
        assert (czt2.hxj());
        if (!czt2.hxj()) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() No control point in this village: " + gkw2.szn);
            gkx2.agf = false;
            this.MessageDelegator.abd(gkx2);
            return;
        }
        assert (czt2.hxk() > 0);
        if (czt2.hxk() <= 0) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() No control point in this village: " + gkw2.szn);
            gkx2.agf = false;
            this.MessageDelegator.abd(gkx2);
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.kbv();
        this.szz.put(sFGUID, new nhz(czt2, gkw2));
        if (SFDarkfallConfig.sah()) {
            ghm ghm2 = (ghm)this.MessageDelegator.aap(7190, this.getGUID(), this.getGUID());
            ghm2.ajcs = sFGUID;
            ghm2.fux = new SFGUID[]{this.MessageDelegator.kbu()};
            this.MessageDelegator.abd(ghm2);
            return;
        }
        ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.getGUID(), net.tzr);
        ghl2.aae(SFPersistenceStorableCategory.PLAYER_VILLAGE);
        ghl2.kym = 1;
        ghl2.ajcs = sFGUID;
        this.MessageDelegator.abc(ghl2);
        this.szw.add(czt2.hxp());
    }

    private final void aaa(gky gky2) {
        gkz gkz2 = (gkz)this.MessageDelegator.aap(24326, this.getGUID(), gky2.aej());
        gkz2.ajgm = this.szv.keySet().toArray(new SFGUID[this.szv.size()]);
        gkz2.ajgn = new String[this.szv.size()];
        int n = 0;
        for (czz czz2 : this.szv.values()) {
            gkz2.ajgn[n] = czz2.hyc();
            ++n;
        }
        this.MessageDelegator.abc(gkz2);
    }

    private void aaa(ghb ghb2) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.nhn = ghb2.nhn;
        ghc2.fid = ghb2.fid;
        mct mct2 = (mct)ghb2.fus;
        ghc2.eer = this.aac(mct2.bjds);
        ghc2.agf = ghc2.eer != null;
        this.MessageDelegator.abd(ghc2);
    }

    private void aaa(ghm ghm2) {
        SFGUID sFGUID = ghm2.ajcs;
        SFGUID sFGUID2 = ghm2.fux[0];
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        nhz nhz2 = (nhz)this.szz.remove(sFGUID);
        assert (nhz2 != null);
        czt czt2 = (czt)nhz2.bszv;
        gkw gkw2 = (gkw)nhz2.bszw;
        gkx gkx2 = (gkx)this.MessageDelegator.aap(24322, this.getGUID(), gkw2.aej());
        gkx2.ahnl = gkw2.szn;
        this.MessageDelegator.aab(gkw2, gkx2);
        gkx2.ajgl = sFGUID;
        gkx2.agf = true;
        czz czz2 = new czz();
        czz2.aaa(this);
        czz2.azn(sFGUID2);
        czz2.setGUID(sFGUID);
        this.szv.put(czz2.getGUID(), czz2);
        this.MessageDelegator.aaa(czz2);
        czz2.aaa(czt2);
        this.MessageDelegator.abd(gkx2);
    }

    private SFGUID aac(czy czy2) {
        assert (czy2.FileName != null);
        lur lur2 = new lur();
        czt czt2 = lur2.bin(czy2.FileName);
        if (czt2 == null) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() Could not parse villagefile: " + czy2.FileName);
            assert (false);
            return null;
        }
        if (this.szw.contains(czt2.hxo())) {
            return null;
        }
        if (czt2.hxr().usesControlPlatformCapture()) {
            assert (czt2.hxi());
            if (!czt2.hxi()) {
                nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() Wrong number of control platforms in this village: " + czy2.FileName);
                return null;
            }
        }
        assert (czt2.hxj());
        if (!czt2.hxj()) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() No control point in this village: " + czy2.FileName);
            return null;
        }
        assert (czt2.hxk() > 0);
        if (czt2.hxk() <= 0) {
            nhv.aav(5, "SFPlayerVillageManagerServer", "handlePlayerVillageCreateRequestMessage() No control point in this village: " + czy2.FileName);
            return null;
        }
        this.szw.add(czt2.hxp());
        czz czz2 = new czz();
        czz2.aaa(this);
        czz2.setGUID(this.MessageDelegator.kbu());
        czz2.azn(czy2.fid);
        this.szv.put(czz2.getGUID(), czz2);
        this.MessageDelegator.aaa(czz2);
        czz2.aaa(czt2);
        czz2.aab(czy2);
        int n = this.szx.indexOf(czt2.hxp());
        czz2.acr((List)this.szy.get(czt2.hxp()));
        return czz2.getGUID();
    }
}

