// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class bdf
extends esw
implements lct {
    protected final SFMeshObjectConstants$MeshTypes ckE;
    protected SFGUID ckF = null;
    protected String FileName = null;
    protected SFVector3 Position = null;
    protected jei Rotation = null;
    protected int ResourceType = 0;
    private boolean ckG = false;
    private exz ckH = null;
    protected gcu acg = null;
    private List ckI = null;
    private List ckJ = null;

    public bdf(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        assert (sFMeshObjectConstants$MeshTypes != null);
        this.ckE = sFMeshObjectConstants$MeshTypes;
        this.ObjectType = 5;
    }

    public final SFMeshObjectConstants$MeshTypes Jq() {
        return this.ckE;
    }

    public final SFGUID Jr() {
        return this.ckF;
    }

    public final String getFileName() {
        return this.FileName;
    }

    public final void setFileName(String string) {
        this.ObjectDescriptionFilename = this.FileName = string;
    }

    public final SFVector3 getPosition() {
        if (this.Position == null) {
            return null;
        }
        return new SFVector3(this.Position);
    }

    public final SFVector3 Js() {
        return this.Position;
    }

    public final void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (!this.Initialized) {
            return;
        }
        if (this.isReadyToRun()) {
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.i(this.GUID);
            bog2.c(this.ckF);
            bog2.cIB = 8;
            bog2.cIC = this.Position.x;
            bog2.cID = this.Position.y;
            bog2.cIE = this.Position.z;
            bog2.cym = this.Rotation.x;
            bog2.cyn = this.Rotation.y;
            bog2.cyo = this.Rotation.z;
            bog2.cIF = this.Rotation.jxk;
            this.MessageDelegator.a(bog2);
        } else {
            this.a(new dii(1));
        }
    }

    public final void Q(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final jei getRotation() {
        if (this.Rotation == null) {
            return null;
        }
        return new jei(this.Rotation);
    }

    public final jei Jt() {
        return this.Rotation;
    }

    public final void x(SFVector3 sFVector3) {
        this.setRotation(new jei(sFVector3));
    }

    public final void setRotation(jei jei2) {
        this.Rotation = jei2;
        if (!this.Initialized) {
            return;
        }
        if (this.isReadyToRun()) {
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.i(this.GUID);
            bog2.c(this.ckF);
            bog2.cIB = 32;
            bog2.cym = this.Rotation.x;
            bog2.cyn = this.Rotation.y;
            bog2.cyo = this.Rotation.z;
            bog2.cIF = this.Rotation.jxk;
            this.MessageDelegator.a(bog2);
        } else {
            this.a(new dii(2));
        }
    }

    public final void m(jei jei2) {
        this.Rotation = jei2;
    }

    public final int br() {
        return this.ResourceType;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
        if (!this.Initialized) {
            return;
        }
        if (this.isReadyToRun()) {
            this.JE();
        }
        if (this.isServerObject()) {
            aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.GUID, bvd.cVY);
            aqz2.RV = 2;
            aqz2.ResourceType = this.ResourceType;
            this.MessageDelegator.w(aqz2);
        }
    }

    public final boolean Ju() {
        return this.ckG;
    }

    public final void cj(boolean bl2) {
        this.ckG = bl2;
    }

    public final gcu Jv() {
        return this.acg;
    }

    public final void e(gcu gcu2) {
        this.acg = gcu2;
        if (this.acg != null) {
            this.ResourceType = this.acg.br();
            if (this.Initialized && this.isReadyToRun()) {
                this.JE();
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.ckF != null) {
            this.sendObjectRemoveRequest();
        }
    }

    public bdf Jw() {
        bdf bdf2 = jqf.a(this.ckE);
        this.a(bdf2);
        return bdf2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ckI != null) {
            this.JC();
        }
        if (this.ckJ != null && this.isReadyToRun()) {
            this.JD();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.nX();
    }

    public abstract boolean dY();

    @Override
    public final boolean isReadyToRun() {
        return this.dY();
    }

    public abstract boolean isServerObject();

    public final void R(SFVector3 sFVector3) {
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.i(this.GUID);
        bog2.cIB = 64;
        bog2.c(this.ckF);
        jei jei2 = new jei(sFVector3);
        bog2.cym = jei2.x;
        bog2.cyn = jei2.y;
        bog2.cyo = jei2.z;
        bog2.cIF = jei2.jxk;
        this.MessageDelegator.a(bog2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1028: {
                this.a((djh)sFMessageBase);
                break;
            }
            case 1029: {
                this.a((jjx)sFMessageBase);
                break;
            }
            case 1034: {
                this.a((dyv)sFMessageBase);
                break;
            }
            case 1039: {
                this.a((bmi)sFMessageBase);
                break;
            }
            case 5635: {
                this.a((ggn)sFMessageBase);
                break;
            }
            case 6917: {
                this.a((dyy)sFMessageBase);
                break;
            }
            case 6918: {
                this.a((dze)sFMessageBase);
                break;
            }
            case 6919: {
                this.a((jqh)sFMessageBase);
                break;
            }
            case 11033: {
                brv brv2 = (brv)sFMessageBase;
                this.b(brv2.Li);
                break;
            }
            case 11079: {
                jwu jwu2 = (jwu)sFMessageBase;
                this.b(new enm[]{jwu2.bVC()});
                break;
            }
            case 5640: {
                if (this.acg != null) {
                    this.acg.receiveMessage(sFMessageBase);
                    break;
                }
                dkh.c(5, "SFMeshObject", "receiveMessage() PhysicalObject is null for " + this.GUID);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 1) {
            exm exm2 = (exm)sFResourceResponseBase;
            if (exm2.getResult() == 0) {
                this.ckF = exm2.aj();
                this.Jz();
            } else {
                dkh.c(5, "SFMeshObject", "receiveResourceResponse() Could not assemble object " + this.GUID + " FileName='" + this.FileName + "'");
                dkh.c(5, "SFMeshObject", "receiveResourceResponse() ErrorString='" + exm2.getErrorString() + "'");
                this.JA();
                this.MessageDelegator.bv(this.GUID);
            }
        } else if (sFResourceResponseBase.aFn() == 4) {
            eyu eyu2 = (eyu)sFResourceResponseBase;
            if (eyu2.getResult() == 0) {
                this.ckF = eyu2.aj();
                this.Position = eyu2.getPosition();
                this.Rotation = eyu2.getRotation();
                this.Jz();
            } else {
                this.JA();
                dkh.c(5, "SFMeshObject", "receiveResourceResponse() COULD NOT SFResourceAssembleSpawnResponse ASSEMBLE OBJECT");
            }
        } else {
            super.receiveResourceResponse(sFResourceResponseBase);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1029: {
                this.a((avr)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public final void Jx() {
        assert (this.isServerObject());
        assert (this.dY());
        bym bym2 = (bym)this.MessageDelegator.ef(1040);
        bym2.ada = this.GUID;
        bym2.awP = true;
        bym2.bT = this.ckF;
        this.MessageDelegator.a(bym2);
    }

    public final void k(SFVector3 sFVector3, jei jei2) {
        this.Position = sFVector3;
        this.Rotation = jei2;
        if (this.Initialized && this.isReadyToRun()) {
            bog bog2 = (bog)this.MessageDelegator.ef(1025);
            bog2.i(this.GUID);
            bog2.c(this.ckF);
            bog2.cIB = 8;
            bog2.cIC = this.Position.x;
            bog2.cID = this.Position.y;
            bog2.cIE = this.Position.z;
            bog2.cym = this.Rotation.x;
            bog2.cyn = this.Rotation.y;
            bog2.cyo = this.Rotation.z;
            bog2.cIF = this.Rotation.jxk;
            this.MessageDelegator.a(bog2);
        }
    }

    public final void aK(boolean bl2) {
        if (this.Initialized && this.isReadyToRun()) {
            kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
            kwa2.i(this.GUID);
            kwa2.Fs(2);
            kwa2.c(this.ckF);
            kwa2.setVisible(bl2);
            this.MessageDelegator.a(kwa2);
        } else {
            dkh.c(5, "SFMeshObject", "setVisibility() Object " + this.GUID + " is not assembled yet.");
        }
    }

    public final void ck(boolean bl2) {
        if (this.Initialized && this.isReadyToRun()) {
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.i(this.GUID);
            igp2.Cn(1);
            igp2.c(this.ckF);
            igp2.setCollider(bl2);
            this.MessageDelegator.a(igp2);
        } else {
            dkh.c(5, "SFMeshObject", "setIsCollider() Object " + this.GUID + " is not assembled yet.");
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ");
        stringBuilder.append(this.ckE.name());
        if (this.GUID != null) {
            stringBuilder.append(" GUID=");
            stringBuilder.append(this.GUID);
        }
        if (this.GUID != null && this.ckF != null && !SFGUID.equal(this.GUID, this.ckF)) {
            stringBuilder.append(" EngineGUID=");
            stringBuilder.append(this.ckF);
        }
        stringBuilder.append(" FileName='");
        stringBuilder.append(this.FileName);
        stringBuilder.append("' Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Rotation=");
        stringBuilder.append(this.Rotation);
        return stringBuilder.toString();
    }

    protected final void p(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (!this.isReadyToRun());
        if (this.ckH == null) {
            this.ckH = new exz();
        }
        this.ckH.z(sFMessageBase);
    }

    protected abstract void nX();

    protected final void Jy() {
        assert (this.Initialized);
        assert (this.isReadyToRun());
        if (this.ckH != null) {
            List list = this.ckH.aKp();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                this.receiveMessage((SFMessageBase)list.get(i2));
            }
            this.ckH = null;
        }
    }

    protected void nY() {
    }

    protected void a(bdf bdf2) {
        bdf2.setFileName(this.FileName);
        bdf2.setPosition(this.getPosition());
        bdf2.setRotation(this.getRotation());
        bdf2.S(this.ResourceType);
    }

    protected void Jz() {
        this.nY();
        this.Jy();
    }

    protected final void JA() {
        this.ckG = true;
    }

    protected void a(avr avr2) {
        if (!avr2.blj) {
            dkh.c(5, "SFMeshObject", "handleObjectMoveToValidParkingPositionResponse() Parking failed for " + this.toString());
            return;
        }
        this.Position = avr2.blk;
        this.Rotation = avr2.bll;
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.GUID, bvd.cVY);
        aqz2.RV = 1;
        aqz2.Position = this.Position;
        aqz2.Rotation = this.Rotation;
        this.MessageDelegator.w(aqz2);
    }

    public final void JB() {
        if (!this.isServerObject()) {
            return;
        }
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.getGUID(), bvd.cVY);
        aqz2.RV = 1;
        aqz2.Position = this.Position;
        aqz2.Rotation = this.Rotation;
        this.MessageDelegator.w(aqz2);
    }

    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.setFileName(((cho)enm2).Value);
                break;
            }
            case 2: {
                this.setPosition(((gne)enm2).blw);
                break;
            }
            case 3: {
                this.setRotation(((bhw)enm2).ctt);
                break;
            }
            case 4: {
                this.S(((kyx)enm2).Value);
                break;
            }
            default: {
                dkh.c(5, "SFMeshObject", "handlePropertyUpdate() Invalid propertyupdate received: " + enm2.aFe());
                assert (false);
                return;
            }
        }
    }

    private void a(dii dii2) {
        if (this.ckJ == null) {
            this.ckJ = kvs.Il(2);
        }
        this.ckJ.add(dii2);
    }

    private void JC() {
        assert (this.ckI != null);
        Iterator iterator = this.ckI.iterator();
        block3: while (iterator.hasNext()) {
            SFMessageBase sFMessageBase = (SFMessageBase)iterator.next();
            switch (sFMessageBase.caC()) {
                case 5636: {
                    apm apm2 = (apm)sFMessageBase;
                    assert ((apm2.aNN & 1) > 0);
                    if (this.acg == null) continue block3;
                    apm2.aau = this.acg.getGUID();
                    this.MessageDelegator.w(apm2);
                    iterator.remove();
                    continue block3;
                }
            }
            dkh.c(5, "SFMeshObject", "checkStoredMessages() Unhandled stored message provided: " + sFMessageBase.getClass().getName());
            iterator.remove();
        }
        if (this.ckI.isEmpty()) {
            this.ckI = null;
        }
    }

    private void JD() {
        assert (this.ckJ != null);
        Iterator iterator = this.ckJ.iterator();
        while (iterator.hasNext()) {
            dii dii2 = (dii)iterator.next();
            switch (dii2.efk) {
                case 1: {
                    this.setPosition(this.Position);
                    break;
                }
                case 2: {
                    this.setRotation(this.Rotation);
                    break;
                }
                default: {
                    dkh.c(5, "SFMeshObject", "checkUpdatedProperties() Unhandled updated property provided: " + dii2);
                }
            }
            iterator.remove();
        }
        if (this.ckJ.isEmpty()) {
            this.ckJ = null;
        }
    }

    private void a(ggn ggn2) {
        apm apm2 = (apm)this.MessageDelegator.a(5636, this.GUID, ggn2.cC());
        this.MessageDelegator.a(ggn2, apm2);
        apm2.aNN = ggn2.bdS();
        if ((ggn2.bdS() & 1) > 0) {
            if (this.acg != null) {
                apm2.aau = this.acg.getGUID();
            } else if (ggn2.hkm && ggn2.bdS() == 1) {
                if (this.ckI == null) {
                    this.ckI = kvs.Il(2);
                }
                this.ckI.add(apm2);
                return;
            }
        }
        if ((ggn2.bdS() & 4) > 0) {
            apm2.aAX = this.ckF;
        }
        this.MessageDelegator.w(apm2);
    }

    private void a(bmi bmi2) {
        switch (bmi2.aDQ) {
            case 1: {
                if (bmi2.Position == null) {
                    dkh.c(5, "SFMeshObject", "handleObjectMovementMessage() Position is null.");
                    return;
                }
                this.setPosition(bmi2.Position);
                break;
            }
            case 2: {
                if (bmi2.Rotation == null) {
                    dkh.c(5, "SFMeshObject", "handleObjectMovementMessage() Rotation is null.");
                    return;
                }
                this.setRotation(bmi2.Rotation);
                break;
            }
            case 3: {
                if (bmi2.Position == null) {
                    dkh.c(5, "SFMeshObject", "handleObjectMovementMessage() Position is null.");
                    return;
                }
                if (bmi2.Rotation == null) {
                    dkh.c(5, "SFMeshObject", "handleObjectMovementMessage() Rotation is null.");
                    return;
                }
                this.k(bmi2.Position, bmi2.Rotation);
                break;
            }
            case 4: {
                if (bmi2.Rotation == null) {
                    dkh.c(5, "SFMeshObject", "handleObjectMovementMessage() Rotation is null.");
                    return;
                }
                this.Rotation.P(new jei(bmi2.Rotation));
                this.setRotation(this.Rotation);
                break;
            }
            default: {
                dkh.c(5, "SFMeshObject", "handleObjectMovementMessage() Invalid movementtype provided: " + bmi2.aDQ);
                return;
            }
        }
        if (bmi2.vS > 0 && lft.Ky(this.ResourceType) && this instanceof gte) {
            if (hpf.iuf) {
                return;
            }
            mq mq2 = new mq(bmi2.vS, this.getPosition(), this.getRotation(), false);
            ((gte)((Object)this)).d(mq2);
        }
    }

    private void a(djh djh2) {
        djh djh3 = (djh)this.MessageDelegator.a(1028, this.GUID, djh2.cC());
        this.MessageDelegator.a(djh2, djh3);
        djh3.Position = this.getPosition();
        djh3.Rotation = this.getRotation();
        this.MessageDelegator.w(djh3);
    }

    private void a(jjx jjx2) {
        switch (jjx2.bRR()) {
            case 2: {
                this.aK(jjx2.isVisible());
                break;
            }
            case 4: {
                this.ck(jjx2.isCollider());
                break;
            }
            case 3: {
                dkh.c(5, "SFMeshObject", "handleObjectPropertyMessage() ReloadMesh is not supported!");
                break;
            }
            default: {
                dkh.c(5, "SFMeshObject", "handleObjectPropertyMessage() Unhandled ObjectPropertyRequestType provided: " + jjx2.bRR());
                return;
            }
        }
    }

    private void b(enm[] enmArray) {
        if (enmArray == null) {
            dkh.c(5, "SFMeshObject", "handlePropertyUpdates() PropertyUpdates array is null for object " + this.GUID);
            return;
        }
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.b(enmArray[i2]);
        }
    }

    private void a(dyv dyv2) {
        assert (this.Initialized);
        if (dyv2.eKM <= 0) {
            dkh.c(5, "SFMeshObject", "handleResourceTypeModifyMessage() ModifyMessageType is invalid.");
            return;
        }
        if (dyv2.ResourceType <= 0) {
            dkh.c(5, "SFMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        if (!hsj.bvJ().contains(dyv2.ResourceType)) {
            dkh.c(5, "SFMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        this.S(dyv2.ResourceType);
    }

    private void sendObjectRemoveRequest() {
        assert (this.Initialized);
        assert (this.ckF != null);
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.ada = this.GUID;
        dyu2.aMl = dyu.aMk;
        dyu2.c(this.ckF);
        this.MessageDelegator.a(dyu2);
    }

    private void JE() {
        assert (this.Initialized);
        assert (this.isReadyToRun());
        assert (this.ckF != null);
        if (this.isScheduledForRemoval()) {
            dkh.c(5, "SFMeshObject", "sendObjectTypeModifyRequest() MeshObject is scheduled for removal.");
            return;
        }
        bft bft2 = (bft)this.MessageDelegator.ef(1035);
        bft2.i(this.GUID);
        bft2.c(this.ckF);
        bft2.hu(1);
        bft2.setObjectType(this.ResourceType);
        this.MessageDelegator.a(bft2);
    }

    private void a(dze dze2) {
        assert (this.Initialized);
        if (dze2.eLf == null) {
            dkh.c(5, "SFMeshObject", "handleShaderSetMaterialMessage() Materials array is null for object " + this.GUID);
            return;
        }
        if (!this.isReadyToRun()) {
            this.p(dze2);
            return;
        }
        for (cyw cyw2 : dze2.eLf) {
            dzu dzu2 = cyw2.amf();
            this.c(dzu2.wc(), dzu2.aQ(), cyw2.aR()[0]);
        }
    }

    private void a(jqh jqh2) {
        assert (this.Initialized);
        if (!this.isReadyToRun()) {
            this.p(jqh2);
            return;
        }
        this.a(jqh2.lh, jqh2.dh, jqh2.NK);
    }

    private void a(dyy dyy2) {
        assert (this.Initialized);
        if (dyy2.eKU == null) {
            dkh.c(5, "SFMeshObject", "handleShaderSetShaderMessage() Shaders array is null for object " + this.GUID);
            return;
        }
        if (!this.isReadyToRun()) {
            this.p(dyy2);
            return;
        }
        for (bqx bqx2 : dyy2.eKU) {
            this.a(bqx2.wc(), bqx2.kG(), bqx2.Vj(), bqx2.aQ());
            if (bqx2.nb() == null) continue;
            this.a(bqx2.wc(), bqx2.aQ(), bqx2.nb());
        }
    }

    private void a(int n2, int n3, aca aca2) {
        Object object;
        assert (this.isReadyToRun());
        assert (this.ckF != null);
        assert (n2 >= 0);
        assert (n3 >= 0);
        assert (aca2 != null);
        if (aca2.hI() != null) {
            object = aca2.hI();
            ((lkp)object).x = 1.0f - ((lkp)object).x;
            ((lkp)object).z = 1.0f - ((lkp)object).z;
            ((lkp)object).jxk = 1.0f - ((lkp)object).jxk;
        }
        object = (li)this.MessageDelegator.ef(3589);
        ((jad)object).i(this.GUID);
        ((cgd)object).c(this.ckF);
        if (n2 < 0) {
            ((cgd)object).dK(0);
            ((li)object).aL(0);
            if (aca2.hI() != null) {
                ((li)object).aK(((li)object).hG() | 4);
                ((li)object).a(aca2.hI());
            }
            if (aca2.hJ() != null) {
                ((li)object).aK(((li)object).hG() | 1);
                ((li)object).b(aca2.hJ());
            }
            if (aca2.getPower() > 0.0f) {
                ((li)object).aK(((li)object).hG() | 2);
                ((li)object).setPower(aca2.getPower());
            }
        } else {
            ((cgd)object).dK(n2);
            ((li)object).aL(n3);
            if (aca2.hI() != null) {
                ((li)object).aK(((li)object).hG() | 0x20);
                ((li)object).a(aca2.hI());
            }
            if (aca2.hJ() != null && !aca2.hJ().isAbsoluteZero()) {
                ((li)object).aK(((li)object).hG() | 8);
                ((li)object).b(aca2.hJ());
            }
            if (aca2.getPower() > 0.0f) {
                ((li)object).aK(((li)object).hG() | 0x10);
                ((li)object).setPower(aca2.getPower());
            }
        }
        this.MessageDelegator.a((jad)object);
    }

    private void a(int n2, String string, boolean bl2, int n3) {
        assert (this.isReadyToRun());
        assert (this.ckF != null);
        assert (n2 >= 0);
        assert (string != null);
        assert (n3 >= 0);
        iqj iqj2 = (iqj)this.MessageDelegator.ef(3585);
        iqj2.i(this.GUID);
        iqj2.c(this.ckF);
        iqj2.dK(n2);
        iqj2.setShaderName(string);
        if (bl2) {
            iqj2.dJ(17);
            iqj2.aZ(true);
        } else {
            iqj2.dJ(18);
            iqj2.p(n3);
            iqj2.aZ(false);
        }
        this.MessageDelegator.a(iqj2);
    }

    private void c(int n2, int n3, String string) {
        assert (this.isReadyToRun());
        assert (this.ckF != null);
        assert (n2 >= 0);
        assert (n3 >= 0);
        assert (string != null);
        inq inq2 = (inq)this.MessageDelegator.ef(3588);
        inq2.i(this.GUID);
        inq2.c(this.ckF);
        inq2.Dp(2);
        inq2.dK(n2);
        inq2.Dq(n3);
        inq2.nS(string);
        this.MessageDelegator.a(inq2);
    }
}

