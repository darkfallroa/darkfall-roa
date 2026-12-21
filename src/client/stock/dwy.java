// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dwy
extends duz {
    public static final String aacm = "prop/all/elevators/elevator_wood_01_platform.xml";
    private static final boolean aacn = false;
    private String aaco = "prop/all/elevators/elevator_wood_01_platform.xml";
    private String aacp = "prop/all/elevators/elevator_wood_01_platform.xml";
    private List aacq = ner.rzj();
    private List aacr = ner.rzj();
    private List aaam = ner.rzj();
    private Map iue = ner.rzk();
    private float LineWidth = 0.02f;
    private boolean ConstantSize = false;
    private SFColorRGBA GlobalColor = new SFColorRGBA(1.0f, 0.0f, 1.0f, 0.0f);
    private boolean TransformPoints = true;
    private String TextureName = "";
    private boolean HasTexture = false;
    private boolean aacs = false;
    private float aact = 4.0f;
    private float aacu = 1.0f;
    private float aacv = 4.0f;
    private boolean aacw = true;
    private SFGUID aacx;
    private SFGUID aacy;
    private SFGUID aacz;
    private SFPhysicalObject aada;
    private SFVector3 Position;
    private nir Rotation = new nir();

    public dwy() {
        this.ObjectDescriptionFilename = "gizmos\\gizmo_elevator_01.xml";
        this.ObjectType = 23;
    }

    @Override
    public void initialize() {
        if (this.aaco.contains("built_data")) {
            nhv.aav(0, this.getClass().getSimpleName(), "initialize() : Name contains 'built_data' -> " + this.aaco);
            String string = this.aaco.substring(0, this.aaco.lastIndexOf("_"));
            string = lqq.bfe(string);
            string = string.substring(0, string.lastIndexOf("_"));
            string = string.replace("built_data/", "");
            this.aacp = string + ".xml";
            if (!lqq.bey("xml/" + this.aacp)) {
                nhv.aav(4, this.getClass().getSimpleName(), "initialize() : Elevator does not exist. Using default Elevator Mesh. Tried to find: xml/" + this.aacp);
                this.aacp = aacm;
            }
        } else {
            this.aacp = this.aaco;
        }
        super.initialize();
        if (this.aacq.isEmpty()) {
            this.aax(new SFVector3(this.Position), new nir(this.Rotation));
            this.jzv();
        } else {
            assert (this.aacq.size() == this.aacr.size());
            for (int i = 0; i < this.aacq.size(); ++i) {
                SFVector3 sFVector3 = (SFVector3)this.aacq.get(i);
                SFVector3 sFVector32 = (SFVector3)this.aacr.get(i);
                this.aax(sFVector3, new nir(sFVector32));
            }
        }
        this.kaa();
        if (!this.aacq.isEmpty() && !SFDarkfallConfig.sam()) {
            this.jzw();
        }
        if (SFDarkfallConfig.bpli) {
            nhv.aav(0, this.getClass().getSimpleName(), "initialize() : WB Mode. Creating Elevator Linemesh");
            this.createLineMesh();
        }
    }

    private void jzv() {
        if (this.aacq.isEmpty()) {
            SFVector3 sFVector3 = new SFVector3(this.Position);
            sFVector3.add(new SFVector3(0.0f, 4.0f, 0.0f));
            nir nir2 = new nir(this.Rotation);
            this.aax(sFVector3, nir2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1035: {
                this.aaa((gdk)sFMessageBase);
                break;
            }
            case 1036: {
                this.aaa((gcv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void cfp(int n) {
        assert (this.aacy != null);
        mjx mjx2 = (mjx)this.MessageDelegator.aae(3338);
        mjx2.blu(this.GUID);
        mjx2.Type = n;
        mjx2.Acceleration = this.aacu;
        mjx2.puj = this.aact;
        mjx2.aaao = this.aacv;
        mjx2.Looping = this.aacs;
        mjx2.Active = true;
        mjx2.ahm(this.aacy);
        Object[] objectArray = new SFVector3[this.aaam.size()];
        int n2 = 0;
        for (dwz dwz2 : this.aaam) {
            objectArray[n2] = dwz2.getPosition();
            ++n2;
        }
        mjx2.blir = objectArray;
        objectArray = new nir[this.aaam.size()];
        n2 = 0;
        for (dwz dwz2 : this.aaam) {
            objectArray[n2] = dwz2.getRotation();
            ++n2;
        }
        mjx2.blis = objectArray;
        this.MessageDelegator.aaa(mjx2);
    }

    public void agr(SFVector3 sFVector3) {
        this.aacq.add(sFVector3);
    }

    private void aaa(gcv gcv2) {
        if ((gcv2.lhi() & 1) != 0) {
            this.aax(gcv2.getPosition(), gcv2.getRotation());
        }
        if ((gcv2.lhi() & 4) != 0) {
            this.aul(gcv2.lhk());
        }
        if ((gcv2.lhi() & 8) != 0) {
            this.aacs = gcv2.lhl();
            this.cfp(256);
        }
        if ((gcv2.lhi() & 0x20) != 0) {
            this.aact = gcv2.getSpeed();
            this.cfp(32);
        }
        if ((gcv2.lhi() & 0x10) != 0) {
            this.aacv = gcv2.lhm();
            this.cfp(128);
        }
    }

    private void aul(boolean bl) {
    }

    private void aaa(gdk gdk2) {
        if ((gdk2.lhy() & 4) != 0) {
            this.beb(gdk2.aej());
        }
        if ((gdk2.lhy() & 1) != 0) {
            this.aal(gdk2.aej(), gdk2.getPosition());
        }
        if ((gdk2.lhy() & 2) != 0) {
            this.aac(gdk2.aej(), gdk2.getRotation());
        }
    }

    private void aal(SFGUID sFGUID, SFVector3 sFVector3) {
        if (SFDarkfallConfig.bpli) {
            dwz dwz2 = (dwz)this.iue.get(sFGUID);
            if (dwz2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + String.valueOf(sFGUID) + " is null!");
                assert (false);
                return;
            }
            ArrayList arrayList = ner.rzj();
            nij nij2 = new nij();
            nij2.dxv(this.aaam.indexOf(dwz2));
            nij2.aka(sFVector3);
            arrayList.add(nij2);
            this.aaa(8, null, arrayList, null);
            this.jzx();
        }
    }

    private void aac(SFGUID sFGUID, nir nir2) {
        if (SFDarkfallConfig.bpli) {
            dwz dwz2 = (dwz)this.iue.get(sFGUID);
            if (dwz2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + String.valueOf(sFGUID) + " is null!");
                assert (false);
                return;
            }
            ArrayList arrayList = ner.rzj();
            nij nij2 = new nij();
            nij2.dxv(this.aaam.indexOf(dwz2));
            arrayList.add(nij2);
            this.aaa(8, null, arrayList, null);
            this.jzx();
        }
    }

    private void beb(SFGUID sFGUID) {
        if (this.aaam.size() <= 2) {
            dwz dwz2 = (dwz)this.iue.remove(sFGUID);
            dwz2.reset();
            dwz2.setGUID(this.MessageDelegator.kbu());
            this.iue.remove(sFGUID);
            dwz dwz3 = new dwz();
            dwz3.bec(this.getGUID());
            dwz3.setGUID(this.MessageDelegator.kbu());
            dwz3.setObjectDescriptionFilename(this.aacp);
            dwz3.setPosition(dwz2.getPosition());
            dwz3.setRotation(dwz2.getRotation());
            dwz3.setWorldbuilderSaveable(false);
            int n = this.aaam.indexOf(dwz2);
            assert (n >= 0);
            this.aaam.set(n, dwz3);
            this.iue.put(dwz3.getGUID(), dwz3);
            if (SFDarkfallConfig.bpli) {
                this.MessageDelegator.aaa(dwz3);
            }
            nhv.aav(4, this.getClass().getSimpleName(), "removeElevatorPoint() : Tried to remove an Elevator point when there was only 2 left!");
            return;
        }
        dwz dwz4 = (dwz)this.iue.remove(sFGUID);
        if (dwz4 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "removeElevatorPoint() : Point Not found!!");
            assert (false);
            return;
        }
        if (!this.CleanedUp) {
            this.aaam.remove(dwz4);
            this.aaa(8, null, null, null);
            this.jzx();
        }
    }

    private void createLineMesh() {
        if (this.aacx != null) {
            this.removeLineMesh();
        }
        if (this.aaam.isEmpty()) {
            nhv.aav(4, this.getClass().getSimpleName(), "createLineMesh() : No points! Not creating line.");
            return;
        }
        miw miw2 = (miw)this.MessageDelegator.aae(1031);
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.GUID);
        this.aacx = this.MessageDelegator.kbu();
        miw2.ahm(this.aacx);
        miw2.setLineWidth(this.LineWidth + 1.0f);
        miw2.setConstantSize(this.ConstantSize);
        miw2.setGlobalColor(this.GlobalColor);
        miw2.dqi(1);
        miw2.setPosition(new SFVector3());
        miw2.setRotation(new nir());
        miw2.setTextureName(this.TextureName);
        miw2.setHasTexture(this.HasTexture);
        miw2.setTransformPoints(this.TransformPoints);
        assert (this.aaam != null);
        nhv.aav(0, "SFSpecialEffectLineMeshAtom", "createLineMesh() This many points: " + this.aaam.size());
        SFVector3[] sFVector3Array = new SFVector3[this.aaam.size()];
        int n = 0;
        for (dwz dwz2 : this.aaam) {
            sFVector3Array[n] = dwz2.getPosition();
            ++n;
        }
        miw2.aak(sFVector3Array);
    }

    private void removeLineMesh() {
        if (this.aacx == null) {
            return;
        }
        miw miw2 = (miw)this.MessageDelegator.aae(1031);
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.GUID);
        miw2.ahm(this.aacx);
        miw2.dqi(256);
        this.aacx = null;
    }

    private void aaa(int n, List list, List list2, int[] nArray) {
        if (n == 0) {
            return;
        }
        if (this.aacx == null) {
            return;
        }
        miw miw2 = (miw)this.MessageDelegator.aae(1031);
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.GUID);
        miw2.ahm(this.aacx);
        miw2.setLineWidth(this.LineWidth);
        miw2.setConstantSize(this.ConstantSize);
        miw2.setGlobalColor(this.GlobalColor);
        miw2.setPosition(this.Position);
        miw2.setRotation(this.Rotation);
        miw2.setTextureName(this.TextureName);
        miw2.dqi(n);
        if (list != null) {
            miw2.aak(list.toArray(new SFVector3[list.size()]));
        } else {
            miw2.aak(new SFVector3[0]);
        }
        if ((n & 8) != 0) {
            SFVector3[] sFVector3Array = new SFVector3[this.aaam.size()];
            int n2 = 0;
            for (dwz dwz2 : this.aaam) {
                sFVector3Array[n2] = dwz2.getPosition();
                ++n2;
            }
            miw2.aak(sFVector3Array);
        }
        n = 0;
        if (this.aaam.size() > 1) {
            if (this.aacy == null) {
                this.jzw();
            } else {
                this.jzx();
            }
        }
    }

    private void jzw() {
        assert (this.aacy == null);
        mjx mjx2 = (mjx)this.MessageDelegator.aae(3338);
        mjx2.blu(this.GUID);
        mjx2.Type = 1;
        mjx2.Acceleration = this.aacu;
        mjx2.puj = this.aact;
        mjx2.aaao = this.aacv;
        mjx2.njs = false;
        mjx2.Active = true;
        this.aacy = this.MessageDelegator.kbu();
        mjx2.ahm(this.aacy);
        Object[] objectArray = new SFVector3[this.aaam.size()];
        int n = 0;
        for (dwz dwz2 : this.aaam) {
            objectArray[n] = dwz2.getPosition();
            ++n;
        }
        mjx2.blir = objectArray;
        objectArray = new nir[this.aaam.size()];
        n = 0;
        for (dwz dwz2 : this.aaam) {
            objectArray[n] = dwz2.getRotation();
            ++n;
        }
        mjx2.blis = objectArray;
        this.MessageDelegator.aaa(mjx2);
        this.jzy();
    }

    private void jzx() {
        if (this.aacy == null) {
            nhv.aav(0, this.getClass().getSimpleName(), "updateElevatorController() : Controller is null!");
            return;
        }
        mjx mjx2 = (mjx)this.MessageDelegator.aae(3338);
        mjx2.blu(this.GUID);
        mjx2.Type = 24;
        mjx2.ahm(this.aacy);
        Object[] objectArray = new SFVector3[this.aaam.size()];
        int n = 0;
        for (dwz dwz2 : this.aaam) {
            objectArray[n] = dwz2.getPosition();
            ++n;
        }
        mjx2.blir = objectArray;
        objectArray = new nir[this.aaam.size()];
        n = 0;
        for (dwz dwz2 : this.aaam) {
            objectArray[n] = dwz2.getRotation();
            ++n;
        }
        mjx2.blis = objectArray;
        this.MessageDelegator.aaa(mjx2);
    }

    private void jzy() {
        if (this.aacz == null || this.aacy == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "attachElevatorResourceToController() : ElevatorResourceGUID og ElevatorControllerGUID is null!");
            return;
        }
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.blu(this.GUID);
        mkj2.drg(8);
        mkj2.ahm(this.aada.gvw().getGUID());
        mkj2.bmh(this.aacy);
        this.MessageDelegator.aaa(mkj2);
    }

    private void jzz() {
        if (this.aacz == null || this.aacy == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "attachElevatorResourceToController() : ElevatorResourceGUID og ElevatorControllerGUID is null!");
            return;
        }
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.blu(this.GUID);
        mkj2.drg(16);
        if (this.aada.gdz() == null) {
            return;
        }
        mkj2.ahm(this.aada.gdz().getGUID());
        mkj2.bmh(this.aacy);
        this.MessageDelegator.aaa(mkj2);
    }

    public void aax(SFVector3 sFVector3, nir nir2) {
        if (this.MessageDelegator == null) assert (false);
        dwz dwz2 = new dwz();
        dwz2.bec(this.getGUID());
        dwz2.setGUID(this.MessageDelegator.kbu());
        dwz2.setObjectDescriptionFilename(this.aacp);
        dwz2.setPosition(sFVector3);
        dwz2.setRotation(nir2);
        dwz2.setWorldbuilderSaveable(false);
        if (SFDarkfallConfig.bpli) {
            this.MessageDelegator.aaa(dwz2);
        }
        this.aaam.add(dwz2);
        this.iue.put(dwz2.getGUID(), dwz2);
        if (this.Initialized) {
            this.jzx();
            this.aaa(8, null, null, null);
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

    private void kaa() {
        assert (this.aacz == null);
        this.aacz = this.MessageDelegator.kbu();
        dep dep2 = new dep(true);
        SFPhysicalObject sFPhysicalObject = dep2.aas(SFGamelogicInfo.sby().arm("r_Gold"), false);
        dep2.aaa(sFPhysicalObject, this.aacz, this.aacz);
        cqv cqv2 = sFPhysicalObject.gvw();
        cqv2.setFileName(this.aaco);
        cqv2.setGUID(this.MessageDelegator.kbu());
        cqv2.setPosition(new SFVector3(this.Position));
        cqv2.setRotation(new nir());
        cqv2.aae(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
        cjm cjm2 = new cjm(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
        cjm2.setObjectType(22);
        cjm2.amr(this.aaco);
        cjm2.setGUID(cqv2.getGUID());
        cjm2.ado(new SFVector3(this.Position));
        cjm2.aag(new nir());
        sFPhysicalObject.aae(cjm2);
        this.MessageDelegator.aaa(sFPhysicalObject);
        this.aada = sFPhysicalObject;
    }

    public dwm kab() {
        dwm dwm2 = new dwm();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (dwz dwz2 : this.aaam) {
            arrayList.add(dwz2.getPosition());
        }
        for (dwz dwz2 : this.aaam) {
            arrayList2.add(dwz2.cob());
        }
        dwm2.aaam = arrayList;
        dwm2.aaan = arrayList2;
        dwm2.Looping = this.aacs;
        dwm2.Acceleration = this.aacu;
        dwm2.puj = this.aact;
        dwm2.aaao = this.aacv;
        return dwm2;
    }

    public void aaa(dwm dwm2) {
        this.aacs = dwm2.Looping;
        this.aacu = dwm2.Acceleration;
        this.aact = dwm2.puj;
        this.aacv = dwm2.aaao;
        this.aacq = dwm2.aaam;
        this.aacr = dwm2.aaan;
        assert (this.aacq != null);
        assert (!this.aacq.isEmpty());
        assert (this.aacr != null);
        assert (!this.aacr.isEmpty());
        this.Position = (SFVector3)this.aacq.get(0);
        this.Rotation = new nir((SFVector3)this.aacr.get(0));
    }

    private void kac() {
        this.MessageDelegator.aoi(this.aacz);
        this.aacz = null;
    }

    @Override
    public void cleanUp() {
        nhv.aav(0, this.getClass().getSimpleName(), "cleanUp() : !");
        super.cleanUp();
        this.jzz();
        this.removeLineMesh();
        this.kac();
        this.kad();
    }

    private void kad() {
        for (dwz dwz2 : this.aaam) {
            this.MessageDelegator.aoi(dwz2.getGUID());
        }
    }

    public boolean kae() {
        return this.aacw;
    }

    public void aum(boolean bl) {
        this.aacw = bl;
    }

    public String kaf() {
        return this.aaco;
    }

    public void asq(String string) {
        this.aaco = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public List kag() {
        return this.aaam;
    }

    public void setPoints(List list) {
        this.aaam = list;
    }
}

