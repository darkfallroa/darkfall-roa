// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class amo
extends ams {
    private amx[] fal;
    private boolean fam = false;
    private boolean fan = false;
    private int fao = 0;
    private double fap = 0.0;
    private Map faq = ner.rzk();
    private Map far = ner.rzk();
    private Map fas = ner.rzk();
    private aoj fat;
    private aoe fau;
    private aqh fav;
    private aog faw;
    private gis fax = null;
    private Map fay = new HashMap();
    private Map faz = new HashMap();
    private Map fba = new HashMap();
    private LinkedList fbb = ner.rzo();

    public void aaa(SFNodeInfo[] sFNodeInfoArray) {
        assert (this.fal == null);
        TreeMap treeMap = ner.rzt();
        for (SFNodeInfo sFNodeInfo : sFNodeInfoArray) {
            treeMap.put(sFNodeInfo.NodeID, new amx(sFNodeInfo));
        }
        this.fal = treeMap.values().toArray(new amx[treeMap.size()]);
        this.fat = (aoj)this.aaf(new aoj(this.fal, this));
    }

    public void aaa(SFPersistenceStorableCategory sFPersistenceStorableCategory, Collection collection) {
        if (this.faq.containsKey((Object)sFPersistenceStorableCategory)) {
            nhv.aav(5, "SFGLDPersistenceManager", "setCategoryGUIDs: Already have GUIDs for " + String.valueOf((Object)sFPersistenceStorableCategory));
            assert (false);
            return;
        }
        TreeSet treeSet = ner.rzu();
        treeSet.addAll(collection);
        this.faq.put(sFPersistenceStorableCategory, treeSet);
    }

    public Collection aaa(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        Set set2 = (Set)this.faq.get((Object)sFPersistenceStorableCategory);
        if (set2 == null) {
            nhv.aav(5, "SFGLDPersistenceManager", "getCategoryGUIDs: No Category GUIDs for " + String.valueOf((Object)sFPersistenceStorableCategory));
            assert (false);
            return null;
        }
        return set2;
    }

    public int ble() {
        amx amx2 = null;
        boolean bl = false;
        for (amx amx3 : this.fal) {
            if (amx2 != null && amx3.fgk >= amx2.fgk) continue;
            amx2 = amx3;
        }
        return amx2.fgj.NodeID;
    }

    public amx ais(int n) {
        for (amx amx2 : this.fal) {
            if (amx2.fgj.NodeID != n) continue;
            return amx2;
        }
        return null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        while (!this.fbb.isEmpty()) {
            this.MessageDelegator.abf((SFMessageBase)this.fbb.pollFirst());
        }
        super.doTick(sFGameTime);
        this.aas(sFGameTime);
    }

    private final void aas(SFGameTime sFGameTime) {
        if (!amr.fdc) {
            return;
        }
        if (this.fap < 1.0) {
            return;
        }
        if (sFGameTime.TotalTime - this.fap < amr.fdd) {
            return;
        }
        this.fap = sFGameTime.TotalTime;
        nhv.aav(3, "SFGLDPersistenceManager", "checkPeriodicSaveTimer: Starting periodic save");
        gis gis2 = (gis)this.MessageDelegator.aap(7175, this.getGUID(), this.getGUID());
        gis2.ajep = true;
        this.receiveMessage(gis2);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        this.aae(this.fat);
        this.aae(this.fau);
        this.aae(this.fav);
        this.aae(this.faw);
        super.cleanUp();
    }

    @Override
    protected void aac(amt amt2) {
        if (amt2 == this.fav) {
            if (amt2.bme()) {
                nhv.aav(5, "SFGLDPersistenceManager", "childWorkerCompleted: HistoricIDWorker failed: " + amt2.bmf());
                this.adz("HistoricIDWorker worker failed");
                return;
            }
            nom nom2 = (nom)this.fav.bta().sql()[0].sqn()[0];
            this.fao = nom2.sqi() ? 10000000 : (nom2.getValue() < 10000000 ? 10000000 : nom2.getValue() + 1);
            this.aag(this.fat);
        } else if (amt2 == this.fat) {
            this.blk();
        } else if (amt2 == this.fau) {
            this.blm();
        } else if (amt2 instanceof ang) {
            this.aaa((ang)amt2);
        } else if (amt2 instanceof anq) {
            this.aaa((anq)amt2);
        } else {
            nhv.aav(5, "SFGLDPersistenceManager", "childWorkerCompleted(): Unhandled child worker " + String.valueOf(amt2));
            assert (false);
        }
    }

    public final boolean blf() {
        return this.fam && !this.fan;
    }

    public final boolean blg() {
        return this.fan;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7175: {
                this.aaa((gis)sFMessageBase);
                break;
            }
            case 7176: {
                this.aab((git)sFMessageBase);
                break;
            }
            case 7189: {
                this.aaa((ghl)sFMessageBase);
                break;
            }
            case 7201: {
                this.aaa((gim)sFMessageBase);
                break;
            }
            case 7207: {
                this.aaa((ghd)sFMessageBase);
                break;
            }
            case 7208: {
                this.aaa((ghe)sFMessageBase);
                break;
            }
            case 7214: {
                this.aaa((gjc)sFMessageBase);
                break;
            }
            case 7216: {
                this.aaa((ghn)sFMessageBase);
                break;
            }
            case 7218: {
                this.aaa((ghf)sFMessageBase);
                break;
            }
            case 11113: {
                this.aab((gvu)sFMessageBase);
                break;
            }
            case 7224: {
                this.aaa((ghy)sFMessageBase);
                break;
            }
            case 13954: {
                this.aaa((faa)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(faa faa2) {
        List list = (List)this.fay.get(faa2.auz());
        if (list == null) {
            return;
        }
        bpi[] bpiArray = list.toArray(new bpi[0]);
        fab fab2 = (fab)this.MessageDelegator.aap(13955, this.GUID, faa2.aej());
        fab2.blt(fab.agnu);
        fab2.aaa(bpiArray);
        fab2.avg(true);
        this.MessageDelegator.abc(fab2);
    }

    private void aaa(ghy ghy2) {
        if (this.fba.containsKey(ghy2.flz)) {
            nhv.acy("SFGLPersistenceManager", "handlePersistenceManagerLoadGlyphRequest() already loading glyph.");
            this.faz.put(ghy2.flz, ghy2);
            return;
        }
        anq anq2 = (anq)this.aaf(new anq());
        anq2.aej(ghy2.flz);
        this.fba.put(ghy2.flz, ghy2);
        this.aag(anq2);
    }

    private final void aaa(anq anq2) {
        Object object;
        String string = anq2.getTileID();
        ghy ghy2 = (ghy)this.fba.remove(string);
        if (ghy2 == null) {
            nhv.acy("SFGLPersistenceManager", "handleLoadOneGlyphWorkerCompleted() request is null?!");
            return;
        }
        if (anq2.bme()) {
            nhv.acv("SFGLDPersistenceManager", "handleLoadOneGlyphWorkerCompleted() error message: " + anq2.bmf());
            ghz ghz2 = (ghz)this.MessageDelegator.aap(7225, this.GUID, ghy2.aej());
            ghz2.bga(ghy2.kot());
            ghz2.hnx = false;
            this.MessageDelegator.abc(ghz2);
            this.aae(anq2);
            ghy ghy3 = (ghy)this.faz.remove(string);
            if (ghy3 != null) {
                this.fbb.add(ghy3);
            }
            return;
        }
        nhv.acv("SFGLDPersistenceManager", "handleLoadOneGlyphWorkerComplete() completed worker for glyph " + String.valueOf(ghy2.aej()));
        mcb mcb2 = anq2.boh();
        ghz ghz3 = (ghz)this.MessageDelegator.aap(7225, this.GUID, ghy2.aej());
        ghz3.bga(ghy2.kot());
        boolean bl = ghz3.hnx = !anq2.bme();
        if (!anq2.bme()) {
            ghz3.ajcw = mcb2;
            object = new bpi();
            for (afm afm2 : ghz3.ajcw.ahwf) {
                if (afm2.getType() == 9840) {
                    ((bpi)object).ahp(((afw)afm2).aoo());
                    continue;
                }
                if (afm2.getType() == 9874) {
                    ((bpi)object).aww(((afx)afm2).aop());
                    continue;
                }
                if (afm2.getType() == 9876) {
                    ((bpi)object).aix(((afs)afm2).aoa());
                    continue;
                }
                if (afm2.getType() != 9875) continue;
                ((bpi)object).awx(((afx)afm2).aop());
            }
            ((bpi)object).ant(ghy2.aej());
            String string2 = (String)SFGamelogicInfo.sdw().get(ghy2.flz.toLowerCase());
            ((bpi)object).akb(string2);
            ArrayList<Object> arrayList = (ArrayList<Object>)this.fay.get(((bpi)object).auz());
            if (arrayList == null) {
                arrayList = new ArrayList<Object>();
            }
            arrayList.add(object);
            this.fay.put(((bpi)object).auz(), arrayList);
        }
        this.MessageDelegator.abc(ghz3);
        this.aae(anq2);
        object = (ghy)this.faz.remove(string);
        if (object != null) {
            this.fbb.add(object);
        }
    }

    @Override
    protected void blh() {
        nhv.aav(3, "SFGLDPersistenceManager", "printStatus(): Load Started: " + this.fam + " Load Completed: " + this.fan + " StartupWorker: " + String.valueOf(this.fat == null ? "null" : this.fat) + " SaveAllWorker: " + String.valueOf(this.fau == null ? "null" : this.fau));
    }

    private final void aaa(ghl ghl2) {
        Cloneable cloneable;
        nhv.brk("~ [Alliance] Received Request");
        int n = ghl2.bsi().objectSpaceRangeBegin();
        int n2 = ghl2.bsi().objectSpaceRangeEnd();
        Integer n3 = (Integer)this.far.get((Object)ghl2.bsi());
        if (n3 == null) {
            n3 = n;
        }
        int n4 = n3;
        Set set2 = (Set)this.faq.get((Object)ghl2.bsi());
        if (set2 == null) {
            nhv.aav(5, "SFGLDPersistenceManager", "~ handlePersistenceManagerGUIDAllocationRequestMessage: No GUIDs for " + String.valueOf((Object)ghl2.bsi()));
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[ghl2.kym];
        for (int i = 0; i < ghl2.kym; ++i) {
            cloneable = ghl2.bsi().getPersistenceGUID(n4);
            while (set2.contains(cloneable)) {
                if (++n4 >= n2) {
                    nhv.aav(5, "SFGLDPersistenceManager", "~ handlePersistenceManagerGUIDRequestMessage: Out of available GUIDs for " + String.valueOf((Object)ghl2.bsi()));
                    assert (false);
                    return;
                }
                cloneable = ghl2.bsi().getPersistenceGUID(n4);
            }
            set2.add(cloneable);
            sFGUIDArray[i] = cloneable;
        }
        nhv.brk("~ [Alliance] sending guid response.");
        this.far.put(ghl2.bsi(), n4 + 1);
        cloneable = (ghm)this.MessageDelegator.aap(7190, this.getGUID(), ghl2.aej());
        ((ghm)cloneable).aae(ghl2.bsi());
        ((ghm)cloneable).ajcs = ghl2.ajcs;
        ((ghm)cloneable).fux = sFGUIDArray;
        this.MessageDelegator.abc((SFMessageBase)cloneable);
    }

    private void aaa(gim gim2) {
        gin gin2 = (gin)this.MessageDelegator.aap(7202, this.getGUID(), gim2.aej());
        gin2.nhn = gim2.nhn;
        gin2.fjt = this.fao++;
        this.MessageDelegator.abc(gin2);
    }

    private void aaa(ghd ghd2) {
        amx amx2 = this.ais(ghd2.aej().getNodeID());
        if (amx2 != null) {
            ++amx2.fgk;
        } else assert (false);
    }

    private void aaa(ghe ghe2) {
        amx amx2 = this.ais(ghe2.aej().getNodeID());
        if (amx2 != null) {
            --amx2.fgk;
        } else assert (false);
    }

    private void aaa(ghf ghf2) {
        if (this.fas.containsKey(ghf2.esz)) {
            nhv.aav(5, "SFGLDPersistenceManager", "handlePersistenceManagerDeleteClanRequest: Already deleting clan " + String.valueOf(ghf2.esz));
            ghg ghg2 = (ghg)this.MessageDelegator.aap(7219, this.getGUID(), ghf2.aej());
            ghg2.esz = ghf2.esz;
            ghg2.nhn = ghf2.nhn;
            ghg2.fte = "Already deleting clan";
            this.MessageDelegator.abc(ghg2);
            return;
        }
        this.fas.put(ghf2.esz, ghf2);
        ang ang2 = (ang)this.aaf(new ang());
        ang2.aaa(ghf2.esz, ghf2.fjk, ghf2.fjl, ghf2.fjm, ghf2.fjn, ghf2.fjo, ghf2.fjp);
        this.aag(ang2);
    }

    private void aaa(ang ang2) {
        ghf ghf2 = (ghf)this.fas.remove(ang2.auz());
        if (ghf2 == null) {
            nhv.aav(5, "SFGLDPersistenceManager", "handleDeleteOneClanWorkerCompleted: No pending delete request for clan " + String.valueOf(ang2.auz()));
            assert (false);
        } else {
            if (ang2.bmf() == null) {
                this.abp(ghf2.esz, ghf2.fjk);
            }
            ghg ghg2 = (ghg)this.MessageDelegator.aap(7219, this.getGUID(), ghf2.aej());
            ghg2.nhn = ghf2.nhn;
            ghg2.esz = ghf2.esz;
            ghg2.fte = ang2.bmf();
            this.MessageDelegator.abc(ghg2);
        }
        this.aae(ang2);
    }

    private void abp(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            return;
        }
        List list = (List)this.fay.remove(sFGUID);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n = 0;
        for (bpi bpi2 : list) {
            if (bpi2 == null || bpi2.era() == null) continue;
            fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.getGUID(), bpi2.era());
            fbq2.blt(bpb.clmf);
            fbq2.ahp(sFGUID);
            fbq2.bgu(sFGUID);
            fbq2.cbh(string);
            this.MessageDelegator.abc(fbq2);
            ++n;
        }
        nhv.aav(2, "SFGLDPersistenceManager", "releaseGlyphsOfDeletedClan() clan " + String.valueOf(sFGUID) + " ('" + string + "') deleted: released " + n + " glyph(s) from the persistence map");
    }

    private boolean bli() {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return false;
        }
        if (this.faw == null) {
            return false;
        }
        return this.faw.blc() <= 0;
    }

    public final void blj() {
        if (this.fam) {
            this.adz("startLoad: Loading already started");
            return;
        }
        this.fam = true;
        int n = 0;
        for (amx amx2 : this.fal) {
            ghr ghr2 = (ghr)this.MessageDelegator.aap(7170, this.GUID, new SFGUID(amx2.fgj.NodeID, net.tzr.getObjectSpaceGUID(), net.tzr.getObjectGUID()));
            ghr2.fbd = n++;
            ghr2.fbe = this.fal.length;
            this.MessageDelegator.abc(ghr2);
        }
        this.fav = (aqh)this.aaf(new aqh());
        this.fav.aaa(false, false, "SELECT MAX(CharacterID) FROM historic_characters");
        this.aag(this.fav);
    }

    private void blk() {
        if (this.fat.bme()) {
            nhv.aav(5, "SFGLDPersistenceManager", "Startup worker failed: " + this.fat.bmf());
            this.adz("Startup worker failed");
        } else {
            nhv.aav(3, "SFGLDPersistenceManager", "handleStartupWorkerCompleted: Startup worker completed");
            this.fan = true;
        }
        this.aae(this.fat);
        this.fat = null;
        this.fap = this.MessageDelegator.fcs().TotalTime;
        this.faw = (aog)this.aaf(new aog());
        this.aag(this.faw);
        this.bll();
    }

    public void bll() {
        for (ghy ghy2 : this.faz.values()) {
            this.MessageDelegator.abf(ghy2);
        }
    }

    private final void aab(git git2) {
        if (git2.fte != null) {
            nhv.aav(5, "SFGLDPersistenceManager", "handlePersistenceManagerSaveAllRequest(): Periodic save failed: " + git2.fte);
        } else {
            nhv.aav(3, "SFGLDPersistenceManager", "handlePersistenceManagerSaveAllRequest(): Periodic save completed.");
        }
    }

    private final void aaa(gis gis2) {
        if (this.fau != null) {
            git git2 = (git)this.MessageDelegator.aap(7176, this.getGUID(), gis2.aej());
            git2.agf = false;
            git2.fte = "Save already in progress";
            this.MessageDelegator.abc(git2);
            return;
        }
        if (!this.bli()) {
            this.MessageDelegator.abg(gis2);
            return;
        }
        this.fap = this.MessageDelegator.fcs().TotalTime;
        this.fax = gis2;
        this.fau = (aoe)this.aaf(new aoe(this.fal));
        this.aag(this.fau);
    }

    private final void blm() {
        git git2 = (git)this.MessageDelegator.aap(7176, this.getGUID(), this.fax.aej());
        if (this.fau.bme()) {
            git2.agf = false;
            git2.fte = this.fau.bmf();
        } else {
            git2.agf = true;
            git2.fte = null;
        }
        this.aae(this.fau);
        this.fau = null;
        this.fax = null;
        this.MessageDelegator.abc(git2);
    }

    public final boolean bln() {
        return this.fau != null;
    }

    private final void aaa(gjc gjc2) {
        gjd gjd2 = (gjd)this.MessageDelegator.aap(7215, this.getGUID(), gjc2.aej());
        gjd2.Flags = 0;
        if ((gjc2.Flags & 1) != 0) {
            gjd2.Flags |= 1;
            if (this.faw == null) {
                gjd2.fqh = true;
            } else {
                this.faw.aeh(gjc2.fqh);
                gjd2.fqh = this.faw.bqr();
            }
        }
        if ((gjc2.Flags & 0x8000) != 0) {
            gjd2.Flags |= 0x8000;
            gjd2.fdc = amr.fdc = gjc2.fdc;
        }
        if ((gjc2.Flags & 0x10000) != 0) {
            gjd2.Flags |= 0x10000;
            gjd2.ajem = amr.fdd = Math.max(gjc2.ajem, 30.0);
        }
        if ((gjc2.Flags & 2) != 0) {
            gjd2.Flags |= 2;
            if (this.faw == null) {
                gjd2.ajdy = true;
            } else {
                this.faw.aei(gjc2.ajdy);
                gjd2.ajdy = this.faw.bqs();
            }
        }
        if ((gjc2.Flags & 4) != 0) {
            gjd2.Flags |= 4;
            if (this.faw == null) {
                gjd2.ajdz = 60.0;
            } else {
                this.faw.aaq(Math.max(gjc2.ajdz, 1.0));
                gjd2.ajdz = this.faw.bqt();
            }
        }
        if ((gjc2.Flags & 0x20000) != 0) {
            gjd2.Flags |= 0x20000;
            if (this.faw == null) {
                gjd2.ajen = true;
            } else {
                this.faw.aei(gjc2.ajen);
                gjd2.ajen = this.faw.bra();
            }
        }
        if ((gjc2.Flags & 0x40000) != 0) {
            gjd2.Flags |= 0x40000;
            if (this.faw == null) {
                gjd2.ajeo = 180.0;
            } else {
                this.faw.aaq(Math.max(gjc2.ajeo, 1.0));
                gjd2.ajeo = this.faw.brb();
            }
        }
        if ((gjc2.Flags & 8) != 0) {
            gjd2.Flags |= 8;
            gjd2.ajea = amr.fck = Math.max(gjc2.ajea, 1);
        }
        if ((gjc2.Flags & 0x10) != 0) {
            gjd2.Flags |= 0x10;
            if (this.faw == null) {
                gjd2.ajeb = true;
            } else {
                this.faw.aej(gjc2.ajeb);
                gjd2.ajeb = this.faw.bqu();
            }
        }
        if ((gjc2.Flags & 0x20) != 0) {
            gjd2.Flags |= 0x20;
            if (this.faw == null) {
                gjd2.ajec = 60.0;
            } else {
                this.faw.aar(Math.max(gjc2.ajec, 1.0));
                gjd2.ajec = this.faw.bqv();
            }
        }
        if ((gjc2.Flags & 0x40) != 0) {
            gjd2.Flags |= 0x40;
            gjd2.ajed = amr.fcm = Math.max(gjc2.ajed, 1);
        }
        if ((gjc2.Flags & 0x80) != 0) {
            gjd2.Flags |= 0x80;
            if (this.faw == null) {
                gjd2.ajee = true;
            } else {
                this.faw.aek(gjc2.ajee);
                gjd2.ajee = this.faw.bqw();
            }
        }
        if ((gjc2.Flags & 0x100) != 0) {
            gjd2.Flags |= 0x100;
            if (this.faw == null) {
                gjd2.ajef = 60.0;
            } else {
                this.faw.aas(Math.max(gjc2.ajef, 1.0));
                gjd2.ajef = this.faw.bqx();
            }
        }
        if ((gjc2.Flags & 0x800) != 0) {
            gjd2.Flags |= 0x800;
            gjd2.ajei = amr.fcf = Math.max(gjc2.ajei, 1);
        }
        if ((gjc2.Flags & 0x200) != 0) {
            gjd2.Flags |= 0x200;
            gjd2.ajeg = amr.fch = Math.max(gjc2.ajeg, 0);
        }
        if ((gjc2.Flags & 0x400) != 0) {
            gjd2.Flags |= 0x400;
            gjd2.ajeh = amr.fci = Math.max(gjc2.ajeh, 0);
        }
        if ((gjc2.Flags & 0x1000) != 0) {
            gjd2.Flags |= 0x1000;
            if (this.faw == null) {
                gjd2.ajej = true;
            } else {
                this.faw.ael(gjc2.ajej);
                gjd2.ajej = this.faw.bqy();
            }
        }
        if ((gjc2.Flags & 0x2000) != 0) {
            gjd2.Flags |= 0x2000;
            if (this.faw == null) {
                gjd2.ajek = 60.0;
            } else {
                this.faw.aat(Math.max(gjc2.ajek, 1.0));
                gjd2.ajek = this.faw.bqz();
            }
        }
        if ((gjc2.Flags & 0x4000) != 0) {
            gjd2.Flags |= 0x4000;
            gjd2.ajel = amr.fco = Math.max(gjc2.ajel, 1);
        }
        this.MessageDelegator.abc(gjd2);
    }

    private final void aaa(ghn ghn2) {
        gho gho2 = (gho)this.MessageDelegator.aap(7217, this.getGUID(), ghn2.aej());
        gho2.Flags = 0;
        if ((ghn2.Flags & 1) != 0) {
            gho2.Flags |= 1;
            gho2.fqh = this.faw == null ? true : this.faw.bqr();
        }
        if ((ghn2.Flags & 0x8000) != 0) {
            gho2.Flags |= 0x8000;
            gho2.fdc = amr.fdc;
        }
        if ((ghn2.Flags & 0x10000) != 0) {
            gho2.Flags |= 0x10000;
            gho2.ajem = amr.fdd;
        }
        if ((ghn2.Flags & 2) != 0) {
            gho2.Flags |= 2;
            gho2.ajdy = this.faw == null ? true : this.faw.bqs();
        }
        if ((ghn2.Flags & 4) != 0) {
            gho2.Flags |= 4;
            gho2.ajdz = this.faw == null ? 0.0 : this.faw.bqt();
        }
        if ((ghn2.Flags & 8) != 0) {
            gho2.Flags |= 8;
            gho2.ajea = amr.fck;
        }
        if ((ghn2.Flags & 0x10) != 0) {
            gho2.Flags |= 0x10;
            gho2.ajeb = this.faw == null ? true : this.faw.bqu();
        }
        if ((ghn2.Flags & 0x20) != 0) {
            gho2.Flags |= 0x20;
            gho2.ajec = this.faw == null ? 0.0 : this.faw.bqv();
        }
        if ((ghn2.Flags & 0x40) != 0) {
            gho2.Flags |= 0x40;
            gho2.ajed = amr.fcm;
        }
        if ((ghn2.Flags & 0x80) != 0) {
            gho2.Flags |= 0x80;
            gho2.ajee = this.faw == null ? true : this.faw.bqw();
        }
        if ((ghn2.Flags & 0x100) != 0) {
            gho2.Flags |= 0x100;
            gho2.ajef = this.faw == null ? 0.0 : this.faw.bqx();
        }
        if ((ghn2.Flags & 0x800) != 0) {
            gho2.Flags |= 0x800;
            gho2.ajei = amr.fcf;
        }
        if ((ghn2.Flags & 0x200) != 0) {
            gho2.Flags |= 0x200;
            gho2.ajeg = amr.fch;
        }
        if ((ghn2.Flags & 0x400) != 0) {
            gho2.Flags |= 0x400;
            gho2.ajeh = amr.fci;
        }
        if ((ghn2.Flags & 0x1000) != 0) {
            gho2.Flags |= 0x1000;
            gho2.ajej = this.faw == null ? true : this.faw.bqy();
        }
        if ((ghn2.Flags & 0x2000) != 0) {
            gho2.Flags |= 0x2000;
            gho2.ajek = this.faw == null ? 0.0 : this.faw.bqz();
        }
        if ((ghn2.Flags & 0x4000) != 0) {
            gho2.Flags |= 0x4000;
            gho2.ajel = amr.fco;
        }
        this.MessageDelegator.abc(gho2);
    }

    public amx[] blo() {
        return this.fal;
    }

    private void aab(gvu gvu2) {
        for (amx amx2 : this.fal) {
            gvu gvu3 = (gvu)this.MessageDelegator.aap(11113, this.getGUID(), net.acu(net.tzr, amx2.fgj.NodeID));
            gvu3.dbz = gvu2.dbz;
            this.MessageDelegator.abc(gvu3);
        }
    }
}

