// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$ShaderParams;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class lbg
extends ked
implements lct {
    public static final int kTL = 1;
    protected kul kTM = null;
    protected Map kTN = null;
    private Map kTO = kvs.cgz();
    private Map kTP = kvs.cgz();
    private kxp fgn = new kxp();
    private List kTQ = kvs.Il(5);
    private cnk dDt = new cnk();
    private boolean kTR = false;
    private boolean kTS = false;
    private boolean kTT = false;
    private boolean kTU = false;
    private boolean kTV = false;
    private boolean kTW = false;
    protected boolean kTX = false;
    private static dux ResourceTree = hsj.bvJ();
    private List kTY = kvs.Il(2);
    private List kTZ = kvs.Il(2);
    public boolean kUa = false;

    public final void cjR() {
        if (this.kmC && !this.kTX) {
            this.kTW = true;
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.kmD && !this.kmE) {
            assert (this.kmz.bu() != null);
            this.sendRemoveStatusObserverMessage(this.kmz.bu().getGUID());
        }
        if (this.kmC) {
            this.cjS();
        }
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        if (this.kTU) {
            return;
        }
        if (this.kTS) {
            this.cjZ();
            this.kTS = false;
            this.kTT = false;
        }
        if (this.kTW) {
            this.ckf();
            this.kTW = false;
        }
        if (this.kTR) {
            this.notifyListeners();
            this.kTR = false;
        }
        if (this.kTM != null) {
            this.kTM.cgt();
        }
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (!this.kmC);
        this.Active = false;
        this.Initialized = true;
        if (this.kmz != null && this.kmz.bu() != null && !this.kmD) {
            this.sendAddStatusObserverMessage(this.kmz.bu().getGUID());
        }
    }

    public final void bIP() {
        assert (this.Initialized);
        assert (!this.kmC);
        assert (this.kmz != null);
        assert (this.kmz.bu() != null);
        if (!this.kmD) {
            this.sendAddStatusObserverMessage(this.kmz.bu().getGUID());
        }
    }

    public final void ciJ() {
        assert (!this.kTU);
        this.kTU = true;
        if (this.kmC) {
            this.cjS();
            this.kmC = false;
            this.kTS = false;
            this.kTT = false;
            this.kTW = false;
            this.kTX = false;
        }
        if (this.kmD && !this.kmE) {
            assert (this.kmz.bu() != null);
            this.sendRemoveStatusObserverMessage(this.kmz.bu().getGUID());
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                brv brv2 = (brv)sFMessageBase;
                this.b(brv2.Li);
                break;
            }
            case 12294: {
                this.handleObserverObserveStatusMessage((kae)sFMessageBase);
                break;
            }
            case 16385: {
                this.a((ive)sFMessageBase);
                break;
            }
            case 16386: {
                this.a((cyp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void c(enm enm2) {
        assert (enm2 != null);
        this.b(enm2);
    }

    private void cjS() {
        assert (this.kmC);
        for (eec eec2 : this.eh.values()) {
            if (eec2.fgl) continue;
            assert (eec2.aAV() != null);
            assert (eec2.aAV().cip());
            this.e(eec2);
        }
        int n2 = this.ckb();
        for (int i2 = 0; i2 < n2; ++i2) {
            List list;
            ehy ehy2 = (ehy)this.kTO.get(i2);
            if (ehy2 == null || (list = ehy2.aCW()) == null) continue;
            av av2 = null;
            for (int i3 = 0; i3 < list.size(); ++i3) {
                jno jno2;
                exb exb2 = (exb)list.get(i3);
                jno jno3 = exb2.nc();
                if (jno3 instanceof kts) {
                    jno2 = (kts)jno3;
                    av2 = this.fgn.a(exb2.getAttachPointName(), ((kts)jno2).br);
                    if (av2 == null) {
                        continue;
                    }
                } else {
                    jno2 = (eec)jno3;
                    av2 = ((eec)jno2).aAV().a(exb2.getAttachPointName(), jno2.zr());
                    if (av2 == null) continue;
                }
                this.kTM.a(av2.bq, this.cp(), av2.bp, av2.AttachPointName, 0.0);
                this.kTM.o(av2.bp, exb2.getFileName());
                this.MessageDelegator.gA(av2.bq);
            }
        }
        if (this.ej != null) {
            this.cjW();
        }
    }

    private eec cjT() {
        for (eec eec2 : this.eh.values()) {
            if (!ResourceTree.isDescendant(eec2.ResourceType, lft.laG)) continue;
            return eec2;
        }
        return null;
    }

    private void a(ive ive2) {
        switch (ive2.bsq) {
            case 1: {
                if (ive2.bsq <= 0) {
                    return;
                }
                if (this.dDt.eG(ive2.cC())) {
                    return;
                }
                dsi dsi2 = new dsi();
                dsi2.NP = ive2.cC();
                this.dDt.a(dsi2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(cyp cyp2) {
        switch (cyp2.bsq) {
            case 1: {
                if (cyp2.bsq <= 0) {
                    return;
                }
                if (!this.dDt.eG(cyp2.cC())) {
                    return;
                }
                this.dDt.eH(cyp2.cC());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void handleObserverObserveStatusMessage(kae kae2) {
        int n2;
        assert (this.Initialized);
        assert (!this.kmC);
        if (kae2.bu == -1) {
            return;
        }
        if (kae2.jXC == null) {
            return;
        }
        if (!this.kmD) {
            return;
        }
        if (this.kmF == 0) {
            return;
        }
        assert (this.kmD) : this.GUID;
        assert (this.kmz != null);
        assert (this.kmF > 0);
        if (this.kmF != kae2.bu) {
            return;
        }
        boolean bl2 = true;
        if (this.kmz.bu() == null) {
            bl2 = false;
        } else if (!kae2.jXC.equals(this.kmz.bu().getGUID())) {
            bl2 = false;
        } else if (!this.kmz.bu().isReadyToRun()) {
            bl2 = false;
        }
        if (!bl2) {
            return;
        }
        if (this.kTU) {
            this.kTU = false;
        }
        if (lft.Kn(this.kmz.br()) && !lft.Kn(n2 = lft.rz(this.kmz.bu().getFileName()))) {
            this.kTX = true;
            this.kmA = null;
        }
        this.aMX();
    }

    private void notifyListeners() {
        if (this.dDt.ahU().isEmpty()) {
            return;
        }
        eec eec2 = this.cjT();
        List list = this.dDt.ahU();
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dsi dsi2 = (dsi)list.get(i2);
            eje eje2 = (eje)this.MessageDelegator.a(20739, this.GUID, dsi2.NP);
            if (eec2 != null) {
                eje2.foB = eec2.ResourceType;
            }
            if (this.ej != null) {
                eje2.fmz = this.ej.ResourceType;
                eje2.cRu = this.ej.cRu;
            }
            this.MessageDelegator.w(eje2);
        }
    }

    protected abstract void Ew(int var1);

    private void a(dnq dnq2) {
        eec eec2;
        assert (dnq2 != null);
        assert (dnq2.tj > 0);
        assert (dnq2.aGI > 0);
        eec eec3 = dnq2.exb;
        assert (eec3 != null);
        assert (eec3.GUID != null);
        assert (eec3.ResourceType > 0);
        if (!this.Initialized || !this.kmC) {
            if ((dnq2.aGI & 4) > 0) {
                eec eec4 = (eec)this.eh.remove(eec3.GUID);
                if (eec4 == null) {
                    // empty if block
                }
                return;
            }
            eec3.aAW();
            this.eh.put(eec3.GUID, eec3);
            return;
        }
        if (ResourceTree.isDescendant(eec3.ResourceType, lft.laG)) {
            this.kTR = true;
        }
        if ((dnq2.aGI & 1) > 0 && (eec2 = (eec)this.eh.get(eec3.GUID)) == null) {
            this.c(eec3);
        }
        if ((dnq2.aGI & 2) > 0 && !this.eh.containsKey(eec3.GUID)) {
            this.c(eec3);
        }
        if ((dnq2.aGI & 8) > 0 && (dnq2.aGI & 0x20) > 0) {
            eec2 = (eec)this.eh.get(eec3.GUID);
            if (eec2 == null) {
                return;
            }
            eec2.fgm = eec3.fgm;
            this.cjR();
        }
        if ((dnq2.aGI & 4) > 0) {
            eec2 = (eec)this.eh.remove(eec3.GUID);
            if (eec2 == null) {
                return;
            }
            if (eec3.fgl) {
                kzt kzt2 = (kzt)this.kTP.remove(eec3.GUID);
                if (kzt2 == null) {
                    return;
                }
            } else {
                this.e(eec2);
            }
        }
        this.kTS = true;
    }

    private void a(hlv hlv2) {
        kts kts2;
        assert (hlv2 != null);
        assert (hlv2.tj > 0);
        assert (hlv2.aGI > 0);
        cex cex2 = (cex)ResourceTree.pi(hlv2.ResourceType);
        if (cex2 == null) {
            return;
        }
        if ((hlv2.aGI & 1) > 0) {
            kts2 = new kts();
            kts2.GUID = this.GUID;
            kts2.ResourceType = cex2.getType();
            kts2.br = cex2.zr();
            kts kts3 = (kts)this.ei.get((Object)kts2.br);
            if (kts3 != null && !this.kUa) {
                return;
            }
            this.ei.put(kts2.br, kts2);
        } else if ((hlv2.aGI & 8) > 0) {
            kts2 = (kts)this.ei.get((Object)cex2.zr());
            if (kts2 == null) {
                if (this.kUa) {
                    kts2 = new kts();
                    kts2.GUID = this.GUID;
                    kts2.ResourceType = cex2.getType();
                    kts2.br = cex2.zr();
                    this.ei.put(kts2.br, kts2);
                } else {
                    return;
                }
            }
            kts2.ResourceType = cex2.getType();
            kts2.br = cex2.zr();
        }
        if ((hlv2.aGI & 4) > 0) {
            kts2 = new kts();
            kts2.ResourceType = cex2.getType();
            kts2.br = cex2.zr();
            if (this.ei.remove((Object)kts2.br) == null) {
                return;
            }
        }
        this.kTS = true;
        this.kTT = true;
    }

    private void b(enm enm2) {
        assert (enm2 != null);
        switch (enm2.tj) {
            case 1: {
                int n2 = ((kyx)enm2).Value;
                this.Ew(n2);
                break;
            }
            case 2: {
                this.ab(((vk)enm2).TY);
                break;
            }
            case 3: {
                this.ac(((vk)enm2).TY);
                break;
            }
            default: {
                if (enm2 instanceof dnq) {
                    this.a((dnq)enm2);
                    break;
                }
                if (enm2 instanceof hlv) {
                    this.a((hlv)enm2);
                    break;
                }
                if (enm2 instanceof vp) {
                    this.a((vp)enm2);
                    break;
                }
                return;
            }
        }
    }

    private void b(enm[] enmArray) {
        assert (enmArray != null);
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.b(enmArray[i2]);
        }
    }

    private void a(vp vp2) {
        boolean bl2;
        assert (vp2 != null);
        assert (vp2.tj > 0);
        assert (vp2.aGI > 0);
        kfq kfq2 = vp2.Ub;
        assert (kfq2 != null);
        assert (kfq2.GUID != null);
        assert (kfq2.ResourceType > 0);
        if (!this.Initialized || !this.kmC) {
            if (this.ej != null && (vp2.aGI & 4) > 0) {
                this.ej = null;
                return;
            }
            this.ej = vp2.Ub;
            this.ej.aAW();
            return;
        }
        this.kTR = true;
        if ((vp2.aGI & 1) > 0) {
            bl2 = true;
            if (this.ej != null) {
                if (this.ej.GUID.equals(kfq2.GUID)) {
                    bl2 = false;
                } else {
                    this.cjW();
                    this.ej = null;
                }
            }
            if (bl2) {
                assert (this.ej == null);
                this.ej = vp2.Ub;
                this.ej.aAW();
                this.cjV();
                this.cjR();
            }
        }
        if ((vp2.aGI & 2) > 0) {
            bl2 = true;
            if (this.ej != null) {
                if (this.ej.GUID.equals(kfq2.GUID)) {
                    bl2 = false;
                } else {
                    this.cjW();
                    this.ej = null;
                }
            }
            if (bl2) {
                assert (this.ej == null);
                this.ej = vp2.Ub;
                this.ej.aAW();
                this.cjV();
                this.cjR();
            }
        }
        if ((vp2.aGI & 8) > 0) {
            if (this.ej == null) {
                return;
            }
            if (!this.ej.GUID.equals(kfq2.GUID)) {
                return;
            }
            if ((vp2.aGI & 0x20) > 0) {
                if (this.ej.fgm == kfq2.fgm) {
                    // empty if block
                }
                this.ej.fgm = kfq2.fgm;
                this.cjR();
            }
            if (!((vp2.aGI & 0x800) <= 0 || this.ej.aAV().cip() && this.ej.cRu)) {
                hb hb2;
                igg igg2;
                int n2;
                this.ej.cRu = kfq2.cRu;
                double d2 = 1.36;
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(this.ej.ResourceType);
                if (sFInventoryConstants$WeaponTypes != null && (n2 = jcn.b(sFInventoryConstants$WeaponTypes)) >= 0 && this.bYg() != null && this.bYg().bu() != null && this.bYg().bu() instanceof igg && (igg2 = (igg)this.bYg().bu()).bEa() != null && (hb2 = igg2.bEa().FF(n2 &= 0xFFFF)) != null) {
                    d2 = (double)hb2.fl() * 0.8;
                }
                this.bS(d2);
            }
            if ((vp2.aGI & 0x1000) > 0 && (!this.ej.aAV().cip() || this.ej.cRu)) {
                this.ej.cRu = kfq2.cRu;
                this.cjX();
            }
        }
        if ((vp2.aGI & 4) > 0) {
            if (this.ej == null) {
                return;
            }
            if (!this.ej.GUID.equals(kfq2.GUID)) {
                return;
            }
            this.cjW();
            this.ej = null;
        }
    }

    protected final void cjU() {
        assert (this.Initialized);
        if (!this.eh.isEmpty()) {
            for (eec eec2 : this.eh.values()) {
                assert (eec2.aAV() != null);
                assert (!eec2.aAV().cip());
                if (eec2.fgl) {
                    irl irl2 = new irl(eec2.ResourceType);
                    kzt kzt2 = (kzt)this.kmA.get(irl2);
                    if (kzt2 == null) {
                        return;
                    }
                    kzt2 = kzt2.cji();
                    kzt2.a(eec2);
                    this.kTP.put(eec2.GUID, kzt2);
                    continue;
                }
                this.d(eec2);
            }
        }
        if (this.ej != null) {
            this.cjV();
            this.cjR();
        }
        this.kTR = true;
    }

    private void c(eec eec2) {
        assert (eec2 != null);
        assert (eec2.aAV() == null);
        eec2.aAW();
        this.eh.put(eec2.GUID, eec2);
        if (eec2.fgl) {
            irl irl2 = new irl(eec2.ResourceType);
            kzt kzt2 = (kzt)this.kmA.get(irl2);
            if (kzt2 == null) {
                return;
            }
            kzt2 = kzt2.cji();
            kzt2.a(eec2);
            this.kTP.put(eec2.GUID, kzt2);
        } else {
            this.d(eec2);
        }
    }

    private void d(eec eec2) {
        assert (eec2 != null);
        assert (!eec2.fgl);
        assert (!eec2.aAV().cip());
        String[] stringArray = ctf.a(this.kmB, eec2.ResourceType, true);
        if (stringArray == null) {
            return;
        }
        this.a(eec2, stringArray, true, 0.0);
    }

    private void cjV() {
        assert (this.ej != null);
        assert (!this.ej.aAV().cip());
        String[] stringArray = ctf.a(this.kmB, this.ej.ResourceType, this.ej.cRu);
        if (stringArray == null) {
            return;
        }
        this.a(this.ej, stringArray, true, 0.0);
    }

    private void e(eec eec2) {
        assert (eec2 != null);
        assert (!eec2.fgl);
        String[] stringArray = ctf.a(this.kmB, eec2.ResourceType, true);
        if (stringArray == null) {
            return;
        }
        this.b(eec2, stringArray, true, 0.0);
    }

    private void cjW() {
        assert (this.ej != null);
        if (!this.ej.aAV().cip()) {
            return;
        }
        String[] stringArray = ctf.a(this.kmB, this.ej.ResourceType, this.ej.cRu);
        if (stringArray == null) {
            return;
        }
        this.b(this.ej, stringArray, true, 0.0);
    }

    private void bS(double d2) {
        String[] stringArray;
        assert (this.ej != null);
        assert (this.ej.cRu);
        if (this.ej.aAV().cip()) {
            stringArray = ctf.a(this.kmB, this.ej.ResourceType, false);
            if (stringArray == null) {
                return;
            }
            this.b(this.ej, stringArray, false, d2);
        }
        if ((stringArray = ctf.a(this.kmB, this.ej.ResourceType, true)) == null) {
            return;
        }
        this.a(this.ej, stringArray, false, d2);
    }

    private void cjX() {
        String[] stringArray;
        assert (this.ej != null);
        assert (!this.ej.cRu);
        if (this.ej.aAV().cip()) {
            stringArray = ctf.a(this.kmB, this.ej.ResourceType, true);
            if (stringArray == null) {
                return;
            }
            this.b(this.ej, stringArray, false, 0.0);
        }
        if ((stringArray = ctf.a(this.kmB, this.ej.ResourceType, false)) == null) {
            return;
        }
        this.a(this.ej, stringArray, false, 0.0);
    }

    private void a(jno jno2, String[] stringArray, boolean bl2, double d2) {
        assert (jno2 != null);
        assert (stringArray != null);
        assert (stringArray.length > 0);
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            dqc dqc2 = (dqc)this.kTN.get(stringArray[i2]);
            if (dqc2 == null) {
                return;
            }
            cex cex2 = (cex)ResourceTree.pi(jno2.ResourceType);
            assert (cex2 != null);
            av av2 = new av();
            av2.AttachPointName = dqc2.getName();
            av2.bq = this.MessageDelegator.DT();
            av2.br = cex2.zr();
            if (bl2) {
                bdf bdf2;
                av2.bp = this.MessageDelegator.DT();
                if (i2 == 0) {
                    jno2.aAV().kPj = av2.bp;
                    bdf2 = pj.a(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
                    bdf2.setGUID(av2.bp);
                    bdf2.setFileName(cex2.bv());
                    bdf2.setPosition(this.ahN());
                    bdf2.setRotation(new jei());
                    this.MessageDelegator.a(bdf2);
                    this.kTM.a(av2.bq, this.cp(), av2.bp, 2, dqc2, d2);
                } else {
                    jno2.aAV().kPk = av2.bp;
                    bdf2 = pj.a(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
                    bdf2.setGUID(av2.bp);
                    bdf2.setFileName(cex2.bv());
                    bdf2.setPosition(this.ahN());
                    bdf2.setRotation(new jei());
                    this.MessageDelegator.a(bdf2);
                    this.kTM.a(av2.bq, this.cp(), av2.bp, 2, dqc2, d2);
                }
            } else {
                av2.bp = i2 == 0 ? jno2.aAV().kPj : jno2.aAV().kPk;
                if (av2.bp == null) {
                    return;
                }
                this.kTM.a(av2.bq, this.cp(), av2.bp, 2, dqc2, d2);
            }
            jno2.aAV().a(av2);
        }
    }

    private void b(jno jno2, String[] stringArray, boolean bl2, double d2) {
        assert (jno2 != null);
        assert (stringArray != null);
        assert (stringArray.length > 0);
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            dqc dqc2 = (dqc)this.kTN.get(stringArray[i2]);
            if (dqc2 == null) {
                return;
            }
            av av2 = jno2.aAV().a(stringArray[i2], jno2.zr());
            if (av2 == null) {
                return;
            }
            this.kTM.a(av2.bq, this.cp(), av2.bp, av2.AttachPointName, d2);
            if (bl2) {
                cex cex2 = (cex)ResourceTree.pi(jno2.ResourceType);
                assert (cex2 != null);
                this.kTM.o(av2.bp, cex2.bv());
            }
            jno2.aAV().b(av2);
            this.MessageDelegator.gA(av2.bq);
        }
    }

    protected final void cjY() {
        assert (this.kmC);
        irl irl2 = null;
        if (ResourceTree.isDescendant(this.ajt(), lft.kYX)) {
            irl2 = new rv(this.ajt(), this.bYl());
            this.kTV = true;
        } else {
            irl2 = new irl(this.ajt());
            this.kTV = false;
        }
        kzt kzt2 = (kzt)this.kmA.get(irl2);
        if (kzt2 == null) {
            return;
        }
        kzt2 = kzt2.cji();
        this.kTP.put(this.GUID, kzt2);
        this.oy(true);
        if (!this.eh.isEmpty()) {
            for (eec eec2 : this.eh.values()) {
                if (!eec2.fgl) continue;
                irl2 = new irl(eec2.ResourceType);
                kzt2 = (kzt)this.kmA.get(irl2);
                if (kzt2 == null) {
                    return;
                }
                kzt2 = kzt2.cji();
                kzt2.a(eec2);
                this.kTP.put(eec2.GUID, kzt2);
            }
        }
        this.Active = true;
        this.kTS = true;
    }

    private void a(ehy ehy2, ehy ehy3, boolean bl2) {
        Object object;
        Object object2;
        Object object3;
        assert (ehy2 != null);
        this.kTY.clear();
        this.kTZ.clear();
        sd[] sdArray = ehy2.bQl();
        boolean bl3 = false;
        boolean bl4 = false;
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object4;
            object3 = sdArray[i2].mZ();
            bl3 = ehy3 == null || bl2 ? true : (object2 = ehy3.Fh(((cc)object3).aQ())) != null && !((sd)object2).mZ().equals(object3);
            if (bl3) {
                object2 = new inp();
                ((inp)object2).dK(ehy2.wc());
                ((cyw)object2).p(((cc)object3).aQ());
                ((cyw)object2).a(((cc)object3).aT());
                this.kTY.add(object2);
            }
            object2 = sdArray[i2].na();
            bl4 = ehy3 == null || bl2 ? true : (object = ehy3.Fh(((cc)object3).aQ())) != null && !((sd)object).na().equals(object2);
            if (!bl4) continue;
            object = new bqx();
            ((bqx)object).dK(ehy2.wc());
            ((bqx)object).p(((ksa)object2).aQ());
            ((bqx)object).dt(((ksa)object2).Vj());
            ((bqx)object).setShaderName(((ksa)object2).kG());
            this.kTZ.add(object);
            if (ehy3 != null && (object4 = ehy3.HE(((ksa)object2).aQ())) != null && ((String)object4).equalsIgnoreCase(((ksa)object2).kG()) || sdArray[i2].nb() == null) continue;
            object4 = this.cp();
            jno jno2 = sdArray[i2].nc();
            jqr jqr2 = this.a(jno2.GUID, (SFGUID)object4, ((bqx)object).wc(), ((bqx)object).aQ(), ((bqx)object).kG());
            if (jqr2 != null) continue;
            jqr2 = new jqr();
            jqr2.NL = jno2;
            jqr2.bp = object4;
            jqr2.lh = ((bqx)object).wc();
            jqr2.dh = ((bqx)object).aQ();
            jqr2.Hj = ((bqx)object).kG();
            jqr2.baa = ctf.fH(((bqx)object).kG());
            this.a(jqr2);
            ((bqx)object).a(sdArray[i2].nb().rZ());
        }
        if (!this.kTY.isEmpty()) {
            cyw[] cywArray = new cyw[this.kTY.size()];
            this.kTY.toArray(cywArray);
            this.kTM.a(this.cp(), cywArray);
        }
        if (!this.kTZ.isEmpty()) {
            bqx[] bqxArray = new bqx[this.kTZ.size()];
            this.kTZ.toArray(bqxArray);
            this.kTM.a(this.cp(), bqxArray);
        }
        if (ehy3 == null) {
            return;
        }
        sd[] sdArray2 = ehy3.bQl();
        if (bl2) {
            int n3 = sdArray2.length;
            for (n2 = 0; n2 < n3; ++n2) {
                object2 = sdArray2[n2].nc();
                object = sdArray2[n2].na();
                assert (((jno)object2).GUID != null);
                assert (((ksa)object).kG() != null);
                if (this.a(((jno)object2).GUID, this.cp(), ehy3.wc(), ((ksa)object).aQ(), ((ksa)object).kG()) == null) continue;
                this.b(((jno)object2).GUID, this.cp(), ehy3.wc(), ((ksa)object).aQ(), ((ksa)object).kG());
            }
        } else {
            if (sdArray.length != sdArray2.length) {
                // empty if block
            }
            n2 = 0;
            object3 = null;
            object2 = null;
            int n4 = sdArray2.length;
            for (int i3 = 0; i3 < n4; ++i3) {
                ksa ksa2;
                n2 = 0;
                int n5 = sdArray.length;
                for (int i4 = 0; i4 < n5; ++i4) {
                    if (sdArray2[i3].aQ() != sdArray[i4].aQ()) continue;
                    object3 = sdArray[i4];
                    break;
                }
                assert (object3 != null);
                assert (sdArray2[i3].aQ() == ((sd)object3).aQ());
                if (!sdArray2[i3].equals(object3)) {
                    if (sdArray2[i3].nc() == null && ((sd)object3).nc() == null) {
                        n2 = 1;
                        object2 = this.GUID;
                    } else if (sdArray2[i3].nc() == null && ((sd)object3).nc() != null) {
                        n2 = 1;
                        object2 = this.GUID;
                    } else if (sdArray2[i3].nc() != null && ((sd)object3).nc() == null) {
                        n2 = 1;
                        object2 = sdArray2[i3].nc().GUID;
                    } else if (!sdArray2[i3].nc().equals(((sd)object3).nc())) {
                        n2 = 1;
                        object2 = sdArray2[i3].nc().GUID;
                    }
                }
                if (n2 == 0 || (ksa2 = sdArray2[i3].na()).kG() == null || this.a((SFGUID)object2, this.cp(), ehy3.wc(), ksa2.aQ(), ksa2.kG()) == null) continue;
                this.b((SFGUID)object2, this.cp(), ehy3.wc(), ksa2.aQ(), ksa2.kG());
            }
        }
    }

    private void cjZ() {
        assert (this.Initialized);
        assert (this.kmz != null);
        assert (this.kmz.bu() != null);
        if (this.kTT) {
            this.cke();
        }
        this.cka();
        this.ckd();
        this.oy(false);
    }

    private void a(eec eec2, gxi gxi2) {
        assert (eec2 != null);
        assert (gxi2 != null);
        int n2 = gxi2.wc() + 8;
        ehy ehy2 = (ehy)this.kTO.get(n2);
        if (ehy2 == null) {
            dkh.c(5, "SFPaperdollManagerClient", "checkAttachedMeshItem() No subsetmeshnode found for subset='" + ctf.mn(n2) + "'");
            return;
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = ehy2.aCZ();
        if (sFPaperdollConstants$AttachedMeshPriorityLevels != null) {
            if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() > gxi2.aKc().getValue()) {
                return;
            }
            if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() < gxi2.aKc().getValue()) {
                ehy2.aDa();
            }
        }
        exb exb2 = new exb();
        exb2.dK(gxi2.wc());
        exb2.a(gxi2.bQl());
        exb2.a(gxi2.aKc());
        exb2.setAttachPointName(gxi2.getAttachPointName());
        exb2.setFileName(gxi2.getFileName());
        exb2.hK(false);
        int n3 = exb2.bQl().length;
        for (int i2 = 0; i2 < n3; ++i2) {
            sd sd2 = exb2.bQl()[i2];
            sd2.a(eec2);
            this.a(eec2.ResourceType, sd2);
        }
        ehy2.a(exb2);
    }

    private void a(eec eec2, cca cca2) {
        assert (eec2 != null);
        assert (cca2 != null);
        int n2 = cca2.wc() + 8;
        ehy ehy2 = (ehy)this.kTO.get(n2);
        if (ehy2 == null) {
            ehy2 = new ehy();
            ehy2.dK(cca2.wc());
            ehy2.a(cca2.bQl());
            ehy2.a(cca2.abu());
            ehy2.setFileName(cca2.getFileName());
            int n3 = ehy2.bQl().length;
            for (int i2 = 0; i2 < n3; ++i2) {
                sd sd2 = ehy2.bQl()[i2];
                sd2.a(eec2);
                this.a(eec2.ResourceType, sd2);
            }
            this.kTO.put(n2, ehy2);
            return;
        }
        boolean bl2 = false;
        if (ehy2.abu().getValue() < cca2.abu().getValue()) {
            bl2 = true;
        } else if (ehy2.abu().getValue() == cca2.abu().getValue()) {
            bl2 = cca2.abw() && !ehy2.a(cca2);
        }
        if (bl2) {
            ehy2.reset();
            ehy2.dK(cca2.wc());
            ehy2.a(cca2.bQl());
            ehy2.a(cca2.abu());
            ehy2.setFileName(cca2.getFileName());
            int n4 = ehy2.bQl().length;
            for (int i3 = 0; i3 < n4; ++i3) {
                sd sd3 = ehy2.bQl()[i3];
                sd3.a(eec2);
                this.a(eec2.ResourceType, sd3);
            }
        } else {
            sd[] sdArray = cca2.bQl();
            int n5 = sdArray.length;
            for (int i4 = 0; i4 < n5; ++i4) {
                int n6 = sdArray[i4].aQ();
                sd sd4 = ehy2.Fh(n6);
                if (sd4 == null || sd4.mY().getValue() >= sdArray[i4].mY().getValue()) continue;
                if (!ehy2.f(sdArray[i4])) {
                    // empty if block
                }
                sdArray[i4].a(eec2);
                this.a(eec2.ResourceType, sdArray[i4]);
            }
        }
    }

    private void c(exb exb2) {
        Object object;
        av av2 = new av();
        av2.AttachPointName = exb2.getAttachPointName();
        av2.bp = this.MessageDelegator.DT();
        av2.bq = this.MessageDelegator.DT();
        jno jno2 = exb2.nc();
        int n2 = 0;
        if (jno2 == null) {
            return;
        }
        if (jno2 instanceof kts) {
            object = (kts)jno2;
            n2 = ((kts)object).ResourceType;
            av2.br = ((kts)object).br;
            this.fgn.a(av2);
        } else {
            object = (eec)jno2;
            n2 = ((eec)object).ResourceType;
            av2.br = ((jno)object).zr();
            ((eec)object).aAV().a(av2);
        }
        object = pj.a(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
        ((kof)object).setGUID(av2.bp);
        ((bdf)object).setFileName(exb2.getFileName());
        ((bdf)object).setPosition(this.ahN());
        ((bdf)object).setRotation(new jei());
        this.MessageDelegator.a((kof)object);
        sd[] sdArray = exb2.bQl();
        cyw[] cywArray = new cyw[sdArray.length];
        bqx[] bqxArray = new bqx[sdArray.length];
        int n3 = sdArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            cc cc2 = sdArray[i2].mZ();
            inp inp2 = new inp();
            inp2.dK(exb2.wc());
            inp2.p(cc2.aQ());
            inp2.a(cc2.aT());
            cywArray[i2] = inp2;
            ksa ksa2 = sdArray[i2].na();
            bqx bqx2 = new bqx();
            bqx2.dK(exb2.wc());
            bqx2.p(ksa2.aQ());
            bqx2.dt(ksa2.Vj());
            bqx2.setShaderName(ksa2.kG());
            bqxArray[i2] = bqx2;
            if (sdArray[i2].nb() == null) continue;
            SFGUID sFGUID = ((kof)object).getGUID();
            jqr jqr2 = this.a(jno2.GUID, sFGUID, bqx2.wc(), bqx2.aQ(), bqx2.kG());
            if (jqr2 != null) {
                if (!(jno2 instanceof eec)) continue;
                continue;
            }
            jqr2 = new jqr();
            jqr2.NL = jno2;
            jqr2.bp = sFGUID;
            jqr2.lh = bqx2.wc();
            jqr2.dh = bqx2.aQ();
            jqr2.Hj = bqx2.kG();
            jqr2.baa = ctf.fH(bqx2.kG());
            this.a(jqr2);
            bqx2.a(sdArray[i2].nb().rZ());
        }
        this.kTM.a(av2.bp, cywArray);
        this.kTM.a(av2.bp, bqxArray);
        dqc dqc2 = (dqc)this.kTN.get(av2.AttachPointName);
        if (dqc2 == null) {
            return;
        }
        this.kTM.a(av2.bq, this.cp(), av2.bp, exb2.wc(), dqc2, 0.0);
    }

    private void cka() {
        Object object;
        Object[] objectArray;
        if (this.eh.isEmpty()) {
            return;
        }
        List list = null;
        for (eec eec2 : this.eh.values()) {
            if (!eec2.fgl || (objectArray = (Object[])this.kTP.get(eec2.GUID)) == null) continue;
            object = objectArray.cjh();
            int n2 = ((jie[])object).length;
            block6: for (int i2 = 0; i2 < n2; ++i2) {
                switch (object[i2].bQk()) {
                    case ATTACHED_MESHITEM: {
                        jie jie2 = (gxi)object[i2];
                        if (((gxi)jie2).abv() == null) continue block6;
                        if (list == null) {
                            list = kvs.Il(2);
                        }
                        list.add(new Object[]{eec2, jie2});
                        continue block6;
                    }
                    case DUMMY_MESHITEM: {
                        continue block6;
                    }
                    case SUBSET_MESHITEM: {
                        jie jie2 = (cca)object[i2];
                        if (((cca)jie2).abv() == null) continue block6;
                        this.a(eec2, (cca)jie2);
                        continue block6;
                    }
                }
            }
        }
        if (list != null) {
            int n3 = list.size();
            for (int i3 = 0; i3 < n3; ++i3) {
                objectArray = (Object[])list.get(i3);
                object = (eec)objectArray[0];
                gxi gxi2 = (gxi)objectArray[1];
                this.a((eec)object, gxi2);
            }
            this.ckc();
        }
    }

    private int ckb() {
        if (ResourceTree.isDescendant(this.ajt(), lft.kYX)) {
            return 1;
        }
        return 4;
    }

    private void ckc() {
        int n2 = 8;
        ehy ehy2 = (ehy)this.kTO.get(n2);
        if (ehy2 == null) {
            return;
        }
        if (!ehy2.aCX()) {
            return;
        }
        List list = ehy2.aCW();
        if (list != null) {
            SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = ehy2.aCZ();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                exb exb2 = (exb)iterator.next();
                if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() <= exb2.aKc().getValue()) continue;
                iterator.remove();
            }
        }
    }

    private void oy(boolean bl2) {
        kzt kzt2 = (kzt)this.kTP.get(this.GUID);
        if (kzt2 == null) {
            return;
        }
        jie[] jieArray = kzt2.cjh();
        int n2 = jieArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            ehy ehy2;
            int n3;
            ehy ehy3;
            if (!jieArray[i2].bQo()) continue;
            cca cca2 = (cca)jieArray[i2];
            if (bl2) {
                kts kts2 = new kts();
                kts2.GUID = this.GUID;
                kts2.ResourceType = this.kmz.br();
                kts2.br = SFPaperdollConstants$LayerTypes.LAYER_SKIN;
                ehy3 = new ehy();
                ehy3.dK(cca2.wc());
                ehy3.a(cca2.bQl());
                ehy3.a(cca2.abu());
                ehy3.setFileName(cca2.getFileName());
                int n4 = ehy3.bQl().length;
                for (n3 = 0; n3 < n4; ++n3) {
                    sd sd2 = ehy3.bQl()[n3];
                    sd2.a(kts2.cgk());
                    this.a(kts2.ResourceType, sd2);
                }
                n3 = jieArray[i2].wc() + 4;
                this.kTO.put(n3, ehy3);
                n4 = jieArray[i2].wc() + 8;
                this.kTO.put(n4, ehy3.aCY());
                continue;
            }
            int n5 = jieArray[i2].wc() + 4;
            ehy3 = (ehy)this.kTO.get(n5);
            if (ehy3 == null || (ehy2 = (ehy)this.kTO.get(n3 = jieArray[i2].wc() + 8)) == null) continue;
            this.kTO.put(jieArray[i2].wc(), ehy2);
            this.kTO.put(n3, ehy3.aCY());
        }
    }

    private void ckd() {
        Object object;
        ehy ehy2 = null;
        ehy ehy3 = null;
        int n2 = this.ckb();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            int n4;
            Object object2;
            List list;
            Integer n5 = new Integer(i2);
            ehy2 = (ehy)this.kTO.get(n5);
            if (ehy2 == null) {
                // empty if block
            }
            if ((ehy3 = (ehy)this.kTO.get(object = new Integer(i2 + 8))) == null) continue;
            boolean bl2 = false;
            boolean bl3 = false;
            if (this.kTV) {
                bl3 = true;
            } else if (ehy2 == null) {
                bl2 = true;
            } else if (ehy2.abu().getValue() != ehy3.abu().getValue()) {
                bl2 = true;
            } else if (ehy2.abu().getValue() == ehy3.abu().getValue()) {
                if (ehy2.a(ehy3)) {
                    bl3 = true;
                } else {
                    bl2 = true;
                }
            } else {
                assert (false);
                bl3 = true;
            }
            if (bl2) {
                this.kTM.a(this.cp(), true, ehy3.wc(), ehy3.getFileName(), true);
                this.a(ehy3, ehy2, true);
            } else if (bl3) {
                this.a(ehy3, ehy2, false);
            }
            if (ehy2 == null) {
                list = ehy3.aCW();
                if (list == null) continue;
                int n6 = list.size();
                for (int i3 = 0; i3 < n6; ++i3) {
                    object2 = (exb)list.get(i3);
                    this.c((exb)object2);
                }
                continue;
            }
            if (bl2) {
                list = ehy2.aCW();
                if (list != null) {
                    av av2 = null;
                    for (int i4 = 0; i4 < list.size(); ++i4) {
                        jno jno2;
                        object2 = (exb)list.get(i4);
                        jno jno3 = ((knn)object2).nc();
                        if (jno3 == null) continue;
                        if (jno3 instanceof kts) {
                            jno2 = (kts)jno3;
                            av2 = this.fgn.a(((exb)object2).getAttachPointName(), ((kts)jno2).br);
                            if (av2 == null) continue;
                            this.fgn.b(av2);
                            this.MessageDelegator.gA(av2.bq);
                        } else {
                            jno2 = (eec)jno3;
                            av2 = ((eec)jno2).aAV().a(((exb)object2).getAttachPointName(), jno2.zr());
                            if (av2 == null) continue;
                            ((eec)jno2).aAV().b(av2);
                            this.MessageDelegator.gA(av2.bq);
                        }
                        this.kTM.a(av2.bq, this.cp(), av2.bp, av2.AttachPointName, 0.0);
                        this.kTM.o(av2.bp, ((exb)object2).getFileName());
                    }
                }
                if ((list = ehy3.aCW()) == null) continue;
                int n7 = list.size();
                for (int i5 = 0; i5 < n7; ++i5) {
                    object2 = (exb)list.get(i5);
                    this.c((exb)object2);
                }
                continue;
            }
            list = ehy2.aCW();
            List list2 = ehy3.aCW();
            exb exb2 = null;
            object2 = null;
            if (list != null) {
                n4 = list.size();
                for (n3 = 0; n3 < n4; ++n3) {
                    jno jno4;
                    jno jno5;
                    exb2 = (exb)list.get(n3);
                    if (list2 != null && list2.contains(exb2) || (jno5 = exb2.nc()) == null) continue;
                    if (jno5 instanceof kts) {
                        jno4 = (kts)jno5;
                        object2 = this.fgn.a(exb2.getAttachPointName(), ((kts)jno4).br);
                        if (object2 == null) continue;
                        this.fgn.b((av)object2);
                        this.MessageDelegator.gA(((av)object2).bq);
                    } else {
                        jno4 = (eec)jno5;
                        object2 = ((eec)jno4).aAV().a(exb2.getAttachPointName(), jno4.zr());
                        if (object2 == null) continue;
                        ((eec)jno4).aAV().b((av)object2);
                        this.MessageDelegator.gA(((av)object2).bq);
                    }
                    this.kTM.o(((av)object2).bp, exb2.getFileName());
                }
            }
            if (list2 == null) continue;
            n4 = list2.size();
            for (n3 = 0; n3 < n4; ++n3) {
                exb2 = (exb)list2.get(n3);
                if (list != null && list.contains(exb2)) continue;
                this.c(exb2);
            }
        }
        Integer n8 = new Integer(8);
        ehy ehy4 = (ehy)this.kTO.get(n8);
        if (ehy4 != null) {
            boolean bl4 = true;
            if (ehy4.abu().getValue() == SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_FULL_HELMET.getValue()) {
                bl4 = false;
            } else {
                object = ehy4.aCZ();
                if (object != null) {
                    bl4 = ((SFPaperdollConstants$AttachedMeshPriorityLevels)((Object)object)).getValue() <= SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_ROBE_HOOD.getValue();
                }
            }
            this.kmz.e(bl4);
        }
    }

    private void a(kts kts2, ehy ehy2) {
        assert (kts2 != null);
        assert (ehy2 != null);
        irl irl2 = new irl(kts2.ResourceType);
        kzt kzt2 = (kzt)this.kmA.get(irl2);
        if (kzt2 == null) {
            return;
        }
        jie[] jieArray = kzt2.cjh();
        int n2 = jieArray.length;
        block4: for (int i2 = 0; i2 < n2; ++i2) {
            switch (jieArray[i2].bQk()) {
                case ATTACHED_MESHITEM: {
                    int n3;
                    jie jie2 = (gxi)jieArray[i2];
                    sd[] sdArray = new exb();
                    sdArray.dK(jie2.wc());
                    sdArray.a(jie2.bQl());
                    sdArray.a(((gxi)jie2).aKc());
                    sdArray.setAttachPointName(((gxi)jie2).getAttachPointName());
                    sdArray.setFileName(((gxi)jie2).getFileName());
                    sdArray.hK(true);
                    for (n3 = 0; n3 < sdArray.bQl().length; ++n3) {
                        sd sd2 = sdArray.bQl()[n3];
                        sd2.a(kts2.cgk());
                        this.a(kts2.ResourceType, sd2);
                    }
                    ehy2.a((exb)sdArray);
                    continue block4;
                }
                case DUMMY_MESHITEM: {
                    int n3;
                    jie jie2 = (hdh)jieArray[i2];
                    sd[] sdArray = jieArray[i2].bQl();
                    for (n3 = 0; n3 < sdArray.length; ++n3) {
                        int n4 = sdArray[n3].aQ();
                        sd sd3 = ehy2.Fh(n4);
                        sd3.c(sdArray[n3].mZ().aS());
                        sd3.b(sdArray[n3].na().cfM());
                        sd3.a(kts2.cgk());
                        this.a(kts2.ResourceType, sd3);
                    }
                    continue block4;
                }
            }
        }
    }

    private void cke() {
        irl irl2 = new irl(this.ajt());
        kzt kzt2 = (kzt)this.kmA.get(irl2);
        if (kzt2 == null) {
            return;
        }
        cca cca2 = (cca)kzt2.a(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM, 0);
        if (cca2 == null) {
            return;
        }
        kts kts22 = new kts();
        kts22.GUID = this.GUID;
        kts22.ResourceType = this.ajt();
        kts22.br = SFPaperdollConstants$LayerTypes.LAYER_SKIN;
        ehy ehy2 = new ehy();
        ehy2.dK(cca2.wc());
        ehy2.a(cca2.bQq());
        ehy2.a(cca2.abu());
        ehy2.setFileName(cca2.getFileName());
        int n2 = ehy2.bQl().length;
        for (int i2 = 0; i2 < n2; ++i2) {
            sd sd2 = ehy2.bQl()[i2];
            sd2.a(kts22.cgk());
            this.a(kts22.ResourceType, sd2);
        }
        for (kts kts22 : this.ei.values()) {
            assert (kts22.GUID != null);
            this.a(kts22, ehy2);
        }
        this.kTO.put(4, ehy2);
        this.kTO.put(8, ehy2.aCY());
    }

    private void ab(SFColorRGBA sFColorRGBA) {
        ehy ehy2;
        Object object;
        int n2;
        assert (sFColorRGBA != null);
        this.kD = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        this.kTS = true;
        ehy ehy3 = (ehy)this.kTO.get(4);
        if (ehy3 == null) {
            return;
        }
        if ((ehy3.aCW() == null || ehy3.aCW().isEmpty()) && this.kmz.br() != lft.kYO) {
            return;
        }
        List list = ehy3.aCW();
        if (list != null) {
            n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                exb exb2 = (exb)list.get(i2);
                sd[] sdArray = exb2.bQl();
                int n3 = sdArray.length;
                for (int i3 = 0; i3 < n3; ++i3) {
                    object = (kts)sdArray[i3].nc();
                    if (!SFPaperdollConstants$LayerTypes.isHairLayer(((kts)object).br)) continue;
                    this.a(((kts)object).ResourceType, sdArray[i3]);
                }
            }
        }
        if ((ehy2 = (ehy)this.kTO.get(0)) == null) {
            return;
        }
        if (this.kmz.br() == lft.kYO) {
            sd[] sdArray = ehy2.bQl();
            int n4 = sdArray.length;
            for (int i4 = 0; i4 < n4; ++i4) {
                String string = sdArray[i4].na().kG();
                if (!ctf.fJ(string)) continue;
                this.a(this.kmz.br(), sdArray[i4]);
                ksa ksa2 = sdArray[i4].na();
                object = this.a(sdArray[i4].nc().GUID, this.cp(), 0, ksa2.aQ(), ksa2.kG());
                if (object == null) {
                    dkh.c(5, "SFPaperdollManagerClient", "setHairColor() Could not find shadermapping to update materialvalues for.");
                    continue;
                }
                this.kTM.a(((jqr)object).bp, ((jqr)object).lh, ((jqr)object).dh, sdArray[i4].nb().rZ());
            }
        }
        if (ehy2.aCW() == null) {
            return;
        }
        if (ehy2.aCW().isEmpty()) {
            return;
        }
        list = ehy2.aCW();
        int n5 = list.size();
        for (n2 = 0; n2 < n5; ++n2) {
            exb exb3 = (exb)list.get(n2);
            sd[] sdArray = exb3.bQl();
            int n6 = sdArray.length;
            for (int i5 = 0; i5 < n6; ++i5) {
                ksa ksa3;
                SFGUID sFGUID;
                jqr jqr2;
                jno jno2 = sdArray[i5].nc();
                if (!(jno2 instanceof kts)) continue;
                kts kts2 = (kts)jno2;
                if (!SFPaperdollConstants$LayerTypes.isHairLayer(kts2.br)) continue;
                this.a(kts2.ResourceType, sdArray[i5]);
                av av2 = this.fgn.a(exb3.getAttachPointName(), kts2.br);
                if (av2 == null || (jqr2 = this.a(kts2.GUID, sFGUID = av2.bp, 0, (ksa3 = sdArray[i5].na()).aQ(), ksa3.kG())) == null) continue;
                this.kTM.a(jqr2.bp, jqr2.lh, jqr2.dh, sdArray[i5].nb().rZ());
            }
        }
    }

    private void ac(SFColorRGBA sFColorRGBA) {
        kts kts2;
        int n2;
        int n3;
        sd[] sdArray;
        ehy ehy2;
        int n4;
        int n5;
        assert (sFColorRGBA != null);
        this.kE = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        this.kTS = true;
        for (n5 = 0; n5 < 4; ++n5) {
            n4 = n5 + 4;
            ehy2 = (ehy)this.kTO.get(n4);
            if (ehy2 == null) {
                return;
            }
            sdArray = ehy2.bQl();
            n3 = sdArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                kts2 = (kts)sdArray[n2].nc();
                if (kts2.br == SFPaperdollConstants$LayerTypes.LAYER_FACIAL_VARIATION) {
                    this.a(kts2.ResourceType, sdArray[n2]);
                    continue;
                }
                if (kts2.br != SFPaperdollConstants$LayerTypes.LAYER_SKIN) continue;
                this.a(kts2.ResourceType, sdArray[n2]);
            }
        }
        for (n5 = 0; n5 < 4; ++n5) {
            n4 = n5;
            ehy2 = (ehy)this.kTO.get(n4);
            if (ehy2 == null) {
                return;
            }
            sdArray = ehy2.bQl();
            n3 = sdArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (!(sdArray[n2].nc() instanceof kts)) continue;
                kts2 = (kts)sdArray[n2].nc();
                if (kts2.br != SFPaperdollConstants$LayerTypes.LAYER_FACIAL_VARIATION && kts2.br != SFPaperdollConstants$LayerTypes.LAYER_SKIN || sdArray[n2].nb() == null) continue;
                this.a(kts2.ResourceType, sdArray[n2]);
                ksa ksa2 = sdArray[n2].na();
                jqr jqr2 = this.a(kts2.GUID, this.cp(), n4, ksa2.aQ(), ksa2.kG());
                if (jqr2 == null) continue;
                this.kTM.a(jqr2.bp, jqr2.lh, jqr2.dh, sdArray[n2].nb().rZ());
            }
        }
    }

    private void a(int n2, sd sd2) {
        assert (n2 > 0);
        assert (sd2 != null);
        assert (sd2.nc() != null);
        assert (sd2.nc().GUID != null);
        String string = sd2.na().kG();
        SFPaperdollConstants$ShaderParams[] sFPaperdollConstants$ShaderParamsArray = ctf.p(n2, string);
        if (sFPaperdollConstants$ShaderParamsArray == null) {
            return;
        }
        aca aca2 = new aca();
        int n3 = sFPaperdollConstants$ShaderParamsArray.length;
        block6: for (int i2 = 0; i2 < n3; ++i2) {
            switch (sFPaperdollConstants$ShaderParamsArray[i2]) {
                case DURABILITY: {
                    continue block6;
                }
                case HAIR_COLOR: {
                    assert (sd2.nc() instanceof kts);
                    assert (this.kD != null);
                    aca2.b(this.kD.getVector4());
                    continue block6;
                }
                case PAIN_SKIN: {
                    assert (sd2.nc() instanceof kts);
                    float f2 = this.q(352);
                    int n4 = nc.k(352, 2);
                    float f3 = this.q(n4);
                    if (f3 == 0.0f) continue block6;
                    float f4 = f2 / f3;
                    lkp lkp2 = aca2.hI();
                    if (lkp2 == null) {
                        lkp2 = new lkp();
                        aca2.a(lkp2);
                    }
                    lkp2.x = f4;
                    continue block6;
                }
                case SKIN_COLOR: {
                    assert (sd2.nc() instanceof kts);
                    assert (this.kE != null);
                    aca2.b(this.kE.getVector4());
                    continue block6;
                }
            }
        }
        sd2.a(aca2);
    }

    private void ckf() {
        assert (this.Initialized);
        assert (!this.kTS);
        int n2 = this.ckb();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = i2;
            ehy ehy2 = (ehy)this.kTO.get(n3);
            if (ehy2 == null) {
                return;
            }
            n3 = 4 + i2;
            ehy ehy3 = (ehy)this.kTO.get(n3);
            if (ehy3 == null) {
                return;
            }
            this.a(ehy2, true);
            this.a(ehy3, false);
        }
    }

    private void a(exb exb2, boolean bl2) {
        assert (exb2 != null);
        sd[] sdArray = exb2.bQl();
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (sdArray[i2].nb() == null) continue;
            kts kts2 = (kts)sdArray[i2].nc();
            this.a(kts2.ResourceType, sdArray[i2]);
            av av2 = this.fgn.a(exb2.getAttachPointName(), kts2.br);
            if (av2 == null) continue;
            SFGUID sFGUID = av2.bp;
            ksa ksa2 = sdArray[i2].na();
            jqr jqr2 = this.a(kts2.GUID, sFGUID, exb2.wc(), ksa2.aQ(), ksa2.kG());
            if (jqr2 == null || !bl2) continue;
            this.kTM.a(jqr2.bp, jqr2.lh, jqr2.dh, sdArray[i2].nb().rZ());
        }
    }

    private void a(ehy ehy2, boolean bl2) {
        assert (ehy2 != null);
        sd[] sdArray = ehy2.bQl();
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (sdArray[i2].nb() == null) continue;
            kts kts2 = (kts)sdArray[i2].nc();
            this.a(kts2.ResourceType, sdArray[i2]);
            ksa ksa2 = sdArray[i2].na();
            jqr jqr2 = this.a(kts2.GUID, this.cp(), ehy2.wc(), ksa2.aQ(), ksa2.kG());
            if (jqr2 == null || !bl2) continue;
            this.kTM.a(jqr2.bp, jqr2.lh, jqr2.dh, sdArray[i2].nb().rZ());
        }
        List list = ehy2.aCW();
        if (list != null) {
            int n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                this.a((exb)list.get(n2), bl2);
            }
        }
    }

    private void a(jqr jqr2) {
        if (jqr2 == null) {
            return;
        }
        if (this.a(jqr2.yd(), jqr2.bp, jqr2.lh, jqr2.dh, jqr2.Hj) != null) {
            return;
        }
        this.kTQ.add(jqr2);
    }

    private jqr a(SFGUID sFGUID, SFGUID sFGUID2, int n2, int n3, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        int n4 = this.kTQ.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            jqr jqr2 = (jqr)this.kTQ.get(i2);
            if (!sFGUID.equals(jqr2.yd()) || !sFGUID2.equals(jqr2.bp) || n2 != jqr2.lh || n3 != jqr2.dh || !string.equalsIgnoreCase(jqr2.Hj)) continue;
            return jqr2;
        }
        return null;
    }

    private void b(SFGUID sFGUID, SFGUID sFGUID2, int n2, int n3, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        Iterator iterator = this.kTQ.iterator();
        while (iterator.hasNext()) {
            jqr jqr2 = (jqr)iterator.next();
            if (!sFGUID.equals(jqr2.yd()) || !sFGUID2.equals(jqr2.bp) || n2 != jqr2.lh || n3 != jqr2.dh || !string.equalsIgnoreCase(jqr2.Hj)) continue;
            iterator.remove();
            return;
        }
    }
}

