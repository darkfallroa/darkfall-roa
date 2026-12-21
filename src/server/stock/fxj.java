// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class fxj
extends dbx
implements cuf {
    private lug aCz = null;
    private aoy aCw = null;
    private cuf gWa = null;
    private azv gXN;
    private ajh dpi;
    private boolean gXO = false;
    private boolean gXP = false;
    private boolean gXQ = false;
    private int gXR = 1;
    iiw gXS = null;
    private int gXT = 1;
    private cfc dpl = null;
    private static final int gXU = 1;
    private static final int gXV = 2;
    private static final int gXW = 1;
    private static final int gXX = 1000;
    private static boolean gXY = true;
    private static boolean gXZ = false;
    private Map gYa = kvs.cgz();
    private Map gYb = kvs.cgz();
    private fhh gYc = null;
    private SFGUID dt = null;
    private hgc gYd = null;
    private int gYe;
    private jlu gYf;
    private jvb blF;
    private lqn gYg = null;
    private SFVector3 fWI = null;
    private int gYh = 1;
    private Map gYi = kvs.cgz();
    private static final double gYj = 2.0;
    private double gYk = 0.0;
    private idv gYl = null;
    private static final int gYm = 1000;
    private static final int gYn = 2000;
    private static final int gYo = 1;

    public fxj() {
        super(true);
        this.aCw = new aoy(this);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.aXM();
    }

    private void aXM() {
        for (esw esw2 : this.gYb.values()) {
            this.b(esw2);
        }
        if (this.gYg != null) {
            this.MessageDelegator.bv(this.gYg.getGUID());
            this.gYg = null;
        }
    }

    public void a(idv idv2) {
        assert (!this.aXY());
        this.gYg = new lqn(this);
        this.gYg.setGUID(this.MessageDelegator.DT());
        this.gYg.D(idv2.cRG);
        this.MessageDelegator.a(this.gYg);
        this.gXP = false;
        this.gYl = idv2;
        if (idv2.iLY != null) {
            for (int i2 = 0; i2 < idv2.iLY.length; ++i2) {
                SFMessageBase sFMessageBase;
                Object object;
                if (!this.dpl.ac(this.br(), idv2.iLY[i2])) continue;
                if (idv2.iLY[i2] == lft.lfF) {
                    assert (this.emU == null);
                    this.emU = new jgo(this);
                    this.emU.setGUID(this.MessageDelegator.DT());
                    this.MessageDelegator.a(this.emU);
                    this.ty();
                    object = this.aup().ju(1424);
                    int n2 = ((biu)object).NS();
                    ((biu)object).hT(n2 |= 1);
                    this.a(idv2.iLY[i2], (esw)this.emU);
                    this.aG(false);
                    this.ty();
                    continue;
                }
                object = ezk.iG(this.bu().getFileName());
                if (object == null) {
                    assert (false);
                    continue;
                }
                String string = this.dpl.ab(this.br(), idv2.iLY[i2]).getAttachPointName();
                dqc dqc2 = (dqc)object.get(string);
                if (dqc2 == null) {
                    assert (false);
                    continue;
                }
                SFVector3 sFVector3 = dqc2.kD();
                jei jei2 = new jei(dqc2.getRotation());
                SFVector3 sFVector32 = new SFVector3(this.bu().Js());
                jei jei3 = new jei(this.bu().Jt());
                sFVector32.add(jei3.cx(sFVector3));
                jei3.P(jei2);
                int n3 = this.dpl.ab(this.br(), idv2.iLY[i2]).VR();
                if (hsj.bvJ().isDescendant(n3, lft.lfL) || hsj.bvJ().isDescendant(n3, lft.lfQ)) {
                    sFMessageBase = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
                    ((lkj)sFMessageBase).j(1000 + i2);
                    ((lkj)sFMessageBase).S(n3);
                    ((lkj)sFMessageBase).setPosition(sFVector32);
                    ((lkj)sFMessageBase).setRotation(jei3);
                    ((lkj)sFMessageBase).ep(true);
                    ((lkj)sFMessageBase).eu(this.getGUID());
                    this.MessageDelegator.w(sFMessageBase);
                    continue;
                }
                if (hsj.bvJ().isDescendant(n3, lft.lfM)) {
                    sFMessageBase = (eyy)this.MessageDelegator.a(25857, this.getGUID(), bvd.cWR);
                    ((eyy)sFMessageBase).j(1000 + i2);
                    ((eyy)sFMessageBase).S(n3);
                    ((eyy)sFMessageBase).setPosition(sFVector32);
                    ((eyy)sFMessageBase).setRotation(jei3);
                    ((eyy)sFMessageBase).ep(true);
                    ((eyy)sFMessageBase).eu(this.getGUID());
                    this.MessageDelegator.w(sFMessageBase);
                    continue;
                }
                if (hsj.bvJ().isDescendant(n3, lft.lfN)) {
                    sFMessageBase = (dkw)this.MessageDelegator.a(26113, this.getGUID(), bvd.cWS);
                    ((dkw)sFMessageBase).j(1000 + i2);
                    ((dkw)sFMessageBase).S(n3);
                    ((dkw)sFMessageBase).setPosition(sFVector32);
                    ((dkw)sFMessageBase).setRotation(jei3);
                    ((dkw)sFMessageBase).ep(true);
                    ((dkw)sFMessageBase).eu(this.getGUID());
                    this.MessageDelegator.w(sFMessageBase);
                    continue;
                }
                if (hsj.bvJ().isDescendant(n3, lft.lfT)) {
                    sFMessageBase = (lnk)this.MessageDelegator.a(20225, this.getGUID(), bvd.cWF);
                    ((lnk)sFMessageBase).rR(hsj.bvJ().getName(n3) + ".xml");
                    ((lnk)sFMessageBase).j(1000 + i2);
                    ((lnk)sFMessageBase).pa(false);
                    ((lnk)sFMessageBase).setPosition(sFVector32);
                    ((lnk)sFMessageBase).setRotation(jei3);
                    ((lnk)sFMessageBase).pa(false);
                    ((lnk)sFMessageBase).ep(true);
                    ((lnk)sFMessageBase).eu(this.getGUID());
                    this.MessageDelegator.w(sFMessageBase);
                    continue;
                }
                sFMessageBase = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
                ((hyl)sFMessageBase).j(1000 + i2);
                ((hyl)sFMessageBase).S(this.dpl.ab(this.br(), idv2.iLY[i2]).VR());
                ((hyl)sFMessageBase).setPosition(sFVector32);
                ((hyl)sFMessageBase).setRotation(jei3);
                ((hyl)sFMessageBase).ep(true);
                ((hyl)sFMessageBase).eu(this.getGUID());
                this.MessageDelegator.w(sFMessageBase);
            }
        }
        if (idv2.iLV != null) {
            iqy iqy2 = (iqy)this.MessageDelegator.a(23816, this.getGUID(), idv2.iLV);
            iqy2.jse = true;
            iqy2.fWH = this.getGUID();
            iqy2.cuh = this.bu().getPosition();
            iqy2.fWI = this.fWI;
            iqy2.jeg = false;
            iqy2.aJU = this.br();
            iqy2.j(1000);
            this.MessageDelegator.w(iqy2);
        }
    }

    private void a(lpv lpv2) {
        if (lpv2.cpa() == 23816) {
            if (lpv2.cpb() == 1000) {
                dkh.c(4, "SFHouseServer", "handleSystemMessageSendErrorMessage() Could not register the house with player who owns it");
            } else {
                dkh.c(4, "SFHouseServer", "handleSystemMessageSendErrorMessage() Could not register the house with a tenant");
            }
            return;
        }
        super.receiveMessage(lpv2);
    }

    private void a(lwn lwn2) {
        if (lwn2.ac() == 1000) {
            assert (this.gYl != null);
            if (lwn2.cW != 1) {
                switch (lwn2.cW) {
                    case 2: {
                        assert (false);
                        break;
                    }
                    case 3: {
                        assert (false);
                        break;
                    }
                    default: {
                        assert (false);
                        break;
                    }
                }
                return;
            }
            assert (this.gYc == null);
            this.gYc = new fhh();
            this.gYc.dt(lwn2.mD);
            this.gYc.bK(lwn2.kV);
            this.gYc.bL(lwn2.kW);
            if (this.gYc.us() != null && this.gYc.ut() != null) {
                this.kg("Home of " + this.gYc.us() + " " + this.gYc.ut());
            }
            if (this.gYl.iLW != null && this.gYl.iLW.length > 0) {
                for (int i2 = 0; i2 < this.gYl.iLW.length; ++i2) {
                    iqy iqy2 = (iqy)this.MessageDelegator.a(23816, this.getGUID(), this.gYl.iLW[i2]);
                    iqy2.jse = false;
                    iqy2.fWH = this.getGUID();
                    iqy2.cuh = this.bu().getPosition();
                    iqy2.fWI = this.fWI;
                    iqy2.jeg = true;
                    iqy2.aJU = this.br();
                    iqy2.j(2000 + i2);
                    this.MessageDelegator.w(iqy2);
                }
            }
        } else {
            assert (lwn2.ac() >= 2000);
            int n2 = lwn2.ac() - 2000;
            assert (n2 < this.gYl.iLW.length);
            fhh fhh2 = new fhh();
            fhh2.bK(lwn2.kV);
            fhh2.bL(lwn2.kW);
            fhh2.dt(lwn2.mD);
            this.gYi.put(lwn2.mD, fhh2);
        }
    }

    public void b(idv idv2) {
        int n2;
        assert (idv2 != null);
        if (this.gYc != null) {
            idv2.iLV = this.gYc.SE();
        }
        if (!this.gYi.isEmpty()) {
            idv2.iLW = new SFGUID[this.gYi.size()];
            n2 = 0;
            for (Object object : this.gYi.values()) {
                idv2.iLW[n2] = ((fhh)object).SE();
                ++n2;
            }
        }
        if (!this.gYb.isEmpty()) {
            idv2.iLY = new int[this.gYb.size()];
            n2 = 0;
            for (Object object : this.gYb.keySet()) {
                idv2.iLY[n2] = (Integer)object;
                ++n2;
            }
        }
        if (this.gYg != null) {
            idv2.cRG = this.gYg.cps();
        }
        idv2.iLX = this.gXN.aj();
        if (this.gYf != null) {
            idv2.iLZ = this.gYf.bSm();
        }
        if (this.blF != null) {
            idv2.iMa = this.blF.bVb();
            this.aXU();
        }
    }

    @Override
    public final gsz iC() {
        return this.aCw;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.aCw.doTick(sFGameTime);
        if (this.gYg != null) {
            this.gYg.doTick(sFGameTime);
        }
    }

    private void aXN() {
        if (this.gYc == null) {
            return;
        }
    }

    public int aXO() {
        assert (this.getResourceName().toLowerCase().endsWith("_base"));
        String string = this.getResourceName().toLowerCase();
        string.replace("_base", "");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        return n2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            switch (sFMessageBase.caC()) {
                case 23812: {
                    this.a((kfv)sFMessageBase);
                    break;
                }
                case 23814: {
                    this.a((iiw)sFMessageBase);
                    break;
                }
                case 7982: {
                    this.b((dmz)sFMessageBase);
                    break;
                }
                case 23818: {
                    this.a((hgc)sFMessageBase);
                    break;
                }
                case 4354: {
                    this.a((dzr)sFMessageBase);
                    break;
                }
                case 4357: {
                    this.a((idt)sFMessageBase);
                    break;
                }
                case 18180: {
                    this.b((hzt)sFMessageBase);
                    break;
                }
                case 19458: {
                    this.c((hgk)sFMessageBase);
                    break;
                }
                case 25346: {
                    this.b((dh)sFMessageBase);
                    break;
                }
                case 25858: {
                    this.a((avy)sFMessageBase);
                    break;
                }
                case 26114: {
                    this.a((cne)sFMessageBase);
                    break;
                }
                case 20226: {
                    this.a((ebp)sFMessageBase);
                    break;
                }
                case 23820: {
                    this.a((ecn)sFMessageBase);
                    break;
                }
                case 23822: {
                    this.a((ekh)sFMessageBase);
                    break;
                }
                case 23825: {
                    this.a((huj)sFMessageBase);
                    break;
                }
                case 23823: {
                    this.a((guu)sFMessageBase);
                    break;
                }
                case 23829: {
                    this.a((jjh)sFMessageBase);
                    break;
                }
                case 23837: {
                    this.a((aib)sFMessageBase);
                    break;
                }
                case 23831: {
                    this.a((fpb)sFMessageBase);
                    break;
                }
                case 23835: {
                    this.a((ifw)sFMessageBase);
                    break;
                }
                case 23841: {
                    this.a((ded)sFMessageBase);
                    break;
                }
                case 23843: {
                    this.a((kfo)sFMessageBase);
                    break;
                }
                case 23817: {
                    this.a((lwn)sFMessageBase);
                    break;
                }
                case 23845: {
                    this.a((agb)sFMessageBase);
                    break;
                }
                case 26632: {
                    this.a((guq)sFMessageBase);
                    break;
                }
                case 8001: {
                    this.a((hpl)sFMessageBase);
                    break;
                }
                case 8003: {
                    this.a((gbr)sFMessageBase);
                    break;
                }
                case 11034: {
                    this.a((lpv)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    private void a(kfv kfv2) {
        dm dm2 = (dm)this.MessageDelegator.a(23813, this.getGUID(), kfv2.cC());
        this.MessageDelegator.a(kfv2, dm2);
        dm2.fE = this.aXS();
        this.MessageDelegator.w(dm2);
    }

    public boolean aXP() {
        return true;
    }

    protected void aXQ() {
        assert (this.aXR());
        if (this.gYc == null) {
            return;
        }
        dft dft2 = (dft)this.MessageDelegator.a(23827, this.getGUID(), this.gYc.SE());
        dft2.bso = this.getGUID();
        dft2.LZ = 1;
        this.MessageDelegator.w(dft2);
        for (fhh fhh2 : this.gYi.values()) {
            bai bai2 = (bai)this.MessageDelegator.a(23828, this.getGUID(), fhh2.SE());
            bai2.LZ = 1;
            bai2.bso = this.getGUID();
            bai2.bsp = this.gYc.SE();
            this.MessageDelegator.w(bai2);
        }
        this.gYi.clear();
        if (this.gYc.us() != null && this.gYc.ut() != null) {
            this.kg("Former home of " + this.gYc.us() + " " + this.gYc.ut());
        } else {
            this.kg("House");
        }
        this.AC();
        this.gYc = null;
    }

    protected void c(SFGUID sFGUID, String string, String string2) {
        dft dft2 = (dft)this.MessageDelegator.a(23827, this.getGUID(), this.gYc.SE());
        dft2.bso = this.getGUID();
        dft2.LZ = 2;
        this.MessageDelegator.w(dft2);
        for (fhh fhh2 : this.gYi.values()) {
            if (fhh2.SE().equals(sFGUID)) continue;
            bai bai2 = (bai)this.MessageDelegator.a(23828, this.getGUID(), fhh2.SE());
            bai2.LZ = 2;
            bai2.bso = this.getGUID();
            bai2.bsp = this.gYc.SE();
            this.MessageDelegator.w(bai2);
        }
        this.gYi.clear();
        this.gYc.dt(sFGUID);
        this.gYc.bK(string);
        this.gYc.bL(string2);
        if (this.gYc.us() != null && this.gYc.ut() != null) {
            this.kg("Home of " + this.gYc.us() + " " + this.gYc.ut());
        }
    }

    protected boolean aXR() {
        return this.gYc != null;
    }

    protected boolean aXS() {
        if (this.gYc != null) {
            return false;
        }
        if (this.gXP) {
            return false;
        }
        return !this.gXQ;
    }

    protected boolean aXT() {
        if (this.gYc == null) {
            return false;
        }
        if (this.gXP) {
            return false;
        }
        return !this.gXQ;
    }

    private void a(iiw iiw2) {
        if (!this.aXS()) {
            this.a(iiw2, 3);
            return;
        }
        this.gXP = true;
        assert (this.anS() != null);
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), iiw2.mD);
        kja2.jse = true;
        kja2.bu = 1;
        kja2.ResourceType = this.anS().Ao();
        kja2.jW = 1;
        this.gXS = iiw2;
        this.MessageDelegator.w(kja2);
        ++this.gXR;
    }

    private void b(dmz dmz2) {
        if (dmz2.ac() == 1) {
            this.d(dmz2);
            return;
        }
        if (dmz2.ac() == 2) {
            this.c(dmz2);
            return;
        }
    }

    private void a(guq guq2) {
        for (esw esw2 : this.gYb.values()) {
            if (esw2 instanceof jvb) {
                esw2.receiveMessage(guq2);
                continue;
            }
            if (!(esw2 instanceof jlu)) continue;
            esw2.receiveMessage(guq2);
        }
    }

    private void a(gbr gbr2) {
        evz evz2 = (evz)this.MessageDelegator.a(8004, this.GUID, gbr2.cC());
        evz2.rG(gbr2.baw());
        evz2.j(gbr2.ac());
        for (esw esw2 : this.gYb.values()) {
            if (esw2 instanceof jvb) {
                evz2.rI(8);
                continue;
            }
            if (!(esw2 instanceof jlu)) continue;
            evz2.rI(16);
        }
        this.MessageDelegator.w(evz2);
    }

    private void a(hpl hpl2) {
        for (esw esw2 : this.gYb.values()) {
            if (esw2 instanceof jvb) {
                esw2.receiveMessage(hpl2);
                continue;
            }
            if (!(esw2 instanceof jlu)) continue;
            esw2.receiveMessage(hpl2);
        }
    }

    private void b(esw esw2) {
        int n2;
        esw esw3;
        if (esw2 instanceof fwj) {
            this.c((fwj)esw2);
        } else if (esw2 instanceof frf) {
            this.c((frf)esw2);
        } else if (esw2 instanceof jvb) {
            this.b((jvb)esw2);
        } else if (esw2 instanceof gfp) {
            this.b((gfp)esw2);
        } else if (esw2 instanceof jlu) {
            this.b((jlu)esw2);
        } else if (esw2 instanceof jgo) {
            esw3 = (jgo)esw2;
            this.emU = null;
            ((jgo)esw3).remove();
            biu biu2 = this.aup().ju(1424);
            n2 = biu2.NS();
            biu2.hT(n2 &= 0xFFFFFFFE);
        } else assert (false);
        if (esw2 instanceof gcu) {
            esw3 = (gcu)esw2;
            int n3 = ((gcu)esw3).br();
            if (hsj.bvJ().isDescendant(n3, lft.lfQ) && (n2 = fhh.te(n3)) > 0) {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_MAX_TENANTS_CHANGED, new fsj(Integer.toString(this.gYh)), new fsj(Integer.toString(this.gYh - n2)));
                this.gYh -= n2;
                assert (this.gYh > 0);
                if (this.gYh <= 0) {
                    this.gYh = 1;
                }
                if (this.gYi.size() > this.gYh) {
                    Set set = this.gYi.keySet();
                    Iterator iterator = set.iterator();
                    while (this.gYi.size() > this.gYh) {
                        assert (iterator.hasNext());
                        fhh fhh2 = (fhh)this.gYi.remove(iterator.next());
                        assert (fhh2 != null);
                        bai bai2 = (bai)this.MessageDelegator.a(23828, this.getGUID(), fhh2.SE());
                        bai2.bso = this.getGUID();
                        bai2.bsp = this.gYc.SE();
                        bai2.LZ = 4;
                        this.MessageDelegator.w(bai2);
                    }
                }
            }
        }
    }

    private void a(int n2, esw esw2) {
        int n3;
        this.gYa.put(this.dpl.ab(this.br(), n2).getAttachPointName(), n2);
        this.gYb.put(n2, esw2);
        int n4 = this.dpl.ab(this.br(), n2).VR();
        assert (n4 > 0);
        if (hsj.bvJ().isDescendant(n4, lft.lfQ) && (n3 = fhh.te(n4)) > 0) {
            this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_MAX_TENANTS_CHANGED, new fsj(Integer.toString(this.gYh)), new fsj(Integer.toString(this.gYh + n3)));
            this.gYh += n3;
        }
    }

    private void c(dmz dmz2) {
        Object object;
        int n2;
        Object object2;
        assert (this.gYd != null);
        if (this.gYd == null) {
            dkh.c(5, "SFHouseServer", "handleBuildableRemoval Upgrade request == null!");
            return;
        }
        if (!dmz2.ewz) {
            this.a(this.gYd, 1);
            return;
        }
        if (this.gYa.containsKey(this.dpl.ab(this.br(), this.gYe).getAttachPointName())) {
            object2 = (Integer)this.gYa.remove(this.dpl.ab(this.br(), this.gYe).getAttachPointName());
            assert (object2 != null);
            n2 = (Integer)object2;
            assert (this.gYb.containsKey(n2));
            object = (esw)this.gYb.remove(n2);
            assert (object != null);
            if (gXY) {
                this.uL(n2);
            }
            this.b((esw)object);
        }
        if (this.gYe == lft.lfF) {
            assert (this.emU == null);
            this.emU = new jgo(this);
            this.emU.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.emU);
            this.ty();
            object2 = this.aup().ju(1424);
            n2 = ((biu)object2).NS();
            ((biu)object2).hT(n2 |= 1);
            this.a(this.gYe, (esw)this.emU);
            this.a(this.gYd, 8);
            this.aG(false);
            this.ty();
            return;
        }
        object2 = ezk.iG(this.bu().getFileName());
        if (object2 == null) {
            assert (false);
            return;
        }
        String string = this.dpl.ab(this.br(), this.gYe).getAttachPointName();
        object = (dqc)object2.get(string);
        if (object == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = ((dqc)object).kD();
        jei jei2 = new jei(((dqc)object).getRotation());
        SFVector3 sFVector32 = new SFVector3(this.bu().Js());
        jei jei3 = new jei(this.bu().Jt());
        sFVector32.add(jei3.cx(sFVector3));
        jei3.P(jei2);
        int n3 = this.dpl.ab(this.br(), this.gYe).VR();
        if (hsj.bvJ().isDescendant(n3, lft.lfL) || hsj.bvJ().isDescendant(n3, lft.lfQ)) {
            lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
            lkj2.j(1);
            lkj2.S(n3);
            lkj2.setPosition(sFVector32);
            lkj2.setRotation(jei3);
            lkj2.ep(true);
            lkj2.eu(this.getGUID());
            this.MessageDelegator.w(lkj2);
        } else if (hsj.bvJ().isDescendant(n3, lft.lfM)) {
            eyy eyy2 = (eyy)this.MessageDelegator.a(25857, this.getGUID(), bvd.cWR);
            eyy2.j(1);
            eyy2.S(n3);
            eyy2.setPosition(sFVector32);
            eyy2.setRotation(jei3);
            eyy2.ep(true);
            eyy2.eu(this.getGUID());
            this.MessageDelegator.w(eyy2);
        } else if (hsj.bvJ().isDescendant(n3, lft.lfN)) {
            dkw dkw2 = (dkw)this.MessageDelegator.a(26113, this.getGUID(), bvd.cWS);
            dkw2.j(1);
            dkw2.S(n3);
            dkw2.setPosition(sFVector32);
            dkw2.setRotation(jei3);
            dkw2.ep(true);
            dkw2.eu(this.getGUID());
            this.MessageDelegator.w(dkw2);
        } else if (hsj.bvJ().isDescendant(n3, lft.lfT)) {
            lnk lnk2 = (lnk)this.MessageDelegator.a(20225, this.getGUID(), bvd.cWF);
            lnk2.j(1);
            lnk2.rR(hsj.bvJ().getName(n3) + ".xml");
            lnk2.pa(false);
            lnk2.setPosition(sFVector32);
            lnk2.setRotation(jei3);
            lnk2.pa(false);
            lnk2.ep(true);
            lnk2.eu(this.getGUID());
            this.MessageDelegator.w(lnk2);
        } else {
            hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
            hyl2.j(1);
            hyl2.S(n3);
            hyl2.setPosition(sFVector32);
            hyl2.setRotation(jei3);
            hyl2.ep(true);
            hyl2.eu(this.getGUID());
            this.MessageDelegator.w(hyl2);
        }
    }

    private void uL(int n2) {
        int n3 = n2;
        int n4 = this.Zx().jb(n2);
        if (n4 > 0) {
            if (!gXZ) {
                return;
            }
            n3 = n4;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), this.gYc.SE());
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        nArray[0] = n3;
        nArray2[0] = 1;
        ceu2.aMt = nArray2;
        ceu2.ResourceTypes = nArray;
        this.MessageDelegator.w(ceu2);
    }

    private void c(hgk hgk2) {
        if (hgk2.ac() == 1) {
            assert (hgk2.bpJ() != null);
            this.MessageDelegator.a(hgk2.bpJ());
            hgk2.bpJ().jo();
            this.a(this.gYe, (esw)hgk2.bpJ());
            this.a(this.gYd, 8);
            hgk2.bpJ().vx(lut.lyg);
        } else {
            assert (hgk2.ac() >= 1000);
            assert (this.gYl != null);
            int n2 = hgk2.ac() - 1000;
            assert (n2 < this.gYl.iLY.length);
            this.MessageDelegator.a(hgk2.bpJ());
            hgk2.bpJ().jo();
            this.a(this.gYl.iLY[n2], (esw)hgk2.bpJ());
        }
    }

    private void b(dh dh2) {
        if (dh2.ac() == 1) {
            assert (dh2.bT() != null);
            this.MessageDelegator.a(dh2.bT());
            dh2.bT().jo();
            this.a(this.gYe, (esw)dh2.bT());
            this.a(this.gYd, 8);
            dh2.bT().vx(lut.lyg);
        } else {
            assert (dh2.ac() >= 1000);
            assert (this.gYl != null);
            int n2 = dh2.ac() - 1000;
            assert (n2 < this.gYl.iLY.length);
            this.MessageDelegator.a(dh2.bT());
            dh2.bT().jo();
            this.a(this.gYl.iLY[n2], (esw)dh2.bT());
        }
    }

    private void a(avy avy2) {
        this.blF = avy2.FI();
        if (avy2.ac() == 1) {
            assert (avy2.FI() != null);
            this.MessageDelegator.a(avy2.FI());
            avy2.FI().jo();
            this.a(this.gYe, (esw)avy2.FI());
            this.a(this.gYd, 8);
            avy2.FI().vx(lut.lyg);
            avy2.FI().a(this);
            this.aXU();
        } else {
            assert (avy2.ac() >= 1000);
            assert (this.gYl != null);
            int n2 = avy2.ac() - 1000;
            assert (n2 < this.gYl.iLY.length);
            this.MessageDelegator.a(avy2.FI());
            avy2.FI().jo();
            avy2.FI().a(this);
            this.a(this.gYl.iLY[n2], (esw)avy2.FI());
            this.blF.FR(this.gYl.iMa);
            this.aXV();
        }
    }

    private void aXU() {
        this.blF.save();
    }

    private void aXV() {
        assert (this.blF != null);
        this.blF.bVa();
    }

    private void a(cne cne2) {
        if (cne2.ac() == 1) {
            assert (cne2.ahT() != null);
            this.MessageDelegator.a(cne2.ahT());
            cne2.ahT().jo();
            this.a(this.gYe, (esw)cne2.ahT());
            this.a(this.gYd, 8);
            cne2.ahT().vx(lut.lyg);
        } else {
            assert (cne2.ac() >= 1000);
            assert (this.gYl != null);
            int n2 = cne2.ac() - 1000;
            assert (n2 < this.gYl.iLY.length);
            this.MessageDelegator.a(cne2.ahT());
            cne2.ahT().jo();
            this.a(this.gYl.iLY[n2], (esw)cne2.ahT());
        }
    }

    private void a(ebp ebp2) {
        this.gYf = ebp2.azT();
        if (ebp2.ac() == 1) {
            assert (ebp2.azT() != null);
            assert (ebp2.azT() == this.MessageDelegator.br(ebp2.azT().getGUID()));
            ebp2.azT().jo();
            this.a(this.gYe, (esw)ebp2.azT());
            this.a(this.gYd, 8);
            ebp2.azT().vx(lut.lyg);
            ebp2.azT().a(this);
        } else {
            assert (ebp2.ac() >= 1000);
            assert (this.gYl != null);
            int n2 = ebp2.ac() - 1000;
            assert (n2 < this.gYl.iLY.length);
            assert (ebp2.azT() == this.MessageDelegator.br(ebp2.azT().getGUID()));
            ebp2.azT().jo();
            this.a(this.gYl.iLY[n2], (esw)ebp2.azT());
            ebp2.azT().a(this);
            if (this.gYl.iLZ != null) {
                this.gYf.e(this.gYl.iLZ);
            }
        }
    }

    private void c(frf frf2) {
        assert (frf2 != null);
        kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.getGUID(), bvd.cWP);
        kdc2.aQ(true);
        kdc2.k(frf2.getGUID());
        this.MessageDelegator.w(kdc2);
        this.MessageDelegator.bv(frf2.getGUID());
    }

    private void b(jvb jvb2) {
        assert (jvb2 != null);
        bxo bxo2 = (bxo)this.MessageDelegator.a(25859, this.getGUID(), bvd.cWR);
        bxo2.aQ(true);
        bxo2.ca(jvb2.getGUID());
        this.MessageDelegator.w(bxo2);
        this.MessageDelegator.bv(jvb2.getGUID());
    }

    private void b(gfp gfp2) {
        assert (gfp2 != null);
        eby eby2 = (eby)this.MessageDelegator.a(26115, this.getGUID(), bvd.cWS);
        eby2.aQ(true);
        eby2.eF(gfp2.getGUID());
        this.MessageDelegator.w(eby2);
        this.MessageDelegator.bv(gfp2.getGUID());
    }

    private void b(jlu jlu2) {
        assert (jlu2 != null);
        bzv bzv2 = (bzv)this.MessageDelegator.a(20227, this.getGUID(), bvd.cWF);
        bzv2.dY(true);
        bzv2.dW(jlu2.getGUID());
        this.MessageDelegator.w(bzv2);
        this.MessageDelegator.bv(jlu2.getGUID());
    }

    private void c(fwj fwj2) {
        assert (fwj2 != null);
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWB);
        cjx2.ex(true);
        cjx2.aw(fwj2.getGUID());
        this.MessageDelegator.w(cjx2);
        this.MessageDelegator.bv(fwj2.getGUID());
    }

    private void d(dmz dmz2) {
        iiw iiw2 = this.gXS;
        if (iiw2 == null) {
            this.gXP = false;
            dkh.c(5, "SFHouseServer", "handleInventoryResourceRemoveResponseMessage() Could not find HousePlayerClaimMessage: " + dmz2.ac());
            assert (false);
            return;
        }
        this.gXS = null;
        if (!dmz2.ewz) {
            this.gXP = false;
            this.a(iiw2, 1);
            return;
        }
        assert (dmz2.jW == 1);
        this.gYc = new fhh();
        this.gYc.bK(iiw2.kV);
        this.gYc.bL(iiw2.kW);
        this.gYc.dt(iiw2.mD);
        if (this.gYg != null) {
            this.gYg.cpp();
        }
        if (!this.aXY()) {
            this.gXP = false;
            this.a(iiw2, 5);
        } else {
            assert (this.dpi != null);
            if (this.dpi != null) {
                this.dpi.a(iiw2, this);
            }
        }
    }

    public void a(ded ded2) {
        fjq fjq2 = (fjq)this.MessageDelegator.a(23842, this.getGUID(), ded2.cC());
        this.MessageDelegator.a(ded2, fjq2);
        if (!this.aXT()) {
            fjq2.cW = 2;
            this.MessageDelegator.w(fjq2);
            return;
        }
        assert (this.gYc != null);
        if (!this.gYc.SE().equals(ded2.eph)) {
            fjq2.cW = 3;
            this.MessageDelegator.w(fjq2);
            return;
        }
        if (this.gYc.SE().equals(ded2.epi)) {
            fjq2.cW = 3;
            this.MessageDelegator.w(fjq2);
            return;
        }
        this.c(ded2.epi, ded2.epj, ded2.epk);
        fjq2.cW = 5;
        fjq2.fWH = this.getGUID();
        fjq2.cuh = this.bu().getPosition();
        fjq2.aJU = this.br();
        fjq2.fWI = this.fWI;
        this.MessageDelegator.w(fjq2);
    }

    public void b(iiw iiw2) {
        assert (!this.aXY());
        this.gXP = false;
        this.gYc = new fhh();
        this.gYc.bK(iiw2.kV);
        this.gYc.bL(iiw2.kW);
        this.gYc.dt(iiw2.mD);
        this.a(iiw2, 5);
        this.gYg = new lqn(this);
        this.gYg.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYg);
    }

    private void a(iiw iiw2, int n2) {
        fcu fcu2 = (fcu)this.MessageDelegator.a(23815, this.getGUID(), iiw2.cC());
        this.MessageDelegator.a(iiw2, fcu2);
        fcu2.cW = n2;
        fcu2.fWJ = this.anS().Ao();
        fcu2.fWH = this.getGUID();
        if (this.bu() != null) {
            fcu2.cuh = this.bu().getPosition();
        }
        fcu2.fWI = this.fWI;
        fcu2.aJU = this.br();
        this.MessageDelegator.w(fcu2);
        if (n2 == 5 && this.gYc.us() != null && this.gYc.ut() != null) {
            this.kg("Home of " + this.gYc.us() + " " + this.gYc.ut());
        }
    }

    public lug aXa() {
        return this.aCz;
    }

    public void c(lug lug2) {
        this.aCz = lug2;
    }

    private void AC() {
        esw esw2 = (esw)this.gYb.remove(lft.lfF);
        if (esw2 != null) {
            assert (esw2 instanceof jgo);
            if (esw2 instanceof jgo) {
                Integer n2 = (Integer)this.gYa.remove(this.dpl.ab(this.br(), lft.lfF).getAttachPointName());
                assert (n2 != null);
                this.b(esw2);
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_DOOR_DESTROYED, new hbe[]{null});
            }
        }
    }

    @Override
    public void a(efr efr2) {
        if (efr2.getType() == 352) {
            fsm fsm2 = (fsm)this.aCw.bjm();
            if (fsm2 != null) {
                this.aCw.a(5, fsm2);
            }
            if (this.aCz != null) {
                this.aCz.b(this);
            }
        }
        super.a(efr2);
        this.ty();
        this.aG(true);
        this.AC();
    }

    @Override
    public void a(efr efr2, float f2) {
        super.a(efr2, f2);
        if (this.aCz != null) {
            this.aCz.a(this, efr2);
        }
        if (efr2.getType() == 352 && f2 > efr2.OX()) {
            kcj kcj2 = this.aCw.bjm();
            if (kcj2 != null && kcj2 instanceof fsm) {
                fsm fsm2 = (fsm)kcj2;
                if (fsm2.IW != null) {
                    float f3 = efr2.OX() - f2;
                    SFGUID sFGUID = bvd.dO(fsm2.IW);
                    if (!this.hu(sFGUID) && !this.ht(sFGUID)) {
                        dpm dpm2 = (dpm)this.MessageDelegator.a(23303, this.getGUID(), sFGUID);
                        dpm2.Magnitude = f3;
                        this.MessageDelegator.w(dpm2);
                    }
                }
            }
            if (this.gYk + 2.0 > this.MessageDelegator.yx().TotalTime) {
                return;
            }
            this.gYk = this.MessageDelegator.yx().TotalTime;
            this.aXW();
        }
    }

    private void aXW() {
        this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_BEING_ATTACKED, new hbe[]{null});
    }

    @Override
    protected void q() {
        super.q();
        if (!this.aXY()) {
            this.rd();
        }
    }

    private void rd() {
        assert (this.bu() != null);
        if (this.bu() == null) {
            return;
        }
        Map map2 = ezk.iG(this.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint_Player_Spawn_Location");
        if (dqc2 == null) {
            assert (false);
        } else {
            SFVector3 sFVector3 = new SFVector3(this.bu().Js());
            jei jei2 = new jei(this.bu().Jt());
            sFVector3.add(jei2.cx(dqc2.kD()));
            this.fWI = sFVector3;
        }
    }

    public void jo() {
        this.q();
        this.aG(true);
    }

    public cuf aXc() {
        return this.gWa;
    }

    public void c(cuf cuf2) {
        this.gWa = cuf2;
    }

    private boolean ht(SFGUID sFGUID) {
        if (this.gYc == null) {
            return false;
        }
        return this.gYc.SE().equals(sFGUID);
    }

    private void a(hgc hgc2) {
        if (!this.ht(hgc2.mD)) {
            this.a(hgc2, 4);
            return;
        }
        if (this.gXQ) {
            this.a(hgc2, 7);
            return;
        }
        int n2 = hgc2.hWL;
        if (this.dpl.lk(n2)) {
            n2 = this.dpl.ll(n2);
        }
        if (!this.dpl.ac(this.br(), n2)) {
            this.a(hgc2, 3);
            return;
        }
        if (this.gYb.containsKey(n2)) {
            this.a(hgc2, 2);
            return;
        }
        List list = this.dpl.aa(this.br(), n2);
        if (list != null && !list.isEmpty()) {
            for (Integer n3 : list) {
                if (this.gYb.containsKey(n3)) continue;
                this.a(hgc2, 5);
                return;
            }
        }
        this.gXQ = true;
        this.gYd = hgc2;
        this.gYe = n2;
        if (this.gYa.containsKey(this.dpl.ab(this.br(), n2).getAttachPointName())) {
            Integer n4 = (Integer)this.gYa.get(this.dpl.ab(this.br(), n2).getAttachPointName());
            assert (n4 != null);
            boolean bl2 = false;
            int n5 = this.Zx().jb(n4);
            if (n5 > 0) {
                bl2 = true;
            }
            this.a(hgc2, n2, n4, bl2);
            return;
        }
        this.aXX();
    }

    private void aXX() {
        assert (this.gYd != null);
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), this.gYd.mD);
        kja2.jse = true;
        kja2.bu = 2;
        kja2.ResourceType = this.gYd.hWL;
        kja2.jW = 1;
        this.MessageDelegator.w(kja2);
    }

    private void a(hgc hgc2, int n2, int n3, boolean bl2) {
        double d2 = this.MessageDelegator.yx().TotalTime + 60.0;
        String[] stringArray = hnm.irx;
        String string = null;
        string = bl2 && !gXZ ? "You are about to replace " + lft.Jn(n3) + ". Are you sure you want to accept this? " + lft.Jn(n3) + " will be lost." : "You are about to replace " + lft.Jn(n3) + " with " + lft.Jn(n2) + ". Are you sure you want to accept this? " + lft.Jn(n3) + " will be placed in your backpack.";
        aws aws2 = new aws(this.GUID, d2, string, stringArray);
        aws2.Title = "";
        SFGUID sFGUID = bvd.f(bvd.cXc, hgc2.ano, hgc2.mD.getObjectSpaceGUID());
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.GUID, sFGUID);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.H(60.0);
    }

    private void H(double d2) {
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void a(hgc hgc2, int n2) {
        lis lis2 = (lis)this.MessageDelegator.a(23819, this.getGUID(), hgc2.cC());
        this.MessageDelegator.a(hgc2, lis2);
        lis2.cW = n2;
        this.MessageDelegator.w(lis2);
        this.gYd = null;
        this.gXQ = false;
    }

    public final boolean aXY() {
        return this.gXO;
    }

    public final void jl(boolean bl2) {
        this.gXO = bl2;
    }

    public final azv aXZ() {
        return this.gXN;
    }

    public final void b(azv azv2) {
        this.gXN = azv2;
    }

    public final ajh aYa() {
        return this.dpi;
    }

    public final void a(ajh ajh2) {
        this.dpi = ajh2;
    }

    public final boolean aYb() {
        return this.gXP;
    }

    public final void jm(boolean bl2) {
        this.gXP = bl2;
    }

    public final cfc Zx() {
        return this.dpl;
    }

    public final void a(cfc cfc2) {
        this.dpl = cfc2;
        if (!this.aXY()) assert (this.dpl.lj(this.br()));
    }

    private void a(dzr dzr2) {
        assert (this.dt == null);
        if (dzr2.dt == null) {
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        assert (this.dt != null);
        if (idt2.dt == null) {
            assert (false);
            return;
        }
        if (!this.dt.equals(idt2.dt)) {
            assert (false);
            return;
        }
        if (this.gYd == null) {
            return;
        }
        this.a(this.gYd, 6);
        this.dt = null;
    }

    private void b(hzt hzt2) {
        if (hzt2.dAn == null) {
            return;
        }
        if (this.dt == null) {
            return;
        }
        if (this.gYd == null) {
            return;
        }
        this.cx(this.dt);
        this.dt = null;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getHouseUpgradeButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    this.aXX();
                    return;
                }
                case DECLINE: {
                    this.a(this.gYd, 6);
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            this.a(this.gYd, 6);
        } else {
            this.a(this.gYd, 6);
        }
    }

    private void cx(SFGUID sFGUID) {
        assert (sFGUID != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = sFGUID;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
    }

    private void a(ecn ecn2) {
        ewg ewg2 = (ewg)this.MessageDelegator.a(23821, this.getGUID(), ecn2.cC());
        this.MessageDelegator.a(ecn2, ewg2);
        int[] nArray = new int[this.gYb.size()];
        int n2 = 0;
        for (Integer n3 : this.gYb.keySet()) {
            nArray[n2] = n3;
            ++n2;
        }
        ewg2.fEg = nArray;
        this.MessageDelegator.w(ewg2);
    }

    private void a(ekh ekh2) {
        if (this.emU == null) {
            return;
        }
        if (!this.emU.canToggleGate()) {
            return;
        }
        this.emU.rc();
    }

    private void a(huj huj2) {
        if (this.gYg != null) {
            this.gYg.receiveMessage(huj2);
            return;
        }
        hep hep2 = (hep)this.MessageDelegator.a(23826, this.getGUID(), huj2.cC());
        this.MessageDelegator.a(huj2, hep2);
        hep2.hWc = 0;
        this.MessageDelegator.w(hep2);
    }

    private void a(guu guu2) {
        if (this.gYg != null) {
            this.gYg.receiveMessage(guu2);
            return;
        }
        bbc bbc2 = (bbc)this.MessageDelegator.a(23824, this.getGUID(), guu2.cC());
        this.MessageDelegator.a(guu2, bbc2);
        bbc2.cW = 4;
        bbc2.Amount = 0;
        this.MessageDelegator.w(bbc2);
    }

    private void a(jjh jjh2) {
        ihw ihw2 = (ihw)this.MessageDelegator.a(23830, this.getGUID(), jjh2.cC());
        this.MessageDelegator.a(jjh2, ihw2);
        if (this.gYc == null) {
            this.MessageDelegator.w(ihw2);
            return;
        }
        ihw2.iSz = this.gYc.us();
        ihw2.iSA = this.gYc.ut();
        ihw2.iSy = this.gYc.SE();
        if (this.gYi.isEmpty()) {
            this.MessageDelegator.w(ihw2);
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[this.gYi.size()];
        String[] stringArray = new String[this.gYi.size()];
        String[] stringArray2 = new String[this.gYi.size()];
        int n2 = 0;
        for (fhh fhh2 : this.gYi.values()) {
            sFGUIDArray[n2] = fhh2.SE();
            stringArray[n2] = fhh2.us();
            stringArray2[n2] = fhh2.ut();
            ++n2;
        }
        ihw2.iSC = stringArray;
        ihw2.iSD = stringArray2;
        ihw2.iSB = sFGUIDArray;
        this.MessageDelegator.w(ihw2);
    }

    private void a(aib aib2) {
        bgz bgz2 = (bgz)this.MessageDelegator.a(23838, this.getGUID(), aib2.cC());
        this.MessageDelegator.a(aib2, bgz2);
        bgz2.cse = this.gYi.size();
        bgz2.csf = this.gYh;
        this.MessageDelegator.w(bgz2);
    }

    private void a(fpb fpb2) {
        lrk lrk2 = (lrk)this.MessageDelegator.a(23832, this.getGUID(), fpb2.cC());
        this.MessageDelegator.a(fpb2, lrk2);
        if (!this.aXR()) {
            lrk2.cW = 3;
            this.MessageDelegator.w(lrk2);
            return;
        }
        if (this.gYi.size() >= this.gYh) {
            lrk2.cW = 2;
            this.MessageDelegator.w(lrk2);
            return;
        }
        if (this.hu(fpb2.gkX)) {
            lrk2.cW = 4;
            this.MessageDelegator.w(lrk2);
            return;
        }
        fhh fhh2 = new fhh();
        fhh2.bK(fpb2.gkY);
        fhh2.bL(fpb2.gkZ);
        fhh2.dt(fpb2.gkX);
        this.a(fhh2);
        lrk2.cW = 1;
        lrk2.fWH = this.getGUID();
        lrk2.cuh = this.bu().getPosition();
        lrk2.fWI = this.fWI;
        lrk2.aJU = this.br();
        this.MessageDelegator.w(lrk2);
    }

    private void a(fhh fhh2) {
        assert (this.gYc != null);
        this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_NEW_PLAYER_LIVING, new fsj(fhh2.us()), new fsj(fhh2.ut()));
        this.gYi.put(fhh2.SE(), fhh2);
    }

    protected void e(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        if (this.gYc != null) {
            this.a(this.gYc.SE(), sFChatConstants$ChatNotificationType, hbeArray);
        }
        for (fhh fhh2 : this.gYi.values()) {
            this.a(fhh2.SE(), sFChatConstants$ChatNotificationType, hbeArray);
        }
    }

    protected void a(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private boolean hu(SFGUID sFGUID) {
        return this.gYi.containsKey(sFGUID);
    }

    private final int aYc() {
        return this.gYi.size();
    }

    private void hv(SFGUID sFGUID) {
        assert (this.hu(sFGUID));
        fhh fhh2 = (fhh)this.gYi.remove(sFGUID);
        assert (fhh2 != null);
        this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_PLAYER_NO_LONGER_LIVING, new fsj(fhh2.us()), new fsj(fhh2.ut()));
    }

    private void a(ifw ifw2) {
        ffw ffw2 = (ffw)this.MessageDelegator.a(23836, this.getGUID(), ifw2.cC());
        this.MessageDelegator.a(ifw2, ffw2);
        if (!this.hu(ifw2.gkX)) {
            ffw2.cW = 1;
            this.MessageDelegator.w(ffw2);
            return;
        }
        this.hv(ifw2.gkX);
        ffw2.cW = 2;
        this.MessageDelegator.w(ffw2);
    }

    private void a(kfo kfo2) {
        ayf ayf2 = (ayf)this.MessageDelegator.a(23844, this.getGUID(), kfo2.cC());
        this.MessageDelegator.a(kfo2, ayf2);
        if (!this.hu(kfo2.gkX)) {
            ayf2.cW = 1;
            this.MessageDelegator.w(ayf2);
            return;
        }
        if (this.gYc == null) {
            ayf2.cW = 2;
            this.MessageDelegator.w(ayf2);
            return;
        }
        if (!this.gYc.SE().equals(kfo2.koW)) {
            ayf2.cW = 2;
            this.MessageDelegator.w(ayf2);
            return;
        }
        fhh fhh2 = (fhh)this.gYi.remove(kfo2.gkX);
        assert (fhh2 != null);
        this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_KICKED, fhh2.aOQ(), this.gYc.aOQ());
        ayf2.cW = 3;
        this.MessageDelegator.w(ayf2);
        bai bai2 = (bai)this.MessageDelegator.a(23828, this.getGUID(), fhh2.SE());
        bai2.bso = this.getGUID();
        bai2.bsp = this.gYc.SE();
        bai2.LZ = 3;
        this.MessageDelegator.w(bai2);
    }

    private void aG(boolean bl2) {
        bka bka2 = (bka)this.aup().js(352);
        if (bka2 != null) {
            if (bl2) {
                bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
            } else {
                bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
            }
        }
    }

    private void ty() {
        this.tz();
        bka bka2 = (bka)this.aup().js(352);
        if (bka2 != null) {
            bka2.abq();
        }
    }

    protected void tz() {
        dsy dsy2 = this.aup().js(352);
        if (dsy2 == null) {
            dkh.c(5, "SFHouseServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(dsy2 instanceof cbw)) {
            dkh.c(5, "SFHouseServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        cbw cbw2 = (cbw)dsy2;
        cbw2.ef(true);
    }

    public final fhh aYd() {
        return this.gYc;
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        if (esw2 instanceof jvb) {
            switch (sFMessageBase.caC()) {
                case 25860: {
                    this.a((lkm)sFMessageBase, (jvb)esw2);
                    return true;
                }
            }
        } else if (esw2 instanceof jlu) {
            switch (sFMessageBase.caC()) {
                case 20228: {
                    this.a((jzd)sFMessageBase, (jlu)esw2);
                    return true;
                }
            }
        }
        return false;
    }

    private void a(jzd jzd2, jlu jlu2) {
        iqi iqi2 = (iqi)this.MessageDelegator.a(20229, this.getGUID(), jzd2.cC());
        this.MessageDelegator.a(jzd2, iqi2);
        iqi2.fwr = this.ht(jzd2.kT);
        iqi2.kT = jzd2.kT;
        this.MessageDelegator.w(iqi2);
    }

    private void a(lkm lkm2, jvb jvb2) {
        exh exh2 = (exh)this.MessageDelegator.a(25861, jvb2.getGUID(), lkm2.cC());
        this.MessageDelegator.a(lkm2, exh2);
        exh2.fGM = lft.lge;
        if (!this.ht(lkm2.mD) || jvb2.bsI() == null) {
            exh2.aeC = false;
        } else {
            exh2.aeC = true;
            exh2.aNR = jvb2.bsI().getGUID();
        }
        this.MessageDelegator.w(exh2);
    }

    private void a(agb agb2) {
        bby bby2 = (bby)this.MessageDelegator.a(23846, this.getGUID(), agb2.cC());
        this.MessageDelegator.a(agb2, bby2);
        assert (agb2.mD != null);
        if (this.ht(agb2.mD)) {
            assert (this.gYc != null);
            for (fhh fhh2 : this.gYi.values()) {
                bai bai2 = (bai)this.MessageDelegator.a(23828, this.getGUID(), fhh2.SE());
                bai2.LZ = 2;
                bai2.bso = this.getGUID();
                bai2.bsp = this.gYc.SE();
                this.MessageDelegator.w(bai2);
            }
            this.gYi.clear();
            if (this.gYc.us() != null && this.gYc.ut() != null) {
                this.kg("Former home of " + this.gYc.us() + " " + this.gYc.ut());
            } else {
                this.kg("House");
            }
            this.AC();
            this.gYc = null;
            bby2.cW = 2;
        } else if (this.hu(agb2.mD)) {
            this.gYi.remove(agb2.mD);
            bby2.cW = 3;
        } else {
            bby2.cW = 1;
        }
        this.MessageDelegator.w(bby2);
    }
}

