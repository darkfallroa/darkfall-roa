// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class daq
extends esw {
    public static final String ekN = "prop\\all\\pc_dead\\player_character_tomb_stone_01.xml";
    public static final String ekO = "special\\tombstone_wildlife_small_01.xml";
    private SFGUID HV = null;
    private SFGUID dD = null;
    private int ekP = 0;
    private SFVector3 ekQ = null;
    private jei ekR = null;
    private bdp ekS;
    private boolean eda = true;
    public float edb = 0.0f;
    public float edc = 0.0f;
    private static dux ResourceTree = hsj.bvJ();

    public SFGUID kP() {
        return this.HV;
    }

    public void V(SFGUID sFGUID) {
        this.HV = sFGUID;
    }

    public void g(SFGUID sFGUID) {
        this.dD = sFGUID;
    }

    public boolean amZ() {
        return this.eda;
    }

    public float ana() {
        return this.edb;
    }

    public float anb() {
        return this.edc;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.a(true, this.HV, this.GUID.getOSGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11015: {
                this.a((cvq)sFMessageBase);
                break;
            }
            case 11030: {
                this.a((cty)sFMessageBase);
                break;
            }
            case 11028: {
                this.a((ffx)sFMessageBase);
                break;
            }
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            case 6161: {
                this.a((cfm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void anc() {
        assert (this.dD != null);
        assert (this.ekS.bBF() == 4);
        efr efr2 = (efr)this.ekS.aup().js(10992);
        if (efr2 == null || Math.random() < (double)efr2.OX()) {
            awu awu2 = (awu)this.MessageDelegator.a(6160, this.GUID, bvd.cWq);
            eme eme2 = (eme)this.ekS.aup().js(1328);
            awu2.bnj = eme2.getStringValue();
            awu2.bnk = this.MessageDelegator.aKo().getTimeInMillis();
            this.MessageDelegator.w(awu2);
        } else {
            this.and();
        }
    }

    private final void a(cfm cfm2) {
        Object object;
        Object object2;
        SFVector3 sFVector3 = this.ekS.bu().getPosition();
        duc duc2 = this.anf();
        duc2.bu().setPosition(sFVector3);
        duc2.bu().setRotation(new jei());
        ft[] ftArray = aph.eJ(this.ekS.br());
        ArrayList arrayList = kvs.cgy();
        if (cfm2 != null && (object2 = cfm2.dCm) != null && ((imr[])object2).length != 0) {
            for (imr imr2 : object2) {
                aph.a(imr2, (List)arrayList);
            }
        }
        if (ftArray != null) {
            for (int i2 = 0; i2 < ftArray.length; ++i2) {
                object = ftArray[i2];
                arrayList.add(object);
            }
        }
        duc2.b(arrayList.toArray(new ft[arrayList.size()]));
        if (hip.bqA() && hip.iei) {
            object2 = new guv();
            ((guv)object2).setActive(true);
            ((guv)object2).xF(0);
            object = ((guv)this.MessageDelegator).bkz();
            fro fro2 = lp.hR().hT();
            ((kof)object2).setGUID(fro2.DT());
            ((SFObjectSpaceManager)object).a((guv)object2);
            duc2.setGUID(((guv)object2).DT());
            duc2.bu().setGUID(((guv)object2).DT());
            duc2.eR().rK().setGUID(((guv)object2).DT());
            ((guv)object2).a(duc2);
        } else {
            this.MessageDelegator.a(duc2);
        }
        this.and();
    }

    private void and() {
        this.MessageDelegator.bv(this.ekS.getGUID());
        this.ang();
        this.a(false, this.kP(), this.GUID.getOSGUID());
        this.MessageDelegator.bv(this.GUID);
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 2;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.kP();
        this.MessageDelegator.w(isb2);
    }

    public final void ane() {
        assert (this.ekS.bBF() == 3);
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        switch (lpv2.lqO) {
            case 13315: {
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(lpv2);
            }
        }
    }

    private duc anf() {
        duc duc2 = new duc();
        duc2.setGUID(this.MessageDelegator.bk(bvd.cVs));
        duc2.S(lft.kYc);
        duc2.gn(true);
        duc2.oP(this.ekP);
        if (knm.kCj) {
            duc2.ad(15.0);
        } else {
            duc2.ad(600.0);
        }
        eme eme2 = new eme();
        eme2.setType(1328);
        eme eme3 = (eme)this.ekS.aup().js(1328);
        String string = "creature";
        if (eme3 != null) {
            string = eme3.getStringValue();
        }
        eme2.ib("Poor '" + string + "' is lying here..");
        duc2.aup().d(eme2);
        kbz kbz2 = (kbz)jqf.a(SFMeshObjectConstants$MeshTypes.MESH_FOR_CORPSE);
        kbz2.setGUID(this.MessageDelegator.bk(duc2.getGUID()));
        if (ResourceTree != null && ResourceTree.isDescendant(this.ekP, lft.kYl)) {
            kbz2.setFileName(ekO);
        } else {
            kbz2.setFileName(ekN);
        }
        kbz2.nw(true);
        duc2.b(kbz2);
        le le2 = new le();
        le2.setGUID(this.MessageDelegator.bk(duc2.getGUID()));
        le2.ya(1);
        le2.d(SFInventoryConstants$InventoryType.INVENTORY_LOOT_MONSTER);
        duc2.eR().setGUID(this.MessageDelegator.bk(duc2.getGUID()));
        duc2.eR().a(le2);
        duc2.eR().rK().setObjectType(95);
        return duc2;
    }

    private void a(ffx ffx2) {
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 1;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.HV;
        this.MessageDelegator.w(isb2);
        this.MessageDelegator.a(this.ekS);
        this.e(this.ekS.bu().getGUID(), true);
    }

    private void a(cvq cvq2) {
        if (cvq2.ecW <= 0) {
            dkh.c(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterResourceType is invalid.");
            return;
        }
        if (cvq2.rH == null) {
            dkh.c(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterName is null.");
            return;
        }
        if (cvq2.ecX == null) {
            dkh.c(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterPosition is null.");
            return;
        }
        if (cvq2.ecY == null) {
            dkh.c(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() CharacterRotation is null.");
            return;
        }
        if (!cvq2.cC().equals(this.HV)) {
            dkh.c(5, "SFSessionObjectWildlife", "handleCreateCharacterMessage() SystemOS " + this.HV + " not " + cvq2.cC() + " can send this message.");
            return;
        }
        assert (this.ekS == null);
        this.ekP = cvq2.ecW;
        this.ekQ = cvq2.ecX;
        this.ekR = cvq2.ecY;
        this.eda = cvq2.eda;
        if (this.eda) {
            if (cvq2.edb > 0.0f) {
                this.edb = cvq2.edb;
            }
            if (cvq2.edc > 0.0f) {
                this.edc = cvq2.edc;
            }
        }
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.ResourceType = this.ekP;
        gzg2.aJF = 1;
        gzg2.UG = this.GUID;
        this.MessageDelegator.y(gzg2);
    }

    private void a(ejw ejw2) {
        assert (this.ekS == null);
        if (ejw2.aDe == null) {
            dkh.c(5, "SFSessionObjectWildlife", "handleResourceCreateResponse() Resource could not be created. MessageTag=" + ejw2.ac());
            return;
        }
        this.ekS = (bdp)ejw2.aDe;
        ljh ljh2 = this.ekS.baX();
        assert (ljh2.Jq() != null);
        assert (gxq.b(ljh2.Jq()));
        assert (this.ekS.bu() != null);
        this.ekS.a(this);
        biw biw2 = (biw)this.ekS.bu();
        biw2.setPosition(this.ekQ);
        biw2.setRotation(this.ekR);
        biw2.S(this.ekS.br());
        ljh ljh3 = this.ekS.baX();
        ljh3.setPosition(biw2.getPosition());
        ljh3.setRotation(biw2.getRotation());
        this.anh();
    }

    private void a(cty cty2) {
        if (this.ekS != null) {
            this.MessageDelegator.bv(this.ekS.getGUID());
        }
        this.MessageDelegator.bv(this.GUID);
        this.ang();
        this.a(false, this.HV, this.GUID.getOSGUID());
        isb isb2 = (isb)this.MessageDelegator.a(11031, this.GUID, bvd.cVX);
        isb2.RV = 2;
        isb2.jfo = false;
        isb2.jfp = true;
        isb2.HV = this.HV;
        this.MessageDelegator.w(isb2);
    }

    private void ang() {
        assert (this.dD != null);
        cvy cvy2 = (cvy)this.MessageDelegator.a(13315, this.GUID, this.dD);
        cvy2.jse = true;
        this.MessageDelegator.w(cvy2);
    }

    private void anh() {
        assert (this.HV != null);
        assert (this.ekS != null);
        assert (this.ekS.bu() != null);
        dfu dfu2 = (dfu)this.MessageDelegator.a(11027, this.GUID, this.HV);
        dfu2.jse = true;
        dfu2.iE = 8;
        dfu2.aZj = this.ekS.br();
        dfu2.epV = this.ekS.getGUID();
        dfu2.epW = this.ekS.bu().getGUID();
        dfu2.epX = null;
        dfu2.epY = null;
        dfu2.eqa = 0;
        this.MessageDelegator.d(dfu2);
    }

    private void a(boolean bl2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        ine ine2 = (ine)this.MessageDelegator.a(11049, this.GUID, bvd.cWm);
        ine2.RV = bl2 ? 4 : 5;
        ine2.mv = sFGUID;
        ine2.cKV = sFGUID2;
        this.MessageDelegator.w(ine2);
    }

    private void e(SFGUID sFGUID, boolean bl2) {
        assert (sFGUID != null);
        int[] nArray = new int[]{5, 7};
        inw inw2 = (inw)this.MessageDelegator.a(21765, this.GUID, bvd.cVZ);
        inw2.mv = this.HV;
        inw2.bT = sFGUID;
        inw2.iZM = nArray;
        inw2.RV = bl2 ? 1 : 2;
        this.MessageDelegator.w(inw2);
    }
}

