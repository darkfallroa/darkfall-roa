// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dwv
extends lzg {
    public static final String eIw = "prop/all/elevators/elevator_wood_01_platform.xml";
    private static final boolean eIx = false;
    private String eIy = "prop/all/elevators/elevator_wood_01_platform.xml";
    private String eIz = "prop/all/elevators/elevator_wood_01_platform.xml";
    private List eIA = kvs.cgy();
    private List eIB = kvs.cgy();
    private List eIC = kvs.cgy();
    private Map eID = kvs.cgz();
    private float LineWidth = 0.02f;
    private boolean ConstantSize = false;
    private SFColorRGBA GlobalColor = new SFColorRGBA(1.0f, 0.0f, 1.0f, 0.0f);
    private boolean TransformPoints = true;
    private String TextureName = "";
    private boolean HasTexture = false;
    private boolean eIE = false;
    private float eIF = 4.0f;
    private float eIG = 1.0f;
    private float eIH = 4.0f;
    private boolean eII = true;
    private SFGUID eIJ;
    private SFGUID eIK;
    private SFGUID eIL;
    private gcu eIM;
    private SFVector3 Position;
    private jei Rotation = new jei();

    public dwv() {
        this.ObjectDescriptionFilename = "gizmos\\gizmo_elevator_01.xml";
        this.ObjectType = 23;
    }

    @Override
    public void initialize() {
        if (this.eIy.contains("built_data")) {
            dkh.c(0, this.getClass().getSimpleName(), "initialize() : Name contains 'built_data' -> " + this.eIy);
            String string = this.eIy.substring(0, this.eIy.lastIndexOf("_"));
            string = kqo.qM(string);
            string = string.substring(0, string.lastIndexOf("_"));
            string = string.replace("built_data/", "");
            this.eIz = string + ".xml";
            if (!kqo.qG("xml/" + this.eIz)) {
                dkh.c(4, this.getClass().getSimpleName(), "initialize() : Elevator does not exist. Using default Elevator Mesh. Tried to find: xml/" + this.eIz);
                this.eIz = eIw;
            }
        } else {
            this.eIz = this.eIy;
        }
        super.initialize();
        if (this.eIA.isEmpty()) {
            this.m(new SFVector3(this.Position), new jei(this.Rotation));
            this.awM();
        } else {
            assert (this.eIA.size() == this.eIB.size());
            for (int i2 = 0; i2 < this.eIA.size(); ++i2) {
                SFVector3 sFVector3 = (SFVector3)this.eIA.get(i2);
                SFVector3 sFVector32 = (SFVector3)this.eIB.get(i2);
                this.m(sFVector3, new jei(sFVector32));
            }
        }
        this.awR();
        if (!this.eIA.isEmpty() && !hip.bqE()) {
            this.awN();
        }
        if (hip.iep) {
            dkh.c(0, this.getClass().getSimpleName(), "initialize() : WB Mode. Creating Elevator Linemesh");
            this.createLineMesh();
        }
    }

    private void awM() {
        if (this.eIA.isEmpty()) {
            SFVector3 sFVector3 = new SFVector3(this.Position);
            sFVector3.add(new SFVector3(0.0f, 4.0f, 0.0f));
            jei jei2 = new jei(this.Rotation);
            this.m(sFVector3, jei2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1035: {
                this.a((adv)sFMessageBase);
                break;
            }
            case 1036: {
                this.a((hwf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void pp(int n2) {
        assert (this.eIK != null);
        mad mad2 = (mad)this.MessageDelegator.ef(3338);
        mad2.i(this.GUID);
        mad2.Type = n2;
        mad2.Acceleration = this.eIG;
        mad2.edO = this.eIF;
        mad2.eFW = this.eIH;
        mad2.Looping = this.eIE;
        mad2.Active = true;
        mad2.c(this.eIK);
        Object[] objectArray = new SFVector3[this.eIC.size()];
        int n3 = 0;
        for (dzc dzc2 : this.eIC) {
            objectArray[n3] = dzc2.getPosition();
            ++n3;
        }
        mad2.lEE = objectArray;
        objectArray = new jei[this.eIC.size()];
        n3 = 0;
        for (dzc dzc2 : this.eIC) {
            objectArray[n3] = dzc2.getRotation();
            ++n3;
        }
        mad2.lEF = objectArray;
        this.MessageDelegator.a(mad2);
    }

    public void az(SFVector3 sFVector3) {
        this.eIA.add(sFVector3);
    }

    private void a(hwf hwf2) {
        if ((hwf2.byq() & 1) != 0) {
            this.m(hwf2.getPosition(), hwf2.getRotation());
        }
        if ((hwf2.byq() & 4) != 0) {
            this.gt(hwf2.bys());
        }
        if ((hwf2.byq() & 8) != 0) {
            this.eIE = hwf2.uo();
            this.pp(256);
        }
        if ((hwf2.byq() & 0x20) != 0) {
            this.eIF = hwf2.getSpeed();
            this.pp(32);
        }
        if ((hwf2.byq() & 0x10) != 0) {
            this.eIH = hwf2.byt();
            this.pp(128);
        }
    }

    private void gt(boolean bl2) {
    }

    private void a(adv adv2) {
        if ((adv2.uj() & 4) != 0) {
            this.fG(adv2.cC());
        }
        if ((adv2.uj() & 1) != 0) {
            this.c(adv2.cC(), adv2.getPosition());
        }
        if ((adv2.uj() & 2) != 0) {
            this.a(adv2.cC(), adv2.getRotation());
        }
    }

    private void c(SFGUID sFGUID, SFVector3 sFVector3) {
        if (hip.iep) {
            dzc dzc2 = (dzc)this.eID.get(sFGUID);
            if (dzc2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + sFGUID + " is null!");
                assert (false);
                return;
            }
            ArrayList arrayList = kvs.cgy();
            gmn gmn2 = new gmn();
            gmn2.wB(this.eIC.indexOf(dzc2));
            gmn2.af(sFVector3);
            arrayList.add(gmn2);
            this.a(8, null, arrayList, null);
            this.awO();
        }
    }

    private void a(SFGUID sFGUID, jei jei2) {
        if (hip.iep) {
            dzc dzc2 = (dzc)this.eID.get(sFGUID);
            if (dzc2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + sFGUID + " is null!");
                assert (false);
                return;
            }
            ArrayList arrayList = kvs.cgy();
            gmn gmn2 = new gmn();
            gmn2.wB(this.eIC.indexOf(dzc2));
            arrayList.add(gmn2);
            this.a(8, null, arrayList, null);
            this.awO();
        }
    }

    private void fG(SFGUID sFGUID) {
        if (this.eIC.size() <= 2) {
            dzc dzc2 = (dzc)this.eID.remove(sFGUID);
            dzc2.reset();
            dzc2.setGUID(this.MessageDelegator.DT());
            this.eID.remove(sFGUID);
            dzc dzc3 = new dzc();
            dzc3.fK(this.getGUID());
            dzc3.setGUID(this.MessageDelegator.DT());
            dzc3.setObjectDescriptionFilename(this.eIz);
            dzc3.setPosition(dzc2.getPosition());
            dzc3.setRotation(dzc2.getRotation());
            dzc3.setWorldbuilderSaveable(false);
            int n2 = this.eIC.indexOf(dzc2);
            assert (n2 >= 0);
            this.eIC.set(n2, dzc3);
            this.eID.put(dzc3.getGUID(), dzc3);
            if (hip.iep) {
                this.MessageDelegator.a(dzc3);
            }
            dkh.c(4, this.getClass().getSimpleName(), "removeElevatorPoint() : Tried to remove an Elevator point when there was only 2 left!");
            return;
        }
        dzc dzc4 = (dzc)this.eID.remove(sFGUID);
        if (dzc4 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "removeElevatorPoint() : Point Not found!!");
            assert (false);
            return;
        }
        if (!this.CleanedUp) {
            this.eIC.remove(dzc4);
            this.a(8, null, null, null);
            this.awO();
        }
    }

    private void createLineMesh() {
        if (this.eIJ != null) {
            this.removeLineMesh();
        }
        if (this.eIC.isEmpty()) {
            dkh.c(4, this.getClass().getSimpleName(), "createLineMesh() : No points! Not creating line.");
            return;
        }
        hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
        hnc2.mP(false);
        hnc2.ey(false);
        hnc2.b(false);
        hnc2.i(this.GUID);
        this.eIJ = this.MessageDelegator.DT();
        hnc2.c(this.eIJ);
        hnc2.setLineWidth(this.LineWidth + 1.0f);
        hnc2.setConstantSize(this.ConstantSize);
        hnc2.setGlobalColor(this.GlobalColor);
        hnc2.zQ(1);
        hnc2.setPosition(new SFVector3());
        hnc2.setRotation(new jei());
        hnc2.setTextureName(this.TextureName);
        hnc2.setHasTexture(this.HasTexture);
        hnc2.setTransformPoints(this.TransformPoints);
        assert (this.eIC != null);
        dkh.c(0, "SFSpecialEffectLineMeshAtom", "createLineMesh() This many points: " + this.eIC.size());
        SFVector3[] sFVector3Array = new SFVector3[this.eIC.size()];
        int n2 = 0;
        for (dzc dzc2 : this.eIC) {
            sFVector3Array[n2] = dzc2.getPosition();
            ++n2;
        }
        hnc2.g(sFVector3Array);
    }

    private void removeLineMesh() {
        if (this.eIJ == null) {
            return;
        }
        hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
        hnc2.mP(false);
        hnc2.ey(false);
        hnc2.b(false);
        hnc2.i(this.GUID);
        hnc2.c(this.eIJ);
        hnc2.zQ(256);
        this.eIJ = null;
    }

    private void a(int n2, List list, List list2, int[] nArray) {
        if (n2 == 0) {
            return;
        }
        if (this.eIJ == null) {
            return;
        }
        hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
        hnc2.mP(false);
        hnc2.ey(false);
        hnc2.b(false);
        hnc2.i(this.GUID);
        hnc2.c(this.eIJ);
        hnc2.setLineWidth(this.LineWidth);
        hnc2.setConstantSize(this.ConstantSize);
        hnc2.setGlobalColor(this.GlobalColor);
        hnc2.setPosition(this.Position);
        hnc2.setRotation(this.Rotation);
        hnc2.setTextureName(this.TextureName);
        hnc2.zQ(n2);
        if (list != null) {
            hnc2.g(list.toArray(new SFVector3[list.size()]));
        } else {
            hnc2.g(new SFVector3[0]);
        }
        if ((n2 & 8) != 0) {
            SFVector3[] sFVector3Array = new SFVector3[this.eIC.size()];
            int n3 = 0;
            for (dzc dzc2 : this.eIC) {
                sFVector3Array[n3] = dzc2.getPosition();
                ++n3;
            }
            hnc2.g(sFVector3Array);
        }
        n2 = 0;
        if (this.eIC.size() > 1) {
            if (this.eIK == null) {
                this.awN();
            } else {
                this.awO();
            }
        }
    }

    private void awN() {
        assert (this.eIK == null);
        mad mad2 = (mad)this.MessageDelegator.ef(3338);
        mad2.i(this.GUID);
        mad2.Type = 1;
        mad2.Acceleration = this.eIG;
        mad2.edO = this.eIF;
        mad2.eFW = this.eIH;
        mad2.V = false;
        mad2.Active = true;
        this.eIK = this.MessageDelegator.DT();
        mad2.c(this.eIK);
        Object[] objectArray = new SFVector3[this.eIC.size()];
        int n2 = 0;
        for (dzc dzc2 : this.eIC) {
            objectArray[n2] = dzc2.getPosition();
            ++n2;
        }
        mad2.lEE = objectArray;
        objectArray = new jei[this.eIC.size()];
        n2 = 0;
        for (dzc dzc2 : this.eIC) {
            objectArray[n2] = dzc2.getRotation();
            ++n2;
        }
        mad2.lEF = objectArray;
        this.MessageDelegator.a(mad2);
        this.awP();
    }

    private void awO() {
        if (this.eIK == null) {
            dkh.c(0, this.getClass().getSimpleName(), "updateElevatorController() : Controller is null!");
            return;
        }
        mad mad2 = (mad)this.MessageDelegator.ef(3338);
        mad2.i(this.GUID);
        mad2.Type = 24;
        mad2.c(this.eIK);
        Object[] objectArray = new SFVector3[this.eIC.size()];
        int n2 = 0;
        for (dzc dzc2 : this.eIC) {
            objectArray[n2] = dzc2.getPosition();
            ++n2;
        }
        mad2.lEE = objectArray;
        objectArray = new jei[this.eIC.size()];
        n2 = 0;
        for (dzc dzc2 : this.eIC) {
            objectArray[n2] = dzc2.getRotation();
            ++n2;
        }
        mad2.lEF = objectArray;
        this.MessageDelegator.a(mad2);
    }

    private void awP() {
        if (this.eIL == null || this.eIK == null) {
            dkh.c(4, this.getClass().getSimpleName(), "attachElevatorResourceToController() : ElevatorResourceGUID og ElevatorControllerGUID is null!");
            return;
        }
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.i(this.GUID);
        igp2.Cn(8);
        igp2.c(this.eIM.baX().getGUID());
        igp2.jV(this.eIK);
        this.MessageDelegator.a(igp2);
    }

    private void awQ() {
        if (this.eIL == null || this.eIK == null) {
            dkh.c(4, this.getClass().getSimpleName(), "attachElevatorResourceToController() : ElevatorResourceGUID og ElevatorControllerGUID is null!");
            return;
        }
        igp igp2 = (igp)this.MessageDelegator.ef(3329);
        igp2.i(this.GUID);
        igp2.Cn(16);
        if (this.eIM.bu() == null) {
            return;
        }
        igp2.c(this.eIM.bu().getGUID());
        igp2.jV(this.eIK);
        this.MessageDelegator.a(igp2);
    }

    public void m(SFVector3 sFVector3, jei jei2) {
        if (this.MessageDelegator == null) assert (false);
        dzc dzc2 = new dzc();
        dzc2.fK(this.getGUID());
        dzc2.setGUID(this.MessageDelegator.DT());
        dzc2.setObjectDescriptionFilename(this.eIz);
        dzc2.setPosition(sFVector3);
        dzc2.setRotation(jei2);
        dzc2.setWorldbuilderSaveable(false);
        if (hip.iep) {
            this.MessageDelegator.a(dzc2);
        }
        this.eIC.add(dzc2);
        this.eID.put(dzc2.getGUID(), dzc2);
        if (this.Initialized) {
            this.awO();
            this.a(8, null, null, null);
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    private void awR() {
        assert (this.eIL == null);
        this.eIL = this.MessageDelegator.DT();
        hdl hdl2 = new hdl(true);
        gcu gcu2 = hdl2.E(hsj.bvJ().getType("r_Gold"), false);
        hdl2.a(gcu2, this.eIL, this.eIL);
        ljh ljh2 = gcu2.baX();
        ljh2.setFileName(this.eIy);
        ljh2.setGUID(this.MessageDelegator.DT());
        ljh2.setPosition(new SFVector3(this.Position));
        ljh2.setRotation(new jei());
        ljh2.d(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
        um um2 = new um(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
        um2.setObjectType(22);
        um2.setFileName(this.eIy);
        um2.setGUID(ljh2.getGUID());
        um2.setPosition(new SFVector3(this.Position));
        um2.setRotation(new jei());
        gcu2.b(um2);
        this.MessageDelegator.a(gcu2);
        this.eIM = gcu2;
    }

    public hfg awS() {
        hfg hfg2 = new hfg();
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (dzc dzc2 : this.eIC) {
            arrayList.add(dzc2.getPosition());
        }
        for (dzc dzc2 : this.eIC) {
            arrayList2.add(dzc2.uX());
        }
        hfg2.eIC = arrayList;
        hfg2.hWx = arrayList2;
        hfg2.Looping = this.eIE;
        hfg2.Acceleration = this.eIG;
        hfg2.edO = this.eIF;
        hfg2.eFW = this.eIH;
        return hfg2;
    }

    public void a(hfg hfg2) {
        this.eIE = hfg2.Looping;
        this.eIG = hfg2.Acceleration;
        this.eIF = hfg2.edO;
        this.eIH = hfg2.eFW;
        this.eIA = hfg2.eIC;
        this.eIB = hfg2.hWx;
        assert (this.eIA != null);
        assert (!this.eIA.isEmpty());
        assert (this.eIB != null);
        assert (!this.eIB.isEmpty());
        this.Position = (SFVector3)this.eIA.get(0);
        this.Rotation = new jei((SFVector3)this.eIB.get(0));
    }

    private void awT() {
        this.MessageDelegator.bv(this.eIL);
        this.eIL = null;
    }

    @Override
    public void cleanUp() {
        dkh.c(0, this.getClass().getSimpleName(), "cleanUp() : !");
        super.cleanUp();
        this.awQ();
        this.removeLineMesh();
        this.awT();
        this.awU();
    }

    private void awU() {
        for (dzc dzc2 : this.eIC) {
            this.MessageDelegator.bv(dzc2.getGUID());
        }
    }

    public boolean awV() {
        return this.eII;
    }

    public void gu(boolean bl2) {
        this.eII = bl2;
    }

    public String awW() {
        return this.eIy;
    }

    public void hE(String string) {
        this.eIy = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public List getPoints() {
        return this.eIC;
    }

    public void setPoints(List list) {
        this.eIC = list;
    }
}

