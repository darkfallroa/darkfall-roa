// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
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

public class jao
extends crn {
    private ibt[] Xm;
    private boolean jtB = false;
    private boolean jtC = false;
    private int jtD = 0;
    private double jtE = 0.0;
    private Map jtF = kvs.cgz();
    private Map jtG = kvs.cgz();
    private Map jtH = kvs.cgz();
    private dz jtI;
    private jhj jtJ;
    private kqx jtK;
    private hke jtL;
    private hrg jtM = null;

    public void a(SFNodeInfo[] sFNodeInfoArray) {
        assert (this.Xm == null);
        TreeMap treeMap = kvs.cgJ();
        for (SFNodeInfo sFNodeInfo : sFNodeInfoArray) {
            treeMap.put(sFNodeInfo.NodeID, new ibt(sFNodeInfo));
        }
        this.Xm = treeMap.values().toArray(new ibt[treeMap.size()]);
        this.jtI = (dz)this.c(new dz(this.Xm, this));
    }

    public void a(SFPersistenceStorableCategory sFPersistenceStorableCategory, Collection collection) {
        if (this.jtF.containsKey((Object)sFPersistenceStorableCategory)) {
            dkh.c(5, "SFGLDPersistenceManager", "setCategoryGUIDs: Already have GUIDs for " + (Object)((Object)sFPersistenceStorableCategory));
            assert (false);
            return;
        }
        TreeSet treeSet = kvs.cgK();
        treeSet.addAll(collection);
        this.jtF.put(sFPersistenceStorableCategory, treeSet);
    }

    public Collection e(SFPersistenceStorableCategory sFPersistenceStorableCategory) {
        Set set = (Set)this.jtF.get((Object)sFPersistenceStorableCategory);
        if (set == null) {
            dkh.c(5, "SFGLDPersistenceManager", "getCategoryGUIDs: No Category GUIDs for " + (Object)((Object)sFPersistenceStorableCategory));
            assert (false);
            return null;
        }
        return set;
    }

    public int bNO() {
        ibt ibt2 = null;
        boolean bl2 = false;
        for (ibt ibt3 : this.Xm) {
            if (ibt2 != null && ibt3.iIY >= ibt2.iIY) continue;
            ibt2 = ibt3;
        }
        return ibt2.iIX.NodeID;
    }

    public ibt EI(int n2) {
        for (ibt ibt2 : this.Xm) {
            if (ibt2.iIX.NodeID != n2) continue;
            return ibt2;
        }
        return null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.ab(sFGameTime);
    }

    private final void ab(SFGameTime sFGameTime) {
        if (!kit.btS) {
            return;
        }
        if (this.jtE < 1.0) {
            return;
        }
        if (sFGameTime.TotalTime - this.jtE < kit.ktC) {
            return;
        }
        this.jtE = sFGameTime.TotalTime;
        dkh.c(3, "SFGLDPersistenceManager", "checkPeriodicSaveTimer: Starting periodic save");
        hrg hrg2 = (hrg)this.MessageDelegator.a(7175, this.getGUID(), this.getGUID());
        hrg2.hxu = true;
        this.receiveMessage(hrg2);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        this.b(this.jtI);
        this.b(this.jtJ);
        this.b(this.jtK);
        this.b(this.jtL);
        super.cleanUp();
    }

    @Override
    protected void e(jqk jqk2) {
        if (jqk2 == this.jtK) {
            if (jqk2.bTC()) {
                dkh.c(5, "SFGLDPersistenceManager", "childWorkerCompleted: HistoricIDWorker failed: " + jqk2.bTD());
                this.fatalError("HistoricIDWorker worker failed");
                return;
            }
            cwa cwa2 = (cwa)this.jtK.ceJ().bxb()[0].bqM()[0];
            this.jtD = cwa2.amF() ? 10000000 : (cwa2.getValue() < 10000000 ? 10000000 : cwa2.getValue() + 1);
            this.d(this.jtI);
        } else if (jqk2 == this.jtI) {
            this.bNT();
        } else if (jqk2 == this.jtJ) {
            this.bNU();
        } else if (jqk2 instanceof lcg) {
            this.a((lcg)jqk2);
        } else {
            dkh.c(5, "SFGLDPersistenceManager", "childWorkerCompleted(): Unhandled child worker " + jqk2);
            assert (false);
        }
    }

    public final boolean bNP() {
        return this.jtB && !this.jtC;
    }

    public final boolean bNQ() {
        return this.jtC;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7175: {
                this.a((hrg)sFMessageBase);
                break;
            }
            case 7176: {
                this.b((bqt)sFMessageBase);
                break;
            }
            case 7189: {
                this.a((lrr)sFMessageBase);
                break;
            }
            case 7201: {
                this.a((qd)sFMessageBase);
                break;
            }
            case 7207: {
                this.a((kej)sFMessageBase);
                break;
            }
            case 7208: {
                this.a((cgo)sFMessageBase);
                break;
            }
            case 7214: {
                this.a((dsd)sFMessageBase);
                break;
            }
            case 7216: {
                this.a((jqe)sFMessageBase);
                break;
            }
            case 7218: {
                this.a((buz)sFMessageBase);
                break;
            }
            case 11113: {
                this.b((hmq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aiX() {
        dkh.c(3, "SFGLDPersistenceManager", "printStatus(): Load Started: " + this.jtB + " Load Completed: " + this.jtC + " StartupWorker: " + (this.jtI == null ? "null" : this.jtI) + " SaveAllWorker: " + (this.jtJ == null ? "null" : this.jtJ));
    }

    private final void a(lrr lrr2) {
        Cloneable cloneable;
        int n2 = lrr2.p().objectSpaceRangeBegin();
        int n3 = lrr2.p().objectSpaceRangeEnd();
        Integer n4 = (Integer)this.jtG.get((Object)lrr2.p());
        if (n4 == null) {
            n4 = n2;
        }
        int n5 = n4;
        Set set = (Set)this.jtF.get((Object)lrr2.p());
        if (set == null) {
            dkh.c(5, "SFGLDPersistenceManager", "handlePersistenceManagerGUIDAllocationRequestMessage: No GUIDs for " + (Object)((Object)lrr2.p()));
            assert (false);
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[lrr2.cxD];
        for (int i2 = 0; i2 < lrr2.cxD; ++i2) {
            cloneable = lrr2.p().getPersistenceGUID(n5);
            while (set.contains(cloneable)) {
                if (++n5 >= n3) {
                    dkh.c(5, "SFGLDPersistenceManager", "handlePersistenceManagerGUIDRequestMessage: Out of available GUIDs for " + (Object)((Object)lrr2.p()));
                    assert (false);
                    return;
                }
                cloneable = lrr2.p().getPersistenceGUID(n5);
            }
            set.add(cloneable);
            sFGUIDArray[i2] = cloneable;
        }
        this.jtG.put(lrr2.p(), n5 + 1);
        cloneable = (esm)this.MessageDelegator.a(7190, this.getGUID(), lrr2.cC());
        ((esm)cloneable).a(lrr2.p());
        ((esm)cloneable).fzX = lrr2.fzX;
        ((esm)cloneable).aCu = sFGUIDArray;
        this.MessageDelegator.d((SFMessageBase)cloneable);
    }

    private void a(qd qd2) {
        iaj iaj2 = (iaj)this.MessageDelegator.a(7202, this.getGUID(), qd2.cC());
        iaj2.bu = qd2.bu;
        iaj2.KM = this.jtD++;
        this.MessageDelegator.d(iaj2);
    }

    private void a(kej kej2) {
        ibt ibt2 = this.EI(kej2.cC().getNodeID());
        if (ibt2 != null) {
            ++ibt2.iIY;
        } else assert (false);
    }

    private void a(cgo cgo2) {
        ibt ibt2 = this.EI(cgo2.cC().getNodeID());
        if (ibt2 != null) {
            --ibt2.iIY;
        } else assert (false);
    }

    private void a(buz buz2) {
        if (this.jtH.containsKey(buz2.L)) {
            dkh.c(5, "SFGLDPersistenceManager", "handlePersistenceManagerDeleteClanRequest: Already deleting clan " + buz2.L);
            cbf cbf2 = (cbf)this.MessageDelegator.a(7219, this.getGUID(), buz2.cC());
            cbf2.L = buz2.L;
            cbf2.bu = buz2.bu;
            cbf2.ml = "Already deleting clan";
            this.MessageDelegator.d(cbf2);
            return;
        }
        this.jtH.put(buz2.L, buz2);
        lcg lcg2 = (lcg)this.c(new lcg());
        lcg2.a(buz2.L, buz2.K, buz2.cRU, buz2.cRV, buz2.cRW, buz2.cRX, buz2.cRY);
        this.d(lcg2);
    }

    private void a(lcg lcg2) {
        buz buz2 = (buz)this.jtH.remove(lcg2.nu());
        if (buz2 == null) {
            dkh.c(5, "SFGLDPersistenceManager", "handleDeleteOneClanWorkerCompleted: No pending delete request for clan " + lcg2.nu());
            assert (false);
        } else {
            cbf cbf2 = (cbf)this.MessageDelegator.a(7219, this.getGUID(), buz2.cC());
            cbf2.bu = buz2.bu;
            cbf2.L = buz2.L;
            cbf2.ml = lcg2.bTD();
            this.MessageDelegator.d(cbf2);
        }
        this.b(lcg2);
    }

    private boolean bNR() {
        if (this.MessageDelegator.aKm().bkz().cjP() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return false;
        }
        if (this.jtL == null) {
            return false;
        }
        return this.jtL.cmr() <= 0;
    }

    public final void bNS() {
        if (this.jtB) {
            this.fatalError("startLoad: Loading already started");
            return;
        }
        this.jtB = true;
        int n2 = 0;
        for (ibt ibt2 : this.Xm) {
            epx epx2 = (epx)this.MessageDelegator.a(7170, this.GUID, new SFGUID(ibt2.iIX.NodeID, bvd.cEh.getObjectSpaceGUID(), bvd.cEh.getObjectGUID()));
            epx2.dXV = n2++;
            epx2.dXW = this.Xm.length;
            this.MessageDelegator.d(epx2);
        }
        this.jtK = (kqx)this.c(new kqx());
        this.jtK.a(false, false, "SELECT MAX(CharacterID) FROM historic_characters");
        this.d(this.jtK);
    }

    private void bNT() {
        if (this.jtI.bTC()) {
            this.fatalError("Startup worker failed");
        } else {
            dkh.c(3, "SFGLDPersistenceManager", "handleStartupWorkerCompleted: Startup worker completed");
            this.jtC = true;
        }
        this.b(this.jtI);
        this.jtI = null;
        this.jtE = this.MessageDelegator.yx().TotalTime;
        this.jtL = (hke)this.c(new hke());
        this.d(this.jtL);
    }

    private final void b(bqt bqt2) {
        if (bqt2.ml != null) {
            dkh.c(5, "SFGLDPersistenceManager", "handlePersistenceManagerSaveAllRequest(): Periodic save failed: " + bqt2.ml);
        } else {
            dkh.c(3, "SFGLDPersistenceManager", "handlePersistenceManagerSaveAllRequest(): Periodic save completed.");
        }
    }

    private final void a(hrg hrg2) {
        if (this.jtJ != null) {
            bqt bqt2 = (bqt)this.MessageDelegator.a(7176, this.getGUID(), hrg2.cC());
            bqt2.fm = false;
            bqt2.ml = "Save already in progress";
            this.MessageDelegator.d(bqt2);
            return;
        }
        if (!this.bNR()) {
            this.MessageDelegator.y(hrg2);
            return;
        }
        this.jtE = this.MessageDelegator.yx().TotalTime;
        this.jtM = hrg2;
        this.jtJ = (jhj)this.c(new jhj(this.Xm));
        this.d(this.jtJ);
    }

    private final void bNU() {
        bqt bqt2 = (bqt)this.MessageDelegator.a(7176, this.getGUID(), this.jtM.cC());
        if (this.jtJ.bTC()) {
            bqt2.fm = false;
            bqt2.ml = this.jtJ.bTD();
        } else {
            bqt2.fm = true;
            bqt2.ml = null;
        }
        this.b(this.jtJ);
        this.jtJ = null;
        this.jtM = null;
        this.MessageDelegator.d(bqt2);
    }

    public final boolean bFX() {
        return this.jtJ != null;
    }

    private final void a(dsd dsd2) {
        awp awp2 = (awp)this.MessageDelegator.a(7215, this.getGUID(), dsd2.cC());
        awp2.Flags = 0;
        if ((dsd2.Flags & 1) != 0) {
            awp2.Flags |= 1;
            if (this.jtL == null) {
                awp2.btD = true;
            } else {
                this.jtL.lk(dsd2.btD);
                awp2.btD = this.jtL.brH();
            }
        }
        if ((dsd2.Flags & 0x8000) != 0) {
            awp2.Flags |= 0x8000;
            awp2.btS = kit.btS = dsd2.btS;
        }
        if ((dsd2.Flags & 0x10000) != 0) {
            awp2.Flags |= 0x10000;
            awp2.btT = kit.ktC = Math.max(dsd2.btT, 30.0);
        }
        if ((dsd2.Flags & 2) != 0) {
            awp2.Flags |= 2;
            if (this.jtL == null) {
                awp2.btE = true;
            } else {
                this.jtL.ll(dsd2.btE);
                awp2.btE = this.jtL.brI();
            }
        }
        if ((dsd2.Flags & 4) != 0) {
            awp2.Flags |= 4;
            if (this.jtL == null) {
                awp2.btF = 60.0;
            } else {
                this.jtL.aR(Math.max(dsd2.btF, 1.0));
                awp2.btF = this.jtL.brJ();
            }
        }
        if ((dsd2.Flags & 0x20000) != 0) {
            awp2.Flags |= 0x20000;
            if (this.jtL == null) {
                awp2.lHh = true;
            } else {
                this.jtL.ll(dsd2.lHh);
                awp2.lHh = this.jtL.cwm();
            }
        }
        if ((dsd2.Flags & 0x40000) != 0) {
            awp2.Flags |= 0x40000;
            if (this.jtL == null) {
                awp2.lHi = 180.0;
            } else {
                this.jtL.aR(Math.max(dsd2.lHi, 1.0));
                awp2.lHi = this.jtL.cwn();
            }
        }
        if ((dsd2.Flags & 8) != 0) {
            awp2.Flags |= 8;
            awp2.btG = kit.ktn = Math.max(dsd2.btG, 1);
        }
        if ((dsd2.Flags & 0x10) != 0) {
            awp2.Flags |= 0x10;
            if (this.jtL == null) {
                awp2.btH = true;
            } else {
                this.jtL.lm(dsd2.btH);
                awp2.btH = this.jtL.brK();
            }
        }
        if ((dsd2.Flags & 0x20) != 0) {
            awp2.Flags |= 0x20;
            if (this.jtL == null) {
                awp2.btI = 60.0;
            } else {
                this.jtL.aS(Math.max(dsd2.btI, 1.0));
                awp2.btI = this.jtL.brL();
            }
        }
        if ((dsd2.Flags & 0x40) != 0) {
            awp2.Flags |= 0x40;
            awp2.btJ = kit.ktp = Math.max(dsd2.btJ, 1);
        }
        if ((dsd2.Flags & 0x80) != 0) {
            awp2.Flags |= 0x80;
            if (this.jtL == null) {
                awp2.btK = true;
            } else {
                this.jtL.ln(dsd2.btK);
                awp2.btK = this.jtL.brM();
            }
        }
        if ((dsd2.Flags & 0x100) != 0) {
            awp2.Flags |= 0x100;
            if (this.jtL == null) {
                awp2.btL = 60.0;
            } else {
                this.jtL.aT(Math.max(dsd2.btL, 1.0));
                awp2.btL = this.jtL.brN();
            }
        }
        if ((dsd2.Flags & 0x800) != 0) {
            awp2.Flags |= 0x800;
            awp2.btO = kit.kti = Math.max(dsd2.btO, 1);
        }
        if ((dsd2.Flags & 0x200) != 0) {
            awp2.Flags |= 0x200;
            awp2.btM = kit.ktk = Math.max(dsd2.btM, 0);
        }
        if ((dsd2.Flags & 0x400) != 0) {
            awp2.Flags |= 0x400;
            awp2.btN = kit.ktl = Math.max(dsd2.btN, 0);
        }
        if ((dsd2.Flags & 0x1000) != 0) {
            awp2.Flags |= 0x1000;
            if (this.jtL == null) {
                awp2.btP = true;
            } else {
                this.jtL.lo(dsd2.btP);
                awp2.btP = this.jtL.brO();
            }
        }
        if ((dsd2.Flags & 0x2000) != 0) {
            awp2.Flags |= 0x2000;
            if (this.jtL == null) {
                awp2.btQ = 60.0;
            } else {
                this.jtL.aU(Math.max(dsd2.btQ, 1.0));
                awp2.btQ = this.jtL.brP();
            }
        }
        if ((dsd2.Flags & 0x4000) != 0) {
            awp2.Flags |= 0x4000;
            awp2.btR = kit.ktr = Math.max(dsd2.btR, 1);
        }
        this.MessageDelegator.d(awp2);
    }

    private final void a(jqe jqe2) {
        dot dot2 = (dot)this.MessageDelegator.a(7217, this.getGUID(), jqe2.cC());
        dot2.Flags = 0;
        if ((jqe2.Flags & 1) != 0) {
            dot2.Flags |= 1;
            dot2.btD = this.jtL == null ? true : this.jtL.brH();
        }
        if ((jqe2.Flags & 0x8000) != 0) {
            dot2.Flags |= 0x8000;
            dot2.btS = kit.btS;
        }
        if ((jqe2.Flags & 0x10000) != 0) {
            dot2.Flags |= 0x10000;
            dot2.btT = kit.ktC;
        }
        if ((jqe2.Flags & 2) != 0) {
            dot2.Flags |= 2;
            dot2.btE = this.jtL == null ? true : this.jtL.brI();
        }
        if ((jqe2.Flags & 4) != 0) {
            dot2.Flags |= 4;
            dot2.btF = this.jtL == null ? 0.0 : this.jtL.brJ();
        }
        if ((jqe2.Flags & 8) != 0) {
            dot2.Flags |= 8;
            dot2.btG = kit.ktn;
        }
        if ((jqe2.Flags & 0x10) != 0) {
            dot2.Flags |= 0x10;
            dot2.btH = this.jtL == null ? true : this.jtL.brK();
        }
        if ((jqe2.Flags & 0x20) != 0) {
            dot2.Flags |= 0x20;
            dot2.btI = this.jtL == null ? 0.0 : this.jtL.brL();
        }
        if ((jqe2.Flags & 0x40) != 0) {
            dot2.Flags |= 0x40;
            dot2.btJ = kit.ktp;
        }
        if ((jqe2.Flags & 0x80) != 0) {
            dot2.Flags |= 0x80;
            dot2.btK = this.jtL == null ? true : this.jtL.brM();
        }
        if ((jqe2.Flags & 0x100) != 0) {
            dot2.Flags |= 0x100;
            dot2.btL = this.jtL == null ? 0.0 : this.jtL.brN();
        }
        if ((jqe2.Flags & 0x800) != 0) {
            dot2.Flags |= 0x800;
            dot2.btO = kit.kti;
        }
        if ((jqe2.Flags & 0x200) != 0) {
            dot2.Flags |= 0x200;
            dot2.btM = kit.ktk;
        }
        if ((jqe2.Flags & 0x400) != 0) {
            dot2.Flags |= 0x400;
            dot2.btN = kit.ktl;
        }
        if ((jqe2.Flags & 0x1000) != 0) {
            dot2.Flags |= 0x1000;
            dot2.btP = this.jtL == null ? true : this.jtL.brO();
        }
        if ((jqe2.Flags & 0x2000) != 0) {
            dot2.Flags |= 0x2000;
            dot2.btQ = this.jtL == null ? 0.0 : this.jtL.brP();
        }
        if ((jqe2.Flags & 0x4000) != 0) {
            dot2.Flags |= 0x4000;
            dot2.btR = kit.ktr;
        }
        this.MessageDelegator.d(dot2);
    }

    public ibt[] bNV() {
        return this.Xm;
    }

    private void b(hmq hmq2) {
        for (ibt ibt2 : this.Xm) {
            hmq hmq3 = (hmq)this.MessageDelegator.a(11113, this.getGUID(), bvd.i(bvd.cEh, ibt2.iIX.NodeID));
            hmq3.kT = hmq2.kT;
            this.MessageDelegator.d(hmq3);
        }
    }
}

