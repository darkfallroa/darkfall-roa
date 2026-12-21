// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker$ScatterStates;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class epl
extends esw
implements lct {
    private static final boolean bX = false;
    public int fuU = 0;
    public int fuV = 0;
    private static final float aMK = 5000.0f;
    private int fuW = 20;
    private List aMQ = kvs.cgy();
    private List aMR = kvs.cgy();
    private Random aMN = new Random();
    private float Radius = 20.0f;
    private boolean aMZ = false;
    private Set aMY;
    private SFGUID fuX;
    private jrm efh;
    private lyr fuY;
    private SFVector3 Position;
    private bwu fuZ;
    private boolean fva;
    private ArrayList fvb = kvs.cgy();
    private SFScatterToolWorker$ScatterStates fvc = SFScatterToolWorker$ScatterStates.IDLE;

    @Override
    public void initialize() {
        dkh.c(0, this.getClass().getSimpleName(), "initialize(). GUID = " + this.GUID);
        this.aFE();
    }

    private void aFE() {
        this.setObjectType(22);
        assert (this.Position != null);
        this.fuY = new lyr();
        this.fuY.setObjectType(22);
        this.fuY.setGUID(this.MessageDelegator.DT());
        this.fuY.setPosition(this.Position);
        this.MessageDelegator.a(this.fuY);
        this.efh = new jrm();
        this.efh.setGUID(this.MessageDelegator.DT());
        this.efh.setPosition(this.Position);
        this.efh.setObjectType(22);
        this.efh.setRadius(this.fuY.getOuterRadius() - 1.0f);
        this.efh.x(new SFVector3());
        this.MessageDelegator.a(this.efh);
    }

    public void aFF() {
        this.fvc = SFScatterToolWorker$ScatterStates.START;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.fvc) {
            case IDLE: {
                break;
            }
            case START: {
                if (this.fuX == null) {
                    dkh.c(4, this.getClass().getSimpleName(), "doTick() HeightObjectGUID is null. Aborting.");
                    this.fvc = SFScatterToolWorker$ScatterStates.IDLE;
                    return;
                }
                if (this.aMY == null && !this.fva) {
                    this.AJ();
                }
                this.fuZ = null;
                this.aFG();
                break;
            }
            case SENDING_RAYS: {
                break;
            }
            case RECEIVED_RAY_RESPONSES: {
                this.aFH();
                break;
            }
            case CREATING_SCATTEROBJECTS: {
                break;
            }
            case ADDING_TO_WORLD: {
                break;
            }
            case DONE: {
                dkh.c(0, this.getClass().getSimpleName(), "doTick() We are done!");
                this.aMR.clear();
                this.fvc = SFScatterToolWorker$ScatterStates.IDLE;
            }
        }
    }

    private void aFG() {
        int n2 = this.fuW * 2;
        List list = this.re(n2);
        this.ae(list);
        this.aMZ = false;
        this.fvc = SFScatterToolWorker$ScatterStates.SENDING_RAYS;
    }

    private void ae(List list) {
        SFVector3 sFVector3 = this.getPosition();
        for (SFVector3 sFVector32 : list) {
            sFVector32.add(sFVector3);
        }
        assert (this.fuX != null) : "HeightObjectGUID is null!";
        dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
        dkg2.ob(dkg.ets);
        dkg2.d(list.toArray(new SFVector3[list.size()]));
        dkg2.c(this.fuX);
        dkg2.i(this.GUID);
        this.MessageDelegator.a(dkg2);
    }

    private cpp aQ(SFVector3 sFVector3) {
        cpp cpp2 = null;
        SFVector3 sFVector32 = this.getPosition();
        sFVector3.subtract(sFVector32);
        cpp cpp3 = this.AN();
        if (cpp3 == null) {
            return null;
        }
        cpp2 = new cpp(cpp3);
        cpp2.setPosition(new SFVector3(sFVector3));
        if (!this.a(cpp2)) {
            return null;
        }
        float f2 = (float)cpp2.aiC() * this.aMN.nextFloat();
        SFVector3 sFVector33 = new SFVector3(0.0f, f2, 0.0f);
        cpp2.setRotation(sFVector33);
        return cpp2;
    }

    private boolean a(cpp cpp2) {
        boolean bl2 = true;
        int n2 = this.aMR.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cpp cpp3 = (cpp)this.aMR.get(i2);
            if (this.a(cpp3.getPosition(), cpp3.aiE(), cpp2.getPosition(), cpp2.aiE())) continue;
            bl2 = false;
            break;
        }
        return bl2;
    }

    private List AM() {
        ArrayList arrayList = kvs.cgy();
        if (this.fuZ == null) {
            return arrayList;
        }
        boolean[] blArray = this.fuZ.Yl();
        SFVector3[] sFVector3Array = this.fuZ.Ym();
        int[] nArray = this.fuZ.Yn();
        float[] fArray = this.fuZ.Yo();
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            if (!this.a(blArray[i2], nArray[i2], fArray[i2], sFVector3Array[i2])) continue;
            arrayList.add(sFVector3Array[i2]);
        }
        return arrayList;
    }

    private boolean a(boolean bl2, int n2, float f2, SFVector3 sFVector3) {
        if (!bl2) {
            return false;
        }
        float f3 = sFVector3.y;
        if (f3 < this.AK() || f3 > this.AL()) {
            return false;
        }
        if (!this.eF(n2)) {
            return false;
        }
        return !(f2 < -1.5707964f) && !(f2 > 1.5707964f);
    }

    private float AK() {
        return this.getPosition().y - this.Radius;
    }

    private float AL() {
        return this.getPosition().y + this.Radius;
    }

    private boolean eF(int n2) {
        Set set = jiq.bQv();
        if (this.aMY != null) {
            for (fft fft2 : this.aMY) {
                if (n2 < fft2.aOs() || n2 > fft2.aOs() + fft2.aOr() || !set.contains(fft2.aOt())) continue;
                apd apd2 = jiq.Fj(fft2.aOt());
                if (apd2 == null) {
                    assert (false);
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    private boolean a(SFVector3 sFVector3, float f2, SFVector3 sFVector32, float f3) {
        Rectangle rectangle = new Rectangle((int)(sFVector32.x - f3), (int)(sFVector32.z - f3), (int)(2.0f * f3), (int)(2.0f * f3));
        Rectangle rectangle2 = new Rectangle((int)(sFVector3.x - f2), (int)(sFVector3.z - f2), (int)(2.0f * f2), (int)(2.0f * f2));
        return !rectangle.intersects(rectangle2);
    }

    private cpp AN() {
        cpp cpp2 = null;
        cpp cpp3 = null;
        int n2 = 0;
        int n3 = 100;
        int n4 = this.aMN.nextInt(1 + n3 - n2) + n2;
        int n5 = 0;
        int n6 = this.aMQ.size();
        for (int i2 = 0; i2 < n6; ++i2) {
            cpp3 = (cpp)this.aMQ.get(i2);
            if (n4 > (n5 += cpp3.aiG())) continue;
            cpp2 = cpp3;
            break;
        }
        if (cpp2 == null && !this.aMQ.isEmpty()) {
            cpp2 = (cpp)this.aMQ.get(new Random().nextInt(this.aMQ.size()));
            dkh.c(0, "SFScatterTool", "getRandomObjectBasedOnWeighting() Erro with weightingTotals. Getting random object= " + cpp2.aiD());
        }
        return cpp2;
    }

    private void AJ() {
        this.fva = true;
        if (this.fuX == null) {
            String string = "No HeightObject selected!";
            dkh.c(5, this.getClass().getSimpleName(), "loadRegionMaterialInfo() " + string);
            return;
        }
        on on2 = new on();
        on2.lu();
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(this.fuX);
        if (kof2 == null) {
            String string = "Could not get selected Height Object!";
            dkh.c(5, this.getClass().getSimpleName(), "loadRegionMaterialInfo() " + string);
            return;
        }
        String string = kof2.getObjectDescriptionFilename();
        int n2 = string.lastIndexOf("/");
        if (n2 == -1) {
            n2 = string.lastIndexOf("/");
        }
        if (n2 > 0) {
            string = string.substring(n2 + 1);
        }
        this.aMY = on2.au(string);
        if (this.aMY != null) {
            String string2 = "Tile info for [" + string + "] contains [" + this.aMY.size() + "] MaterialRanges";
            dkh.c(3, this.getClass().getSimpleName(), "loadRegionMaterialInfo() " + string2);
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "loadRegionMaterialInfo() Could not parse Materials file for Tile [" + string + "]");
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4868: {
                this.a((bwu)sFResponseBase);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "receiveResponse() : Received unknown ResponseType = " + sFResponseBase.azW());
            }
        }
    }

    private void a(bwu bwu2) {
        if (bwu2.getResult() != 0) {
            dkh.c(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + bwu2.getResult());
            return;
        }
        this.fuZ = bwu2;
        this.fvc = SFScatterToolWorker$ScatterStates.RECEIVED_RAY_RESPONSES;
    }

    private void aFH() {
        List list = this.AM();
        if (list.isEmpty()) {
            this.fvc = SFScatterToolWorker$ScatterStates.DONE;
            return;
        }
        while (!list.isEmpty()) {
            cpp cpp2 = this.aQ((SFVector3)list.remove(0));
            if (cpp2 == null) continue;
            this.aMR.add(cpp2);
        }
        if (this.aMR.isEmpty()) {
            dkh.c(0, this.getClass().getSimpleName(), "createScatterObjects() No Objects scattered. Done here.");
            this.fvc = SFScatterToolWorker$ScatterStates.DONE;
            return;
        }
        this.AP();
    }

    private List re(int n2) {
        if (this.Radius <= 0.0f) {
            String string = "Invalid Radius value = " + this.Radius;
            dkh.c(5, this.getClass().getSimpleName(), "getRandomPositions() " + string);
            assert (false) : string;
            return null;
        }
        ArrayList arrayList = kvs.Il(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            SFVector3 sFVector3 = SFVector3.generatePointOnXZDisc(this.Radius);
            sFVector3.y = 5000.0f;
            arrayList.add(sFVector3);
        }
        return arrayList;
    }

    private void AP() {
        this.fvc = SFScatterToolWorker$ScatterStates.DONE;
        SFVector3 sFVector3 = this.getPosition();
        if (this.aMR.isEmpty()) {
            dkh.c(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() No Objects to scatter");
            return;
        }
        if (sFVector3 == null) {
            dkh.c(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() BasePosition is null");
            return;
        }
        if (act.ags == null) {
            dkh.c(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() No Selected Objectspace");
            this.g("No ObjectSpace Selected. Please Select an ObjectSpace", true);
            return;
        }
        SFGUID sFGUID = act.ags;
        guv guv2 = ((guv)this.MessageDelegator).bkz().bu(sFGUID);
        if (guv2 == null) {
            dkh.c(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() Selected OS " + sFGUID + " was not found.");
            return;
        }
        if (guv2.bkB() != 0) {
            dkh.c(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() Selected OS " + sFGUID + ", is wrong type! Add to NORMAL os type.");
            this.g("Objectspace is wrong type. Please Select a NORMAL ObjectSpace", true);
            return;
        }
        cpp cpp2 = null;
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < this.aMR.size(); ++i2) {
            cpp2 = (cpp)this.aMR.get(i2);
            if (cpp2.aiI()) {
                dkh.c(4, this.getClass().getSimpleName(), "addObjectsToObjectSpace() Animated Meshes not supported.");
                continue;
            }
            String string = cpp2.aiD();
            SFVector3 sFVector32 = new SFVector3(cpp2.getPosition());
            sFVector32.add(sFVector3);
            izh izh2 = new izh();
            izh2.setGUID(guv2.DT());
            izh2.setObjectDescriptionFilename(string);
            izh2.setPosition(sFVector32);
            izh2.setRotation(new jei(cpp2.getRotation()));
            guv2.a(izh2);
            arrayList.add(izh2.getGUID());
            dkh.c(0, this.getClass().getSimpleName(), "addObjectsToObjectSpace() : RotY =" + cpp2.getRotation().getY());
        }
        if (!arrayList.isEmpty()) {
            this.fvb.add(arrayList);
        }
    }

    public void aFI() {
        if (this.fvb.isEmpty()) {
            return;
        }
        List list = (List)this.fvb.remove(this.fvb.size() - 1);
        for (SFGUID sFGUID : list) {
            ((guv)this.MessageDelegator).bkz().bv(sFGUID);
        }
    }

    public void gl(SFGUID sFGUID) {
        this.fuX = sFGUID;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (this.fuY != null) {
            this.fuY.setPosition(this.Position);
            this.fuY.updateObject();
        }
        if (this.efh != null) {
            this.efh.setPosition(this.Position);
            this.efh.mM(true);
        }
    }

    public void setRadius(float f2) {
        this.Radius = f2;
        if (this.fuY != null) {
            this.fuY.setOuterRadius(this.Radius + 3.0f);
            this.fuY.updateObject();
        }
        if (this.efh != null) {
            this.efh.setRadius(this.Radius);
        }
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void cleanUp() {
        if (this.fuY != null) {
            this.MessageDelegator.bv(this.fuY.getGUID());
            this.fuY = null;
        }
        if (this.efh != null) {
            this.MessageDelegator.bv(this.efh.getGUID());
            this.efh = null;
        }
    }

    public List aFJ() {
        return this.aMQ;
    }

    public void af(List list) {
        this.aMQ = list;
    }

    public int aFK() {
        return this.fuW;
    }

    public void rf(int n2) {
        this.fuW = n2;
    }

    public float getRadius() {
        return this.Radius;
    }

    private void g(String string, boolean bl2) {
        dkh.c(0, this.getClass().getSimpleName(), "sendStatusMessageToWorldbuilderDesktop() : " + string);
        bim bim2 = (bim)this.MessageDelegator.a(4098, this.GUID, bvd.cUO);
        bim2.dQ(string);
        bim2.setMessageType(0);
        bim2.dR("ScatterTool");
        bim2.cL(bl2);
        this.MessageDelegator.w(bim2);
    }
}

