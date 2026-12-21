// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Vector;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.event.SFGlobalEventType;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition$Shapes;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.managers.SFLevelConverter;
import spenefett.worldbuilder.managers.SFWorldbuilderActionManager$AddTypes;

public class SFWorldbuilderActionManager
extends cgf
implements cgj {
    private static final boolean cbys = false;
    private acw cbyt = null;
    private SFGUID cbyu = null;
    private final SFColor cbyv = new SFColor(0.4f, 0.4f, 0.4f);
    private final SFColor cbyw = new SFColor(1.0f, 1.0f, 0.8f);
    private final SFColor cbyx = new SFColor(0.4f, 0.4f, 0.4f);
    private boolean aih = true;
    private final List cbyy = ner.dwb(50);
    private final List cbyz = ner.dwb(50);
    private boolean cbza = false;
    private final int cbzb = 3;
    private int cbzc = 3;
    private boolean cbzd = false;
    private boolean cbze = false;
    private men cbzf;
    private men cbzg;
    private final Random cbzh = new Random();
    private final Vector cbzi = new Vector();

    private SFGUID azx(SFGUID sFGUID) {
        return ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).kbu();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        if (!this.cbze && (object = this.uit()) != null && ((aev)object).akv() == null) {
            ((aev)object).aaa(this);
            this.cbze = true;
        }
        this.uig();
        this.uih();
        if (this.aih) {
            this.aih = false;
            object = this.cbyt.aby();
            this.cbyt.aaa((Map)object);
        } else {
            this.abk();
        }
        this.uif();
    }

    private void uif() {
        for (int i = 0; i < this.cbzi.size(); ++i) {
            SFGUID sFGUID = (SFGUID)this.cbzi.get(i);
            if (this.cbyt.aad(sFGUID) == null) continue;
            this.cbzi.remove(i);
            this.abo(sFGUID, true);
            return;
        }
    }

    private void uig() {
        if (!this.cbza) {
            if (!this.cbyz.isEmpty()) {
                this.cbza = true;
            }
        } else {
            while (!this.cbyz.isEmpty()) {
                mfr mfr2 = (mfr)this.cbyz.remove(0);
                this.cbyt.aaa(mfr2);
            }
            this.cbza = false;
        }
    }

    private void uih() {
        if (!this.cbzd) {
            if (!this.cbyy.isEmpty()) {
                --this.cbzc;
                if (this.cbzc == 0) {
                    this.cbzd = true;
                    this.cbzc = 3;
                }
            }
        } else {
            while (!this.cbyy.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)this.cbyy.remove(0);
                this.cbyt.aab(sFMessageBase);
            }
            this.cbzd = false;
        }
    }

    private void abk() {
        this.aab(this.cbzf);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kov() == 4096) {
            this.aab((hge)sFMessageBase);
        } else {
            nhv.aav(5, this.getClass().getName(), "Got SFMessageBase Message... WTF!");
        }
    }

    private void aab(men men2) {
        Object var2_2 = null;
        while (!men2.isEmpty()) {
            this.aab((hge)men2.qtt());
        }
    }

    private void aab(hge hge2) {
        int n = hge2.kor();
        switch (n) {
            case 4126: {
                this.aaa((hgc)hge2);
                break;
            }
            case 4097: {
                this.aae(hge2);
                break;
            }
            case 4098: {
                nhv.aav(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleWorldbuilderMessage : *NOT IMPLEMENTED* for SFWORLDBUILDER_STATUS_MESSAGE");
                break;
            }
            case 4099: {
                this.aaa((hgb)hge2);
                break;
            }
            case 4100: {
                nhv.aav(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleWorldbuilderMessage : *NOT IMPLEMENTED* for SFWORLDBUILDER_MODIFY_LOGICOBJECT_MESSAGE");
                break;
            }
            case 4101: {
                this.aaa((hgi)hge2);
                break;
            }
            case 4102: {
                this.aab((hgj)hge2);
                break;
            }
            case 4103: {
                nhv.aav(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleWorldbuilderMessage : *NOT IMPLEMENTED* for SFWORLDBUILDER_MODIFY_RELATION_MESSAGE");
                break;
            }
            case 4104: {
                this.aaa((hgm)hge2);
                break;
            }
            case 4105: {
                this.aaa((hgq)hge2);
                break;
            }
            case 4106: {
                this.aaa((hgr)hge2);
                break;
            }
            case 4107: {
                this.aaa((hgs)hge2);
                break;
            }
            case 4108: {
                this.aaa((hgt)hge2);
                break;
            }
            case 4109: {
                this.aaa((hgn)hge2);
                break;
            }
            case 4110: {
                this.aaa((hgx)hge2);
                break;
            }
            case 4111: {
                this.aaa((hgl)hge2);
                break;
            }
            case 4112: {
                this.aaa((hfz)hge2);
                break;
            }
            case 4114: {
                this.aaa((hgz)hge2);
                break;
            }
            case 4115: {
                this.aaa((hgw)hge2);
                break;
            }
            case 4116: {
                this.aaa((hgv)hge2);
                break;
            }
            case 4117: {
                this.aab((hhb)hge2);
                break;
            }
            case 4118: {
                this.aaa((hgo)hge2);
                break;
            }
            case 4119: {
                this.aaa((hgu)hge2);
                break;
            }
            case 4121: {
                this.aaa((hgp)hge2);
                break;
            }
            case 4122: {
                this.aaa((hha)hge2);
                break;
            }
            case 4123: {
                this.aaa((hgy)hge2);
                break;
            }
            case 4124: {
                this.aaa((hfy)hge2);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "Unknown WorldbuilderMessage type [" + n + "]");
            }
        }
    }

    private void aaa(hha hha2) {
        SFAINavMeshGenerator sFAINavMeshGenerator = SFAINavMeshGenerator.aaa(hha2.lvq(), hha2.jzl(), hha2.dic(), hha2.dib());
        sFAINavMeshGenerator.setGUID(hha2.bsf());
        this.aac(sFAINavMeshGenerator);
        sFAINavMeshGenerator.dmx();
    }

    private void aae(hge hge2) {
        int n = hge2.lrz();
        switch (n) {
            case 1: {
                this.aaw(hge2);
                break;
            }
            case 2: {
                this.aax(hge2);
                break;
            }
            case 3: {
                this.aay(hge2);
                break;
            }
            case 10: {
                this.aan(hge2);
                break;
            }
            case 23: {
                this.aao(hge2);
                break;
            }
            case 16: {
                this.aaq(hge2);
                break;
            }
            case 115: {
                this.aau(hge2);
                break;
            }
            case 116: {
                this.aat(hge2);
                break;
            }
            case 8: 
            case 9: {
                this.aar(hge2);
                break;
            }
            case 6: {
                this.aas(hge2);
                break;
            }
            case 7: {
                this.uiq();
                break;
            }
            case 13: {
                this.uit().bbg();
                this.abo(hge2.bsf(), true);
                break;
            }
            case 53: {
                this.uit().ajg(hge2.bsf());
                break;
            }
            case 46: {
                this.uit().ayx(1);
                break;
            }
            case 47: {
                this.uit().ayx(2);
                break;
            }
            case 14: {
                break;
            }
            case 17: {
                this.aak(hge2);
                break;
            }
            case 18: {
                this.uio();
                break;
            }
            case 20: {
                this.aav(hge2);
                break;
            }
            case 22: {
                this.aal(hge2);
                break;
            }
            case 32: {
                this.uir();
                break;
            }
            case 33: {
                this.aaj(hge2);
                break;
            }
            case 34: {
                this.aap(hge2);
                break;
            }
            case 35: {
                this.uin();
                break;
            }
            case 41: {
                this.aai(hge2);
                break;
            }
            case 52: {
                this.aag(hge2);
                break;
            }
            case 42: {
                this.aah(hge2);
                break;
            }
            case 36: {
                assert (false) : "SFWorldbuilderMessage.GET_UNIQUE_OBJECTS_FROM_WORLDFILE depricated!";
                break;
            }
            case 39: {
                assert (false) : "SFWorldbuilderMessage.COPY_FILES_FOR_OBJECT depricated!";
                break;
            }
            case 37: {
                this.aam(hge2);
                break;
            }
            case 38: {
                this.uim();
                break;
            }
            case 43: {
                this.uii();
                break;
            }
            case 40: {
                this.aaf(hge2);
                break;
            }
            case 117: {
                this.bsu(hge2.lsj());
                break;
            }
            case 44: {
                this.uij();
                break;
            }
            case 45: {
                this.uil();
                break;
            }
            case 48: {
                this.uik();
                break;
            }
            case 118: {
                this.yuk();
                break;
            }
            case 49: {
                this.aba(hge2);
                break;
            }
            case 50: {
                this.uit().aco(0);
            }
        }
    }

    private void uii() {
        SFGUID sFGUID = SFWorldbuilderGlobals.zvd;
        while (sFGUID != null) {
            SFGUID sFGUID2 = this.acy(sFGUID, 3);
            if (sFGUID2 == null && sFGUID != SFWorldbuilderGlobals.zvd) {
                this.uit().abb(sFGUID);
            }
            sFGUID = sFGUID2;
        }
    }

    private void bsu(boolean bl) {
        mps mps2 = (mps)this.cbyt.aag(12);
        mps2.blu(net.boyu);
        mps2.cwc(65536);
        mps2.azr(bl);
        this.cbyt.aaa(mps2);
    }

    private void aaa(hfy hfy2) {
        SFGUID sFGUID = this.azx(net.boyu);
        SFObject sFObject = hfy2.aknb;
        if (sFObject.getGUID() == null) {
            sFObject.setGUID(sFGUID);
        }
        this.cbyt.aaa(sFObject);
        nhv.aav(0, this.getClass().getSimpleName(), "handleAddObjectMessage() : Add new Object [" + sFObject.getClass().getSimpleName() + "] with GUID = " + String.valueOf(sFGUID));
    }

    private void aaa(hgy hgy2) {
        SFGUID sFGUID = this.uip();
        if (sFGUID != null) {
            List list = hgy2.lvn();
            SFVector3[] sFVector3Array = list.toArray(new SFVector3[list.size()]);
            this.aaa(net.boyu, sFGUID, sFVector3Array, false);
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "handleShootRayMessage() : HeightObject is null!");
        }
    }

    private void uij() {
        if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "Adding new global event!");
            SFGlobalEvent sFGlobalEvent = bso.aaa(SFGlobalEventType.SFX_FIREWORKS);
            dwo dwo2 = new dwo(sFGlobalEvent);
            dwo2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwo2.setPosition(sFVector3);
            this.cbyt.aaa(dwo2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating global event representation object", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void uik() {
        if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "Adding new sound emitter");
            dwu dwu2 = new dwu();
            dwu2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwu2.setPosition(sFVector3);
            this.cbyt.aaa(dwu2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating global event representation object", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void yuk() {
        if (this.cbyu == null) {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating trigger volume representation object", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
            return;
        }
        nhv.aav(0, this.getClass().getName(), "createTriggerVolumeRepresentation() Adding new trigger volume");
        rsb rsb2 = new rsb();
        rsb2.setGUID(this.azx(this.cbyu));
        SFVector3 sFVector3 = this.getCameraPosition();
        rsb2.setPosition(sFVector3);
        SFTriggerVolumeDefinition sFTriggerVolumeDefinition = rsb2.xqj();
        sFTriggerVolumeDefinition.cqlc = SFTriggerVolumeDefinition$Shapes.BOX;
        sFTriggerVolumeDefinition.Position = new SFVector3(sFVector3);
        sFTriggerVolumeDefinition.cqfx = 5.0f;
        sFTriggerVolumeDefinition.cqld = 2.5f;
        sFTriggerVolumeDefinition.cqle = 5.0f;
        sFTriggerVolumeDefinition.cqlf = 900.0f;
        this.cbyt.aaa(rsb2);
    }

    private void uil() {
        if (this.cbyu != null) {
            dwt dwt2 = new dwt();
            dwt2.setGUID(this.azx(this.cbyu));
            this.cbyt.aaa(dwt2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating road object", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void aab(hhb hhb2) {
        if (hhb2.lvy()) {
            this.uit().aaa(hhb2);
        } else if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "handleWorldbuilderSFWorldbuilderSpecialEffectAddMessage() : Adding SpecialEffect Type = " + hhb2.lvt());
            dww dww2 = new dww();
            if (hhb2.bsf() == null) {
                dww2.setGUID(this.azx(this.cbyu));
            } else {
                dww2.setGUID(hhb2.bsf());
            }
            dww2.agd(hhb2.lvs());
            dww2.cfo(hhb2.lvt());
            dww2.agq(hhb2.lvu());
            dww2.setPosition(hhb2.lvw());
            dww2.bea(hhb2.jzr());
            this.aac(dww2);
        } else {
            nhv.aav(0, this.getClass().getName(), "Cannot Add SpecialEffect to NULL ObjectSpace");
        }
    }

    private void aaa(hgv hgv2) {
        mpq mpq2 = (mpq)this.cbyt.aag(13);
        mpq2.aaa(hgv2.luh());
        mpq2.blu(net.boyu);
        mpq2.cwb(hgv2.lui());
        mpq2.bac(hgv2.luj());
        mpq2.axk(hgv2.luk());
        mpq2.axm(hgv2.lum());
        mpq2.axl(hgv2.lul());
        mpq2.ast(hgv2.lun());
        mpq2.setXMLFileName(hgv2.luo());
        mpq2.axo(hgv2.lup());
        mpq2.axp(hgv2.luq());
        mpq2.axq(hgv2.lur());
        this.cbyt.aaa(mpq2);
    }

    private void aaf(hge hge2) {
        nhv.aav(0, this.getClass().getName(), "saveMeshMaterialEditedMesh() : Saving Mesh!");
        String string = SFWorldbuilderGlobals.bvwp;
        mni mni2 = (mni)this.cbyt.aae(3590);
        mni2.blu(net.boyu);
        mni2.setTextureName(string);
        mni2.cnd(0);
        mni2.cne(0);
        mni2.ahm(hge2.bsf());
        mni2.dtm(2);
        mni2.dtl(1);
    }

    private void aaa(hgw hgw2) {
        nhv.aav(0, this.getClass().getName(), "handleWorldbuilderReloadMessage() : GOT IT! Type = " + hgw2.lux());
        mps mps2 = (mps)this.cbyt.aag(12);
        mps2.blu(net.boyu);
        mps2.cwc(hgw2.lux());
        mps2.setTextureName(hgw2.getTextureName());
        mps2.setShaderName(hgw2.gtz());
        mps2.axr(hgw2.lus());
        mps2.setMeshName(hgw2.getMeshName());
        mps2.axv(hgw2.luw());
        this.cbyt.aaa(mps2);
    }

    private void aaa(hgz hgz2) {
        nhv.aav(0, this.getClass().getName(), "handleWorldbuilderSkinnedBoneInfoMessage() : Got Message: " + String.valueOf(hgz2));
        mpy mpy2 = (mpy)this.cbyt.aag(11);
        mpy2.ayc(hgz2.lvo());
        mpy2.blt(this.azx(net.boyu));
        mpy2.blu(net.boyu);
        mpy2.cwe(hgz2.lvp());
        this.cbyt.aaa(mpy2);
    }

    public void uim() {
        if (SFWorldbuilderGlobals.zvd != null) {
            SFObject sFObject = this.cbyt.aad(SFWorldbuilderGlobals.zvd);
            if (sFObject instanceof bps) {
                aev aev2 = this.uit();
                bps bps2 = (bps)sFObject;
                if (bps2.esp() == 2) {
                    ((bps)sFObject).axa(1);
                    aev2.aax(false);
                } else if (bps2.esp() == 1) {
                    ((bps)sFObject).axa(2);
                    aev2.aax(true);
                }
            }
        } else {
            nhv.aav(4, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "toggleEditSelectedCollection() : SelectedObject is null! Cannot toggle.");
        }
    }

    private void aaa(hfz hfz2) {
        if (hfz2.amw() == 0) {
            mlc mlc2 = (mlc)this.cbyt.aae(775);
            mlc2.csq(hfz2.lrp());
            mlc2.aev(hfz2.lln());
            mlc2.abr(hfz2.getRotation());
            mlc2.abq(hfz2.amy());
            mlc2.aby(hfz2.amx());
            mlc2.bim(hfz2.lrn());
            mlc2.bin(hfz2.lrm());
            mlc2.axs(hfz2.lrq());
            mlc2.blu(hfz2.lrn());
            mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            this.cbyt.aaa(mlc2);
        } else if (hfz2.amw() == 1) {
            mlh mlh2;
            if (hfz2.lrr()) {
                mlh2 = (mlg)this.cbyt.aae(782);
                mlh2.njs = false;
                mlh2.blzl = hfz2.lrp();
                mlh2.DeltaRot = new nir(hfz2.getRotation());
                mlh2.DeltaPos = hfz2.amy();
                mlh2.qqb = hfz2.lrn();
                mlh2.qqc = hfz2.lrm();
                mlh2.RelationGUID = hfz2.lrq();
                mlh2.afs = hfz2.lrn();
                this.cbyt.aaa(mlh2);
            }
            mlh2 = (mlh)this.cbyt.aae(778);
            mlh2.blzl = hfz2.lrp();
            mlh2.DeltaRot = new nir(hfz2.getRotation());
            mlh2.DeltaPos = hfz2.amy();
            mlh2.qqb = hfz2.lrn();
            mlh2.qqc = hfz2.lrm();
            mlh2.RelationGUID = hfz2.lrq();
            mlh2.afs = hfz2.lrn();
            this.cbyt.aaa(mlh2);
            nhv.aav(0, this.getClass().getName(), "handleWorldbuilderAttachpointModifyMessage() : Made new Object2Object relation from " + String.valueOf(hfz2.aej()) + ", to " + String.valueOf(hfz2.ess()));
        } else assert (false);
    }

    private void aaa(hgl hgl2) {
        Map map2 = this.cbyt.aby();
        SFGUID sFGUID = hgl2.bsf();
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        dxg dxg2 = (dxg)map2.get(sFGUID2);
        dxg dxg3 = (dxg)map2.get(hgl2.lst());
        SFObject sFObject = this.cbyt.aad(sFGUID);
        if (dxg2 == null || dxg3 == null || sFObject == null) {
            String string = "Could not Move Object [" + String.valueOf(sFObject) + "] From OS [" + String.valueOf(dxg2) + "] to OS [" + String.valueOf(dxg3) + "]";
            nhv.aav(5, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : " + string);
            this.aaa(string, "Error moving object", true, 2);
            return;
        }
        if (sFObject instanceof bps) {
            nhv.aav(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : Copying ObjectCollection");
            bps bps2 = (bps)sFObject;
            ArrayList arrayList = (ArrayList)bps2.esm();
            List list = (List)arrayList.clone();
            dxg2.aaj(sFObject);
            sFObject.reset();
            sFObject.setGUID(dxg3.kbu());
            SFObject sFObject2 = null;
            for (int i = 0; i < list.size(); ++i) {
                sFObject2 = (SFObject)list.get(i);
                sFObject2.reset();
                sFObject2.setGUID(dxg3.kbu());
                bps2.aaa(sFObject2);
            }
            this.cbyt.aaa(sFObject);
            return;
        }
        if (sFObject.getClass().equals(cjc.class)) {
            nhv.aav(0, this.getClass().getSimpleName(), "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : Copying MeshObject. Class = " + sFObject.getClass().getSimpleName());
            cjc cjc2 = (cjc)sFObject;
            cjc cjc3 = null;
            try {
                cjc3 = (cjc)((cjc)sFObject).getClass().newInstance();
            }
            catch (InstantiationException instantiationException) {
                instantiationException.printStackTrace();
                return;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
                return;
            }
            dxg2.aaj(sFObject);
            cjc3.aag(cjc2.gax());
            cjc3.ado(cjc2.gav());
            cjc3.setObjectDescriptionFilename(cjc2.getObjectDescriptionFilename());
            cjc3.amr(cjc2.getFileName());
            cjc3.setObjectType(cjc2.getObjectType());
            cjc3.setGUID(dxg3.kbu());
            this.cbyt.aaa(sFObject);
            return;
        }
        if (sFObject.getClass().equals(duw.class)) {
            nhv.aav(0, this.getClass().getSimpleName(), "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : Copying WorldMeshObject. Class = " + sFObject.getClass().getSimpleName());
            duw duw2 = (duw)sFObject;
            duw duw3 = null;
            try {
                duw3 = (duw)((duw)sFObject).getClass().newInstance();
            }
            catch (InstantiationException instantiationException) {
                instantiationException.printStackTrace();
                return;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
                return;
            }
            dxg2.aaj(sFObject);
            duw3.setRotation(duw2.getRotation());
            duw3.setPosition(duw2.getPosition());
            duw3.setObjectDescriptionFilename(duw2.getObjectDescriptionFilename());
            duw3.setObjectType(duw2.getObjectType());
            duw3.setGUID(dxg3.kbu());
            this.cbyt.aaa(duw3);
            return;
        }
        if (sFObject.getObjectType() == 46) {
            dww dww2 = (dww)sFObject;
            duz duz2 = dww2.jsy();
            duz2.setGUID(dxg3.kbu());
            dxg2.aaj(sFObject);
            this.cbyt.aaa(duz2);
            return;
        }
        String string = "Could not Move Object [" + String.valueOf(sFObject) + "] From OS [" + String.valueOf(dxg2) + "] to OS [" + String.valueOf(dxg3) + "]. ObjectType [" + sFObject.getClass().getSimpleName() + "] not supported!";
        nhv.aav(5, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : " + string);
        this.aaa(string, "Error moving object", true, 2);
    }

    private void uin() {
        if (this.cbyu != null) {
            if (!this.aaa(SFWorldbuilderActionManager$AddTypes.SPAWN_POINT)) {
                return;
            }
            nhv.aav(0, this.getClass().getName(), "Adding new SpawnPoint!");
            dwv dwv2 = new dwv();
            dwv2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwv2.setPosition(sFVector3);
            this.cbyt.aaa(dwv2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating SpawnPoint", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void aag(hge hge2) {
        if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "Adding new NPC City!");
            dwq dwq2 = new dwq();
            dwq2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwq2.setPosition(sFVector3);
            dwq2.aev(hge2.abn());
            dwq2.abo((float)hge2.kxc());
            this.cbyt.aaa(dwq2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating NPC City", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void aah(hge hge2) {
        if (this.cbyu != null) {
            if (!this.aaa(SFWorldbuilderActionManager$AddTypes.MESH)) {
                return;
            }
            nhv.aav(0, this.getClass().getName(), "Adding new Bindstone!");
            dwl dwl2 = new dwl();
            dwl2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwl2.setPosition(sFVector3);
            dwl2.setObjectDescriptionFilename(hge2.getFileName());
            dwl2.setBindstoneName(hge2.abn());
            this.cbyt.aaa(dwl2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating SpawnPoint", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private boolean aaa(SFWorldbuilderActionManager$AddTypes sFWorldbuilderActionManager$AddTypes) {
        if (this.cbyu == null) {
            return false;
        }
        dxg dxg2 = (dxg)this.cbyt.aby().get(this.cbyu);
        if (pvh.bnt(dxg2.getGUID())) {
            this.aaa("Object Space Is Locked", "Error adding object...", true, 2);
            return false;
        }
        switch (sFWorldbuilderActionManager$AddTypes.ordinal()) {
            case 1: {
                int n = 13;
                if (dxg2.kca() == 13) break;
                if (dxg2.kbr().size() > 2) {
                    String string = "Cannot add " + sFWorldbuilderActionManager$AddTypes.getTypeName() + " to ObjectSpace " + String.valueOf(dxg2.getGUID()) + ". Select a [" + dxn.cfx(13) + "] OS, or create a new one!";
                    this.aaa(string, "Error adding " + sFWorldbuilderActionManager$AddTypes.getTypeName(), true, 2);
                    nhv.aav(5, this.getClass().getName(), string);
                    return false;
                }
                String string = sFWorldbuilderActionManager$AddTypes.getTypeName() + " Added to non [" + dxn.cfx(13) + "] ObjectSpace. Setting Objectspace Type to [" + dxn.cfx(13) + "] !";
                this.aaa(string, "Creating " + sFWorldbuilderActionManager$AddTypes.getTypeName(), true, 0);
                nhv.aav(2, this.getClass().getName(), string);
                dxg2.cfu(13);
                break;
            }
            case 2: {
                int n = 14;
                if (dxg2.kca() == 14) break;
                if (dxg2.kbr().size() > 2) {
                    String string = "Cannot add " + sFWorldbuilderActionManager$AddTypes.getTypeName() + " to ObjectSpace " + String.valueOf(dxg2.getGUID()) + ". Select a [" + dxn.cfx(14) + "] OS, or create a new one!";
                    this.aaa(string, "Error adding " + sFWorldbuilderActionManager$AddTypes.getTypeName(), true, 2);
                    nhv.aav(5, this.getClass().getName(), string);
                    return false;
                }
                String string = sFWorldbuilderActionManager$AddTypes.getTypeName() + " Added to non [" + dxn.cfx(14) + "] ObjectSpace. Setting Objectspace Type to [" + dxn.cfx(14) + "] !";
                this.aaa(string, "Creating " + sFWorldbuilderActionManager$AddTypes.getTypeName(), true, 0);
                nhv.aav(2, this.getClass().getName(), string);
                dxg2.cfu(14);
                break;
            }
            case 0: {
                switch (dxg2.kca()) {
                    case 0: {
                        return true;
                    }
                }
                String string = "Cannot Add objects to Objectspace " + String.valueOf(dxg2.getGUID()) + ". Add to NORMAL OS type.";
                this.aaa(string, "Error adding object", true, 2);
                nhv.aav(5, this.getClass().getName(), string);
                return false;
            }
            default: {
                return true;
            }
        }
        return true;
    }

    private void aai(hge hge2) {
        if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "Adding new SpawnPoint!");
            nhv.aav(0, this.getClass().getName(), "createElevator() : ");
            dwy dwy2 = new dwy();
            dwy2.setGUID(this.azx(this.cbyu));
            if (hge2.getFileName() != null) {
                dwy2.asq(hge2.getFileName());
            }
            SFVector3 sFVector3 = this.getCameraPosition();
            dwy2.setPosition(sFVector3);
            this.cbyt.aaa(dwy2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot Add Object. No ObjectSpace is selected!", "Error creating SpawnPoint", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void aaa(hgx hgx2) {
        nhv.aav(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleResourceSkinnedConversionMessage() : Got Message!. Message.isCullBonesWithSameKey() = " + hgx2.lvh());
        mpz mpz2 = (mpz)this.cbyt.aag(7);
        mpz2.cwd(hgx2.luz());
        mpz2.axx(hgx2.lvb());
        if (hgx2.lvd() != null) {
            mpz2.abm(hgx2.lvd());
        } else {
            mpz2.abm(new String[]{"lol"});
        }
        mpz2.axy(hgx2.lvc());
        mpz2.axz(hgx2.lve());
        mpz2.aya(hgx2.lvf());
        mpz2.aaa(hgx2.lvg());
        mpz2.blt(this.azx(net.boyu));
        mpz2.blu(net.boyu);
        mpz2.axw(hgx2.lva());
        mpz2.bad(hgx2.lvh());
        mpz2.bmq(hgx2.lvj());
        mpz2.bnu(hgx2.lvi());
        mpz2.bag(hgx2.lvl());
        mpz2.bah(hgx2.lvm());
        if (hgx2.lvd() != null) {
            nhv.aav(0, this.getClass().getName(), "handleResourceSkinnedConversionMessage() : PSAFiles length = " + mpz2.lvd().length + ", PSKCheckerFile = " + mpz2.rng());
        }
        this.cbyt.aaa(mpz2);
        if (mpz2.lvg() == null) {
            nhv.aav(0, this.getClass().getName(), "handleResourceSkinnedConversionMessage() : AnimMap is null.");
        }
        String string = "Resource Skinned Conversion Request Sent!";
        if (hgx2.lvk()) {
            this.aaa("Resource Skinned Conversion Request Sent!", "Animation Converted", true, 0);
        }
    }

    private void aaa(hgm hgm2) {
        if (SFWorldbuilderGlobals.bvwm == null && hgm2.bsf() == null) {
            nhv.aav(5, this.getClass().getName(), "handleInsertWaterMessage() : No ObjectSpace selected and ObjectGUID = null");
            return;
        }
        if (hgm2.lsu() == 1) {
            SFSphereShapeRepresentationObject sFSphereShapeRepresentationObject = new SFSphereShapeRepresentationObject();
            if (hgm2.bsf() != null) {
                sFSphereShapeRepresentationObject.setGUID(hgm2.bsf());
            } else {
                sFSphereShapeRepresentationObject.setGUID(this.azx(SFWorldbuilderGlobals.bvwm));
            }
            sFSphereShapeRepresentationObject.setRadius(hgm2.getRadius());
            if (hgm2.getPosition() == null) {
                sFSphereShapeRepresentationObject.setPosition(this.getCameraPosition());
            } else {
                sFSphereShapeRepresentationObject.setPosition(hgm2.getPosition());
            }
            if (hgm2.getRotation() == null) {
                sFSphereShapeRepresentationObject.aab(new SFVector3());
            } else {
                sFSphereShapeRepresentationObject.aab(hgm2.getRotation());
            }
            this.cbyt.aaa(sFSphereShapeRepresentationObject);
            nhv.aav(0, this.getClass().getSimpleName(), "handleObjectShapeCreateMessage() : Position = " + String.valueOf(sFSphereShapeRepresentationObject.getPosition()));
        } else {
            dve dve2 = new dve();
            if (hgm2.bsf() != null) {
                dve2.setGUID(hgm2.bsf());
            } else {
                dve2.setGUID(this.azx(SFWorldbuilderGlobals.bvwm));
            }
            dve2.cfd(hgm2.lsu());
            dve2.setScale(hgm2.getScale());
            dve2.apk(hgm2.jtd());
            dve2.apl(hgm2.jte());
            dve2.apm(hgm2.jtf());
            dve2.setRadius(hgm2.getRadius());
            dve2.apj(hgm2.jtc());
            dve2.cfc(hgm2.jtj());
            dve2.cfb(hgm2.jti());
            dve2.cez(hgm2.jtg());
            dve2.cfa(hgm2.jth());
            if (hgm2.getPosition() == null) {
                dve2.setPosition(this.getCameraPosition());
            } else {
                dve2.setPosition(hgm2.getPosition());
            }
            if (hgm2.getPosition() == null) {
                dve2.aab(new SFVector3());
            } else {
                dve2.aab(hgm2.getRotation());
            }
            this.cbyt.aaa(dve2);
        }
    }

    private void aac(cgf cgf2) {
        if (this.acx(SFWorldbuilderGlobals.zvd, 2)) {
            fdu fdu2 = (fdu)this.cbyt.aac(9475);
            fdu2.bfa(SFWorldbuilderGlobals.zvd);
            fdu2.aal(net.bowf);
            nhv.aav(0, this.getClass().getName(), "Sending ObjectAddMessage: " + cgf2.getClass().getName());
            fdu2.aao(cgf2);
            this.cbyt.aab(fdu2);
        } else {
            SFGUID sFGUID = this.acy(SFWorldbuilderGlobals.zvd, 2);
            if (sFGUID != null) {
                fdu fdu3 = (fdu)this.cbyt.aac(9475);
                fdu3.bfa(SFWorldbuilderGlobals.zvd);
                fdu3.aal(net.bowf);
                nhv.aav(0, this.getClass().getName(), "Sending ObjectAddMessage: " + cgf2.getClass().getName());
                fdu3.aao(cgf2);
                this.cbyt.aab(fdu3);
            } else {
                this.cbyt.aaa(cgf2);
            }
        }
    }

    private void aaa(hgq hgq2) {
        nhv.aav(0, this.getClass().getName(), "Got SFWorldbuilderResourceMeshConvertMessage, Type [" + hgq2.lsy() + "], SFFile [" + hgq2.getFileName() + "]");
        mpj mpj2 = (mpj)this.cbyt.aag(3);
        mpj2.blu(net.boyu);
        mpj2.cvt(hgq2.lsy());
        mpj2.azs(hgq2.lta());
        mpj2.ata(hgq2.kfe());
        mpj2.awx(hgq2.lsz());
        mpj2.azt(hgq2.ltb());
        mpj2.azu(hgq2.ltd());
        mpj2.setScale(hgq2.getScale());
        mpj2.asr(hgq2.ltc());
        this.cbyt.aaa(mpj2);
    }

    private void aaa(hgr hgr2) {
        mpk mpk2 = (mpk)this.cbyt.aag(6);
        mpk2.blu(net.boyu);
        mpk2.cvu(hgr2.lte());
        mpk2.awy(hgr2.ltf());
        mpk2.awz(hgr2.ltg());
        mpk2.axb(hgr2.lti());
        mpk2.axd(hgr2.ltl());
        mpk2.axc(hgr2.ltj());
        mpk2.axa(hgr2.lth());
        mpk2.azv(hgr2.ltk());
        this.cbyt.aaa(mpk2);
        String string = "Blend XML SFFile saved as: " + hgr2.ltg();
        this.aaa(string, "Mesh Blend", true, 0);
    }

    private void aaa(hgs hgs2) {
        mpl mpl2 = (mpl)this.cbyt.aag(4);
        mpl2.cvv(hgs2.ltm());
        mpl2.blu(net.boyu);
        mpl2.azy(hgs2.ltu());
        mpl2.setXMLFileName(hgs2.getXMLFileName());
        mpl2.ata(hgs2.kfe());
        mpl2.ahm(this.azx(net.bowf));
        mpl2.azx(hgs2.ltp());
        mpl2.axf(hgs2.ltr());
        mpl2.axg(hgs2.lts());
        mpl2.axh(hgs2.ltt());
        mpl2.axe(hgs2.ltq());
        mpl2.setScale(hgs2.getScale());
        mpl2.azw(hgs2.lto());
        this.cbyt.aaa(mpl2);
    }

    private void aaa(hgt hgt2) {
        nhv.aav(0, this.getClass().getName(), "Got SFWorldbuilderResourceMeshScenePreProcessMessage");
        lvh lvh2 = new lvh();
        Map map2 = lvh2.aaa(hgt2.lub(), true, true);
        boolean bl = false;
        if (hgt2.luc() == 2) {
            nhv.aav(0, this.getClass().getName(), "handleResourceMeshScenePreProcessMessage() : lalala");
            bl = true;
        }
        if (map2 != null && !map2.isEmpty()) {
            Object object;
            ArrayList arrayList = ner.rzj();
            String string = null;
            SFVector3 sFVector3 = null;
            SFObject sFObject2 = null;
            ndz ndz2 = null;
            for (SFObject sFObject2 : map2.values()) {
                if (sFObject2.getObjectType() != 5 && sFObject2.getObjectType() != 24) continue;
                if (bl && sFObject2.getObjectType() == 24) {
                    object = (duw)sFObject2;
                    string = lqq.bfj(((SFObject)object).getObjectDescriptionFilename());
                    sFVector3 = ((duw)object).getPosition();
                    nhv.aav(0, this.getClass().getName(), "handleResourceMeshScenePreProcessMessage() : TILENAME = " + string);
                    continue;
                }
                object = (duw)sFObject2;
                ndz2 = new ndz();
                ndz2.bot(true);
                ndz2.bkl(sFObject2.getGUID());
                ndz2.setPosition(new SFVector3(((duw)object).getPosition()));
                ndz2.setRotation(new SFVector3(((duw)object).cob()));
                ndz2.setDiffuseColor(SFColorRGBA.BRIGHT_WHITE);
                ndz2.axf("Normal");
                ndz2.setXMLName(((SFObject)object).getObjectDescriptionFilename());
                if (ndz2.getRotation() != null && ndz2.getPosition() != null && ndz2.ehf() != null && ndz2.getXMLName() != null) {
                    arrayList.add(ndz2);
                    continue;
                }
                nhv.aav(5, this.getClass().getName(), "Something wrong with MeshFrep for: " + ((SFObject)object).getObjectDescriptionFilename() + ", GUID: " + String.valueOf(((SFObject)object).getGUID()));
            }
            if (bl && (string == null || sFVector3 == null)) assert (false) : "Found no Tile for ConvexHull processing!!";
            if (!arrayList.isEmpty()) {
                ndz[] ndzArray = arrayList.toArray(new ndz[arrayList.size()]);
                if (ndzArray != null) {
                    object = (mpm)this.cbyt.aag(5);
                    ((mpu)object).blu(net.boyu);
                    ((mpm)object).cvy(hgt2.luc());
                    ((mpm)object).cvx(hgt2.lua());
                    ((mpm)object).cvw(hgt2.ltz());
                    ((mpm)object).aaa(ndzArray);
                    ((mpm)object).avs(string);
                    ((mpm)object).ait(sFVector3);
                    this.cbyt.aaa((mpu)object);
                    nhv.aav(0, this.getClass().getName(), "Sent Array with [" + arrayList.size() + "] Meshes in it!");
                    this.aaa("1 Scene with [" + arrayList.size() + "] Object(s) Processed", "Scene Preprocessing Complete", false, 0);
                } else {
                    nhv.aav(5, this.getClass().getName(), "OOPS. FUCK!!");
                }
            } else {
                nhv.aav(4, this.getClass().getName(), "handleResourceCollisionPreProcessMessage() : Mesh Map is empty!");
            }
        }
    }

    private void aaa(hgu hgu2) {
        mpp mpp2 = (mpp)this.cbyt.aag(17);
        mpp2.dug(hgu2.lug());
        mpp2.bmo(hgu2.lud());
        mpp2.bmp(hgu2.lue());
        mpp2.duf(hgu2.luf());
        mpp2.blu(net.boyu);
        this.cbyt.aaa(mpp2);
    }

    private void aaa(hgp hgp2) {
    }

    private void aaa(hgo hgo2) {
        nhv.aav(0, this.getClass().getSimpleName(), "handleLevelConversionMessage() : ");
        SFLevelConverter sFLevelConverter = new SFLevelConverter();
        sFLevelConverter.setGUID(this.azx(net.boyu));
        ArrayList arrayList = ner.rzj();
        arrayList.add(hgo2.lsv());
        sFLevelConverter.aac(arrayList, false);
        this.cbyt.aaa(sFLevelConverter);
    }

    private void aaa(hgc hgc2) {
        pyv pyv2 = new pyv(this);
        if (hgc2.lrw() != null) {
            this.uit().ajq().aaa(hgc2.lrw(), pyv2, hgc2);
        } else if (hgc2.lrx() != null) {
            this.uit().ajq().aaa(hgc2.lrx());
        } else if (hgc2.lry() != null) {
            this.uit().getMessageDelegator().aab(hgc2.lry());
        } else {
            nhv.aav(5, this.getClass().getName(), "handleWorldbuilderEngineRequestMessage() : requests were null");
        }
    }

    private void aaa(hgn hgn2) {
        if (pym.cbxl == null) {
            pym.uhl();
        }
        if (pym.cbxl == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleResourceCollisionPreProcessMessage() : Ignore Textures is null!");
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "handleResourceCollisionPreProcessMessage() : Ignore Textures size = " + pym.cbxl.length);
        }
        mpg mpg2 = hgn2.akrg;
        mpg2.blu(net.boyu);
        mpg2.bmtb = pym.cbxl;
        this.cbyt.aaa(mpg2);
    }

    private void aaj(hge hge2) {
        nhv.aav(0, this.getClass().getName(), "Moving Objects in ObjectSpace!!");
        Map map2 = this.cbyt.aby();
        dxg dxg22 = null;
        ArrayList arrayList = null;
        SFObject sFObject = null;
        SFVector3 sFVector3 = hge2.getPosition();
        nir nir2 = new nir(0.0f, 0.0f, 0.0f, 1.0f);
        SFGUID sFGUID = hge2.bsf();
        if (sFGUID != null && sFVector3 != null) {
            for (dxg dxg22 : map2.values()) {
                if (!dxg22.getGUID().equals(sFGUID)) continue;
                int n = 0;
                arrayList = new ArrayList(dxg22.kbr());
                int n2 = arrayList.size();
                for (int i = 0; i < n2; ++i) {
                    sFObject = (SFObject)arrayList.get(i);
                    if (!(sFObject instanceof bbj)) continue;
                    gda gda2 = (gda)this.cbyt.aac(1025);
                    gda2.bfa(sFObject.getGUID());
                    gda2.cqj(2);
                    gda2.setPosition(sFVector3);
                    gda2.setRotation(nir2);
                    gda2.aal(net.bowf);
                    this.cbyt.aab(gda2);
                    ++n;
                }
                String string = "FINISHED Repositioning [" + n + "] Objects in ObjectSpace " + String.valueOf(sFGUID);
                nhv.aav(0, this.getClass().getName(), string);
                this.aaa(string, "Repositioning completed", true, 0);
            }
        }
    }

    private void uio() {
        hge hge2 = (hge)this.cbyt.aac(4097);
        SFVector3 sFVector3 = this.getCameraPosition();
        hge2.cvj(19);
        hge2.setPosition(new SFVector3(sFVector3));
        sFVector3 = this.tdu();
        hge2.setRotation(new SFVector3(sFVector3));
        this.aaz(hge2);
    }

    private void aak(hge hge2) {
        assert (false);
        nhv.aav(0, this.getClass().getName(), "Adding Light Gizmo to Light " + String.valueOf(hge2.bsf()));
        SFObject sFObject = this.cbyt.aad(hge2.bsf());
        if (sFObject != null && (sFObject instanceof dwg || sFObject instanceof dwi)) {
            SFVector3 sFVector3 = ((dwg)sFObject).getPosition();
            SFGUID sFGUID = this.azx(sFObject.getGUID());
            fxx fxx2 = (fxx)this.cbyt.aac(11521);
            fxx2.avo(SFDarkfallConfig.bprh + "gizmos\\gizmo_light01.xml");
            fxx2.bhv(sFGUID);
            fxx2.setPosition(sFVector3);
            fxx2.setRotation(new SFVector3(0.0f, 0.0f, 0.0f));
            fxx2.axg(false);
            nhv.aav(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager.");
            this.cbyt.aaa(fxx2);
            hge2.bfa(net.boyu);
            hge2.bjq(sFGUID);
            this.cbyt.aab(hge2);
        } else {
            String string = "Cannot add Gizmo to Light!";
            this.aaa("Cannot add Gizmo to Light!", "Error Saving Object", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot add Gizmo to Light!");
        }
    }

    private void aal(hge hge2) {
        SFWorldbuilderGlobals.bvwn = hge2.bsf();
    }

    private void aam(hge hge2) {
        SFWorldbuilderGlobals.bvwo = hge2.bsf();
    }

    private SFGUID uip() {
        return SFWorldbuilderGlobals.bvwn;
    }

    private void abo(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            this.uit().abb(null);
        }
        if (this.cbyt != null && sFGUID != null) {
            SFObject sFObject = this.cbyt.aad(sFGUID);
            if (sFObject != null || !bl) {
                if (sFObject != null && sFObject.getObjectDescriptionFilename().toLowerCase().contains("terrain_")) {
                    nhv.aav(0, this.getClass().getSimpleName(), "setSelectedObject() : Not Selecting Terrain object (" + sFObject.getObjectDescriptionFilename() + ")");
                    return;
                }
                this.uit().abb(sFGUID);
            } else {
                nhv.aav(5, this.getClass().getName(), "Object with GUID " + String.valueOf(sFGUID) + " not found!");
            }
        }
    }

    private void bnz(SFGUID sFGUID) {
        this.cbyu = sFGUID;
        SFWorldbuilderGlobals.bvwm = sFGUID;
    }

    private void aaa(hgb hgb2) {
        if (hgb2.lrs() == 3) {
            if (this.cbyu != null) {
                SFGUID sFGUID = this.azx(this.cbyu);
                bpv bpv2 = new bpv(hgb2.esx());
                bpv2.aga(hgb2.esz());
                bpv2.aiz(hgb2.esi());
                SFVector3 sFVector3 = this.getCameraPosition();
                bpv2.setPosition(sFVector3);
                bpv2.setRotation(new SFVector3(0.0f, 0.0f, 0.0f));
                bpv2.setGUID(sFGUID);
                this.cbyt.aaa(bpv2);
                nhv.aav(4, this.getClass().getName(), "Got CollectionCreateMessage! Creating Modular ObjectCollection with GUID:" + String.valueOf(sFGUID));
            } else {
                nhv.aav(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        } else if (hgb2.lrs() == 1) {
            if (this.cbyu != null) {
                SFGUID sFGUID = this.azx(this.cbyu);
                bps bps2 = new bps();
                bps2.awz(1);
                bps2.aiz(hgb2.esi());
                SFVector3 sFVector3 = this.getCameraPosition();
                bps2.setPosition(sFVector3);
                bps2.aab(new SFVector3(0.0f, 0.0f, 0.0f));
                bps2.setGUID(sFGUID);
                this.cbyt.aaa(bps2);
                nhv.aav(4, this.getClass().getName(), "Got CollectionCreateMessage! Creating Composite ObjectCollection with GUID:" + String.valueOf(sFGUID));
            } else {
                nhv.aav(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        }
    }

    public bps boa(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.azx(sFGUID);
        bps bps2 = new bps();
        bps2.awz(1);
        bps2.aiz(true);
        SFVector3 sFVector3 = this.getCameraPosition();
        bps2.setPosition(sFVector3);
        bps2.aab(new SFVector3(0.0f, 0.0f, 0.0f));
        bps2.setGUID(sFGUID2);
        this.cbyt.aaa(bps2);
        return bps2;
    }

    private void aan(hge hge2) {
        SFObject sFObject = this.cbyt.aad(hge2.bsf());
        if (sFObject != null && sFObject instanceof dwj) {
            fyd fyd2 = (fyd)this.cbyt.aac(11522);
            fyd2.aav(sFObject);
            nhv.aav(0, this.getClass().getName(), "Filename is:" + hge2.getFileName());
            fyd2.avo(hge2.getFileName());
            this.cbyt.aaa(fyd2);
        }
    }

    private void aao(hge hge2) {
        SFObject sFObject = this.cbyt.aad(hge2.bsf());
        if (sFObject != null && sFObject instanceof dwk) {
            fyd fyd2 = (fyd)this.cbyt.aac(11522);
            fyd2.aav(sFObject);
            nhv.aav(0, this.getClass().getName(), "Tri1Particle Filename is:" + hge2.getFileName());
            fyd2.avo(hge2.getFileName());
            this.cbyt.aaa(fyd2);
        }
    }

    private void aap(hge hge2) {
        SFObject sFObject = this.cbyt.aad(hge2.bsf());
        if (sFObject != null && sFObject instanceof SFAISpawnpoint) {
            fyd fyd2 = (fyd)this.cbyt.aac(11522);
            fyd2.aav(sFObject);
            nhv.aav(0, this.getClass().getName(), "SpawnPoint Filename is:" + hge2.getFileName());
            fyd2.avo(hge2.getFileName());
            this.cbyt.aaa(fyd2);
        }
    }

    private void aaq(hge hge2) {
        SFObject sFObject = this.cbyt.aad(hge2.bsf());
        if (sFObject != null && sFObject instanceof bps) {
            fyd fyd2 = (fyd)this.cbyt.aac(11522);
            fyd2.aav(sFObject);
            nhv.aav(0, this.getClass().getName(), "Filename is:" + hge2.getFileName());
            fyd2.avo(hge2.getFileName());
            this.cbyt.aaa(fyd2);
        } else {
            String string = "Cannot not send SAVE_OBJECTMODULETEMPLATE message. Object is not SFObjectModuleCollection!";
            this.aaa("Cannot not send SAVE_OBJECTMODULETEMPLATE message. Object is not SFObjectModuleCollection!", "Error Saving Collection Template", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot not send SAVE_OBJECTMODULETEMPLATE message. Object is not SFObjectModuleCollection!");
        }
    }

    private void uiq() {
        if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "Adding new StandardParticleSystemObject!");
            dwj dwj2 = new dwj();
            dwj2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwj2.setPosition(sFVector3);
            this.cbyt.aaa(dwj2);
        } else {
            String string = "Cannot not Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot not Add Object. No ObjectSpace is selected!", "Error Creating StandardParticleSystemObject", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot not Add Object. No ObjectSpace is selected!");
        }
    }

    private void uir() {
        if (this.cbyu != null) {
            nhv.aav(0, this.getClass().getName(), "Adding new Tri1ParticleSystemObject!");
            dwk dwk2 = new dwk();
            dwk2.setGUID(this.azx(this.cbyu));
            SFVector3 sFVector3 = this.getCameraPosition();
            dwk2.setPosition(sFVector3);
            this.cbyt.aaa(dwk2);
        } else {
            String string = "Cannot not Add Object. No ObjectSpace is selected!";
            this.aaa("Cannot not Add Object. No ObjectSpace is selected!", "Error creating Tri1ParticleSystemObject", true, 2);
            nhv.aav(5, this.getClass().getName(), "Cannot not Add Object. No ObjectSpace is selected!");
        }
    }

    private void aar(hge hge2) {
        if (hge2.lrz() == 8) {
            if (this.cbyu != null) {
                SFGUID sFGUID = this.azx(this.cbyu);
                dwd dwd2 = new dwd();
                dwd2.setGUID(sFGUID);
                dwd2.agl(new SFVector3(0.0f, -0.77f, -0.65f));
                dwd2.aaa(this.cbyv);
                dwd2.aab(this.cbyw);
                dwd2.aac(this.cbyx);
                this.cbyt.aaa(dwd2);
            } else {
                nhv.aav(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        } else if (hge2.lrz() == 9) {
            if (this.cbyu != null) {
                SFGUID sFGUID = this.azx(this.cbyu);
                nhv.aav(4, this.getClass().getName(), "Got CreatePointLightMessage!");
                dwg dwg2 = new dwg();
                dwg2.setGUID(sFGUID);
                dwg2.setPosition(this.getCameraPosition());
                dwg2.aaa(this.cbyv);
                dwg2.aab(this.cbyw);
                dwg2.aac(this.cbyx);
                dwg2.setRange(500.0f);
                this.cbyt.aaa(dwg2);
            } else {
                nhv.aav(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        }
    }

    private void aas(hge hge2) {
        if (this.cbyu != null) {
            dvy dvy2 = new dvy();
            dvy2.setGUID(this.azx(this.cbyu));
            dvy2.setObjectDescriptionFilename(hge2.getFileName());
            dvy2.cff(100);
            this.cbyt.aaa(dvy2);
        }
    }

    private void aat(hge hge2) {
        SFVector3 sFVector3 = hge2.getPosition();
        SFVector3 sFVector32 = hge2.getRotation();
        nir nir2 = new nir();
        if (sFVector32 != null) {
            nir2 = new nir(sFVector32);
        }
        if (sFVector3 != null) {
            aev aev2 = this.uit();
            aev2.aac(sFVector3, nir2);
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
        }
    }

    private void aau(hge hge2) {
        SFGUID sFGUID = hge2.bsf();
        SFObject sFObject = this.cbyt.aad(sFGUID);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (SFWorldbuilderGlobals.bvya) {
            sFVector3 = new SFVector3(0.0f, 15.0f, -30.0f);
        }
        nir nir2 = new nir();
        nir2.aap(new SFVector3(1.0f, 0.0f, 0.0f), 0.314f);
        if (sFObject instanceof cjc) {
            SFVector3 sFVector32 = ((cjc)sFObject).gav();
            nhv.aav(0, this.getClass().getName(), "MoveToObject. GUID " + String.valueOf(sFGUID) + ", Position " + String.valueOf(sFVector32));
            if (sFVector32 == null) {
                nhv.aav(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
                return;
            }
            aev aev2 = this.uit();
            if (aev2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "moveCameraToSelectedObject() : Cannot move Camera. Did not find WorldBuilder Logic!");
                return;
            }
            if (hge2.akpo) {
                sFVector3.add(sFVector32);
                aev2.aac(sFVector3, nir2);
            } else {
                aev2.aac(sFVector32, new nir());
            }
        } else if (sFObject instanceof duw) {
            SFVector3 sFVector33 = ((duw)sFObject).getPosition();
            nhv.aav(0, this.getClass().getName(), "MoveToObject. GUID " + String.valueOf(sFGUID) + ", Position " + String.valueOf(sFVector33));
            if (sFVector33 == null) {
                nhv.aav(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
                return;
            }
            aev aev3 = this.uit();
            if (aev3 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "moveCameraToSelectedObject() : Cannot move Camera. Did not find WorldBuilder Logic!");
                return;
            }
            if (hge2.akpo) {
                sFVector3.add(sFVector33);
                aev3.aac(sFVector3, nir2);
            } else {
                aev3.aac(sFVector33, new nir());
            }
        } else if (sFObject instanceof bps) {
            SFVector3 sFVector34 = ((bps)sFObject).getPosition();
            nhv.aav(0, this.getClass().getName(), "MoveToObject. GUID " + String.valueOf(sFGUID) + ", Position " + String.valueOf(sFVector34));
            if (sFVector34 == null) {
                nhv.aav(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
                return;
            }
            aev aev4 = this.uit();
            if (aev4 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "moveCameraToSelectedObject() : Cannot move Camera to Collection. Did not find WorldBuilder Logic!");
                return;
            }
            if (hge2.akpo) {
                sFVector3.add(sFVector34);
                aev4.aac(sFVector3, nir2);
            } else {
                aev4.aac(sFVector34, new nir());
            }
        }
    }

    private void aav(hge hge2) {
        SFVector3 sFVector3 = hge2.getPosition();
        SFGUID sFGUID = null;
        if (this.cbyu == null) {
            nhv.aav(5, this.getClass().getName(), "No active ObjectSpace!");
            return;
        }
        sFGUID = this.azx(this.cbyu);
        this.aaw(hge2);
    }

    private void aaw(hge hge2) {
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        sFVector3 = hge2.getPosition() != null ? hge2.getPosition() : this.getCameraPosition();
        sFVector32 = hge2.getRotation() != null ? hge2.getRotation() : new SFVector3(0.0f, 0.0f, 0.0f);
        if (SFWorldbuilderGlobals.bvxb && hge2.getFileName().contains("nature")) {
            float f = (float)((double)this.cbzh.nextFloat() * Math.PI * 2.0);
            sFVector32 = new SFVector3(0.0f, f, 0.0f);
            nhv.aav(0, this.getClass().getSimpleName(), "handleLoadFileMessage() : Random-rotating object: " + hge2.getFileName() + ", with YRot =" + f);
        }
        if (this.acx(SFWorldbuilderGlobals.zvd, 2)) {
            SFGUID sFGUID = this.azx(this.cbyu);
            fxx fxx2 = (fxx)this.cbyt.aac(11521);
            fxx2.avo(hge2.getFileName());
            fxx2.bhv(sFGUID);
            fxx2.setPosition(new SFVector3(sFVector3));
            fxx2.setRotation(new SFVector3(sFVector32));
            fxx2.bhw(SFWorldbuilderGlobals.zvd);
            fxx2.axg(true);
            fxx2.axh(hge2.lsh());
            nhv.aav(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager. MsgReceiver is a collection. " + String.valueOf(SFWorldbuilderGlobals.zvd));
            this.cbyt.aaa(fxx2);
        } else {
            SFGUID sFGUID = this.acy(SFWorldbuilderGlobals.zvd, 2);
            if (sFGUID != null) {
                SFGUID sFGUID2 = this.azx(this.cbyu);
                fxx fxx3 = (fxx)this.cbyt.aac(11521);
                fxx3.avo(hge2.getFileName());
                fxx3.bhv(sFGUID2);
                fxx3.setPosition(new SFVector3(sFVector3));
                fxx3.setRotation(new SFVector3(sFVector32));
                fxx3.bhw(sFGUID);
                fxx3.axg(true);
                fxx3.axh(hge2.lsh());
                nhv.aav(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager. MsgReceiver is super-collection of the selected object. " + String.valueOf(sFGUID));
                this.cbyt.aaa(fxx3);
                this.abo(sFGUID2, false);
            } else {
                boolean bl;
                String string;
                lrv lrv2 = new lrv();
                String string2 = hge2.getFileName();
                if (string2.endsWith(".xlk")) {
                    try {
                        string2 = lqq.bez(string2);
                    }
                    catch (Exception exception) {
                        nhv.aav(5, this.getClass().getName(), "handleLoadFileMessage() : file not found" + string2);
                    }
                    hge2.setFileName(string2);
                }
                if ((string = lrv2.bga(hge2.getFileName())) == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handleLoadFileMessage() : Could not get FileType!! Skipping SFFile [" + hge2.getFileName() + "]");
                    return;
                }
                boolean bl2 = bl = string.equals("SFObjectSpace") || string.equals("SFWorldData");
                if (hge2.bsf() != null || this.cbyu != null || bl) {
                    if (this.cbyu != null && !bl && (string.equals("SFInteractionTemplate") ? !this.aaa(SFWorldbuilderActionManager$AddTypes.INTERACTION) : !this.aaa(SFWorldbuilderActionManager$AddTypes.MESH))) {
                        return;
                    }
                    SFGUID sFGUID3 = null;
                    if (!bl) {
                        if (hge2.bsf() != null) {
                            sFGUID3 = hge2.bsf();
                        } else if (this.cbyu != null) {
                            sFGUID3 = this.azx(this.cbyu);
                        }
                    }
                    fxx fxx4 = (fxx)this.cbyt.aac(11521);
                    fxx4.avo(hge2.getFileName());
                    fxx4.bhv(sFGUID3);
                    fxx4.setPosition(new SFVector3(sFVector3));
                    fxx4.setRotation(new SFVector3(sFVector32));
                    fxx4.ams(false);
                    fxx4.axh(hge2.lsh());
                    this.cbyt.aaa(fxx4);
                    nhv.aav(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager @ [" + System.currentTimeMillis() + "] for Object SFFile [" + hge2.getFileName() + "], GUID is " + String.valueOf(sFGUID3));
                    if (SFWorldbuilderGlobals.bvwx && sFGUID3 != null && !bl && hge2.akpy) {
                        this.cbzi.add(sFGUID3);
                    }
                } else {
                    String string3 = "Cannot not Add Object. No ObjectSpace is selected!";
                    this.aaa("Cannot not Add Object. No ObjectSpace is selected!", "Error Loading Object", true, 2);
                    nhv.aav(5, this.getClass().getName(), "Cannot not Add Object. No ObjectSpace is selected!");
                }
            }
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFVector3[] sFVector3Array, boolean bl) {
        fhq fhq2 = new fhq();
        fhq2.cnf(mht.ahld);
        fhq2.aaf(sFVector3Array);
        if (bl && this.uit().alc().jvu() != null) {
            fhq2.bfa(this.uit().alc().jvu());
        } else {
            fhq2.bfa(sFGUID);
        }
        fhq2.aal(net.boyu);
        fhq2.ahm(sFGUID2);
        this.cbyy.add(fhq2);
    }

    public void aaa(hgh hgh2) {
        nhv.aav(4, this.getClass().getName(), ".modifyLogicObject() Not implemented!");
    }

    private void aax(hge hge2) {
        nhv.aav(1, this.getClass().getName(), "Got LoadWorldfile message");
        fxx fxx2 = (fxx)this.cbyt.aac(11521);
        String string = hge2.getFileName();
        fxx2.avo(string);
        this.cbyt.aaa(fxx2);
    }

    private void aay(hge hge2) {
        lqo lqo2;
        lwj lwj2 = new lwj();
        String string = hge2.getFileName();
        if (string == null && (lqo2 = hge2.lsa()) != null) {
            string = lqo2.getName();
        }
        if (string == null) {
            lwj2.aaa("worldata.xml", this.cbyt.aby(), hge2.lsc());
        } else {
            lwj2.aaa(string, this.cbyt.aby(), hge2.lsc());
        }
    }

    private void aaa(hgj hgj2) {
        SFGUID sFGUID = null;
        sFGUID = hgj2.kev() != null ? hgj2.kev() : this.cbyu;
        lwb lwb2 = new lwb();
        Map map2 = this.cbyt.aby();
        if (sFGUID != null) {
            nhv.aav(0, this.getClass().getName(), "Writing ObjectSpace GUID:" + String.valueOf(sFGUID));
            dxg dxg2 = (dxg)map2.get(sFGUID);
            if (dxg2.getObjectDescriptionFilename() == null || dxg2.getObjectDescriptionFilename().equals("n/a") || dxg2.getObjectDescriptionFilename().equals("")) {
                dxg2.setObjectDescriptionFilename("OS" + new Long(dxg2.getGUID().getObjectSpaceGUID()).toString());
            }
            lwb2.aag(dxg2);
        } else {
            this.aaa("No ObjectSpace selected!", "Error saving ObjectSpace", true, 2);
            nhv.aav(4, this.getClass().getName(), "No ObjectSpace selected!");
        }
    }

    private void aaa(hgi hgi2) {
        SFObject sFObject;
        if (hgi2.lso() == 1) {
            duw duw2 = new duw();
            SFGUID sFGUID = hgi2.bsf();
            if ((sFGUID == null || sFGUID.equalsObjectSpace(net.bovv)) && this.cbyu != null) {
                sFGUID = this.azx(this.cbyu);
            }
            duw2.setGUID(sFGUID);
            duw2.setObjectDescriptionFilename(hgi2.lsp());
            if (hgi2.getPosition() != null) {
                duw2.setPosition(hgi2.getPosition());
            } else {
                duw2.setPosition(this.getCameraPosition());
            }
            this.cbyt.aaa(duw2);
        } else if (hgi2.lso() == 2) {
            SFGUID sFGUID = hgi2.bsf();
            if (sFGUID != null) {
                SFGUID sFGUID2 = this.acy(sFGUID, 2);
                if (sFGUID2 != null) {
                    SFObject sFObject2 = this.bob(sFGUID2);
                    nhv.aav(0, this.getClass().getName(), "Found ObjectCollection with GUID: " + String.valueOf(sFObject2.getGUID()) + " !");
                    ((bps)sFObject2).aoi(hgi2.bsf());
                    this.abo(sFGUID2, true);
                    sFGUID = null;
                } else {
                    SFObject sFObject3 = this.cbyt.aad(hgi2.bsf());
                    if (sFObject3 instanceof dwy) {
                        Object object = ((dwy)sFObject3).kaf();
                        object = lqq.bfj((String)object) + ".xml";
                        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/elevator/" + (String)object);
                        nhv.aav(0, this.getClass().getSimpleName(), "modifyWorldMeshObject() : Deleting ELEVATOR file: " + lqo2.getAbsolutePath());
                        if (lqo2.exists()) {
                            lqq.aaa(lqo2, false);
                        }
                    }
                    this.cbyt.aab(hgi2.bsf());
                }
            }
        } else if (hgi2.lso() == 3) {
            if (hgi2.bsf() != null) {
                nhv.aav(0, this.getClass().getName(), "Add sensor to Object NOT IMPLEMENTED (depricated)!");
            }
        } else if (hgi2.lso() == 4 && hgi2.bsf() != null && (sFObject = this.cbyt.aad(hgi2.bsf())) != null && sFObject instanceof duw) {
            aev aev2 = this.uit();
            if (sFObject instanceof bps) {
                if (aev2.ajy().getGUID().equals(sFObject.getGUID())) {
                    Map map2 = ner.rzk();
                    bps bps2 = (bps)sFObject;
                    List list = bps2.esm();
                    for (SFObject sFObject4 : list) {
                        if (!(sFObject4 instanceof duw) || sFObject4 instanceof bps) continue;
                        duw duw3 = (duw)sFObject4;
                        duw duw4 = (duw)duw3.jsy();
                        duw4.setGUID(this.azx(duw3.getGUID()));
                        this.cbyt.aaa(duw4);
                        SFGUID sFGUID = (SFGUID)SFWorldbuilderGlobals.bvyx.get(sFObject4.getGUID());
                        if (sFGUID == null) continue;
                        SFGUID sFGUID3 = (SFGUID)map2.get(sFGUID);
                        if (sFGUID3 == null) {
                            sFGUID3 = duw4.getGUID();
                            map2.put(sFGUID, sFGUID3);
                        }
                        SFWorldbuilderGlobals.bvyx.put(duw4.getGUID(), sFGUID3);
                        List list2 = (List)SFWorldbuilderGlobals.bvyw.get(sFGUID3);
                        if (list2 == null) {
                            list2 = ner.rzj();
                            SFWorldbuilderGlobals.bvyw.put(sFGUID3, list2);
                        }
                        list2.add(duw4.getGUID());
                    }
                    return;
                }
                nhv.aav(4, this.getClass().getName(), "modifyWorldMeshObject() : Copying Collections is not supported!");
                return;
            }
            duw duw5 = (duw)((duw)sFObject).jsy();
            duw5.setGUID(this.azx(hgi2.bsf()));
            this.cbyt.aaa(duw5);
            nhv.aav(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "modifyWorldMeshObject() : Made a Copy of Old Object " + String.valueOf(hgi2.bsf()) + ", New GUID is: " + String.valueOf(duw5.getGUID()));
            this.abo(duw5.getGUID(), false);
        }
    }

    private void aab(hgj hgj2) {
        if (hgj2.lsq() == 3) {
            SFGUID sFGUID = null;
            if (hgj2.kev() == null) {
                int n = SFDarkfallConfig.aah(SFDarkfallConfig.ajg(SFWorldbuilderGlobals.bvxf));
                nhv.aav(0, this.getClass().getSimpleName(), "modifyObjectSpace() : LocationID = " + n);
                n *= 10000;
                int n2 = (int)(Math.random() * 10000.0);
                nhv.aav(0, this.getClass().getSimpleName(), "modifyObjectSpace() : Randomized TileOS = LocationID = " + (n += n2) + ". RandomAdd = " + n2);
                sFGUID = ngb.sbn().dwy(n).sbi();
            } else {
                sFGUID = hgj2.kev();
            }
            Map map2 = this.cbyt.aby();
            if (map2.containsKey(sFGUID)) {
                nhv.aav(4, this.getClass().getName(), "Cannot Create new ObjectSpace with same GUID as existing OS");
                return;
            }
            this.cbyt.aaa(sFGUID);
            dxg dxg2 = (dxg)this.cbyt.aby().get(sFGUID);
            dxg2.cfu(hgj2.kca());
            this.bnz(sFGUID);
        } else if (hgj2.lsq() == 1) {
            nhv.aav(5, this.getClass().getName(), "Add Sensors NOT IMPLEMENTED! (Depricated)");
        } else if (hgj2.lsq() == 2) {
            SFGUID sFGUID = hgj2.kev();
            SFGUID sFGUID2 = hgj2.kev();
            if (!sFGUID2.equals(net.bowd)) {
                this.cbyt.aac(hgj2.kev());
                if (this.cbyu != null && this.cbyu.equalsObjectSpace(sFGUID)) {
                    this.cbyu = null;
                }
            } else {
                String string = "Cannot Remove System ObjectSpace [" + String.valueOf(sFGUID2) + "]";
                this.aaa(string, "ERROR", true, 2);
            }
        } else if (hgj2.lsq() == 4) {
            this.bnz(hgj2.kev());
        } else if (hgj2.lsq() == 5) {
            this.aaa(hgj2);
        }
    }

    public void aaz(hge hge2) {
        this.cbzg.abn(hge2);
    }

    private void aaa(String string, String string2, boolean bl, int n) {
        hhc hhc2 = (hhc)this.cbyt.aac(4098);
        hhc2.ayd(string);
        hhc2.ctw(n);
        hhc2.aye(string2);
        hhc2.bak(bl);
        this.aaz(hhc2);
    }

    public SFGUID uis() {
        return this.cbyu;
    }

    private SFVector3 getCameraPosition() {
        return new SFVector3(SFWorldbuilderGlobals.bvxf);
    }

    private SFVector3 tdu() {
        return new SFVector3(SFWorldbuilderGlobals.bvxg);
    }

    private aev uit() {
        aev aev2 = (aev)this.cbyt.aad(net.boyu);
        return aev2;
    }

    private SFObject bob(SFGUID sFGUID) {
        return this.cbyt.aad(sFGUID);
    }

    public boolean acx(SFGUID sFGUID, int n) {
        SFObject sFObject;
        return sFGUID != null && (sFObject = this.bob(sFGUID)) != null && sFObject instanceof bps && ((bps)sFObject).esp() == n;
    }

    public SFGUID acy(SFGUID sFGUID, int n) {
        List list;
        SFObject sFObject;
        if (sFGUID != null && (sFObject = this.bob(sFGUID)) != null && sFObject instanceof cgf && (list = ((cgf)sFObject).getObserverObjects()) != null) {
            for (int i = 0; i < list.size(); ++i) {
                sFObject = this.bob((SFGUID)list.get(i));
                if (!(sFObject instanceof bps) || (((bps)sFObject).esp() & n) == 0 || !((bps)sFObject).aoh(sFGUID)) continue;
                return sFObject.getGUID();
            }
        }
        return null;
    }

    public void aaa(SFObjectLogicModuleManager sFObjectLogicModuleManager) {
        if (sFObjectLogicModuleManager instanceof acw) {
            this.cbyt = (acw)sFObjectLogicModuleManager;
        } else {
            String string = "Cannot set an SFObjectLogicModuleManager that isnt SFObjectLogicModuleManagerWorldbuilder!";
            assert (false) : "Cannot set an SFObjectLogicModuleManager that isnt SFObjectLogicModuleManagerWorldbuilder!";
            nhv.aav(5, this.getClass().getName(), "Cannot set an SFObjectLogicModuleManager that isnt SFObjectLogicModuleManagerWorldbuilder!");
            System.exit(-1);
        }
    }

    public void aac(men men2) {
        this.cbzf = men2;
    }

    public void aad(men men2) {
        this.cbzg = men2;
    }

    public void aba(hge hge2) {
        SFObject sFObject2;
        bps bps2 = this.uit().ajy();
        if (bps2 == null) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        if (SFGUID.equal(SFWorldbuilderGlobals.zvd, bps2.getGUID())) {
            for (SFObject sFObject2 : bps2.esm()) {
                arrayList.add(sFObject2.getGUID());
            }
        } else {
            arrayList.add(SFWorldbuilderGlobals.zvd);
        }
        Map map2 = this.cbyt.aby();
        sFObject2 = (dxg)map2.get(hge2.bsf());
        hgl hgl2 = (hgl)this.cbyt.aac(4111);
        hgl2.bjt(hge2.bsf());
        for (SFGUID sFGUID : arrayList) {
            hgl2.ahm(sFGUID);
            this.aaa(hgl2);
        }
        this.uit().abb(null);
    }
}

