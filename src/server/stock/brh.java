// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class brh
extends esw
implements cuf,
lug {
    private final gun cMY;
    private static final float bob = 200.0f;
    private cir bxz = new cir();
    private cir bxA = new cir();
    private cir bxB = new cir();
    private Map bxD = kvs.cgz();
    private Map cMZ = kvs.cgz();
    private Map cNa = kvs.cgz();
    private Map cNb = kvs.cgz();
    private Map cNc = kvs.cgz();
    private int cNd = 1;
    private int cNe = 1;
    private Map bxE = kvs.cgz();
    private int bxF = 0;
    private Map bxG = kvs.cgz();
    private int bxH = 0;
    private static final boolean bxs = false;
    private static final double bxt = 0.5;
    private static final double bxu = 600.0;
    private static final double bxv = 1800.0;
    private static final double bxw = 120.0;
    private static final double bxx = 300.0;
    private static final boolean cNf = true;
    private static final double bxy = 10.0;
    private double RE = -1.0;

    public brh(gun gun2) {
        this.cMY = gun2;
    }

    public void doTick(SFGameTime sFGameTime) {
        ieb ieb2;
        int n2;
        int n3;
        if (this.bxD.isEmpty()) {
            return;
        }
        this.t(sFGameTime);
        dkl dkl2 = (dkl)this.bxz.V(sFGameTime.TotalTime);
        if (dkl2 != null) {
            if (lft.JS(dkl2.acg.br())) {
                dkl2.acg.iC().bjl();
                this.b(dkl2.acg);
            } else {
                this.a(dkl2);
                this.bxD.remove(dkl2.acg);
                this.b(dkl2.acg, true);
                this.cMY.c(dkl2.acg, true);
            }
        }
        if ((dkl2 = (dkl)this.bxA.V(sFGameTime.TotalTime)) != null) {
            if (!(dkl2.acg instanceof ieb)) {
                dkh.c(5, "SFDeployablePhysicalObjectManager", "doTick(): Don't know how to report for " + dkl2.acg);
                assert (false);
                return;
            }
            n3 = (int)(dkl2.etF - sFGameTime.TotalTime);
            n2 = (n3 + 30) / 60;
            ieb2 = (ieb)dkl2.acg;
            fsj fsj2 = new fsj(Integer.toString(n2));
            hbe hbe2 = lft.Jo(ieb2.br());
            fsj fsj3 = ieb2.bu() != null && ieb2.bu().Js() != null ? new fsj(hip.cb(ieb2.bu().Js())) : new fsj("Unknown");
            this.cMY.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_TIMEOUT_WARNING, hbe2, fsj3, fsj2);
            dkl2.etG = (double)n3 <= 300.0 ? (dkl2.etG += 60.0) : (dkl2.etG += 1800.0);
            this.bxA.a(dkl2.etG, dkl2);
        }
        if ((dkl2 = (dkl)this.bxB.V(sFGameTime.TotalTime)) != null) {
            if (!(dkl2.acg instanceof ieb)) {
                dkh.c(5, "SFDeployablePhysicalObjectManager", "doTick(): Don't know how to update attributes for " + dkl2.acg);
                assert (false);
                return;
            }
            n3 = (int)(dkl2.etF - sFGameTime.TotalTime);
            n2 = (n3 + 30) / 60;
            ieb2 = (ieb)dkl2.acg;
            ieb2.kg(ieb2.bBX() + "[" + n2 + "]");
            dkl2.etH += 60.0;
            this.bxB.a(dkl2.etH, dkl2);
        }
    }

    private void t(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.RE >= 10.0) {
            Iterator iterator = this.bxD.entrySet().iterator();
            while (iterator.hasNext()) {
                ieb ieb2;
                boolean bl2;
                Map.Entry entry = iterator.next();
                if (!lft.JT(((gcu)entry.getKey()).br()) || !(bl2 = (ieb2 = (ieb)entry.getKey()).bsI().eR().rK().isEmpty())) continue;
                this.a((dkl)entry.getValue());
                iterator.remove();
                this.b((gcu)entry.getKey(), true);
                this.cMY.c((gcu)entry.getKey(), true);
            }
            this.RE = sFGameTime.TotalTime;
        }
    }

    private void a(dkl dkl2) {
        if (dkl2.etF > 0.0) {
            this.bxz.b(dkl2.etF, dkl2);
            dkl2.etF = -1.0;
        }
        if (dkl2.etG > 0.0) {
            this.bxA.b(dkl2.etG, dkl2);
            dkl2.etG = -1.0;
        }
        if (dkl2.etH > 0.0) {
            this.bxB.b(dkl2.etH, dkl2);
            dkl2.etH = -1.0;
        }
    }

    public void a(iwp iwp2, SFVector3 sFVector3, jei jei2, SFGUID sFGUID) {
        if (hsj.bvJ().isDescendant(iwp2.br(), lft.laQ) || hsj.bvJ().isDescendant(iwp2.br(), lft.lgL)) {
            this.c(iwp2.br(), sFVector3, jei2);
        } else if (hsj.bvJ().isDescendant(iwp2.br(), lft.laV)) {
            this.a(iwp2.br(), sFVector3, jei2, sFGUID, -1);
        } else {
            this.d(iwp2.br(), sFVector3, jei2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25346: {
                this.b((dh)sFMessageBase);
                break;
            }
            case 19458: {
                this.c((hgk)sFMessageBase);
                break;
            }
            case 25858: {
                this.a((avy)sFMessageBase);
                break;
            }
            case 22788: {
                this.a((fnn)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void c(int n2, SFVector3 sFVector3, jei jei2) {
        lkj lkj2 = (lkj)this.MessageDelegator.a(25345, this.getGUID(), bvd.cWP);
        lkj2.dBa = true;
        lkj2.Position = sFVector3;
        lkj2.Rotation = jei2;
        lkj2.ResourceType = n2;
        lkj2.dBb = null;
        this.MessageDelegator.w(lkj2);
    }

    private void a(int n2, SFVector3 sFVector3, jei jei2, SFGUID sFGUID, int n3) {
        eyy eyy2 = (eyy)this.MessageDelegator.a(25857, this.getGUID(), bvd.cWR);
        eyy2.S(n2);
        eyy2.setPosition(sFVector3);
        eyy2.setRotation(jei2);
        eyy2.ep(true);
        if (lft.JS(n2)) {
            if (sFGUID == null) {
                dkh.c(5, "SFDeployablePhysicalObjectManager", "sendLocalStorageObjectCreateRequest(): OwnerGUID == null");
                assert (false);
                return;
            }
            eyy2.j(this.bxF);
            this.bxE.put(this.bxF, sFGUID);
            ++this.bxF;
        } else if (lft.JT(n2)) {
            assert (sFGUID == null);
            eyy2.j(n3);
        }
        this.MessageDelegator.w(eyy2);
    }

    private void h(SFGUID sFGUID, int n2) {
        bxo bxo2 = (bxo)this.MessageDelegator.a(25859, this.getGUID(), bvd.cWR);
        bxo2.jse = true;
        bxo2.blE = sFGUID;
        bxo2.apc = false;
        this.MessageDelegator.w(bxo2);
    }

    private void dE(SFGUID sFGUID) {
        kdc kdc2 = (kdc)this.MessageDelegator.a(25347, this.getGUID(), bvd.cWP);
        kdc2.fo = sFGUID;
        kdc2.apc = false;
        this.MessageDelegator.w(kdc2);
    }

    private void d(int n2, SFVector3 sFVector3, jei jei2) {
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.dBa = true;
        hyl2.Position = sFVector3;
        hyl2.Rotation = jei2;
        hyl2.ResourceType = n2;
        hyl2.dBb = null;
        this.MessageDelegator.w(hyl2);
    }

    private void dF(SFGUID sFGUID) {
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWB);
        cjx2.Xd = sFGUID;
        cjx2.dGZ = false;
        this.MessageDelegator.w(cjx2);
    }

    private void b(dh dh2) {
        if (dh2.fp == null) {
            assert (false);
            return;
        }
        iwp iwp2 = (iwp)hsj.bvX().get(dh2.fp.br());
        if (iwp2 == null) {
            this.dE(dh2.fp.getGUID());
            assert (false);
            return;
        }
        this.a((gcu)dh2.fp, iwp2);
        dh2.fp.a(this);
        dh2.fp.d(this);
    }

    private void c(hgk hgk2) {
        assert (hgk2.hXb != null);
        if (hgk2.hXb == null) {
            return;
        }
        iwp iwp2 = (iwp)hsj.bvX().get(hgk2.hXb.br());
        if (iwp2 == null) {
            this.dF(hgk2.Xd);
            assert (false);
            return;
        }
        this.a((gcu)hgk2.hXb, iwp2);
        hgk2.hXb.c(this);
        hgk2.hXb.c(this);
    }

    private void a(avy avy2) {
        if (avy2.blE == null) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Message.LocalStorageObjectGUID == null");
            assert (false);
            return;
        }
        if (avy2.blF == null) {
            dkh.c(5, "handleLocalStorageObjectCreateResponseMessage", "registerObject() Local Storage == null");
            assert (false);
            return;
        }
        if (!(avy2.FI() instanceof ieb)) {
            assert (false);
            return;
        }
        ieb ieb2 = (ieb)avy2.FI();
        int n2 = ieb2.br();
        iwp iwp2 = (iwp)hsj.bvX().get(n2);
        if (iwp2 == null) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Info == null for RT " + n2);
            this.h(avy2.blE, n2);
            assert (false);
            return;
        }
        this.a((gcu)ieb2, iwp2);
        ieb2.jo();
        ieb2.a(this);
        int n3 = avy2.ac();
        if (lft.JS(n2)) {
            SFGUID sFGUID = (SFGUID)this.bxE.remove(n3);
            if (sFGUID == null) {
                dkh.c(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): OwnerGUID=null for MT " + n3);
                assert (false);
                return;
            }
            ieb2.f(this);
            ieb2.jS(sFGUID);
            avy2.blF.a((dfp)null);
        } else if (lft.JT(n2)) {
            ng[] ngArray = (ng[])this.bxG.remove(n3);
            if (ngArray == null) {
                dkh.c(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): Items is null for MT " + n3);
                assert (false);
                return;
            }
            SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType = SFInventoryConstants$InventoryType.getInventoryTypeByResourceType(ieb2.br());
            if (sFInventoryConstants$InventoryType == null) {
                dkh.c(5, "SFDeployablePhysicalObjectManager", "handleLocalStorageObjectCreateResponseMessage(): InvType is null for RT " + ieb2.br());
                assert (false);
                return;
            }
            le le2 = new le();
            le2.d(sFInventoryConstants$InventoryType);
            le2.setGUID(this.MessageDelegator.DT());
            hty hty2 = new hty();
            hty2.setGUID(this.MessageDelegator.DT());
            hty2.setObjectType(115);
            hty2.S(lft.lcT);
            hty2.eR().setGUID(this.MessageDelegator.DT());
            hty2.eR().a(le2);
            le2.b(ngArray);
            this.MessageDelegator.a(hty2);
            ieb2.b(hty2);
        }
    }

    private void a(gcu gcu2, iwp iwp2) {
        this.b(gcu2, iwp2);
        dkl dkl2 = new dkl(this, gcu2);
        if (iwp2.bKY() > 0.0f) {
            dkl2.etF = (double)iwp2.bKY() + this.MessageDelegator.yx().TotalTime;
            this.bxz.a(dkl2.etF, dkl2);
        }
        if (lft.JS(gcu2.br())) {
            dkl2.etG = this.MessageDelegator.yx().TotalTime;
            this.bxA.a(dkl2.etG, dkl2);
            dkl2.etH = this.MessageDelegator.yx().TotalTime;
            this.bxB.a(dkl2.etH, dkl2);
        } else if (hsj.bvJ().isDescendant(gcu2.br(), lft.lgL)) {
            // empty if block
        }
        this.bxD.put(gcu2, dkl2);
    }

    private void b(gcu gcu2, iwp iwp2) {
        if (iwp2.bKZ() <= 0) {
            return;
        }
        if (gcu2 == null) {
            assert (false);
            return;
        }
        if (gcu2.bu() == null) {
            assert (false);
            return;
        }
        if (gcu2.bu().Js() == null) {
            assert (false);
            return;
        }
        assert (!this.cNa.containsKey(this.cNd));
        this.cNa.put(this.cNd, gcu2);
        cfw cfw2 = (cfw)this.MessageDelegator.a(22785, this.getGUID(), this.cMY.cE().getGUID());
        cfw2.Position = gcu2.bu().getPosition();
        cfw2.bD = iwp2.bLa();
        cfw2.ResourceType = iwp2.bKZ();
        cfw2.dCB = false;
        cfw2.bu = this.cNd++;
        this.cMY.cE().receiveMessage(cfw2);
    }

    private void a(fnn fnn2) {
        if (fnn2.TQ == 3) {
            return;
        }
        if (fnn2.TQ != 2) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleAnnotationResponseMessage() Failed in adding annotation. Responsetype: " + fnn2.TQ);
            assert (false);
            return;
        }
        gcu gcu2 = (gcu)this.cNa.remove(fnn2.ac());
        assert (fnn2.gjr != null);
        assert (fnn2.gjr.length == 1);
        assert (gcu2 != null);
        if (fnn2.gjr == null || fnn2.gjr.length != 1) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleAnnotationResponseMessage() Annotations fucked up");
            return;
        }
        igf igf2 = fnn2.gjr[0];
        if (gcu2 == null) {
            this.c(igf2);
            return;
        }
        if (!this.bxD.containsKey(gcu2)) {
            this.c(igf2);
            return;
        }
        this.cMZ.put(gcu2, igf2);
    }

    private void c(igf igf2) {
        assert (igf2 != null);
        if (igf2 == null) {
            return;
        }
        fky fky2 = (fky)this.MessageDelegator.a(22786, this.getGUID(), this.cMY.cE().getGUID());
        fky2.ggu = igf2.ID;
        this.cMY.cE().receiveMessage(fky2);
    }

    @Override
    public void b(gcu gcu2) {
        dkl dkl2 = (dkl)this.bxD.remove(gcu2);
        if (dkl2 == null) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleDeadObject() Could not find this PO: " + gcu2);
            assert (false);
            return;
        }
        this.a(dkl2);
        boolean bl2 = true;
        if (gcu2 instanceof jvb) {
            igf igf2 = (igf)this.cMZ.remove(gcu2);
            if (igf2 != null) {
                this.c(igf2);
            }
            if (lft.JS(gcu2.br())) {
                Object object;
                Object object2;
                ieb ieb2 = (ieb)gcu2;
                hty hty2 = ieb2.bsI();
                if (hty2 != null && (object2 = (gxu)hty2.eR().rK()) != null && (object = ((gxu)object2).blw()) != null && ((ng[])object).length > 0) {
                    int n2 = lft.JU(gcu2.br());
                    assert (n2 != -1);
                    this.a(n2, gcu2.bu().getPosition(), gcu2.bu().getRotation(), null, this.bxH);
                    this.bxG.put(this.bxH, object);
                    ++this.bxH;
                    bl2 = false;
                }
                this.b(gcu2, bl2);
                object2 = ieb2.baZ().js(352);
                if (object2 != null && object2 instanceof efr) {
                    object = (efr)object2;
                    float f2 = ((efr)object).OX();
                    if (f2 <= 0.0f) {
                        this.cMY.a(gcu2, gcu2.iC().bjm(), bl2);
                    } else {
                        this.cMY.c(gcu2, bl2);
                    }
                }
            }
            return;
        }
        if (hsj.bvJ().isDescendant(gcu2.br(), lft.laQ)) {
            igf igf3 = (igf)this.cMZ.remove(gcu2);
            if (igf3 != null) {
                this.c(igf3);
            }
            this.b(dkl2.acg, true);
            this.cMY.a(gcu2, gcu2.iC().bjm(), true);
            return;
        }
        this.cMY.a(gcu2, gcu2.iC().bjm(), bl2);
    }

    private void b(gcu gcu2, boolean bl2) {
        if (gcu2 == null) {
            assert (false);
            return;
        }
        iwp iwp2 = (iwp)hsj.bvX().get(gcu2.br());
        if (iwp2 != null && iwp2.bLb() > 0 && bl2) {
            gcu2.vx(iwp2.bLb());
        }
        if (gcu2 instanceof fwj) {
            this.dF(gcu2.getGUID());
        } else if (gcu2 instanceof frf) {
            this.dE(gcu2.getGUID());
        } else if (gcu2 instanceof ieb) {
            this.h(gcu2.getGUID(), gcu2.br());
        } else {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "removeObject() Unknown objectype: " + gcu2.getClass().getSimpleName());
            assert (false);
        }
        igf igf2 = (igf)this.cMZ.remove(gcu2);
        if (igf2 != null) {
            this.c(igf2);
        }
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
        ieb ieb2;
        if (!this.bxD.containsKey(gcu2)) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleFloatAttributeChanged() Does not contain this object: " + gcu2.getResourceName());
            assert (false);
            return;
        }
        if (efr2.getType() != 352) {
            return;
        }
        if (gcu2 instanceof ieb && (ieb2 = (ieb)gcu2).bBZ() + 0.5 < this.MessageDelegator.yx().TotalTime) {
            ieb2.bk(this.MessageDelegator.yx().TotalTime);
            hbe hbe2 = lft.Jo(gcu2.br());
            fsj fsj2 = gcu2.bu() != null && gcu2.bu().Js() != null ? new fsj(hip.cb(gcu2.bu().Js())) : new fsj("Unknown");
            fsj fsj3 = new fsj(Integer.toString((int)efr2.OX()));
            this.cMY.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_STRONGBOX_HEALTH_CHANGED, hbe2, fsj2, fsj3);
        }
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            case 1046: {
                if (!(esw2 instanceof gcu)) {
                    dkh.c(0, "SFDeployablePhysicalObjectManager", "acceptMessage() not a physicalobject!");
                    assert (false);
                    return false;
                }
                gcu gcu2 = (gcu)esw2;
                if (!hsj.bvJ().isDescendant(gcu2.br(), lft.lgL)) {
                    assert (false);
                    return false;
                }
                this.a((lgx)sFMessageBase, gcu2);
                return true;
            }
        }
        return false;
    }

    private void a(lgx lgx2, gcu gcu2) {
        if (this.cNb.containsKey(gcu2)) {
            return;
        }
        this.cNb.put(gcu2, lgx2);
        this.cNc.put(this.cNe, gcu2);
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), lgx2.mD);
        gmi2.j(this.cNe);
        this.MessageDelegator.w(gmi2);
        ++this.cNe;
    }

    private void a(aem aem2) {
        gcu gcu2 = (gcu)this.cNc.remove(aem2.ac());
        assert (gcu2 != null);
        if (gcu2 == null) {
            return;
        }
        lgx lgx2 = (lgx)this.cNb.remove(gcu2);
        assert (lgx2 != null);
        if (lgx2 == null) {
            return;
        }
        if (!this.bxD.containsKey(gcu2)) {
            return;
        }
        fsj fsj2 = new fsj(aem2.us() + " " + aem2.ut());
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_USE_FLAGS_AREA_PLAYER_FOUND_FLAG, gcu2.bu().getPosition(), fsj2, this.cMY.cE().aiS());
        this.cMY.cE().g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_USE_FLAGS_PERSONAL_PLAYER_FOUND_FLAG, fsj2);
        dkl dkl2 = (dkl)this.bxD.remove(gcu2);
        if (dkl2 == null) {
            dkh.c(5, "SFDeployablePhysicalObjectManager", "handleDeadObject() Could not find this PO: " + gcu2);
            assert (false);
            return;
        }
        this.a(dkl2);
        this.bxD.remove(gcu2);
        this.b(gcu2, true);
        this.cMY.f(gcu2.br(), gcu2.bu().getPosition());
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFVector3 sFVector3, hbe ... hbeArray) {
        fcb fcb2 = (fcb)this.MessageDelegator.a(2347, this.getGUID(), bvd.cWb);
        fcb2.a(sFChatConstants$ChatNotificationType);
        fcb2.aKO = hbeArray;
        fcb2.eiH = sFVector3;
        fcb2.SphereRadius = 200.0f;
        this.MessageDelegator.w(fcb2);
    }
}

