// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class cjc
extends cgf
implements cgj {
    protected final SFMeshObjectConstants$MeshTypes pld;
    protected SFGUID ple = null;
    protected String FileName = null;
    protected SFVector3 Position = null;
    protected nir Rotation = null;
    protected float Scale = 1.0f;
    protected int ResourceType = 0;
    private boolean plf = false;
    private ckk plg = null;
    protected SFPhysicalObject cza = null;
    private List plh = null;
    private List pli = null;

    public cjc(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        assert (sFMeshObjectConstants$MeshTypes != null);
        this.pld = sFMeshObjectConstants$MeshTypes;
        this.ObjectType = 5;
    }

    public final SFMeshObjectConstants$MeshTypes gat() {
        return this.pld;
    }

    public final SFGUID gau() {
        return this.ple;
    }

    public final String getFileName() {
        return this.FileName;
    }

    public final void amr(String string) {
        this.ObjectDescriptionFilename = this.FileName = string;
    }

    public final SFVector3 gav() {
        if (this.Position == null) {
            return null;
        }
        return new SFVector3(this.Position);
    }

    public final SFVector3 gaw() {
        return this.Position;
    }

    public final void ado(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (!this.Initialized) {
            return;
        }
        if (this.isReadyToRun()) {
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.blu(this.GUID);
            miz2.ahm(this.ple);
            miz2.blac = 8;
            miz2.blad = this.Position.x;
            miz2.blae = this.Position.y;
            miz2.blaf = this.Position.z;
            miz2.bbm = this.Rotation.x;
            miz2.bbn = this.Rotation.y;
            miz2.bbo = this.Rotation.z;
            miz2.blag = this.Rotation.btms;
            this.MessageDelegator.aaa(miz2);
        } else {
            this.aaa(new ckr(1));
        }
    }

    public final void adp(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final nir gax() {
        if (this.Rotation == null) {
            return null;
        }
        return new nir(this.Rotation);
    }

    public final nir gay() {
        return this.Rotation;
    }

    public final void adq(SFVector3 sFVector3) {
        this.aag(new nir(sFVector3));
    }

    public final void aag(nir nir2) {
        this.Rotation = nir2;
        if (!this.Initialized) {
            return;
        }
        if (this.isReadyToRun()) {
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.blu(this.GUID);
            miz2.ahm(this.ple);
            miz2.blac = 32;
            miz2.bbm = this.Rotation.x;
            miz2.bbn = this.Rotation.y;
            miz2.bbo = this.Rotation.z;
            miz2.blag = this.Rotation.btms;
            this.MessageDelegator.aaa(miz2);
        } else {
            this.aaa(new ckr(2));
        }
    }

    public final void aah(nir nir2) {
        this.Rotation = nir2;
    }

    public final float gaz() {
        return this.Scale;
    }

    public final void ahv(float f) {
        this.Scale = f;
    }

    public final int gba() {
        return this.ResourceType;
    }

    public final void bea(int n) {
        this.ResourceType = n;
        if (!this.Initialized) {
            return;
        }
        if (this.isReadyToRun()) {
            this.gbn();
        }
        if (this.ano()) {
            heb heb2 = (heb)this.MessageDelegator.aap(12041, this.GUID, net.boyy);
            heb2.afnn = 2;
            heb2.ResourceType = this.ResourceType;
            this.MessageDelegator.abd(heb2);
        }
    }

    public final boolean gbb() {
        return this.plf;
    }

    public final void alz(boolean bl) {
        this.plf = bl;
    }

    public final SFPhysicalObject gbc() {
        return this.cza;
    }

    public final void aao(SFPhysicalObject sFPhysicalObject) {
        this.cza = sFPhysicalObject;
        if (this.cza != null) {
            this.ResourceType = this.cza.getResourceType();
            if (this.Initialized && this.isReadyToRun()) {
                this.gbn();
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.ple != null) {
            this.sendObjectRemoveRequest();
        }
    }

    public cjc gbd() {
        cjc cjc2 = cjx.aad(this.pld);
        this.aac(cjc2);
        return cjc2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.plh != null) {
            this.gbl();
        }
        if (this.pli != null && this.isReadyToRun()) {
            this.gbm();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gbf();
    }

    public abstract boolean gas();

    @Override
    public final boolean isReadyToRun() {
        return this.gas();
    }

    public abstract boolean ano();

    public final void adr(SFVector3 sFVector3) {
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blu(this.GUID);
        miz2.blac = 64;
        miz2.ahm(this.ple);
        nir nir2 = new nir(sFVector3);
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        this.MessageDelegator.aaa(miz2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
            case 1029: {
                this.aaa((gdf)sFMessageBase);
                break;
            }
            case 1034: {
                this.aaa((gdi)sFMessageBase);
                break;
            }
            case 1039: {
                this.aaa((gdb)sFMessageBase);
                break;
            }
            case 5635: {
                this.aab((gdv)sFMessageBase);
                break;
            }
            case 6917: {
                this.aaa((gqk)sFMessageBase);
                break;
            }
            case 6918: {
                this.aaa((gqh)sFMessageBase);
                break;
            }
            case 6919: {
                this.aaa((gqi)sFMessageBase);
                break;
            }
            case 11033: {
                gze gze2 = (gze)sFMessageBase;
                this.aaa(gze2.ajzz);
                break;
            }
            case 11079: {
                gzg gzg2 = (gzg)sFMessageBase;
                this.aaa(new asq[]{gzg2.lpm()});
                break;
            }
            case 5640: {
                if (this.cza != null) {
                    this.cza.receiveMessage(sFMessageBase);
                    break;
                }
                nhv.aav(5, "SFMeshObject", "receiveMessage() PhysicalObject is null for " + String.valueOf(this.GUID));
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 1) {
            mqd mqd2 = (mqd)sFResourceResponseBase;
            if (mqd2.kph() == 0) {
                this.ple = mqd2.bsf();
                this.gbi();
            } else {
                nhv.aav(5, "SFMeshObject", "receiveResourceResponse() Could not assemble object " + String.valueOf(this.GUID) + " FileName='" + this.FileName + "'");
                nhv.aav(5, "SFMeshObject", "receiveResourceResponse() ErrorString='" + mqd2.ezv() + "'");
                this.gbj();
                this.MessageDelegator.aoi(this.GUID);
            }
        } else if (sFResourceResponseBase.rnu() == 4) {
            mqe mqe2 = (mqe)sFResourceResponseBase;
            if (mqe2.kph() == 0) {
                this.ple = mqe2.bsf();
                this.Position = mqe2.getPosition();
                this.Rotation = mqe2.getRotation();
                this.gbi();
            } else {
                this.gbj();
                nhv.aav(5, "SFMeshObject", "receiveResourceResponse() COULD NOT SFResourceAssembleSpawnResponse ASSEMBLE OBJECT");
            }
        } else {
            super.receiveResourceResponse(sFResourceResponseBase);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1029: {
                this.aaa((mrw)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public final void gbe() {
        assert (this.ano());
        assert (this.gas());
        miy miy2 = (miy)this.MessageDelegator.aae(1040);
        miy2.afs = this.GUID;
        miy2.ajnu = true;
        miy2.eer = this.ple;
        this.MessageDelegator.aaa(miy2);
    }

    public final void aak(SFVector3 sFVector3, nir nir2) {
        this.Position = sFVector3;
        this.Rotation = nir2;
        if (this.Initialized && this.isReadyToRun()) {
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.blu(this.GUID);
            miz2.ahm(this.ple);
            miz2.blac = 8;
            miz2.blad = this.Position.x;
            miz2.blae = this.Position.y;
            miz2.blaf = this.Position.z;
            miz2.bbm = this.Rotation.x;
            miz2.bbn = this.Rotation.y;
            miz2.bbo = this.Rotation.z;
            miz2.blag = this.Rotation.btms;
            this.MessageDelegator.aaa(miz2);
        }
    }

    public final void bct(float f) {
        if (this.ple == null) {
            nhv.aav(5, "SFMeshObject", "setUniformScale() Object " + String.valueOf(this.GUID) + " is not assembled yet.");
            return;
        }
        this.Scale = f;
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.blu(this.GUID);
        mjb2.cqm(1);
        mjb2.ahm(this.ple);
        mjb2.setScale(f);
        this.MessageDelegator.aaa(mjb2);
    }

    public final void ama(boolean bl) {
        if (this.Initialized && this.isReadyToRun()) {
            mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
            mjb2.blu(this.GUID);
            mjb2.cqm(2);
            mjb2.ahm(this.ple);
            mjb2.setVisible(bl);
            this.MessageDelegator.aaa(mjb2);
        } else {
            nhv.aav(5, "SFMeshObject", "setVisibility() Object " + String.valueOf(this.GUID) + " is not assembled yet.");
        }
    }

    public final void amb(boolean bl) {
        if (this.Initialized && this.isReadyToRun()) {
            mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
            mkj2.blu(this.GUID);
            mkj2.drg(1);
            mkj2.ahm(this.ple);
            mkj2.afd(bl);
            this.MessageDelegator.aaa(mkj2);
        } else {
            nhv.aav(5, "SFMeshObject", "setIsCollider() Object " + String.valueOf(this.GUID) + " is not assembled yet.");
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ");
        stringBuilder.append(this.pld.name());
        if (this.GUID != null) {
            stringBuilder.append(" GUID=");
            stringBuilder.append(this.GUID);
        }
        if (this.GUID != null && this.ple != null && !SFGUID.equal(this.GUID, this.ple)) {
            stringBuilder.append(" EngineGUID=");
            stringBuilder.append(this.ple);
        }
        stringBuilder.append(" FileName='");
        stringBuilder.append(this.FileName);
        stringBuilder.append("' Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Rotation=");
        stringBuilder.append(this.Rotation);
        return stringBuilder.toString();
    }

    protected final void aav(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        assert (!this.isReadyToRun());
        if (this.plg == null) {
            this.plg = new ckk();
        }
        this.plg.aaw(sFMessageBase);
    }

    protected abstract void gbf();

    protected final void gbg() {
        assert (this.Initialized);
        assert (this.isReadyToRun());
        if (this.plg != null) {
            List list = this.plg.gez();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                this.receiveMessage((SFMessageBase)list.get(i));
            }
            this.plg = null;
        }
    }

    protected void gbh() {
    }

    protected void aac(cjc cjc2) {
        cjc2.amr(this.FileName);
        cjc2.ado(this.gav());
        cjc2.aag(this.gax());
        cjc2.bea(this.ResourceType);
    }

    public void gbi() {
        this.gbh();
        this.gbg();
    }

    protected final void unx() {
        if (this.ple == null) {
            return;
        }
        if (!SFResourceConstants.egh(this.ResourceType) && !qbt.ezq(this.ResourceType)) {
            return;
        }
        float f = qbt.ege(this.ResourceType);
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.blu(this.GUID);
        mjb2.cqm(1);
        mjb2.ahm(this.ple);
        mjb2.setScale(f);
        this.MessageDelegator.aaa(mjb2);
        nhv.aav(3, "SFMeshObject", "sendPetScaleRequest() Scaled pet " + String.valueOf(this.GUID) + " EngineGUID=" + String.valueOf(this.ple) + " to " + f);
    }

    protected final void uny() {
        if (this.ple == null) {
            return;
        }
        if (!SFResourceConstants.egh(this.ResourceType)) {
            return;
        }
        mkk mkk2 = (mkk)this.MessageDelegator.aae(3351);
        mkk2.blu(this.GUID);
        mkk2.ahm(this.ple);
        mkk2.blqr = 2;
        mkk2.blqs = 65536;
        this.MessageDelegator.aaa(mkk2);
        nhv.aav(3, "SFMeshObject", "sendPetGhostCollisionRequest() Pet " + String.valueOf(this.GUID) + " EngineGUID=" + String.valueOf(this.ple) + " reclassified TargetableNonCollider");
    }

    protected final void gbj() {
        this.plf = true;
    }

    protected void aaa(mrw mrw2) {
        if (!mrw2.bndi) {
            nhv.aav(5, "SFMeshObject", "handleObjectMoveToValidParkingPositionResponse() Parking failed for " + this.toString());
            return;
        }
        this.Position = mrw2.bndj;
        this.Rotation = mrw2.bndk;
        heb heb2 = (heb)this.MessageDelegator.aap(12041, this.GUID, net.boyy);
        heb2.afnn = 1;
        heb2.Position = this.Position;
        heb2.Rotation = this.Rotation;
        this.MessageDelegator.abd(heb2);
    }

    public final void gbk() {
        if (!this.ano()) {
            return;
        }
        heb heb2 = (heb)this.MessageDelegator.aap(12041, this.getGUID(), net.boyy);
        heb2.afnn = 1;
        heb2.Position = this.Position;
        heb2.Rotation = this.Rotation;
        this.MessageDelegator.abd(heb2);
    }

    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.amr(((asu)asq2).Value);
                break;
            }
            case 2: {
                this.ado(((asw)asq2).czi);
                break;
            }
            case 3: {
                this.aag(((ass)asq2).gnn);
                break;
            }
            case 4: {
                this.bea(((asn)asq2).Value);
                break;
            }
            default: {
                nhv.aav(5, "SFMeshObject", "handlePropertyUpdate() Invalid propertyupdate received: " + asq2.bzm());
                assert (false);
                return;
            }
        }
    }

    private void aaa(ckr ckr2) {
        if (this.pli == null) {
            this.pli = ner.dwb(2);
        }
        this.pli.add(ckr2);
    }

    private void gbl() {
        assert (this.plh != null);
        Iterator iterator = this.plh.iterator();
        block3: while (iterator.hasNext()) {
            SFMessageBase sFMessageBase = (SFMessageBase)iterator.next();
            switch (sFMessageBase.kor()) {
                case 5636: {
                    gdw gdw2 = (gdw)sFMessageBase;
                    assert ((gdw2.aiwq & 1) > 0);
                    if (this.cza == null) continue block3;
                    gdw2.nla = this.cza.getGUID();
                    this.MessageDelegator.abd(gdw2);
                    iterator.remove();
                    continue block3;
                }
            }
            nhv.aav(5, "SFMeshObject", "checkStoredMessages() Unhandled stored message provided: " + sFMessageBase.getClass().getName());
            iterator.remove();
        }
        if (this.plh.isEmpty()) {
            this.plh = null;
        }
    }

    private void gbm() {
        assert (this.pli != null);
        Iterator iterator = this.pli.iterator();
        while (iterator.hasNext()) {
            ckr ckr2 = (ckr)iterator.next();
            switch (ckr2.pti) {
                case 1: {
                    this.ado(this.Position);
                    break;
                }
                case 2: {
                    this.aag(this.Rotation);
                    break;
                }
                default: {
                    nhv.aav(5, "SFMeshObject", "checkUpdatedProperties() Unhandled updated property provided: " + String.valueOf(ckr2));
                }
            }
            iterator.remove();
        }
        if (this.pli.isEmpty()) {
            this.pli = null;
        }
    }

    private void aab(gdv gdv2) {
        gdw gdw2 = (gdw)this.MessageDelegator.aap(5636, this.GUID, gdv2.aej());
        this.MessageDelegator.aab(gdv2, gdw2);
        gdw2.aiwq = gdv2.lib();
        if ((gdv2.lib() & 1) > 0) {
            if (this.cza != null) {
                gdw2.nla = this.cza.getGUID();
            } else if (gdv2.aiwr && gdv2.lib() == 1) {
                if (this.plh == null) {
                    this.plh = ner.dwb(2);
                }
                this.plh.add(gdw2);
                return;
            }
        }
        if ((gdv2.lib() & 4) > 0) {
            gdw2.dhp = this.ple;
        }
        this.MessageDelegator.abd(gdw2);
    }

    private void aaa(gdb gdb2) {
        switch (gdb2.afva) {
            case 1: {
                if (gdb2.Position == null) {
                    nhv.aav(5, "SFMeshObject", "handleObjectMovementMessage() Position is null.");
                    return;
                }
                this.ado(gdb2.Position);
                break;
            }
            case 2: {
                if (gdb2.Rotation == null) {
                    nhv.aav(5, "SFMeshObject", "handleObjectMovementMessage() Rotation is null.");
                    return;
                }
                this.aag(gdb2.Rotation);
                break;
            }
            case 3: {
                if (gdb2.Position == null) {
                    nhv.aav(5, "SFMeshObject", "handleObjectMovementMessage() Position is null.");
                    return;
                }
                if (gdb2.Rotation == null) {
                    nhv.aav(5, "SFMeshObject", "handleObjectMovementMessage() Rotation is null.");
                    return;
                }
                this.aak(gdb2.Position, gdb2.Rotation);
                break;
            }
            case 4: {
                if (gdb2.Rotation == null) {
                    nhv.aav(5, "SFMeshObject", "handleObjectMovementMessage() Rotation is null.");
                    return;
                }
                this.Rotation.aco(new nir(gdb2.Rotation));
                this.aag(this.Rotation);
                break;
            }
            default: {
                nhv.aav(5, "SFMeshObject", "handleObjectMovementMessage() Invalid movementtype provided: " + gdb2.afva);
                return;
            }
        }
        if (gdb2.ipk > 0 && SFResourceConstants.bvf(this.ResourceType) && this instanceof cko) {
            if (SFAIConstants.jac) {
                return;
            }
            nip nip2 = new nip(gdb2.ipk, this.gav(), this.gax(), false);
            ((cko)((Object)this)).aaa(nip2);
        }
    }

    private void aaa(gde gde2) {
        gde gde3 = (gde)this.MessageDelegator.aap(1028, this.GUID, gde2.aej());
        this.MessageDelegator.aab(gde2, gde3);
        gde3.Position = this.gav();
        gde3.Rotation = this.gax();
        this.MessageDelegator.abd(gde3);
    }

    private void aaa(gdf gdf2) {
        switch (gdf2.lhs()) {
            case 2: {
                this.ama(gdf2.isVisible());
                break;
            }
            case 1: {
                this.bct(gdf2.getScale());
                break;
            }
            case 4: {
                this.amb(gdf2.lht());
                break;
            }
            case 3: {
                nhv.aav(5, "SFMeshObject", "handleObjectPropertyMessage() ReloadMesh is not supported!");
                break;
            }
            default: {
                nhv.aav(5, "SFMeshObject", "handleObjectPropertyMessage() Unhandled ObjectPropertyRequestType provided: " + gdf2.lhs());
                return;
            }
        }
    }

    private void aaa(asq[] asqArray) {
        if (asqArray == null) {
            nhv.aav(5, "SFMeshObject", "handlePropertyUpdates() PropertyUpdates array is null for object " + String.valueOf(this.GUID));
            return;
        }
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(asqArray[i]);
        }
    }

    private void aaa(gdi gdi2) {
        assert (this.Initialized);
        if (gdi2.aivc <= 0) {
            nhv.aav(5, "SFMeshObject", "handleResourceTypeModifyMessage() ModifyMessageType is invalid.");
            return;
        }
        if (gdi2.ResourceType <= 0) {
            nhv.aav(5, "SFMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        if (!SFGamelogicInfo.sby().dxh(gdi2.ResourceType)) {
            nhv.aav(5, "SFMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        this.bea(gdi2.ResourceType);
    }

    private void sendObjectRemoveRequest() {
        assert (this.Initialized);
        assert (this.ple != null);
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.afs = this.GUID;
        mjc2.aiuz = mjc.aiuy;
        mjc2.ahm(this.ple);
        this.MessageDelegator.aaa(mjc2);
    }

    private void gbn() {
        assert (this.Initialized);
        assert (this.isReadyToRun());
        assert (this.ple != null);
        if (this.isScheduledForRemoval()) {
            nhv.aav(5, "SFMeshObject", "sendObjectTypeModifyRequest() MeshObject is scheduled for removal.");
            return;
        }
        mjm mjm2 = (mjm)this.MessageDelegator.aae(1035);
        mjm2.blu(this.GUID);
        mjm2.ahm(this.ple);
        mjm2.dqt(1);
        mjm2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mjm2);
    }

    private void aaa(gqh gqh2) {
        assert (this.Initialized);
        if (gqh2.ajqa == null) {
            nhv.aav(5, "SFMeshObject", "handleShaderSetMaterialMessage() Materials array is null for object " + String.valueOf(this.GUID));
            return;
        }
        if (!this.isReadyToRun()) {
            this.aav(gqh2);
            return;
        }
        for (dyw dyw2 : gqh2.ajqa) {
            dyx dyx2 = dyw2.kex();
            this.aab(dyx2.grl(), dyx2.gra(), dyw2.grb()[0]);
        }
    }

    private void aaa(gqi gqi2) {
        assert (this.Initialized);
        if (!this.isReadyToRun()) {
            this.aav(gqi2);
            return;
        }
        if (gqi2.ajqb != null) {
            this.aaa(gqi2.gpt, gqi2.qnt, gqi2.ajqb);
        }
        if (gqi2.qnz == null) {
            return;
        }
        this.aaa(gqi2.gpt, gqi2.qnt, gqi2.qnz);
    }

    private void aaa(gqk gqk2) {
        assert (this.Initialized);
        if (gqk2.ajqc == null) {
            nhv.aav(5, "SFMeshObject", "handleShaderSetShaderMessage() Shaders array is null for object " + String.valueOf(this.GUID));
            return;
        }
        if (!this.isReadyToRun()) {
            this.aav(gqk2);
            return;
        }
        for (dyz dyz2 : gqk2.ajqc) {
            this.aaa(dyz2.grl(), dyz2.gtz(), dyz2.gty(), dyz2.gra());
            if (dyz2.grh() == null) continue;
            this.aaa(dyz2.grl(), dyz2.gra(), dyz2.grh());
        }
    }

    private void aaa(int n, int n2, dyy dyy2) {
        Object object;
        assert (this.isReadyToRun());
        assert (this.ple != null);
        assert (n >= 0);
        assert (n2 >= 0);
        assert (dyy2 != null);
        if (dyy2.key() != null) {
            object = dyy2.key();
            ((nmh)object).x = 1.0f - ((nmh)object).x;
            ((nmh)object).z = 1.0f - ((nmh)object).z;
            ((nmh)object).btms = 1.0f - ((nmh)object).btms;
        }
        object = (mnj)this.MessageDelegator.aae(3589);
        ((mfr)object).blu(this.GUID);
        ((mnq)object).ahm(this.ple);
        if (n < 0) {
            ((mnq)object).alc(0);
            ((mnj)object).dto(0);
            if (dyy2.key() != null) {
                ((mnj)object).dtn(((mnj)object).rkt() | 4);
                ((mnj)object).aaa(dyy2.key());
            }
            if (dyy2.kez() != null) {
                ((mnj)object).dtn(((mnj)object).rkt() | 1);
                ((mnj)object).aab(dyy2.kez());
            }
            if (dyy2.ghz() > 0.0f) {
                ((mnj)object).dtn(((mnj)object).rkt() | 2);
                ((mnj)object).abu(dyy2.ghz());
            }
        } else {
            ((mnq)object).alc(n);
            ((mnj)object).dto(n2);
            if (dyy2.key() != null) {
                ((mnj)object).dtn(((mnj)object).rkt() | 0x20);
                ((mnj)object).aaa(dyy2.key());
            }
            if (dyy2.kez() != null && !dyy2.kez().isAbsoluteZero()) {
                ((mnj)object).dtn(((mnj)object).rkt() | 8);
                ((mnj)object).aab(dyy2.kez());
            }
            if (dyy2.ghz() > 0.0f) {
                ((mnj)object).dtn(((mnj)object).rkt() | 0x10);
                ((mnj)object).abu(dyy2.ghz());
            }
        }
        this.MessageDelegator.aaa((mfr)object);
    }

    private void aaa(int n, int n2, String string) {
        assert (this.isReadyToRun());
        assert (this.ple != null);
        assert (n >= 0);
        mnj mnj2 = (mnj)this.MessageDelegator.aae(3589);
        mnj2.blu(this.GUID);
        mnj2.ahm(this.ple);
        mnj2.dtn(64);
        mnj2.alc(n);
        mnj2.dto(n2);
        if (string == null || string.equals("")) {
            mnj2.bmmd = new nmh();
            mnj2.bmme = new nmh();
            mnj2.bmmf = new nmh();
        } else {
            String[] stringArray = string.split(";");
            SFColorRGBA sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[0]);
            if (sFColorRGBA == null) {
                return;
            }
            mnj2.bmmd = sFColorRGBA.getVector4();
            try {
                mnj2.bmmg = Float.parseFloat(stringArray[1]);
            }
            catch (Exception exception) {
                return;
            }
            if (stringArray.length > 2) {
                sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[2]);
                if (sFColorRGBA == null) {
                    return;
                }
                mnj2.bmme = sFColorRGBA.getVector4();
                try {
                    mnj2.bmmh = Float.parseFloat(stringArray[3]);
                }
                catch (Exception exception) {
                    return;
                }
            } else {
                mnj2.bmme = new nmh();
                mnj2.bmmh = 0.0f;
            }
            if (stringArray.length > 4) {
                sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(stringArray[4]);
                if (sFColorRGBA == null) {
                    return;
                }
                mnj2.bmmf = sFColorRGBA.getVector4();
                try {
                    mnj2.bmmi = Float.parseFloat(stringArray[5]);
                }
                catch (Exception exception) {
                    return;
                }
            } else {
                mnj2.bmmf = new nmh();
                mnj2.bmmi = 0.0f;
            }
            if (stringArray.length > 6) {
                try {
                    mnj2.bmmj = Integer.parseInt(stringArray[6]);
                }
                catch (Exception exception) {
                    return;
                }
            }
        }
        this.MessageDelegator.aaa(mnj2);
    }

    private void aaa(int n, String string, boolean bl, int n2) {
        assert (this.isReadyToRun());
        assert (this.ple != null);
        assert (n >= 0);
        assert (string != null);
        assert (n2 >= 0);
        mnk mnk2 = (mnk)this.MessageDelegator.aae(3585);
        mnk2.blu(this.GUID);
        mnk2.ahm(this.ple);
        mnk2.alc(n);
        mnk2.setShaderName(string);
        if (bl) {
            mnk2.ctb(17);
            mnk2.ayk(true);
        } else {
            mnk2.ctb(18);
            mnk2.bgu(n2);
            mnk2.ayk(false);
        }
        this.MessageDelegator.aaa(mnk2);
    }

    private void aab(int n, int n2, String string) {
        assert (this.isReadyToRun());
        assert (this.ple != null);
        assert (n >= 0);
        assert (n2 >= 0);
        assert (string != null);
        mnl mnl2 = (mnl)this.MessageDelegator.aae(3588);
        mnl2.blu(this.GUID);
        mnl2.ahm(this.ple);
        mnl2.ctc(2);
        mnl2.alc(n);
        mnl2.ctd(n2);
        mnl2.awb(string);
        this.MessageDelegator.aaa(mnl2);
    }
}

