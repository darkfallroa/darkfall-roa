// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class baw
extends cgf
implements cgj {
    private Map hnm = new HashMap();
    private Map hnn = new HashMap();
    private SFGameTime hno = null;
    private Map hnp = new HashMap();
    private Map hnq = new HashMap();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.hno = sFGameTime;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 30209: {
                this.aaa((emw)sFMessageBase);
                break;
            }
            case 30211: {
                this.aaa((enc)sFMessageBase);
                break;
            }
            case 30215: {
                this.aaa((emz)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 7190: {
                this.aaa((ghm)sFMessageBase);
                break;
            }
            case 30217: {
                this.aaa((emu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public Collection ckn() {
        TreeSet treeSet = ner.rzu();
        treeSet.addAll(this.hnp.keySet());
        return treeSet;
    }

    public void aaa(ghb ghb2, SFGUID sFGUID) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.nhn = ghb2.hqo();
        ghc2.agf = sFGUID != null;
        ghc2.eer = sFGUID;
        ghc2.fid = ghb2.fid;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(emw emw2) {
        if (emw2.kpi() == null || emw2.ckl() == null) {
            this.aaa(emw2, 3, null);
            return;
        }
        if (this.hnm.containsKey(emw2.kpi())) {
            this.aaa(emw2, 1, null);
            return;
        }
        if (this.hnn.containsValue(emw2.ckl().toLowerCase())) {
            this.aaa(emw2, 4, null);
            return;
        }
        boolean bl = this.afj(emw2.ckl());
        if (bl) {
            this.aaa(emw2, 4, null);
            return;
        }
        this.hnn.put(emw2.kpi(), emw2.ckl().toLowerCase());
        this.hnm.put(emw2.kpi(), emw2);
        emy emy2 = (emy)this.MessageDelegator.aap(30214, this.getGUID(), emw2.kpi());
        this.MessageDelegator.abd(emy2);
    }

    private boolean afj(String string) {
        for (bav bav2 : this.hnp.values()) {
            if (!bav2.ckl().equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private void aaa(enc enc2) {
        nhv.brk("~ [Alliance] Handle [Alliance] Name Check Request");
        if (enc2.ckl() == null) {
            nhv.aav(5, "SFAllianceManager", "handleAllianceNameCheckRequestMessage() name requested is null.");
            return;
        }
        boolean bl = false;
        for (bav bav2 : this.hnp.values()) {
            if (!bav2.ckl().toLowerCase().equals(enc2.ckl().toLowerCase())) continue;
            bl = true;
            break;
        }
        end end2 = (end)this.MessageDelegator.aap(30212, this.GUID, enc2.aej());
        this.MessageDelegator.aab(enc2, end2);
        end2.avi(bl);
        this.MessageDelegator.abd(end2);
    }

    private void aaa(emz emz2) {
        nhv.brk("~ [Alliance] Guid RESPONSE message.");
        if (!this.hnm.containsKey(emz2.aej())) {
            nhv.aav(5, "SFAllianceManager", "handleAllianceGUIDResponseMessage() clan not registered.");
            return;
        }
        emw emw2 = (emw)this.hnm.get(emz2.aej());
        if (emz2.eeu() != null) {
            this.aaa(emw2, 2, null);
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), emw2.kpj());
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        nhv.brk("~ [Alliance] character named properties response received.");
        if (erz2.auz() == null || !this.hnm.containsKey(erz2.auz())) {
            nhv.aav(5, "SFAllianceManager", "handleCharacterNamedPropertiesResponseMessage() character does not have a clan or it is not registered.");
            return;
        }
        emw emw2 = (emw)this.hnm.get(erz2.auz());
        if (erz2.bas()) {
            this.hnm.remove(erz2.auz());
            this.hnn.remove(erz2.auz());
            this.aaa(emw2, 5, null);
            return;
        }
        bav bav2 = new bav(emw2.ckl(), erz2.auz(), this.hno);
        bav2.setGUID(this.MessageDelegator.kbv());
        bav2.aaa(this);
        this.hnq.put(bav2.getGUID(), bav2);
        ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.GUID, net.tzr);
        ghl2.ajcs = bav2.getGUID();
        ghl2.aae(SFPersistenceStorableCategory.ALLIANCE);
        ghl2.kym = 1;
        this.MessageDelegator.abd(ghl2);
    }

    private void aaa(ghm ghm2) {
        if (ghm2.ajcs == null) {
            nhv.aav(5, "SFAllianceManager", "handlePersistenceManagerGUIDAllocationResponseMessage() AssociatedGUID is null.");
            return;
        }
        if (ghm2.fux == null) {
            nhv.aav(5, "SFAllianceManager", "handlePersistenceManagerGUIDAllocationResponseMessage() no GUIDs returned.");
            return;
        }
        if (ghm2.bsi() == SFPersistenceStorableCategory.ALLIANCE) {
            bav bav2 = (bav)this.hnq.get(ghm2.ajcs);
            if (bav2 == null) {
                nhv.aav(5, "SFAllianceManager", "handlePersistenceManagerGUIDAllocationResponseMessage() alliancePendingAdd did not contain allience with GUID: " + String.valueOf(ghm2.ajcs));
                return;
            }
            bav2.ahh(ghm2.fux[0]);
            this.MessageDelegator.aaa(bav2);
            this.hnp.put(bav2.getGUID(), bav2);
            emw emw2 = (emw)this.hnm.get(bav2.ckm());
            if (emw2 == null) {
                nhv.aav(5, "SFAllianceManager", "handlePersistenceManagerGUIDAllocationResponseMessage() request Message not found");
                return;
            }
            emt emt2 = (emt)this.MessageDelegator.aap(30216, this.getGUID(), emw2.kpi());
            emt2.akv(bav2.getGUID());
            emt2.ajo(bav2.ckl());
            this.MessageDelegator.abd(emt2);
            if (this.hnn.remove(emw2.kpi()) == null) {
                nhv.aav(5, "SFAllianceManager", "handlePersistenceManagerGUIDAllocationResponseMessage() name was not locked. Continuing to process...");
            }
            nhv.brk("~ [ALLIANCE] CREATED! SENDING RESPONSE!");
            this.aaa(emw2, 0, bav2.getGUID());
        }
    }

    private void aaa(emu emu2) {
        bav bav2 = (bav)this.hnp.get(emu2.eeu());
        if (bav2 == null) {
            nhv.aav(5, "SFAllianceManager", "handleAllianceClanUpdateResponse() alliance not in map");
            return;
        }
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.getGUID(), bav2.getGUID());
        gja2.ajep = true;
        this.MessageDelegator.abf(gja2);
        nhv.brk("~ [Alliance] clan GUID: " + String.valueOf(bav2.ckm()));
        gja2.bfa(bav2.ckm());
        this.MessageDelegator.abc(gja2);
    }

    private void aaa(emw emw2, int n, SFGUID sFGUID) {
        emx emx2 = (emx)this.MessageDelegator.aap(30210, this.GUID, emw2.kpi());
        this.MessageDelegator.aab(emw2, emx2);
        emx2.cic(n);
        if (sFGUID != null) {
            emx2.akv(sFGUID);
        }
        this.MessageDelegator.abd(emx2);
    }
}

