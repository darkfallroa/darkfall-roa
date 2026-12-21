// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker$ScatterStates;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFScatterToolWorker
extends cgf
implements cgj {
    private static final boolean ayk = false;
    public int ayl = 0;
    public int aym = 0;
    private static final float ayn = 5000.0f;
    private int ayo = 20;
    private List ayp = ner.rzj();
    private List ayq = ner.rzj();
    private Random ayr = new Random();
    private float Radius = 20.0f;
    private boolean ays = false;
    private Set ayt;
    private SFGUID ayu;
    private SFSphereShapeRepresentationObject ayv;
    private dwh ayw;
    private SFVector3 Position;
    private mrq ayx;
    private boolean ayy;
    private ArrayList ayz = ner.rzj();
    private SFScatterToolWorker$ScatterStates aza = SFScatterToolWorker$ScatterStates.IDLE;

    @Override
    public void initialize() {
        nhv.aav(0, this.getClass().getSimpleName(), "initialize(). GUID = " + String.valueOf(this.GUID));
        this.aio();
    }

    private void aio() {
        this.setObjectType(22);
        assert (this.Position != null);
        this.ayw = new dwh();
        this.ayw.setObjectType(22);
        this.ayw.setGUID(this.MessageDelegator.kbu());
        this.ayw.setPosition(this.Position);
        this.MessageDelegator.aaa(this.ayw);
        this.ayv = new SFSphereShapeRepresentationObject();
        this.ayv.setGUID(this.MessageDelegator.kbu());
        this.ayv.setPosition(this.Position);
        this.ayv.setObjectType(22);
        this.ayv.setRadius(this.ayw.getOuterRadius() - 1.0f);
        this.ayv.aab(new SFVector3());
        this.MessageDelegator.aaa(this.ayv);
    }

    public void aip() {
        this.aza = SFScatterToolWorker$ScatterStates.START;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.aza.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                if (this.ayu == null) {
                    nhv.aav(4, this.getClass().getSimpleName(), "doTick() HeightObjectGUID is null. Aborting.");
                    this.aza = SFScatterToolWorker$ScatterStates.IDLE;
                    return;
                }
                if (this.ayt == null && !this.ayy) {
                    this.aiv();
                }
                this.ayx = null;
                this.aiq();
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                this.aiw();
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                nhv.aav(0, this.getClass().getSimpleName(), "doTick() We are done!");
                this.ayq.clear();
                this.aza = SFScatterToolWorker$ScatterStates.IDLE;
            }
        }
    }

    private void aiq() {
        int n = this.ayo * 2;
        List list = this.acj(n);
        this.aao(list);
        this.ays = false;
        this.aza = SFScatterToolWorker$ScatterStates.SENDING_RAYS;
    }

    private void aao(List list) {
        SFVector3 sFVector3 = this.getPosition();
        for (SFVector3 sFVector32 : list) {
            sFVector32.add(sFVector3);
        }
        assert (this.ayu != null) : "HeightObjectGUID is null!";
        mht mht2 = (mht)this.MessageDelegator.aae(2820);
        mht2.cnf(mht.ahld);
        mht2.aaj(list.toArray(new SFVector3[list.size()]));
        mht2.ahm(this.ayu);
        mht2.blu(this.GUID);
        this.MessageDelegator.aaa(mht2);
    }

    private oju aaq(SFVector3 sFVector3) {
        oju oju2 = null;
        SFVector3 sFVector32 = this.getPosition();
        sFVector3.subtract(sFVector32);
        oju oju3 = this.aiu();
        if (oju3 == null) {
            return null;
        }
        oju2 = new oju(oju3);
        oju2.setPosition(new SFVector3(sFVector3));
        if (!this.aaa(oju2)) {
            return null;
        }
        float f = (float)oju2.tlw() * this.ayr.nextFloat();
        SFVector3 sFVector33 = new SFVector3(0.0f, f, 0.0f);
        oju2.setRotation(sFVector33);
        return oju2;
    }

    private boolean aaa(oju oju2) {
        boolean bl = true;
        int n = this.ayq.size();
        for (int i = 0; i < n; ++i) {
            oju oju3 = (oju)this.ayq.get(i);
            if (this.aaa(oju3.getPosition(), oju3.tly(), oju2.getPosition(), oju2.tly())) continue;
            bl = false;
            break;
        }
        return bl;
    }

    private List air() {
        ArrayList arrayList = ner.rzj();
        if (this.ayx == null) {
            return arrayList;
        }
        boolean[] blArray = this.ayx.roi();
        SFVector3[] sFVector3Array = this.ayx.roj();
        int[] nArray = this.ayx.rok();
        float[] fArray = this.ayx.rol();
        for (int i = 0; i < blArray.length; ++i) {
            if (!this.aaa(blArray[i], nArray[i], fArray[i], sFVector3Array[i])) continue;
            arrayList.add(sFVector3Array[i]);
        }
        return arrayList;
    }

    private boolean aaa(boolean bl, int n, float f, SFVector3 sFVector3) {
        if (!bl) {
            return false;
        }
        float f2 = sFVector3.y;
        if (f2 < this.ais() || f2 > this.ait()) {
            return false;
        }
        if (!this.aci(n)) {
            return false;
        }
        return !(f < -1.5707964f) && !(f > 1.5707964f);
    }

    private float ais() {
        return this.getPosition().y - this.Radius;
    }

    private float ait() {
        return this.getPosition().y + this.Radius;
    }

    private boolean aci(int n) {
        Set set2 = nsz.sws();
        if (this.ayt != null) {
            for (nsx nsx2 : this.ayt) {
                if (n < nsx2.swk() || n > nsx2.swk() + nsx2.swj() || !set2.contains(nsx2.swl())) continue;
                nsy nsy2 = nsz.ebb(nsx2.swl());
                if (nsy2 == null) {
                    assert (false);
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean aaa(SFVector3 sFVector3, float f, SFVector3 sFVector32, float f2) {
        Rectangle rectangle = new Rectangle((int)(sFVector32.x - f2), (int)(sFVector32.z - f2), (int)(2.0f * f2), (int)(2.0f * f2));
        Rectangle rectangle2 = new Rectangle((int)(sFVector3.x - f), (int)(sFVector3.z - f), (int)(2.0f * f), (int)(2.0f * f));
        return !rectangle.intersects(rectangle2);
    }

    private oju aiu() {
        oju oju2 = null;
        oju oju3 = null;
        int n = 0;
        int n2 = 100;
        int n3 = this.ayr.nextInt(1 + n2 - n) + n;
        int n4 = 0;
        int n5 = this.ayp.size();
        for (int i = 0; i < n5; ++i) {
            oju3 = (oju)this.ayp.get(i);
            if (n3 > (n4 += oju3.tma())) continue;
            oju2 = oju3;
            break;
        }
        if (oju2 == null && !this.ayp.isEmpty()) {
            oju2 = (oju)this.ayp.get(new Random().nextInt(this.ayp.size()));
            nhv.aav(0, "SFScatterTool", "getRandomObjectBasedOnWeighting() Erro with weightingTotals. Getting random object= " + oju2.tlx());
        }
        return oju2;
    }

    private void aiv() {
        this.ayy = true;
        if (this.ayu == null) {
            String string = "No HeightObject selected!";
            nhv.aav(5, this.getClass().getSimpleName(), "loadRegionMaterialInfo() " + string);
            return;
        }
        luv luv2 = new luv();
        luv2.qpf();
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(this.ayu);
        if (sFObject == null) {
            String string = "Could not get selected Height Object!";
            nhv.aav(5, this.getClass().getSimpleName(), "loadRegionMaterialInfo() " + string);
            return;
        }
        String string = sFObject.getObjectDescriptionFilename();
        int n = string.lastIndexOf("/");
        if (n == -1) {
            n = string.lastIndexOf("/");
        }
        if (n > 0) {
            string = string.substring(n + 1);
        }
        this.ayt = luv2.bio(string);
        if (this.ayt != null) {
            String string2 = "Tile info for [" + string + "] contains [" + this.ayt.size() + "] MaterialRanges";
            nhv.aav(3, this.getClass().getSimpleName(), "loadRegionMaterialInfo() " + string2);
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "loadRegionMaterialInfo() Could not parse Materials file for Tile [" + string + "]");
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4868: {
                this.aaa((mrq)sFResponseBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "receiveResponse() : Received unknown ResponseType = " + sFResponseBase.roa());
            }
        }
    }

    private void aaa(mrq mrq2) {
        if (mrq2.kph() != 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + mrq2.kph());
            return;
        }
        this.ayx = mrq2;
        this.aza = SFScatterToolWorker$ScatterStates.RECEIVED_RAY_RESPONSES;
    }

    private void aiw() {
        List list = this.air();
        if (list.isEmpty()) {
            this.aza = SFScatterToolWorker$ScatterStates.DONE;
            return;
        }
        while (!list.isEmpty()) {
            oju oju2 = this.aaq((SFVector3)list.remove(0));
            if (oju2 == null) continue;
            this.ayq.add(oju2);
        }
        if (this.ayq.isEmpty()) {
            nhv.aav(0, this.getClass().getSimpleName(), "createScatterObjects() No Objects scattered. Done here.");
            this.aza = SFScatterToolWorker$ScatterStates.DONE;
            return;
        }
        this.aix();
    }

    private List acj(int n) {
        if (this.Radius <= 0.0f) {
            String string = "Invalid Radius value = " + this.Radius;
            nhv.aav(5, this.getClass().getSimpleName(), "getRandomPositions() " + string);
            assert (false) : string;
            return null;
        }
        ArrayList arrayList = ner.dwb(n);
        for (int i = 0; i < n; ++i) {
            SFVector3 sFVector3 = SFVector3.generatePointOnXZDisc(this.Radius);
            sFVector3.y = 5000.0f;
            arrayList.add(sFVector3);
        }
        return arrayList;
    }

    private void aix() {
        this.aza = SFScatterToolWorker$ScatterStates.DONE;
        SFVector3 sFVector3 = this.getPosition();
        if (this.ayq.isEmpty()) {
            nhv.aav(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() No Objects to scatter");
            return;
        }
        if (sFVector3 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() BasePosition is null");
            return;
        }
        if (SFWorldbuilderGlobals.bvwm == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() No Selected Objectspace");
            this.aab("No ObjectSpace Selected. Please Select an ObjectSpace", true);
            return;
        }
        SFGUID sFGUID = SFWorldbuilderGlobals.bvwm;
        dxg dxg2 = ((dxg)this.MessageDelegator).kbs().beo(sFGUID);
        if (dxg2 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() Selected OS " + String.valueOf(sFGUID) + " was not found.");
            return;
        }
        if (dxg2.kca() != 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() Selected OS " + String.valueOf(sFGUID) + ", is wrong type! Add to NORMAL os type.");
            this.aab("Objectspace is wrong type. Please Select a NORMAL ObjectSpace", true);
            return;
        }
        oju oju2 = null;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.ayq.size(); ++i) {
            oju2 = (oju)this.ayq.get(i);
            if (oju2.tkl()) {
                nhv.aav(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() Animated Meshes not supported.");
                continue;
            }
            String string = oju2.tlx();
            SFVector3 sFVector32 = new SFVector3(oju2.getPosition());
            sFVector32.add(sFVector3);
            duw duw2 = new duw();
            duw2.setGUID(dxg2.kbu());
            duw2.setObjectDescriptionFilename(string);
            duw2.setPosition(sFVector32);
            duw2.setRotation(new nir(oju2.getRotation()));
            dxg2.aaa(duw2);
            arrayList.add(duw2.getGUID());
            nhv.aav(0, this.getClass().getSimpleName(), "addObjectsToObjectSpace() : RotY =" + oju2.getRotation().getY());
        }
        if (!arrayList.isEmpty()) {
            this.ayz.add(arrayList);
        }
    }

    public void aiy() {
        if (this.ayz.isEmpty()) {
            return;
        }
        List list = (List)this.ayz.remove(this.ayz.size() - 1);
        for (SFGUID sFGUID : list) {
            ((dxg)this.MessageDelegator).kbs().aoi(sFGUID);
        }
    }

    public void aaw(SFGUID sFGUID) {
        this.ayu = sFGUID;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (this.ayw != null) {
            this.ayw.setPosition(this.Position);
            this.ayw.updateObject();
        }
        if (this.ayv != null) {
            this.ayv.setPosition(this.Position);
            this.ayv.ati(true);
        }
    }

    public void setRadius(float f) {
        this.Radius = f;
        if (this.ayw != null) {
            this.ayw.setOuterRadius(this.Radius + 3.0f);
            this.ayw.updateObject();
        }
        if (this.ayv != null) {
            this.ayv.setRadius(this.Radius);
        }
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void cleanUp() {
        if (this.ayw != null) {
            this.MessageDelegator.aoi(this.ayw.getGUID());
            this.ayw = null;
        }
        if (this.ayv != null) {
            this.MessageDelegator.aoi(this.ayv.getGUID());
            this.ayv = null;
        }
    }

    public List aiz() {
        return this.ayp;
    }

    public void aap(List list) {
        this.ayp = list;
    }

    public int aja() {
        return this.ayo;
    }

    public void ack(int n) {
        this.ayo = n;
    }

    public float getRadius() {
        return this.Radius;
    }

    private void aab(String string, boolean bl) {
        nhv.aav(0, this.getClass().getSimpleName(), "sendStatusMessageToWorldbuilderDesktop() : " + string);
        hhc hhc2 = (hhc)this.MessageDelegator.aap(4098, this.GUID, net.bowf);
        hhc2.ayd(string);
        hhc2.ctw(0);
        hhc2.aye("ScatterTool");
        hhc2.bak(bl);
        this.MessageDelegator.abd(hhc2);
    }
}

