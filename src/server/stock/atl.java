// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class atl
extends esw
implements lct {
    private static final float bco = 0.1f;
    private SFGUID bp = null;
    private SFGUID aau = null;
    private int ResourceType = 0;
    private int aNS = 0;
    private float bcp = 0.0f;
    private SFVector3 Position = null;
    private cyv[] bcq = null;
    private SFGUID bcr = null;
    private final List bcs = kvs.Il(3);
    private boolean bct = false;
    private boolean bcu = false;
    private boolean bcv = false;
    private boolean bcw = false;
    private boolean bcx = false;
    private final int[] bcy;
    private final int[] bcz;
    private final int[] bcA;
    private final int[] bcB;
    private hko bcC = null;
    private boolean bcD = false;
    private float bcE = 0.0f;
    private DecimalFormat bcF = null;
    private final dux ResourceTree = hsj.bvJ();

    public atl() {
        this.bcy = new int[1];
        this.bcy[0] = 1328;
        this.bcz = new int[3];
        this.bcz[0] = 1328;
        this.bcz[1] = 352;
        this.bcz[2] = nc.k(352, 2);
        this.bcA = new int[4];
        this.bcA[0] = 1296;
        this.bcA[1] = 1312;
        this.bcA[2] = 352;
        this.bcA[3] = nc.k(352, 2);
        this.bcB = new int[2];
        this.bcB[0] = 1328;
        this.bcB[1] = 1392;
        this.bcF = new DecimalFormat("###0.0");
        this.bcF.setMaximumFractionDigits(1);
        this.bcF.setMaximumIntegerDigits(4);
    }

    public SFGUID cp() {
        return this.bp;
    }

    public SFGUID DI() {
        return this.aau;
    }

    public int br() {
        return this.ResourceType;
    }

    public float DJ() {
        return this.bcp;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.bcw && this.bcu && this.bcv) {
            dsy[] dsyArray = this.ey();
            this.d(dsyArray);
            this.bcw = false;
        } else if (this.bcD) {
            this.DR();
            this.bcD = false;
        }
    }

    public cyv DK() {
        if (this.bcq == null) {
            return null;
        }
        for (cyv cyv2 : this.bcq) {
            if (cyv2.eQ.equals(bvd.cVR)) {
                if (this.ResourceTree.isDescendant(cyv2.ResourceType, lft.lfl)) continue;
                cyv2 = cyv2.amd();
                cyv2.eQ = cyv2.GUID;
                cyv2.aau = bvd.cVR;
            } else {
                SFGUID sFGUID = this.bX(cyv2.eQ);
                if (sFGUID == null) {
                    return null;
                }
                cyv2.aau = sFGUID;
            }
            return cyv2;
        }
        return null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bcC = (hko)this.MessageDelegator.br(bvd.cXd);
        if (this.bcC == null) {
            dkh.c(5, "SFObjectInfoAssembler", "initialize() TitleCollectionManager was not found.");
        }
    }

    public void DL() {
        if (this.bp == null) {
            return;
        }
        this.DP();
        len.ckH().DP();
        this.DQ();
    }

    public void a(cyv cyv2, cyv[] cyvArray) {
        assert (cyv2 != null);
        assert (cyvArray != null);
        assert (cyvArray.length > 0);
        assert (cyv2.GUID != null);
        assert (cyv2.eQ != null);
        assert (cyv2.Position != null);
        if (this.bp != null) {
            if (this.aau != null && this.bcr != null) {
                this.DS();
            }
            this.DP();
            len.ckH().DP();
        }
        if (cyv2.eQ.equals(bvd.cVR)) {
            this.bp = cyv2.GUID;
            this.aau = bvd.cVR;
            this.aNS = this.ResourceType = cyv2.ResourceType;
            this.bcp = cyv2.lB;
            this.Position = cyv2.Position;
            this.bcq = cyvArray;
            len.ckH().bp = this.bp;
            len.ckH().aau = this.aau;
            this.bct = lft.Ks(this.ResourceType);
            if (this.bct) {
                this.bcx = this.DO();
                this.bcw = true;
                this.bcu = true;
                this.bcv = true;
            } else {
                this.DQ();
            }
        } else {
            this.bp = cyv2.GUID;
            this.aau = null;
            this.aNS = this.ResourceType = cyv2.ResourceType;
            this.bcp = cyv2.lB;
            this.Position = cyv2.Position;
            this.bcq = cyvArray;
            len.ckH().bp = this.bp;
            this.bct = lft.Ks(this.ResourceType);
            if (!this.bct) {
                this.DQ();
                return;
            }
            this.bcx = this.DO();
            this.aau = this.DN();
            if (this.aau == null) {
                this.bcw = true;
                this.bcu = true;
                this.bcv = true;
            } else {
                this.DM();
            }
        }
    }

    public void b(cyv cyv2, cyv[] cyvArray) {
        assert (cyv2 != null);
        assert (cyvArray != null);
        assert (cyvArray.length > 0);
        assert (this.bcp >= 0.0f);
        assert (cyv2.Position != null);
        if (this.aau == null) {
            this.aau = this.DN();
            if (this.aau != null) {
                this.DM();
                return;
            }
        }
        if (this.bcp == cyv2.lB) {
            return;
        }
        this.bcp = cyv2.lB;
        this.Position = cyv2.Position;
        this.bcq = cyvArray;
        boolean bl2 = this.DO();
        if (this.bct && this.bcx != bl2) {
            this.bcx = bl2;
            this.bcw = true;
        } else if (Math.abs(this.bcp - this.bcE) > 0.1f) {
            this.bcD = true;
        }
    }

    public void a(cxo cxo2) {
        assert (cxo2 != null);
        if (lft.Kn(this.ResourceType)) {
            this.m(9712, cxo2.FirstName);
            this.m(9728, cxo2.LastName);
            if (cxo2.K != null) {
                this.m(9744, cxo2.K);
                this.m(9776, cxo2.aFl);
            }
            if (cxo2.egd != null) {
                this.m(9808, cxo2.egd);
            }
            this.bcw = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8195: {
                this.a((cqa)sFMessageBase);
                break;
            }
            case 8196: {
                this.a((bii)sFMessageBase);
                break;
            }
            case 8197: {
                this.a((jbs)sFMessageBase);
                break;
            }
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" PhysicalObjectGUID=");
        stringBuilder.append(this.aau);
        stringBuilder.append(" ResourceType='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("' DistanceToObject=");
        stringBuilder.append(this.bcp);
        return stringBuilder.toString();
    }

    private void DM() {
        len.ckH().aau = this.aau;
        int[] nArray = this.fQ(this.ResourceType);
        if (nArray != null) {
            this.h(nArray);
            this.bcu = false;
        } else {
            this.bcu = true;
        }
        this.bcw = true;
        if (lft.Kn(this.ResourceType)) {
            cxo cxo2 = this.bcC.jb(this.aau);
            if (cxo2 == null) {
                dkh.c(5, "SFObjectInfoAssembler", "checkPhysicalObject() No titlecollection found for object " + this.aau);
                return;
            }
            this.m(9712, cxo2.FirstName);
            this.m(9728, cxo2.LastName);
            if (this.ResourceType == lft.kXY) {
                this.bcv = false;
                ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), this.aau);
                ggn2.aNN = 1024;
                this.MessageDelegator.d(ggn2);
            } else {
                boolean bl2 = igs.bB(ltp.cqN().bQU(), this.ResourceType);
                this.f(9792, !bl2);
                this.bcv = true;
            }
            if (cxo2.K != null) {
                int n2;
                this.m(9744, cxo2.K);
                this.m(9776, cxo2.aFl);
                if (this.bcC.brW() != null && (n2 = this.bcC.brW().py(cxo2.K)) != 0) {
                    this.A(9760, n2);
                }
            }
            if (cxo2.egd != null) {
                this.m(9808, cxo2.egd);
            }
        } else {
            this.bcv = true;
        }
    }

    private void f(int n2, boolean bl2) {
        exf exf2 = new exf();
        exf2.setType(n2);
        exf2.hL(bl2);
        this.a(exf2);
    }

    private void A(int n2, int n3) {
        biu biu2 = new biu();
        biu2.setType(n2);
        biu2.hT(n3);
        this.a(biu2);
    }

    private void m(int n2, String string) {
        eme eme2 = new eme();
        eme2.setType(n2);
        eme2.ib(string);
        this.a(eme2);
    }

    private SFGUID DN() {
        assert (this.bp != null);
        assert (this.aau == null);
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(this.bp);
        if (kof2 == null) {
            return null;
        }
        if (!(kof2 instanceof bdf)) {
            return null;
        }
        bdf bdf2 = (bdf)kof2;
        if (bdf2.Jv() == null) {
            return null;
        }
        return bdf2.Jv().getGUID();
    }

    private SFGUID bX(SFGUID sFGUID) {
        assert (sFGUID != null);
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            bdf bdf2;
            lvf lvf2;
            if (hip.bqA() && sFGUID.getObjectSpaceGUID() > 7000 && (kof2 = (lvf2 = (lvf)this.MessageDelegator.aKm().bkz()).crj().br(bvd.j(sFGUID, 3))) != null && kof2 instanceof bdf && (bdf2 = (bdf)kof2).Jv() != null) {
                return bvd.j(bdf2.Jv().getGUID(), this.GUID.getNodeID());
            }
            return null;
        }
        if (!(kof2 instanceof bdf)) {
            return null;
        }
        bdf bdf3 = (bdf)kof2;
        if (bdf3.Jv() == null) {
            return null;
        }
        return bdf3.Jv().getGUID();
    }

    private dsy a(int n2, List list) {
        if (list.isEmpty()) {
            return null;
        }
        int n3 = list.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            if (((dsy)list.get(i2)).getType() != n2) continue;
            return (dsy)list.get(i2);
        }
        return null;
    }

    private dsy[] ey() {
        if (this.bcs.isEmpty()) {
            return new dsy[0];
        }
        return this.bcs.toArray(new dsy[this.bcs.size()]);
    }

    private int[] fQ(int n2) {
        if (this.ResourceTree.isDescendant(n2, lft.kYb)) {
            if (lft.Kn(n2)) {
                return this.bcA;
            }
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.kXY)) {
            return this.bcA;
        }
        if (this.ResourceTree.isDescendant(n2, lft.kYX)) {
            return this.bcB;
        }
        if (this.ResourceTree.isDescendant(n2, lft.kXU)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lcS)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lcA)) {
            if (this.ResourceTree.isDescendant(n2, lft.lcD) || this.ResourceTree.isDescendant(n2, lft.lfb)) {
                return this.bcz;
            }
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.leB)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.laN)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfZ)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfY)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfK)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfL)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfM)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfN)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfB)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lfU)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lae)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.laf)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lgs)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lgP)) {
            return this.bcz;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lgO)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lgQ)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.lgR)) {
            return this.bcy;
        }
        if (lft.JS(n2)) {
            return this.bcz;
        }
        if (lft.JT(n2)) {
            return this.bcy;
        }
        if (lft.JX(n2)) {
            return this.bcz;
        }
        if (lft.JY(n2)) {
            return this.bcy;
        }
        if (lft.JZ(n2)) {
            return this.bcy;
        }
        if (this.ResourceTree.isDescendant(n2, lft.kYC)) {
            return this.bcz;
        }
        return null;
    }

    private void a(int n2, dsy dsy2) {
        assert (n2 > 0);
        assert (dsy2 != null);
        switch (n2) {
            case 1: 
            case 2: {
                this.a(dsy2);
                this.bcw = true;
                this.bcu = true;
                break;
            }
            default: {
                dkh.c(5, "SFObjectInfoAssembler", "handleAttribute() Invalid EventType provided: " + n2);
                return;
            }
        }
    }

    private void a(cqa cqa2) {
        if (cqa2.aGI <= 0) {
            dkh.c(5, "SFObjectInfoAssembler", "handleAttributeChangedMessage() EventType is invalid.");
            return;
        }
        if (cqa2.dF == null) {
            dkh.c(5, "SFObjectInfoAssembler", "handleAttributeChangedMessage() Attribute is null.");
            return;
        }
        if (this.bcr == null) {
            return;
        }
        if (!this.bcr.equals(cqa2.cC())) {
            return;
        }
        this.a(cqa2.aGI, cqa2.dF);
    }

    private void a(bii bii2) {
        if (bii2.jZ == null) {
            dkh.c(5, "SFObjectInfoAssembler", "handleAttributeValueMessage() Attributes array is null.");
            return;
        }
        if (this.bcr == null) {
            return;
        }
        if (!this.bcr.equals(bii2.cC())) {
            return;
        }
        dsy[] dsyArray = bii2.jZ;
        if (dsyArray == null || dsyArray.length == 0) {
            this.bcw = true;
            this.bcu = true;
            return;
        }
        int n2 = dsyArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.a(1, dsyArray[i2]);
        }
    }

    private void a(apm apm2) {
        this.aNS = apm2.aNS;
        this.bcv = true;
        boolean bl2 = igs.bB(ltp.cqN().bQU(), this.aNS);
        this.f(9792, !bl2);
    }

    private void a(jbs jbs2) {
        if (jbs2.juD != 1) {
            dkh.c(5, "SFObjectInfoAssembler", "handleWiretapStatusMessage() Invalid StatusType provided: " + jbs2.juD);
        }
    }

    private boolean DO() {
        jhk jhk2 = (jhk)this.MessageDelegator.br(bvd.cWW);
        if (jhk2.bPV().cmf()) {
            return this.bcp <= 10.5f;
        }
        return this.bcp <= 5.5f;
    }

    private dsy fR(int n2) {
        Iterator iterator = this.bcs.iterator();
        while (iterator.hasNext()) {
            dsy dsy2 = (dsy)iterator.next();
            if (dsy2.getType() != n2) continue;
            iterator.remove();
            return dsy2;
        }
        return null;
    }

    private void a(dsy dsy2) {
        dsy dsy3 = this.fR(dsy2.getType());
        if (dsy3 != null) {
            this.bcs.add(dsy2);
        } else {
            this.bcs.add(dsy2);
        }
    }

    private void DP() {
        this.bp = null;
        this.aau = null;
        this.ResourceType = 0;
        this.aNS = 0;
        this.bcp = 0.0f;
        this.Position = null;
        this.bcq = null;
        this.bcr = null;
        this.bcs.clear();
        this.bct = false;
        this.bcw = false;
        this.bcx = false;
        this.bcu = false;
        this.bcv = false;
        this.bcD = false;
        this.bcE = 0.0f;
    }

    private void DQ() {
        jlb jlb2 = (jlb)this.MessageDelegator.a(2561, this.GUID, bvd.cXH);
        jlb2.jJG = false;
        this.MessageDelegator.w(jlb2);
        this.DR();
        hip.aaC = null;
    }

    private void DR() {
        fyg fyg2 = (fyg)this.MessageDelegator.a(2564, this.GUID, bvd.cXH);
        if (this.bp == null) {
            fyg2.gZu = "";
        } else {
            eme eme2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("MeshObjectGUID: ");
            stringBuilder.append(this.bp);
            if (this.aau != null) {
                stringBuilder.append("  PhysicalObjectGUID: ");
                stringBuilder.append(this.aau);
            }
            stringBuilder.append(" DistanceToObject=");
            stringBuilder.append(this.bcF.format(this.bcp));
            hbe hbe2 = lft.Jo(this.ResourceType);
            if (hbe2 != null) {
                stringBuilder.append("   Resource='");
                stringBuilder.append(hbe2.h());
                stringBuilder.append("'");
            }
            if (this.ResourceTree.isDescendant(this.ResourceType, lft.kYX) && (eme2 = (eme)this.a(1392, this.bcs)) != null) {
                stringBuilder.append("   File: ");
                stringBuilder.append(eme2.getStringValue());
            }
            fyg2.gZu = stringBuilder.toString();
        }
        this.MessageDelegator.w(fyg2);
        this.bcE = this.bcp;
    }

    private void d(dsy[] dsyArray) {
        assert (this.bcw && this.bcu && this.bcv);
        if (!hip.ikb) {
            return;
        }
        jlb jlb2 = (jlb)this.MessageDelegator.a(2561, this.GUID, bvd.cXH);
        jlb2.jJG = true;
        jlb2.ResourceType = this.ResourceType;
        jlb2.bcp = this.bcp;
        jlb2.jZ = dsyArray;
        jlb2.jJH = this.bcx;
        this.MessageDelegator.w(jlb2);
        this.DR();
    }

    private void h(int[] nArray) {
        assert (this.aau != null);
        assert (this.bcr == null);
        assert (nArray != null);
        this.bcr = this.MessageDelegator.DT();
        fdm fdm2 = new fdm();
        fdm2.setGUID(this.bcr);
        fdm2.gI(this.GUID);
        fdm2.x(nArray);
        fdm2.iB(false);
        fdm2.iC(false);
        ebv ebv2 = (ebv)this.MessageDelegator.a(8193, this.GUID, this.aau);
        ebv2.fdJ = fdm2;
        this.MessageDelegator.w(ebv2);
    }

    private final void DS() {
        assert (this.aau != null);
        assert (this.bcr != null);
        cik cik2 = (cik)this.MessageDelegator.a(8194, this.GUID, this.aau);
        cik2.bcr = this.bcr;
        this.MessageDelegator.w(cik2);
        this.MessageDelegator.gA(this.bcr);
        this.bcr = null;
    }
}

