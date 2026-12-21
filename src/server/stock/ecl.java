// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Vector;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.event.SFGlobalEventType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.managers.SFWorldbuilderActionManager$AddTypes;

public class ecl
extends esw
implements lct {
    private static final boolean bX = false;
    private cxf feq = null;
    private SFGUID fer = null;
    private final SFColor fes = new SFColor(0.4f, 0.4f, 0.4f);
    private final SFColor fet = new SFColor(1.0f, 1.0f, 0.8f);
    private final SFColor feu = new SFColor(0.4f, 0.4f, 0.4f);
    private boolean vJ = true;
    private final List fev = kvs.Il(50);
    private final List few = kvs.Il(50);
    private boolean fex = false;
    private final int fey = 3;
    private int fez = 3;
    private boolean feA = false;
    private boolean feB = false;
    private ljk feC;
    private ljk feD;
    private final Random feE = new Random();
    private final Vector feF = new Vector();

    private SFGUID bk(SFGUID sFGUID) {
        return lp.hR().aO(sFGUID.getObjectSpaceGUID()).DT();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        if (!this.feB && (object = this.aAA()) != null && ((bkm)object).PN() == null) {
            ((bkm)object).a(this);
            this.feB = true;
        }
        this.aAm();
        this.aAn();
        if (this.vJ) {
            this.vJ = false;
            object = this.feq.yw();
            this.feq.h((Map)object);
        } else {
            this.yE();
        }
        this.aAl();
    }

    private void aAl() {
        for (int i2 = 0; i2 < this.feF.size(); ++i2) {
            SFGUID sFGUID = (SFGUID)this.feF.get(i2);
            if (this.feq.br(sFGUID) == null) continue;
            this.feF.remove(i2);
            this.k(sFGUID, true);
            return;
        }
    }

    private void aAm() {
        if (!this.fex) {
            if (!this.few.isEmpty()) {
                this.fex = true;
            }
        } else {
            while (!this.few.isEmpty()) {
                jad jad2 = (jad)this.few.remove(0);
                this.feq.a(jad2);
            }
            this.fex = false;
        }
    }

    private void aAn() {
        if (!this.feA) {
            if (!this.fev.isEmpty()) {
                --this.fez;
                if (this.fez == 0) {
                    this.feA = true;
                    this.fez = 3;
                }
            }
        } else {
            while (!this.fev.isEmpty()) {
                SFMessageBase sFMessageBase = (SFMessageBase)this.fev.remove(0);
                this.feq.M(sFMessageBase);
            }
            this.feA = false;
        }
    }

    private void yE() {
        this.a(this.feC);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caF() == 4096) {
            this.b((gky)sFMessageBase);
        } else {
            dkh.c(5, this.getClass().getName(), "Got SFMessageBase Message... WTF!");
        }
    }

    private void a(ljk ljk2) {
        Object var2_2 = null;
        while (!ljk2.isEmpty()) {
            this.b((gky)ljk2.getObject());
        }
    }

    private void b(gky gky2) {
        int n2 = gky2.caC();
        switch (n2) {
            case 4126: {
                this.a((fqn)gky2);
                break;
            }
            case 4097: {
                this.d(gky2);
                break;
            }
            case 4098: {
                dkh.c(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleWorldbuilderMessage : *NOT IMPLEMENTED* for SFWORLDBUILDER_STATUS_MESSAGE");
                break;
            }
            case 4099: {
                this.a((jqm)gky2);
                break;
            }
            case 4100: {
                dkh.c(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleWorldbuilderMessage : *NOT IMPLEMENTED* for SFWORLDBUILDER_MODIFY_LOGICOBJECT_MESSAGE");
                break;
            }
            case 4101: {
                this.a((lzc)gky2);
                break;
            }
            case 4102: {
                this.b((lac)gky2);
                break;
            }
            case 4103: {
                dkh.c(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleWorldbuilderMessage : *NOT IMPLEMENTED* for SFWORLDBUILDER_MODIFY_RELATION_MESSAGE");
                break;
            }
            case 4104: {
                this.a((goh)gky2);
                break;
            }
            case 4105: {
                this.a((ktl)gky2);
                break;
            }
            case 4106: {
                this.a((bzk)gky2);
                break;
            }
            case 4107: {
                this.a((ijf)gky2);
                break;
            }
            case 4108: {
                this.a((cxe)gky2);
                break;
            }
            case 4109: {
                this.a((bch)gky2);
                break;
            }
            case 4110: {
                this.a((ayt)gky2);
                break;
            }
            case 4111: {
                this.a((cxr)gky2);
                break;
            }
            case 4112: {
                this.a((vi)gky2);
                break;
            }
            case 4114: {
                this.a((end)gky2);
                break;
            }
            case 4115: {
                this.a((grn)gky2);
                break;
            }
            case 4116: {
                this.a((of)gky2);
                break;
            }
            case 4117: {
                this.b((lip)gky2);
                break;
            }
            case 4118: {
                this.a((fap)gky2);
                break;
            }
            case 4119: {
                this.a((awg)gky2);
                break;
            }
            case 4121: {
                this.a((cmu)gky2);
                break;
            }
            case 4122: {
                this.a((lwo)gky2);
                break;
            }
            case 4123: {
                this.a((cbv)gky2);
                break;
            }
            case 4124: {
                this.a((jlp)gky2);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "Unknown WorldbuilderMessage type [" + n2 + "]");
            }
        }
    }

    private void a(lwo lwo2) {
        rr rr2 = rr.a(lwo2.crD(), lwo2.alc(), lwo2.ayI(), lwo2.ayH());
        rr2.setGUID(lwo2.aj());
        this.a(rr2);
        rr2.mu();
    }

    private void d(gky gky2) {
        int n2 = gky2.bfo();
        switch (n2) {
            case 1: {
                this.u(gky2);
                break;
            }
            case 2: {
                this.v(gky2);
                break;
            }
            case 3: {
                this.w(gky2);
                break;
            }
            case 10: {
                this.l(gky2);
                break;
            }
            case 23: {
                this.m(gky2);
                break;
            }
            case 16: {
                this.o(gky2);
                break;
            }
            case 115: {
                this.s(gky2);
                break;
            }
            case 116: {
                this.r(gky2);
                break;
            }
            case 8: 
            case 9: {
                this.p(gky2);
                break;
            }
            case 6: {
                this.q(gky2);
                break;
            }
            case 7: {
                this.aAw();
                break;
            }
            case 13: {
                this.k(gky2.aj(), true);
                break;
            }
            case 46: {
                this.aAA().Qi();
                break;
            }
            case 47: {
                this.aAA().Qj();
                break;
            }
            case 14: {
                break;
            }
            case 17: {
                this.i(gky2);
                break;
            }
            case 18: {
                this.aAu();
                break;
            }
            case 20: {
                this.t(gky2);
                break;
            }
            case 22: {
                this.j(gky2);
                break;
            }
            case 32: {
                this.aAx();
                break;
            }
            case 33: {
                this.h(gky2);
                break;
            }
            case 34: {
                this.n(gky2);
                break;
            }
            case 35: {
                this.aAt();
                break;
            }
            case 41: {
                this.g(gky2);
                break;
            }
            case 42: {
                this.f(gky2);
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
                this.k(gky2);
                break;
            }
            case 38: {
                this.aAs();
                break;
            }
            case 43: {
                this.aAo();
                break;
            }
            case 40: {
                this.e(gky2);
                break;
            }
            case 117: {
                this.gF(gky2.ss());
                break;
            }
            case 44: {
                this.aAp();
                break;
            }
            case 45: {
                this.aAr();
                break;
            }
            case 48: {
                this.aAq();
                break;
            }
            case 49: {
                this.y(gky2);
                break;
            }
            case 50: {
                this.aAA().ik(0);
            }
        }
    }

    private void aAo() {
        SFGUID sFGUID = act.agr;
        while (sFGUID != null) {
            SFGUID sFGUID2 = this.r(sFGUID, 3);
            if (sFGUID2 == null && sFGUID != act.agr) {
                this.aAA().dd(sFGUID);
            }
            sFGUID = sFGUID2;
        }
    }

    private void gF(boolean bl2) {
        acp acp2 = (acp)this.feq.eh(12);
        acp2.i(bvd.cVT);
        acp2.db(65536);
        acp2.aE(bl2);
        this.feq.a(acp2);
    }

    private void a(jlp jlp2) {
        SFGUID sFGUID = this.bk(bvd.cVT);
        kof kof2 = jlp2.jKb;
        if (kof2.getGUID() == null) {
            kof2.setGUID(sFGUID);
        }
        this.feq.a(kof2);
        dkh.c(0, this.getClass().getSimpleName(), "handleAddObjectMessage() : Add new Object [" + kof2.getClass().getSimpleName() + "] with GUID = " + sFGUID);
    }

    private void a(cbv cbv2) {
        SFGUID sFGUID = this.aAv();
        if (sFGUID != null) {
            List list = cbv2.abi();
            SFVector3[] sFVector3Array = list.toArray(new SFVector3[list.size()]);
            this.a(bvd.cVT, sFGUID, sFVector3Array, false);
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "handleShootRayMessage() : HeightObject is null!");
        }
    }

    private void aAp() {
        if (this.fer != null) {
            dkh.c(0, this.getClass().getName(), "Adding new global event!");
            SFGlobalEvent sFGlobalEvent = cqe.a(SFGlobalEventType.SFX_FIREWORKS);
            jta jta2 = new jta(sFGlobalEvent);
            jta2.setGUID(this.bk(this.fer));
            SFVector3 sFVector3 = this.getCameraPosition();
            jta2.setPosition(sFVector3);
            this.feq.a(jta2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.a("Cannot Add Object. No ObjectSpace is selected!", "Error creating global event representation object", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void aAq() {
        if (this.fer != null) {
            dkh.c(0, this.getClass().getName(), "Adding new sound emitter");
            ibx ibx2 = new ibx();
            ibx2.setGUID(this.bk(this.fer));
            SFVector3 sFVector3 = this.getCameraPosition();
            ibx2.setPosition(sFVector3);
            this.feq.a(ibx2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.a("Cannot Add Object. No ObjectSpace is selected!", "Error creating global event representation object", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void aAr() {
        if (this.fer != null) {
            kzr kzr2 = new kzr();
            kzr2.setGUID(this.bk(this.fer));
            this.feq.a(kzr2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.a("Cannot Add Object. No ObjectSpace is selected!", "Error creating road object", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void b(lip lip2) {
        if (lip2.cme()) {
            this.aAA().a(lip2);
        } else if (this.fer != null) {
            dkh.c(0, this.getClass().getName(), "handleWorldbuilderSFWorldbuilderSpecialEffectAddMessage() : Adding SpecialEffect Type = " + lip2.es());
            fy fy2 = new fy();
            if (lip2.aj() == null) {
                fy2.setGUID(this.bk(this.fer));
            } else {
                fy2.setGUID(lip2.aj());
            }
            fy2.setDuration(lip2.getDuration());
            fy2.ab(lip2.es());
            fy2.setSourcePosition(lip2.getSourcePosition());
            fy2.setPosition(lip2.getTargetPosition());
            fy2.s(lip2.et());
            this.a(fy2);
        } else {
            dkh.c(0, this.getClass().getName(), "Cannot Add SpecialEffect to NULL ObjectSpace");
        }
    }

    private void a(of of2) {
        lcq lcq2 = (lcq)this.feq.eh(13);
        lcq2.a(of2.kZ());
        lcq2.i(bvd.cVT);
        lcq2.bA(of2.la());
        lcq2.Q(of2.lb());
        lcq2.an(of2.lc());
        lcq2.ap(of2.le());
        lcq2.ao(of2.ld());
        lcq2.aj(of2.lf());
        lcq2.setXMLFileName(of2.getXMLFileName());
        lcq2.aq(of2.lg());
        lcq2.ar(of2.lh());
        lcq2.as(of2.li());
        this.feq.a(lcq2);
    }

    private void e(gky gky2) {
        dkh.c(0, this.getClass().getName(), "saveMeshMaterialEditedMesh() : Saving Mesh!");
        String string = act.agv;
        gwb gwb2 = (gwb)this.feq.ef(3590);
        gwb2.i(bvd.cVT);
        gwb2.setTextureName(string);
        gwb2.nT(0);
        gwb2.nU(0);
        gwb2.c(gky2.aj());
        gwb2.xM(2);
        gwb2.xL(1);
    }

    private void a(grn grn2) {
        dkh.c(0, this.getClass().getName(), "handleWorldbuilderReloadMessage() : GOT IT! Type = " + grn2.sr());
        acp acp2 = (acp)this.feq.eh(12);
        acp2.i(bvd.cVT);
        acp2.db(grn2.sr());
        acp2.setTextureName(grn2.getTextureName());
        acp2.setShaderName(grn2.kG());
        acp2.bu(grn2.sm());
        acp2.setMeshName(grn2.getMeshName());
        acp2.by(grn2.sq());
        this.feq.a(acp2);
    }

    private void a(end end2) {
        dkh.c(0, this.getClass().getName(), "handleWorldbuilderSkinnedBoneInfoMessage() : Got Message: " + end2);
        js js2 = (js)this.feq.eh(11);
        js2.K(end2.gI());
        js2.y(this.bk(bvd.cVT));
        js2.i(bvd.cVT);
        js2.at(end2.gK());
        this.feq.a(js2);
    }

    public void aAs() {
        if (act.agr != null) {
            kof kof2 = this.feq.br(act.agr);
            if (kof2 instanceof gqn) {
                bkm bkm2 = this.aAA();
                gqn gqn2 = (gqn)kof2;
                if (gqn2.bik() == 2) {
                    ((gqn)kof2).wZ(1);
                    bkm2.cV(false);
                } else if (gqn2.bik() == 1) {
                    ((gqn)kof2).wZ(2);
                    bkm2.cV(true);
                }
            }
        } else {
            dkh.c(4, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "toggleEditSelectedCollection() : SelectedObject is null! Cannot toggle.");
        }
    }

    private void a(vi vi2) {
        if (vi2.ou() == 0) {
            hgf hgf2 = (hgf)this.feq.ef(775);
            hgf2.ze(vi2.ot());
            hgf2.ac(vi2.os());
            hgf2.bU(vi2.getRotation());
            hgf2.bT(vi2.kD());
            hgf2.bd(vi2.oo());
            hgf2.bh(vi2.oq());
            hgf2.bi(vi2.op());
            hgf2.G(vi2.jh());
            hgf2.i(vi2.oq());
            hgf2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
            this.feq.a(hgf2);
        } else if (vi2.ou() == 1) {
            clc clc2;
            if (vi2.ov()) {
                clc2 = (lcu)this.feq.ef(782);
                clc2.V = false;
                clc2.dIO = vi2.ot();
                clc2.DeltaRot = new jei(vi2.getRotation());
                clc2.DeltaPos = vi2.kD();
                clc2.amv = vi2.oq();
                clc2.amw = vi2.op();
                clc2.RelationGUID = vi2.jh();
                clc2.ada = vi2.oq();
                this.feq.a(clc2);
            }
            clc2 = (clc)this.feq.ef(778);
            clc2.dIO = vi2.ot();
            clc2.DeltaRot = new jei(vi2.getRotation());
            clc2.DeltaPos = vi2.kD();
            clc2.amv = vi2.oq();
            clc2.amw = vi2.op();
            clc2.RelationGUID = vi2.jh();
            clc2.ada = vi2.oq();
            this.feq.a(clc2);
            dkh.c(0, this.getClass().getName(), "handleWorldbuilderAttachpointModifyMessage() : Made new Object2Object relation from " + vi2.cC() + ", to " + vi2.alC());
        } else assert (false);
    }

    private void a(cxr cxr2) {
        Map map2 = this.feq.yw();
        SFGUID sFGUID = cxr2.aj();
        SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0);
        guv guv2 = (guv)map2.get(sFGUID2);
        guv guv3 = (guv)map2.get(cxr2.alA());
        kof kof2 = this.feq.br(sFGUID);
        if (guv2 == null || guv3 == null || kof2 == null) {
            String string = "Could not Move Object [" + kof2 + "] From OS [" + guv2 + "] to OS [" + guv3 + "]";
            dkh.c(5, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : " + string);
            this.a(string, "Error moving object", true, 2);
            return;
        }
        if (kof2 instanceof gqn) {
            dkh.c(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : Copying ObjectCollection");
            gqn gqn2 = (gqn)kof2;
            ArrayList arrayList = (ArrayList)gqn2.bih();
            List list = (List)arrayList.clone();
            guv2.y(kof2);
            kof2.reset();
            kof2.setGUID(guv3.DT());
            kof kof3 = null;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                kof3 = (kof)list.get(i2);
                kof3.reset();
                kof3.setGUID(guv3.DT());
                gqn2.a(kof3);
            }
            this.feq.a(kof2);
            return;
        }
        if (kof2.getClass().equals(bdf.class)) {
            dkh.c(0, this.getClass().getSimpleName(), "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : Copying MeshObject. Class = " + kof2.getClass().getSimpleName());
            bdf bdf2 = (bdf)kof2;
            bdf bdf3 = null;
            try {
                bdf3 = (bdf)((bdf)kof2).getClass().newInstance();
            }
            catch (InstantiationException instantiationException) {
                instantiationException.printStackTrace();
                return;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
                return;
            }
            guv2.y(kof2);
            bdf3.setRotation(bdf2.getRotation());
            bdf3.setPosition(bdf2.getPosition());
            bdf3.setObjectDescriptionFilename(bdf2.getObjectDescriptionFilename());
            bdf3.setFileName(bdf2.getFileName());
            bdf3.setObjectType(bdf2.getObjectType());
            bdf3.setGUID(guv3.DT());
            this.feq.a(kof2);
            return;
        }
        if (kof2.getClass().equals(izh.class)) {
            dkh.c(0, this.getClass().getSimpleName(), "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : Copying WorldMeshObject. Class = " + kof2.getClass().getSimpleName());
            izh izh2 = (izh)kof2;
            izh izh3 = null;
            try {
                izh3 = (izh)((izh)kof2).getClass().newInstance();
            }
            catch (InstantiationException instantiationException) {
                instantiationException.printStackTrace();
                return;
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
                return;
            }
            guv2.y(kof2);
            izh3.setRotation(izh2.getRotation());
            izh3.setPosition(izh2.getPosition());
            izh3.setObjectDescriptionFilename(izh2.getObjectDescriptionFilename());
            izh3.setObjectType(izh2.getObjectType());
            izh3.setGUID(guv3.DT());
            this.feq.a(izh3);
            return;
        }
        if (kof2.getObjectType() == 46) {
            fy fy2 = (fy)kof2;
            lzg lzg2 = fy2.csD();
            lzg2.setGUID(guv3.DT());
            guv2.y(kof2);
            this.feq.a(lzg2);
            return;
        }
        String string = "Could not Move Object [" + kof2 + "] From OS [" + guv2 + "] to OS [" + guv3 + "]. ObjectType [" + kof2.getClass().getSimpleName() + "] not supported!";
        dkh.c(5, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleMoveObjectFromObjectSpaceToObjectSpaceMessage() : " + string);
        this.a(string, "Error moving object", true, 2);
    }

    private void aAt() {
        if (this.fer != null) {
            if (!this.a(SFWorldbuilderActionManager$AddTypes.SPAWN_POINT)) {
                return;
            }
            dkh.c(0, this.getClass().getName(), "Adding new SpawnPoint!");
            cwp cwp2 = new cwp();
            cwp2.setGUID(this.bk(this.fer));
            SFVector3 sFVector3 = this.getCameraPosition();
            cwp2.setPosition(sFVector3);
            this.feq.a(cwp2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.a("Cannot Add Object. No ObjectSpace is selected!", "Error creating SpawnPoint", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void f(gky gky2) {
        if (this.fer != null) {
            if (!this.a(SFWorldbuilderActionManager$AddTypes.MESH)) {
                return;
            }
            dkh.c(0, this.getClass().getName(), "Adding new Bindstone!");
            dcy dcy2 = new dcy();
            dcy2.setGUID(this.bk(this.fer));
            SFVector3 sFVector3 = this.getCameraPosition();
            dcy2.setPosition(sFVector3);
            dcy2.setObjectDescriptionFilename(gky2.getFileName());
            dcy2.setBindstoneName(gky2.getObjectName());
            this.feq.a(dcy2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.a("Cannot Add Object. No ObjectSpace is selected!", "Error creating SpawnPoint", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private boolean a(SFWorldbuilderActionManager$AddTypes sFWorldbuilderActionManager$AddTypes) {
        if (this.fer == null) {
            return false;
        }
        guv guv2 = (guv)this.feq.yw().get(this.fer);
        if (zv.aA(guv2.getGUID())) {
            this.a("Object Space Is Locked", "Error adding object...", true, 2);
            return false;
        }
        switch (sFWorldbuilderActionManager$AddTypes) {
            case SPAWN_POINT: {
                int n2 = 13;
                if (guv2.bkB() == 13) break;
                if (guv2.bky().size() > 2) {
                    String string = "Cannot add " + sFWorldbuilderActionManager$AddTypes.getTypeName() + " to ObjectSpace " + guv2.getGUID() + ". Select a [" + kcy.GG(13) + "] OS, or create a new one!";
                    this.a(string, "Error adding " + sFWorldbuilderActionManager$AddTypes.getTypeName() + "", true, 2);
                    dkh.c(5, this.getClass().getName(), string);
                    return false;
                }
                String string = "" + sFWorldbuilderActionManager$AddTypes.getTypeName() + " Added to non [" + kcy.GG(13) + "] ObjectSpace. Setting Objectspace Type to [" + kcy.GG(13) + "] !";
                this.a(string, "Creating " + sFWorldbuilderActionManager$AddTypes.getTypeName() + "", true, 0);
                dkh.c(2, this.getClass().getName(), string);
                guv2.xF(13);
                break;
            }
            case INTERACTION: {
                int n3 = 14;
                if (guv2.bkB() == 14) break;
                if (guv2.bky().size() > 2) {
                    String string = "Cannot add " + sFWorldbuilderActionManager$AddTypes.getTypeName() + " to ObjectSpace " + guv2.getGUID() + ". Select a [" + kcy.GG(14) + "] OS, or create a new one!";
                    this.a(string, "Error adding " + sFWorldbuilderActionManager$AddTypes.getTypeName() + "", true, 2);
                    dkh.c(5, this.getClass().getName(), string);
                    return false;
                }
                String string = "" + sFWorldbuilderActionManager$AddTypes.getTypeName() + " Added to non [" + kcy.GG(14) + "] ObjectSpace. Setting Objectspace Type to [" + kcy.GG(14) + "] !";
                this.a(string, "Creating " + sFWorldbuilderActionManager$AddTypes.getTypeName() + "", true, 0);
                dkh.c(2, this.getClass().getName(), string);
                guv2.xF(14);
                break;
            }
            case MESH: {
                switch (guv2.bkB()) {
                    case 0: {
                        return true;
                    }
                }
                String string = "Cannot Add objects to Objectspace " + guv2.getGUID() + ". Add to NORMAL OS type.";
                this.a(string, "Error adding object", true, 2);
                dkh.c(5, this.getClass().getName(), string);
                return false;
            }
            default: {
                return true;
            }
        }
        return true;
    }

    private void g(gky gky2) {
        if (this.fer != null) {
            dkh.c(0, this.getClass().getName(), "Adding new SpawnPoint!");
            dkh.c(0, this.getClass().getName(), "createElevator() : ");
            dwv dwv2 = new dwv();
            dwv2.setGUID(this.bk(this.fer));
            if (gky2.getFileName() != null) {
                dwv2.hE(gky2.getFileName());
            }
            SFVector3 sFVector3 = this.getCameraPosition();
            dwv2.setPosition(sFVector3);
            this.feq.a(dwv2);
        } else {
            String string = "Cannot Add Object. No ObjectSpace is selected!";
            this.a("Cannot Add Object. No ObjectSpace is selected!", "Error creating SpawnPoint", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot Add Object. No ObjectSpace is selected!");
        }
    }

    private void a(ayt ayt2) {
        dkh.c(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "handleResourceSkinnedConversionMessage() : Got Message!. Message.isCullBonesWithSameKey() = " + ayt2.GT());
        kgm kgm2 = (kgm)this.feq.eh(7);
        kgm2.gE(ayt2.GL());
        kgm2.cY(ayt2.GN());
        if (ayt2.GP() != null) {
            kgm2.g(ayt2.GP());
        } else {
            kgm2.g(new String[]{"lol"});
        }
        kgm2.cZ(ayt2.GO());
        kgm2.da(ayt2.GQ());
        kgm2.db(ayt2.GR());
        kgm2.a(ayt2.GS());
        kgm2.y(this.bk(bvd.cVT));
        kgm2.i(bvd.cVT);
        kgm2.cX(ayt2.GM());
        kgm2.bU(ayt2.GT());
        kgm2.dc(ayt2.GV());
        kgm2.bV(ayt2.GU());
        kgm2.bX(ayt2.GX());
        kgm2.bY(ayt2.GY());
        if (ayt2.GP() != null) {
            dkh.c(0, this.getClass().getName(), "handleResourceSkinnedConversionMessage() : PSAFiles length = " + kgm2.GP().length + ", PSKCheckerFile = " + kgm2.GV());
        }
        this.feq.a(kgm2);
        if (kgm2.GS() == null) {
            dkh.c(0, this.getClass().getName(), "handleResourceSkinnedConversionMessage() : AnimMap is null.");
        }
        String string = "Resource Skinned Conversion Request Sent!";
        if (ayt2.GW()) {
            this.a("Resource Skinned Conversion Request Sent!", "Animation Converted", true, 0);
        }
    }

    private void a(goh goh2) {
        if (act.ags == null && goh2.aj() == null) {
            dkh.c(5, this.getClass().getName(), "handleInsertWaterMessage() : No ObjectSpace selected and ObjectGUID = null");
            return;
        }
        if (goh2.GD() == 1) {
            jrm jrm2 = new jrm();
            if (goh2.aj() != null) {
                jrm2.setGUID(goh2.aj());
            } else {
                jrm2.setGUID(this.bk(act.ags));
            }
            jrm2.setRadius(goh2.getRadius());
            if (goh2.getPosition() == null) {
                jrm2.setPosition(this.getCameraPosition());
            } else {
                jrm2.setPosition(goh2.getPosition());
            }
            if (goh2.getRotation() == null) {
                jrm2.x(new SFVector3());
            } else {
                jrm2.x(goh2.getRotation());
            }
            this.feq.a(jrm2);
            dkh.c(0, this.getClass().getSimpleName(), "handleObjectShapeCreateMessage() : Position = " + jrm2.getPosition());
        } else {
            cnp cnp2 = new cnp();
            if (goh2.aj() != null) {
                cnp2.setGUID(goh2.aj());
            } else {
                cnp2.setGUID(this.bk(act.ags));
            }
            cnp2.lV(goh2.GD());
            cnp2.setScale(goh2.getScale());
            cnp2.setWidth(goh2.getWidth());
            cnp2.bT(goh2.getHeight());
            cnp2.bU(goh2.GH());
            cnp2.setRadius(goh2.getRadius());
            cnp2.bS(goh2.GE());
            cnp2.gD(goh2.GJ());
            cnp2.gC(goh2.GI());
            cnp2.gA(goh2.GF());
            cnp2.gB(goh2.GG());
            if (goh2.getPosition() == null) {
                cnp2.setPosition(this.getCameraPosition());
            } else {
                cnp2.setPosition(goh2.getPosition());
            }
            if (goh2.getPosition() == null) {
                cnp2.x(new SFVector3());
            } else {
                cnp2.x(goh2.getRotation());
            }
            this.feq.a(cnp2);
        }
    }

    private void a(esw esw2) {
        if (this.q(act.agr, 2)) {
            khn khn2 = (khn)this.feq.g(9475);
            khn2.hD(act.agr);
            khn2.l(bvd.cUO);
            dkh.c(0, this.getClass().getName(), "Sending ObjectAddMessage: " + esw2.getClass().getName());
            khn2.F(esw2);
            this.feq.M(khn2);
        } else {
            SFGUID sFGUID = this.r(act.agr, 2);
            if (sFGUID != null) {
                khn khn3 = (khn)this.feq.g(9475);
                khn3.hD(act.agr);
                khn3.l(bvd.cUO);
                dkh.c(0, this.getClass().getName(), "Sending ObjectAddMessage: " + esw2.getClass().getName());
                khn3.F(esw2);
                this.feq.M(khn3);
            } else {
                this.feq.a(esw2);
            }
        }
    }

    private void a(ktl ktl2) {
        dkh.c(0, this.getClass().getName(), "Got SFWorldbuilderResourceMeshConvertMessage, Type [" + ktl2.da() + "], SFFile [" + ktl2.getFileName() + "]");
        eo eo2 = (eo)this.feq.eh(3);
        eo2.i(bvd.cVT);
        eo2.M(ktl2.da());
        eo2.l(ktl2.db());
        eo2.o(ktl2.bv());
        eo2.p(ktl2.bw());
        eo2.m(ktl2.dc());
        eo2.n(ktl2.de());
        eo2.setScale(ktl2.getScale());
        eo2.x(ktl2.dd());
        this.feq.a(eo2);
    }

    private void a(bzk bzk2) {
        hkw hkw2 = (hkw)this.feq.eh(6);
        hkw2.i(bvd.cVT);
        hkw2.kz(bzk2.ZE());
        hkw2.eO(bzk2.ZF());
        hkw2.eP(bzk2.ZG());
        hkw2.eR(bzk2.ZI());
        hkw2.eT(bzk2.ZL());
        hkw2.eS(bzk2.ZJ());
        hkw2.eQ(bzk2.ZH());
        hkw2.dV(bzk2.ZK());
        this.feq.a(hkw2);
        String string = "Blend XML SFFile saved as: " + bzk2.ZG();
        this.a(string, "Mesh Blend", true, 0);
    }

    private void a(ijf ijf2) {
        in in2 = (in)this.feq.eh(4);
        in2.ao(ijf2.ge());
        in2.i(bvd.cVT);
        in2.C(ijf2.gl());
        in2.setXMLFileName(ijf2.getXMLFileName());
        in2.o(ijf2.bv());
        in2.c(this.bk(bvd.cUO));
        in2.B(ijf2.gh());
        in2.setVersion(ijf2.getVersion());
        in2.G(ijf2.gj());
        in2.H(ijf2.gk());
        in2.F(ijf2.gi());
        in2.setScale(ijf2.getScale());
        in2.A(ijf2.gg());
        this.feq.a(in2);
    }

    private void a(cxe cxe2) {
        dkh.c(0, this.getClass().getName(), "Got SFWorldbuilderResourceMeshScenePreProcessMessage");
        cvn cvn2 = new cvn();
        Map map2 = cvn2.a(cxe2.ali(), true, true);
        boolean bl2 = false;
        if (cxe2.alj() == 2) {
            dkh.c(0, this.getClass().getName(), "handleResourceMeshScenePreProcessMessage() : lalala");
            bl2 = true;
        }
        if (map2 != null && !map2.isEmpty()) {
            Object object;
            ArrayList arrayList = kvs.cgy();
            String string = null;
            SFVector3 sFVector3 = null;
            kof kof22 = null;
            ddx ddx2 = null;
            for (kof kof22 : map2.values()) {
                if (kof22.getObjectType() != 5 && kof22.getObjectType() != 24) continue;
                if (bl2 && kof22.getObjectType() == 24) {
                    object = (izh)kof22;
                    string = kqo.qR(((kof)object).getObjectDescriptionFilename());
                    sFVector3 = ((izh)object).getPosition();
                    dkh.c(0, this.getClass().getName(), "handleResourceMeshScenePreProcessMessage() : TILENAME = " + string);
                    continue;
                }
                object = (izh)kof22;
                ddx2 = new ddx();
                ddx2.el(true);
                ddx2.et(kof22.getGUID());
                ddx2.setPosition(new SFVector3(((izh)object).getPosition()));
                ddx2.setRotation(new SFVector3(((izh)object).uX()));
                ddx2.setDiffuseColor(SFColorRGBA.BRIGHT_WHITE);
                ddx2.setVersion("Normal");
                ddx2.setXMLName(((kof)object).getObjectDescriptionFilename());
                if (ddx2.getRotation() != null && ddx2.getPosition() != null && ddx2.Fd() != null && ddx2.getXMLName() != null) {
                    arrayList.add(ddx2);
                    continue;
                }
                dkh.c(5, this.getClass().getName(), "Something wrong with MeshFrep for: " + ((kof)object).getObjectDescriptionFilename() + ", GUID: " + ((kof)object).getGUID());
            }
            if (bl2 && (string == null || sFVector3 == null)) assert (false) : "Found no Tile for ConvexHull processing!!";
            if (!arrayList.isEmpty()) {
                ddx[] ddxArray = arrayList.toArray(new ddx[arrayList.size()]);
                if (ddxArray != null) {
                    object = (lox)this.feq.eh(5);
                    ((egv)object).i(bvd.cVT);
                    ((lox)object).mK(cxe2.alj());
                    ((lox)object).mJ(cxe2.alh());
                    ((lox)object).mI(cxe2.alg());
                    ((lox)object).a(ddxArray);
                    ((lox)object).rW(string);
                    ((lox)object).da(sFVector3);
                    this.feq.a((egv)object);
                    dkh.c(0, this.getClass().getName(), "Sent Array with [" + arrayList.size() + "] Meshes in it!");
                    this.a("1 Scene with [" + arrayList.size() + "] Object(s) Processed", "Scene Preprocessing Complete", false, 0);
                } else {
                    dkh.c(5, this.getClass().getName(), "OOPS. FUCK!!");
                }
            } else {
                dkh.c(4, this.getClass().getName(), "handleResourceCollisionPreProcessMessage() : Mesh Map is empty!");
            }
        }
    }

    private void a(awg awg2) {
        cu cu2 = (cu)this.feq.eh(17);
        cu2.z(awg2.by());
        cu2.o(awg2.bv());
        cu2.p(awg2.bw());
        cu2.y(awg2.bx());
        cu2.i(bvd.cVT);
        this.feq.a(cu2);
    }

    private void a(cmu cmu2) {
    }

    private void a(fap fap2) {
        dkh.c(0, this.getClass().getSimpleName(), "handleLevelConversionMessage() : ");
        bqz bqz2 = new bqz();
        bqz2.setGUID(this.bk(bvd.cVT));
        ArrayList arrayList = kvs.cgy();
        arrayList.add(fap2.aLH());
        bqz2.a(arrayList, false);
        this.feq.a(bqz2);
    }

    private void a(fqn fqn2) {
        jfi jfi2 = new jfi(this);
        if (fqn2.aSZ() != null) {
            this.aAA().Pj().a(fqn2.aSZ(), jfi2, fqn2);
        } else if (fqn2.aTa() != null) {
            this.aAA().Pj().a(fqn2.aTa());
        } else if (fqn2.aTb() != null) {
            this.aAA().getMessageDelegator().a(fqn2.aTb());
        } else {
            dkh.c(5, this.getClass().getName(), "handleWorldbuilderEngineRequestMessage() : requests were null");
        }
    }

    private void a(bch bch2) {
        if (ewo.fFX == null) {
            ewo.aJR();
        }
        if (ewo.fFX == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleResourceCollisionPreProcessMessage() : Ignore Textures is null!");
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "handleResourceCollisionPreProcessMessage() : Ignore Textures size = " + ewo.fFX.length);
        }
        jbn jbn2 = bch2.bxq;
        jbn2.i(bvd.cVT);
        jbn2.jum = ewo.fFX;
        this.feq.a(jbn2);
    }

    private void h(gky gky2) {
        dkh.c(0, this.getClass().getName(), "Moving Objects in ObjectSpace!!");
        Map map2 = this.feq.yw();
        guv guv22 = null;
        ArrayList arrayList = null;
        kof kof2 = null;
        SFVector3 sFVector3 = gky2.getPosition();
        jei jei2 = new jei(0.0f, 0.0f, 0.0f, 1.0f);
        SFGUID sFGUID = gky2.aj();
        if (sFGUID != null && sFVector3 != null) {
            for (guv guv22 : map2.values()) {
                if (!guv22.getGUID().equals(sFGUID)) continue;
                int n2 = 0;
                arrayList = new ArrayList(guv22.bky());
                int n3 = arrayList.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    kof2 = (kof)arrayList.get(i2);
                    if (!(kof2 instanceof bnz)) continue;
                    enl enl2 = (enl)this.feq.g(1025);
                    enl2.hD(kof2.getGUID());
                    enl2.qT(2);
                    enl2.setPosition(sFVector3);
                    enl2.setRotation(jei2);
                    enl2.l(bvd.cUO);
                    this.feq.M(enl2);
                    ++n2;
                }
                String string = "FINISHED Repositioning [" + n2 + "] Objects in ObjectSpace " + sFGUID;
                dkh.c(0, this.getClass().getName(), string);
                this.a(string, "Repositioning completed", true, 0);
            }
        }
    }

    private void aAu() {
        gky gky2 = (gky)this.feq.g(4097);
        SFVector3 sFVector3 = this.getCameraPosition();
        gky2.wu(19);
        gky2.setPosition(new SFVector3(sFVector3));
        sFVector3 = this.aAz();
        gky2.setRotation(new SFVector3(sFVector3));
        this.x(gky2);
    }

    private void i(gky gky2) {
        assert (false);
        dkh.c(0, this.getClass().getName(), "Adding Light Gizmo to Light " + gky2.aj());
        kof kof2 = this.feq.br(gky2.aj());
        if (kof2 != null && (kof2 instanceof afc || kof2 instanceof hyj)) {
            SFVector3 sFVector3 = ((afc)kof2).getPosition();
            SFGUID sFGUID = this.bk(kof2.getGUID());
            iqx iqx2 = (iqx)this.feq.g(11521);
            iqx2.aL(hip.igT + "gizmos\\gizmo_light01.xml");
            iqx2.aH(sFGUID);
            iqx2.setPosition(sFVector3);
            iqx2.setRotation(new SFVector3(0.0f, 0.0f, 0.0f));
            iqx2.mo(false);
            dkh.c(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager.");
            this.feq.b(iqx2);
            gky2.hD(bvd.cVT);
            gky2.hS(sFGUID);
            this.feq.M(gky2);
        } else {
            String string = "Cannot add Gizmo to Light!";
            this.a("Cannot add Gizmo to Light!", "Error Saving Object", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot add Gizmo to Light!");
        }
    }

    private void j(gky gky2) {
        act.agt = gky2.aj();
    }

    private void k(gky gky2) {
        act.agu = gky2.aj();
    }

    private SFGUID aAv() {
        return act.agt;
    }

    private void k(SFGUID sFGUID, boolean bl2) {
        if (sFGUID == null) {
            this.aAA().dd(null);
        }
        if (this.feq != null && sFGUID != null) {
            kof kof2 = this.feq.br(sFGUID);
            if (kof2 != null || !bl2) {
                if (kof2 != null && kof2.getObjectDescriptionFilename().toLowerCase().contains("terrain_")) {
                    dkh.c(0, this.getClass().getSimpleName(), "setSelectedObject() : Not Selecting Terrain object (" + kof2.getObjectDescriptionFilename() + ")");
                    return;
                }
                this.aAA().dd(sFGUID);
            } else {
                dkh.c(5, this.getClass().getName(), "Object with GUID " + sFGUID + " not found!");
            }
        }
    }

    private void fV(SFGUID sFGUID) {
        this.fer = sFGUID;
        act.ags = sFGUID;
    }

    private void a(jqm jqm2) {
        if (jqm2.bTH() == 3) {
            if (this.fer != null) {
                SFGUID sFGUID = this.bk(this.fer);
                jxm jxm2 = new jxm(jqm2.aCK());
                jxm2.gf(jqm2.aOG());
                jxm2.kI(jqm2.bid());
                SFVector3 sFVector3 = this.getCameraPosition();
                jxm2.setPosition(sFVector3);
                jxm2.setRotation(new SFVector3(0.0f, 0.0f, 0.0f));
                jxm2.setGUID(sFGUID);
                this.feq.a(jxm2);
                dkh.c(4, this.getClass().getName(), "Got CollectionCreateMessage! Creating Modular ObjectCollection with GUID:" + sFGUID);
            } else {
                dkh.c(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        } else if (jqm2.bTH() == 1) {
            if (this.fer != null) {
                SFGUID sFGUID = this.bk(this.fer);
                gqn gqn2 = new gqn();
                gqn2.wY(1);
                gqn2.kI(jqm2.bid());
                SFVector3 sFVector3 = this.getCameraPosition();
                gqn2.setPosition(sFVector3);
                gqn2.x(new SFVector3(0.0f, 0.0f, 0.0f));
                gqn2.setGUID(sFGUID);
                this.feq.a(gqn2);
                dkh.c(4, this.getClass().getName(), "Got CollectionCreateMessage! Creating Composite ObjectCollection with GUID:" + sFGUID);
            } else {
                dkh.c(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        }
    }

    public gqn fW(SFGUID sFGUID) {
        SFGUID sFGUID2 = this.bk(sFGUID);
        gqn gqn2 = new gqn();
        gqn2.wY(1);
        gqn2.kI(true);
        SFVector3 sFVector3 = this.getCameraPosition();
        gqn2.setPosition(sFVector3);
        gqn2.x(new SFVector3(0.0f, 0.0f, 0.0f));
        gqn2.setGUID(sFGUID2);
        this.feq.a(gqn2);
        return gqn2;
    }

    private void l(gky gky2) {
        kof kof2 = this.feq.br(gky2.aj());
        if (kof2 != null && kof2 instanceof bjs) {
            bvh bvh2 = (bvh)this.feq.g(11522);
            bvh2.C(kof2);
            dkh.c(0, this.getClass().getName(), "Filename is:" + gky2.getFileName());
            bvh2.aL(gky2.getFileName());
            this.feq.b(bvh2);
        }
    }

    private void m(gky gky2) {
        kof kof2 = this.feq.br(gky2.aj());
        if (kof2 != null && kof2 instanceof arf) {
            bvh bvh2 = (bvh)this.feq.g(11522);
            bvh2.C(kof2);
            dkh.c(0, this.getClass().getName(), "Tri1Particle Filename is:" + gky2.getFileName());
            bvh2.aL(gky2.getFileName());
            this.feq.b(bvh2);
        }
    }

    private void n(gky gky2) {
        kof kof2 = this.feq.br(gky2.aj());
        if (kof2 != null && kof2 instanceof eal) {
            bvh bvh2 = (bvh)this.feq.g(11522);
            bvh2.C(kof2);
            dkh.c(0, this.getClass().getName(), "SpawnPoint Filename is:" + gky2.getFileName());
            bvh2.aL(gky2.getFileName());
            this.feq.b(bvh2);
        }
    }

    private void o(gky gky2) {
        kof kof2 = this.feq.br(gky2.aj());
        if (kof2 != null && kof2 instanceof gqn) {
            bvh bvh2 = (bvh)this.feq.g(11522);
            bvh2.C(kof2);
            dkh.c(0, this.getClass().getName(), "Filename is:" + gky2.getFileName());
            bvh2.aL(gky2.getFileName());
            this.feq.b(bvh2);
        } else {
            String string = "Cannot not send SAVE_OBJECTMODULETEMPLATE message. Object is not SFObjectModuleCollection!";
            this.a("Cannot not send SAVE_OBJECTMODULETEMPLATE message. Object is not SFObjectModuleCollection!", "Error Saving Collection Template", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot not send SAVE_OBJECTMODULETEMPLATE message. Object is not SFObjectModuleCollection!");
        }
    }

    private void aAw() {
        if (this.fer != null) {
            dkh.c(0, this.getClass().getName(), "Adding new StandardParticleSystemObject!");
            bjs bjs2 = new bjs();
            bjs2.setGUID(this.bk(this.fer));
            SFVector3 sFVector3 = this.getCameraPosition();
            bjs2.setPosition(sFVector3);
            this.feq.a(bjs2);
        } else {
            String string = "Cannot not Add Object. No ObjectSpace is selected!";
            this.a("Cannot not Add Object. No ObjectSpace is selected!", "Error Creating StandardParticleSystemObject", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot not Add Object. No ObjectSpace is selected!");
        }
    }

    private void aAx() {
        if (this.fer != null) {
            dkh.c(0, this.getClass().getName(), "Adding new Tri1ParticleSystemObject!");
            arf arf2 = new arf();
            arf2.setGUID(this.bk(this.fer));
            SFVector3 sFVector3 = this.getCameraPosition();
            arf2.setPosition(sFVector3);
            this.feq.a(arf2);
        } else {
            String string = "Cannot not Add Object. No ObjectSpace is selected!";
            this.a("Cannot not Add Object. No ObjectSpace is selected!", "Error creating Tri1ParticleSystemObject", true, 2);
            dkh.c(5, this.getClass().getName(), "Cannot not Add Object. No ObjectSpace is selected!");
        }
    }

    private void p(gky gky2) {
        if (gky2.bfo() == 8) {
            if (this.fer != null) {
                SFGUID sFGUID = this.bk(this.fer);
                brk brk2 = new brk();
                brk2.setGUID(sFGUID);
                brk2.Y(new SFVector3(0.0f, -0.77f, -0.65f));
                brk2.a(this.fes);
                brk2.b(this.fet);
                brk2.c(this.feu);
                this.feq.a(brk2);
            } else {
                dkh.c(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        } else if (gky2.bfo() == 9) {
            if (this.fer != null) {
                SFGUID sFGUID = this.bk(this.fer);
                dkh.c(4, this.getClass().getName(), "Got CreatePointLightMessage!");
                afc afc2 = new afc();
                afc2.setGUID(sFGUID);
                afc2.setPosition(this.getCameraPosition());
                afc2.a(this.fes);
                afc2.b(this.fet);
                afc2.c(this.feu);
                afc2.setRange(500.0f);
                this.feq.a(afc2);
            } else {
                dkh.c(4, this.getClass().getName(), "Got LightCreateMessage, but no Active ObjectSpace!");
            }
        }
    }

    private void q(gky gky2) {
        if (this.fer != null) {
            gsb gsb2 = new gsb();
            gsb2.setGUID(this.bk(this.fer));
            gsb2.setObjectDescriptionFilename(gky2.getFileName());
            gsb2.jZ(100);
            this.feq.a(gsb2);
        }
    }

    private void r(gky gky2) {
        SFVector3 sFVector3 = gky2.getPosition();
        if (sFVector3 != null) {
            bkm bkm2 = this.aAA();
            bkm2.l(sFVector3, new jei());
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
        }
    }

    private void s(gky gky2) {
        SFGUID sFGUID = gky2.aj();
        kof kof2 = this.feq.br(sFGUID);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (act.ahh) {
            sFVector3 = new SFVector3(0.0f, 15.0f, -30.0f);
        }
        jei jei2 = new jei();
        jei2.i(new SFVector3(1.0f, 0.0f, 0.0f), 0.314f);
        if (kof2 instanceof bdf) {
            SFVector3 sFVector32 = ((bdf)kof2).getPosition();
            dkh.c(0, this.getClass().getName(), "MoveToObject. GUID " + sFGUID + ", Position " + sFVector32);
            if (sFVector32 == null) {
                dkh.c(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
                return;
            }
            bkm bkm2 = this.aAA();
            if (bkm2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "moveCameraToSelectedObject() : Cannot move Camera. Did not find WorldBuilder Logic!");
                return;
            }
            if (gky2.hrC) {
                sFVector3.add(sFVector32);
                bkm2.l(sFVector3, jei2);
            } else {
                bkm2.l(sFVector32, new jei());
            }
        } else if (kof2 instanceof izh) {
            SFVector3 sFVector33 = ((izh)kof2).getPosition();
            dkh.c(0, this.getClass().getName(), "MoveToObject. GUID " + sFGUID + ", Position " + sFVector33);
            if (sFVector33 == null) {
                dkh.c(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
                return;
            }
            bkm bkm3 = this.aAA();
            if (bkm3 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "moveCameraToSelectedObject() : Cannot move Camera. Did not find WorldBuilder Logic!");
                return;
            }
            if (gky2.hrC) {
                sFVector3.add(sFVector33);
                bkm3.l(sFVector3, jei2);
            } else {
                bkm3.l(sFVector33, new jei());
            }
        } else if (kof2 instanceof gqn) {
            SFVector3 sFVector34 = ((gqn)kof2).getPosition();
            dkh.c(0, this.getClass().getName(), "MoveToObject. GUID " + sFGUID + ", Position " + sFVector34);
            if (sFVector34 == null) {
                dkh.c(5, this.getClass().getName(), "Cannot set [null] Position for Camera!");
                return;
            }
            bkm bkm4 = this.aAA();
            if (bkm4 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "moveCameraToSelectedObject() : Cannot move Camera to Collection. Did not find WorldBuilder Logic!");
                return;
            }
            if (gky2.hrC) {
                sFVector3.add(sFVector34);
                bkm4.l(sFVector3, jei2);
            } else {
                bkm4.l(sFVector34, new jei());
            }
        }
    }

    private void t(gky gky2) {
        SFVector3 sFVector3 = gky2.getPosition();
        SFGUID sFGUID = null;
        if (this.fer == null) {
            dkh.c(5, this.getClass().getName(), "No active ObjectSpace!");
            return;
        }
        sFGUID = this.bk(this.fer);
        this.u(gky2);
    }

    private void u(gky gky2) {
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        sFVector3 = gky2.getPosition() != null ? gky2.getPosition() : this.getCameraPosition();
        sFVector32 = gky2.getRotation() != null ? gky2.getRotation() : new SFVector3(0.0f, 0.0f, 0.0f);
        if (act.agH && gky2.getFileName().contains("nature")) {
            float f2 = (float)((double)this.feE.nextFloat() * Math.PI * 2.0);
            sFVector32 = new SFVector3(0.0f, f2, 0.0f);
            dkh.c(0, this.getClass().getSimpleName(), "handleLoadFileMessage() : Random-rotating object: " + gky2.getFileName() + ", with YRot =" + f2);
        }
        if (this.q(act.agr, 2)) {
            SFGUID sFGUID = this.bk(this.fer);
            iqx iqx2 = (iqx)this.feq.g(11521);
            iqx2.aL(gky2.getFileName());
            iqx2.aH(sFGUID);
            iqx2.setPosition(new SFVector3(sFVector3));
            iqx2.setRotation(new SFVector3(sFVector32));
            iqx2.kh(act.agr);
            iqx2.mo(true);
            iqx2.kr(gky2.bfw());
            dkh.c(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager. MsgReceiver is a collection. " + act.agr);
            this.feq.b(iqx2);
        } else {
            SFGUID sFGUID = this.r(act.agr, 2);
            if (sFGUID != null) {
                SFGUID sFGUID2 = this.bk(this.fer);
                iqx iqx3 = (iqx)this.feq.g(11521);
                iqx3.aL(gky2.getFileName());
                iqx3.aH(sFGUID2);
                iqx3.setPosition(new SFVector3(sFVector3));
                iqx3.setRotation(new SFVector3(sFVector32));
                iqx3.kh(sFGUID);
                iqx3.mo(true);
                iqx3.kr(gky2.bfw());
                dkh.c(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager. MsgReceiver is super-collection of the selected object. " + sFGUID);
                this.feq.b(iqx3);
                this.k(sFGUID2, false);
            } else {
                boolean bl2;
                String string;
                pu pu2 = new pu();
                String string2 = gky2.getFileName();
                if (string2.endsWith(".xlk")) {
                    try {
                        string2 = kqo.qH(string2);
                    }
                    catch (Exception exception) {
                        dkh.c(5, this.getClass().getName(), "handleLoadFileMessage() : file not found" + string2);
                    }
                    gky2.setFileName(string2);
                }
                if ((string = pu2.ay(gky2.getFileName())) == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "handleLoadFileMessage() : Could not get FileType!! Skipping SFFile [" + gky2.getFileName() + "]");
                    return;
                }
                boolean bl3 = bl2 = string.equals("SFObjectSpace") || string.equals("SFWorldData");
                if (gky2.aj() != null || this.fer != null || bl2) {
                    if (this.fer != null && !bl2 && (string.equals("SFInteractionTemplate") ? !this.a(SFWorldbuilderActionManager$AddTypes.INTERACTION) : !this.a(SFWorldbuilderActionManager$AddTypes.MESH))) {
                        return;
                    }
                    SFGUID sFGUID3 = null;
                    if (!bl2) {
                        if (gky2.aj() != null) {
                            sFGUID3 = gky2.aj();
                        } else if (this.fer != null) {
                            sFGUID3 = this.bk(this.fer);
                        }
                    }
                    iqx iqx4 = (iqx)this.feq.g(11521);
                    iqx4.aL(gky2.getFileName());
                    iqx4.aH(sFGUID3);
                    iqx4.setPosition(new SFVector3(sFVector3));
                    iqx4.setRotation(new SFVector3(sFVector32));
                    iqx4.setServerObject(false);
                    iqx4.kr(gky2.bfw());
                    this.feq.b(iqx4);
                    dkh.c(0, this.getClass().getName(), "Sendt Loadfile msg to IOManager @ [" + System.currentTimeMillis() + "] for Object SFFile [" + gky2.getFileName() + "], GUID is " + sFGUID3);
                    if (act.agD && sFGUID3 != null && !bl2 && gky2.hrO) {
                        this.feF.add(sFGUID3);
                    }
                } else {
                    String string3 = "Cannot not Add Object. No ObjectSpace is selected!";
                    this.a("Cannot not Add Object. No ObjectSpace is selected!", "Error Loading Object", true, 2);
                    dkh.c(5, this.getClass().getName(), "Cannot not Add Object. No ObjectSpace is selected!");
                }
            }
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, SFVector3[] sFVector3Array, boolean bl2) {
        iln iln2 = new iln();
        iln2.ob(dkg.ets);
        iln2.i(sFVector3Array);
        if (bl2 && this.aAA().PU().blp() != null) {
            iln2.hD(this.aAA().PU().blp());
        } else {
            iln2.hD(sFGUID);
        }
        iln2.l(bvd.cVT);
        iln2.c(sFGUID2);
        this.fev.add(iln2);
    }

    public void a(fnq fnq2) {
        dkh.c(4, this.getClass().getName(), ".modifyLogicObject() Not implemented!");
    }

    private void v(gky gky2) {
        dkh.c(1, this.getClass().getName(), "Got LoadWorldfile message");
        iqx iqx2 = (iqx)this.feq.g(11521);
        String string = gky2.getFileName();
        iqx2.aL(string);
        this.feq.b(iqx2);
    }

    private void w(gky gky2) {
        jtz jtz2;
        bul bul2 = new bul();
        String string = gky2.getFileName();
        if (string == null && (jtz2 = gky2.bfp()) != null) {
            string = jtz2.getName();
        }
        if (string == null) {
            bul2.a("worldata.xml", this.feq.yw(), gky2.bfr());
        } else {
            bul2.a(string, this.feq.yw(), gky2.bfr());
        }
    }

    private void a(lac lac2) {
        SFGUID sFGUID = null;
        sFGUID = lac2.DV() != null ? lac2.DV() : this.fer;
        hrh hrh2 = new hrh();
        Map map2 = this.feq.yw();
        if (sFGUID != null) {
            dkh.c(0, this.getClass().getName(), "Writing ObjectSpace GUID:" + sFGUID);
            guv guv2 = (guv)map2.get(sFGUID);
            if (guv2.getObjectDescriptionFilename() == null || guv2.getObjectDescriptionFilename().equals("n/a") || guv2.getObjectDescriptionFilename().equals("")) {
                guv2.setObjectDescriptionFilename("OS" + new Long(guv2.getGUID().getObjectSpaceGUID()).toString());
            }
            hrh2.d(guv2);
        } else {
            this.a("No ObjectSpace selected!", "Error saving ObjectSpace", true, 2);
            dkh.c(4, this.getClass().getName(), "No ObjectSpace selected!");
        }
    }

    private void a(lzc lzc2) {
        kof kof2;
        if (lzc2.csk() == 1) {
            izh izh2 = new izh();
            SFGUID sFGUID = lzc2.aj();
            if ((sFGUID == null || sFGUID.equalsObjectSpace(bvd.cUE)) && this.fer != null) {
                sFGUID = this.bk(this.fer);
            }
            izh2.setGUID(sFGUID);
            izh2.setObjectDescriptionFilename(lzc2.csl());
            if (lzc2.getPosition() != null) {
                izh2.setPosition(lzc2.getPosition());
            } else {
                izh2.setPosition(this.getCameraPosition());
            }
            this.feq.a(izh2);
        } else if (lzc2.csk() == 2) {
            SFGUID sFGUID = lzc2.aj();
            if (sFGUID != null) {
                SFGUID sFGUID2 = this.r(sFGUID, 2);
                if (sFGUID2 != null) {
                    kof kof3 = this.fX(sFGUID2);
                    dkh.c(0, this.getClass().getName(), "Found ObjectCollection with GUID: " + kof3.getGUID() + " !");
                    ((gqn)kof3).bv(lzc2.aj());
                    this.k(sFGUID2, true);
                    sFGUID = null;
                } else {
                    kof kof4 = this.feq.br(lzc2.aj());
                    if (kof4 instanceof dwv) {
                        String string = ((dwv)kof4).awW();
                        string = kqo.qR(string) + ".xml";
                        jtz jtz2 = new jtz(hip.igT + "xml-files/object/elevator/" + string);
                        dkh.c(0, this.getClass().getSimpleName(), "modifyWorldMeshObject() : Deleting ELEVATOR file: " + jtz2.getAbsolutePath());
                        if (jtz2.exists()) {
                            kqo.e(jtz2, false);
                        }
                    }
                    this.feq.dc(lzc2.aj());
                }
            }
        } else if (lzc2.csk() == 3) {
            if (lzc2.aj() != null) {
                dkh.c(0, this.getClass().getName(), "Add sensor to Object NOT IMPLEMENTED (depricated)!");
            }
        } else if (lzc2.csk() == 4 && lzc2.aj() != null && (kof2 = this.feq.br(lzc2.aj())) != null && kof2 instanceof izh) {
            bkm bkm2 = this.aAA();
            if (kof2 instanceof gqn) {
                if (bkm2.Pq().getGUID().equals(kof2.getGUID())) {
                    Map map2 = kvs.cgz();
                    gqn gqn2 = (gqn)kof2;
                    List list = gqn2.bih();
                    for (kof kof5 : list) {
                        if (!(kof5 instanceof izh) || kof5 instanceof gqn) continue;
                        izh izh3 = (izh)kof5;
                        izh izh4 = (izh)izh3.csD();
                        izh4.setGUID(this.bk(izh3.getGUID()));
                        this.feq.a(izh4);
                        SFGUID sFGUID = (SFGUID)act.ahE.get(kof5.getGUID());
                        if (sFGUID == null) continue;
                        SFGUID sFGUID3 = (SFGUID)map2.get(sFGUID);
                        if (sFGUID3 == null) {
                            sFGUID3 = izh4.getGUID();
                            map2.put(sFGUID, sFGUID3);
                        }
                        act.ahE.put(izh4.getGUID(), sFGUID3);
                        List list2 = (List)act.ahD.get(sFGUID3);
                        if (list2 == null) {
                            list2 = kvs.cgy();
                            act.ahD.put(sFGUID3, list2);
                        }
                        list2.add(izh4.getGUID());
                    }
                    return;
                }
                dkh.c(4, this.getClass().getName(), "modifyWorldMeshObject() : Copying Collections is not supported!");
                return;
            }
            izh izh5 = (izh)((izh)kof2).csD();
            SFVector3 sFVector3 = izh5.getPosition();
            sFVector3.add(new SFVector3(0.1f, 0.0f, 0.1f));
            izh5.setPosition(sFVector3);
            izh5.setGUID(this.bk(lzc2.aj()));
            this.feq.a(izh5);
            dkh.c(0, "spenefett.worldbuilder.managers.SFWorldbuilderActionManager", "modifyWorldMeshObject() : Made a Copy of Old Object " + lzc2.aj() + ", New GUID is: " + izh5.getGUID());
            this.k(izh5.getGUID(), false);
        }
    }

    private void b(lac lac2) {
        if (lac2.cjC() == 3) {
            SFGUID sFGUID = null;
            if (lac2.DV() == null) {
                int n2 = hip.j(hip.bX(act.agL));
                dkh.c(0, this.getClass().getSimpleName(), "modifyObjectSpace() : LocationID = " + n2);
                n2 *= 10000;
                int n3 = (int)(Math.random() * 10000.0);
                dkh.c(0, this.getClass().getSimpleName(), "modifyObjectSpace() : Randomized TileOS = LocationID = " + (n2 += n3) + ". RandomAdd = " + n3);
                sFGUID = lp.hR().aO(n2).aVQ();
            } else {
                sFGUID = lac2.DV();
            }
            Map map2 = this.feq.yw();
            if (map2.containsKey(sFGUID)) {
                dkh.c(4, this.getClass().getName(), "Cannot Create new ObjectSpace with same GUID as existing OS");
                return;
            }
            this.feq.bs(sFGUID);
            guv guv2 = (guv)this.feq.yw().get(sFGUID);
            guv2.xF(lac2.bkB());
            this.fV(sFGUID);
        } else if (lac2.cjC() == 1) {
            dkh.c(5, this.getClass().getName(), "Add Sensors NOT IMPLEMENTED! (Depricated)");
        } else if (lac2.cjC() == 2) {
            SFGUID sFGUID = lac2.DV();
            SFGUID sFGUID2 = lac2.DV();
            if (!sFGUID2.equals(bvd.cUM)) {
                this.feq.eS(lac2.DV());
                if (this.fer != null && this.fer.equalsObjectSpace(sFGUID)) {
                    this.fer = null;
                }
            } else {
                String string = "Cannot Remove System ObjectSpace [" + sFGUID2 + "]";
                this.a(string, "ERROR", true, 2);
            }
        } else if (lac2.cjC() == 4) {
            this.fV(lac2.DV());
        } else if (lac2.cjC() == 5) {
            this.a(lac2);
        }
    }

    public void x(gky gky2) {
        this.feD.ac(gky2);
    }

    private void a(String string, String string2, boolean bl2, int n2) {
        bim bim2 = (bim)this.feq.g(4098);
        bim2.dQ(string);
        bim2.setMessageType(n2);
        bim2.dR(string2);
        bim2.cL(bl2);
        this.x(bim2);
    }

    public SFGUID aAy() {
        return this.fer;
    }

    private SFVector3 getCameraPosition() {
        return new SFVector3(act.agL);
    }

    private SFVector3 aAz() {
        return new SFVector3(act.agM);
    }

    private bkm aAA() {
        bkm bkm2 = (bkm)this.feq.br(bvd.cVT);
        return bkm2;
    }

    private kof fX(SFGUID sFGUID) {
        return this.feq.br(sFGUID);
    }

    public boolean q(SFGUID sFGUID, int n2) {
        kof kof2;
        return sFGUID != null && (kof2 = this.fX(sFGUID)) != null && kof2 instanceof gqn && ((gqn)kof2).bik() == n2;
    }

    public SFGUID r(SFGUID sFGUID, int n2) {
        List list;
        kof kof2;
        if (sFGUID != null && (kof2 = this.fX(sFGUID)) != null && kof2 instanceof esw && (list = ((esw)kof2).getObserverObjects()) != null) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                kof2 = this.fX((SFGUID)list.get(i2));
                if (!(kof2 instanceof gqn) || (((gqn)kof2).bik() & n2) == 0 || !((gqn)kof2).ic(sFGUID)) continue;
                return kof2.getGUID();
            }
        }
        return null;
    }

    public void a(SFObjectLogicModuleManager sFObjectLogicModuleManager) {
        if (sFObjectLogicModuleManager instanceof cxf) {
            this.feq = (cxf)sFObjectLogicModuleManager;
        } else {
            String string = "Cannot set an SFObjectLogicModuleManager that isnt SFObjectLogicModuleManagerWorldbuilder!";
            assert (false) : "Cannot set an SFObjectLogicModuleManager that isnt SFObjectLogicModuleManagerWorldbuilder!";
            dkh.c(5, this.getClass().getName(), "Cannot set an SFObjectLogicModuleManager that isnt SFObjectLogicModuleManagerWorldbuilder!");
            System.exit(-1);
        }
    }

    public void b(ljk ljk2) {
        this.feC = ljk2;
    }

    public void c(ljk ljk2) {
        this.feD = ljk2;
    }

    public void y(gky gky2) {
        kof kof22;
        gqn gqn2 = this.aAA().Pq();
        if (gqn2 == null) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        if (SFGUID.equal(act.agr, gqn2.getGUID())) {
            for (kof kof22 : gqn2.bih()) {
                arrayList.add(kof22.getGUID());
            }
        } else {
            arrayList.add(act.agr);
        }
        Map map2 = this.feq.yw();
        kof22 = (guv)map2.get(gky2.aj());
        cxr cxr2 = (cxr)this.feq.g(4111);
        cxr2.eU(gky2.aj());
        for (SFGUID sFGUID : arrayList) {
            cxr2.c(sFGUID);
            this.a(cxr2);
        }
        this.aAA().dd(null);
    }
}

