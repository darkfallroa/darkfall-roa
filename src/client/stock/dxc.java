// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFEngineRelation;
import spenefett.gamelogic.framework.objectspace.SFEngineRelation$States;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dxc
extends cgf
implements cgj {
    private Map aafd = ner.rzk();
    private Map aafe = ner.rzk();
    private Map aaff = ner.rzk();
    private Map cqmz = ner.rzk();
    private Map cqna = ner.rzk();
    private SFObjectSpaceManager aic = null;

    public void aaa(SFEngineRelation sFEngineRelation) {
        assert (sFEngineRelation != null);
        assert (sFEngineRelation.RelationType > 0);
        assert (sFEngineRelation.GUID != null);
        assert (sFEngineRelation.aok != null);
        assert (sFEngineRelation.ssa != null);
        switch (sFEngineRelation.RelationType) {
            case 1281: {
                dxr dxr2 = (dxr)sFEngineRelation;
                assert (dxr2.gpt >= 0);
                assert (dxr2.bgz != null);
                assert (dxr2.gpu != null);
                assert (dxr2.gpv != null);
                if (this.aac(sFEngineRelation)) {
                    nhv.aav(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.bxs(sFEngineRelation.GUID);
                this.aafd.put(sFEngineRelation.GUID, sFEngineRelation);
                break;
            }
            case 1282: {
                dxs dxs2 = (dxs)sFEngineRelation;
                assert (dxs2.gsu > 0);
                assert (dxs2.DeltaPos != null);
                assert (dxs2.DeltaRot != null);
                if (this.aac(sFEngineRelation)) {
                    nhv.aav(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.bxs(sFEngineRelation.GUID);
                this.aafd.put(sFEngineRelation.GUID, sFEngineRelation);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "createEngineRelation() Unhandled RelationType: " + sFEngineRelation.RelationType);
                assert (false);
                return;
            }
        }
    }

    public void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, asq[] asqArray) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (asqArray != null);
        switch (n) {
            case 1281: {
                dxr dxr2 = new dxr();
                dxr2.RelationType = n;
                dxr2.GUID = this.beg(sFGUID);
                dxr2.aok = this.beg(sFGUID2);
                dxr2.ssa = this.beg(sFGUID3);
                int n2 = asqArray.length;
                block20: for (int i = 0; i < n2; ++i) {
                    switch (asqArray[i].dhv) {
                        case 3: {
                            dxr2.gqp = ((asf)asqArray[i]).cxf;
                            continue block20;
                        }
                        case 4: {
                            dxr2.gpt = ((asn)asqArray[i]).Value;
                            continue block20;
                        }
                        case 5: {
                            dxr2.bgz = ((asu)asqArray[i]).Value;
                            continue block20;
                        }
                        case 6: {
                            dxr2.gpu = ((asw)asqArray[i]).czi;
                            continue block20;
                        }
                        case 7: {
                            dxr2.gpv = ((asw)asqArray[i]).czi;
                            continue block20;
                        }
                        case 8: {
                            dxr2.gpw = ((asf)asqArray[i]).cxf;
                        }
                    }
                }
                assert (dxr2.gpt >= 0);
                assert (dxr2.bgz != null);
                assert (dxr2.gpu != null);
                assert (dxr2.gpv != null);
                if (this.aac(dxr2)) {
                    nhv.aav(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.bxs(dxr2.GUID);
                this.aafd.put(dxr2.GUID, dxr2);
                break;
            }
            case 1282: {
                dxs dxs2 = new dxs();
                dxs2.RelationType = n;
                dxs2.GUID = this.beg(sFGUID);
                dxs2.aok = this.beg(sFGUID2);
                dxs2.ssa = this.beg(sFGUID3);
                int n3 = asqArray.length;
                block21: for (int i = 0; i < n3; ++i) {
                    switch (asqArray[i].dhv) {
                        case 3: {
                            dxs2.gqp = ((asf)asqArray[i]).cxf;
                            continue block21;
                        }
                        case 4: {
                            dxs2.gsu = ((asn)asqArray[i]).Value;
                            continue block21;
                        }
                        case 5: {
                            dxs2.gsv = ((asn)asqArray[i]).Value;
                            continue block21;
                        }
                        case 6: {
                            dxs2.gsw = ((asf)asqArray[i]).cxf;
                            continue block21;
                        }
                        case 7: {
                            dxs2.DeltaPos = ((asw)asqArray[i]).czi;
                            continue block21;
                        }
                        case 8: {
                            dxs2.DeltaRot = ((ass)asqArray[i]).gnn;
                        }
                    }
                }
                assert (dxs2.gsu > 0);
                assert (dxs2.DeltaPos != null);
                assert (dxs2.DeltaRot != null);
                if (this.aac(dxs2)) {
                    nhv.aav(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.bxs(dxs2.GUID);
                this.aafd.put(dxs2.GUID, dxs2);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "createEngineRelation() Unhandled RelationType: " + n);
                assert (false);
                return;
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.kbb();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aic = this.MessageDelegator.kbw().kbs();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 768: {
                this.aaa((mrb)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public boolean bwg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        for (SFEngineRelation sFEngineRelation : this.aafe.values()) {
            if (!sFGUID.equals(sFEngineRelation.aok) && !sFGUID.equals(sFEngineRelation.ssa)) continue;
            return true;
        }
        for (SFEngineRelation sFEngineRelation : this.aafd.values()) {
            if (!sFGUID.equals(sFEngineRelation.aok) && !sFGUID.equals(sFEngineRelation.ssa)) continue;
            return true;
        }
        for (SFEngineRelation sFEngineRelation : this.cqmz.values()) {
            if (!sFGUID.equals(sFEngineRelation.aok) && !sFGUID.equals(sFEngineRelation.ssa)) continue;
            return true;
        }
        return false;
    }

    private boolean aag(SFEngineRelation sFEngineRelation) {
        if (!(sFEngineRelation instanceof dxr)) {
            return false;
        }
        dxr dxr2 = (dxr)sFEngineRelation;
        if (!dxr2.cqnd) {
            return false;
        }
        SFGUID sFGUID = dxr2.cqne;
        SFGUID sFGUID2 = dxr2.cqnf;
        dxr2.cqnd = false;
        dxr2.cqne = null;
        dxr2.cqnf = null;
        if (sFGUID == null || sFGUID2 == null) {
            return false;
        }
        if (this.cqna.get(sFGUID) != sFEngineRelation) {
            return false;
        }
        this.cqna.remove(sFGUID);
        SFObject sFObject = this.aic.aad(sFGUID);
        SFObject sFObject2 = this.aic.aad(sFGUID2);
        if (!(sFObject instanceof cys) || !(sFObject2 instanceof css)) {
            return false;
        }
        ((cys)sFObject).aaf((css)sFObject2);
        return true;
    }

    private void bxs(SFGUID sFGUID) {
        SFEngineRelation sFEngineRelation = (SFEngineRelation)this.cqmz.remove(sFGUID);
        if (sFEngineRelation != null) {
            this.aag(sFEngineRelation);
        }
    }

    public void bef(SFGUID sFGUID) {
        block17: {
            SFEngineRelation sFEngineRelation;
            block16: {
                assert (sFGUID != null);
                sFEngineRelation = (SFEngineRelation)this.aafd.get(sFGUID);
                if (sFEngineRelation != null) {
                    switch (sFEngineRelation.aafb) {
                        case AWAITING_CREATION: {
                            this.aafd.remove(sFGUID);
                            break;
                        }
                        case AWAITING_CREATION_RESPONSE: {
                            sFEngineRelation.aafb = SFEngineRelation$States.REMOVED;
                            break;
                        }
                        case FAILED_TO_BE_CREATED: {
                            sFEngineRelation.aafb = SFEngineRelation$States.REMOVED;
                            this.aafd.remove(sFGUID);
                            this.aag(sFEngineRelation);
                            break;
                        }
                        default: {
                            nhv.aav(5, "SFEngineRelationManager", "removeEngineRelation() Invalid state in delayed relation: " + String.valueOf((Object)sFEngineRelation.aafb));
                            nhv.aav(5, "SFEngineRelationManager", "removeEngineRelation() " + String.valueOf(sFEngineRelation));
                            assert (false);
                            break;
                        }
                    }
                    return;
                }
                sFEngineRelation = (SFEngineRelation)this.aafe.get(sFGUID);
                if (sFEngineRelation == null) break block16;
                switch (sFEngineRelation.aafb) {
                    case CREATED: {
                        this.aae(sFEngineRelation);
                        sFEngineRelation.aafb = SFEngineRelation$States.REMOVED;
                        this.aafe.remove(sFGUID);
                        break block17;
                    }
                    case REMOVED: {
                        nhv.aav(5, "SFEngineRelationManager", "removeEngineRelation() Relation " + String.valueOf(sFEngineRelation.GUID) + " is already removed.");
                        assert (false);
                        break block17;
                    }
                    default: {
                        nhv.aav(5, "SFEngineRelationManager", "removeEngineRelation() Invalid state in delayed relation: " + String.valueOf((Object)sFEngineRelation.aafb));
                        nhv.aav(5, "SFEngineRelationManager", "removeEngineRelation() " + String.valueOf(sFEngineRelation));
                        assert (false);
                        break block17;
                    }
                }
            }
            sFEngineRelation = (SFEngineRelation)this.cqmz.remove(sFGUID);
            if (sFEngineRelation != null) {
                sFEngineRelation.aafb = SFEngineRelation$States.REMOVED;
                if (this.aag(sFEngineRelation)) {
                    nhv.aav(4, "SFEngineRelationManager", "removeEngineRelation() [#836] relation " + String.valueOf(sFGUID) + " had failed to be created; released the creature its owner was told about (" + String.valueOf(sFEngineRelation.ssa) + ")");
                }
                return;
            }
            nhv.aav(5, "SFEngineRelationManager", "removeEngineRelation() Could not find relation " + String.valueOf(sFGUID));
        }
    }

    public void aaa(int n, SFGUID sFGUID, asq[] asqArray) {
        SFEngineRelation sFEngineRelation = (SFEngineRelation)this.aafe.get(sFGUID = this.beg(sFGUID));
        if (sFEngineRelation == null && (sFEngineRelation = (SFEngineRelation)this.aafd.get(sFGUID)) == null) {
            nhv.aav(5, "SFEngineRelationManager", "updateEngineRelation() Could not find relation " + String.valueOf(sFGUID));
            return;
        }
        switch (n) {
            case 1282: {
                dxs dxs2 = (dxs)sFEngineRelation;
                int n2 = asqArray.length;
                block13: for (int i = 0; i < n2; ++i) {
                    switch (asqArray[i].dhv) {
                        case 5: {
                            dxs2.gsv = ((asn)asqArray[i]).Value;
                            continue block13;
                        }
                        case 7: {
                            dxs2.DeltaPos = ((asw)asqArray[i]).czi;
                            continue block13;
                        }
                        case 8: {
                            dxs2.DeltaRot = ((ass)asqArray[i]).gnn;
                        }
                    }
                }
                assert (dxs2.DeltaPos != null);
                assert (dxs2.DeltaRot != null);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "updateEngineRelation() Unhandled RelationType: " + n);
                assert (false);
                return;
            }
        }
        switch (sFEngineRelation.aafb) {
            case AWAITING_CREATION: 
            case AWAITING_CREATION_RESPONSE: {
                break;
            }
            case CREATED: {
                this.aaf(sFEngineRelation);
                break;
            }
            case REMOVED: {
                nhv.aav(5, "SFEngineRelationManager", "updateEngineRelation() Skip updating removed relation.");
                nhv.aav(5, "SFEngineRelationManager", "updateEngineRelation() " + String.valueOf(sFEngineRelation));
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "updateEngineRelation() Invalid state in relation: " + String.valueOf((Object)sFEngineRelation.aafb));
                nhv.aav(5, "SFEngineRelationManager", "updateEngineRelation() " + String.valueOf(sFEngineRelation));
                assert (false);
                break;
            }
        }
    }

    private boolean aab(SFEngineRelation sFEngineRelation) {
        assert (sFEngineRelation != null);
        assert (sFEngineRelation.aafb == SFEngineRelation$States.AWAITING_CREATION);
        switch (sFEngineRelation.RelationType) {
            case 1281: {
                cjc cjc2 = (cjc)this.aic.aad(sFEngineRelation.aok);
                if (cjc2 == null || !cjc2.isReadyToRun()) {
                    return false;
                }
                cjc cjc3 = (cjc)this.aic.aad(sFEngineRelation.ssa);
                if (cjc3 == null || !cjc3.isReadyToRun()) {
                    return false;
                }
                if (sFEngineRelation.gqp) {
                    dxr dxr2 = (dxr)sFEngineRelation;
                    cys cys2 = null;
                    css css2 = null;
                    if (cjc2.gbc() != null && cjc2.gbc() instanceof cys) {
                        cys2 = (cys)cjc2.gbc();
                    }
                    if (cjc3.gbc() != null && cjc3.gbc() instanceof css) {
                        css2 = (css)cjc3.gbc();
                    }
                    if (cys2 != null && css2 != null) {
                        if (!css2.hal()) {
                            dxr2.gpw = true;
                        }
                        cys2.aaa(css2, dxr2.gpu, dxr2.gpv);
                        dxr2.cqnd = true;
                        dxr2.cqne = cys2.getGUID();
                        dxr2.cqnf = css2.getGUID();
                        if (cys2.getGUID() != null) {
                            this.cqna.put(cys2.getGUID(), dxr2);
                        }
                    }
                }
                return true;
            }
            case 1282: {
                cjc cjc4 = (cjc)this.aic.aad(sFEngineRelation.aok);
                if (cjc4 == null || !cjc4.isReadyToRun()) {
                    return false;
                }
                cjc cjc5 = (cjc)this.aic.aad(sFEngineRelation.ssa);
                if (cjc5 == null || !cjc5.isReadyToRun()) {
                    return false;
                }
                if (sFEngineRelation.gqp) {
                    dxs dxs2 = (dxs)sFEngineRelation;
                    cys cys3 = null;
                    cys cys4 = null;
                    css css3 = null;
                    if (cjc4.gbc() != null && cjc4.gbc() instanceof cys) {
                        cys3 = (cys)cjc4.gbc();
                        cys3.aaa(sFEngineRelation.GUID, sFEngineRelation.aok, sFEngineRelation.ssa, new SFVector3(dxs2.DeltaPos), new nir(dxs2.DeltaRot), cjc5);
                    }
                    if (cjc5.gbc() != null && cjc5.gbc() instanceof cys) {
                        cys4 = (cys)cjc5.gbc();
                        cys4.aaa(sFEngineRelation.GUID, sFEngineRelation.aok, sFEngineRelation.ssa, new SFVector3(dxs2.DeltaPos), new nir(dxs2.DeltaRot), cjc4);
                    } else if (cjc5.gbc() != null && cjc5.gbc() instanceof css) {
                        css3 = (css)cjc5.gbc();
                    }
                    if (cys4 != null && cys3 != null) {
                        cys3.aaf(cys4);
                        cys4.aaj(cys3);
                    }
                    if (cys3 != null && css3 != null) {
                        cys3.aaa(css3, dxs2.DeltaPos, dxs2.DeltaRot);
                    }
                }
                return true;
            }
        }
        nhv.aav(5, "SFEngineRelationManager", "canRelationBeCreated() Unhandled RelationType: " + sFEngineRelation.RelationType);
        assert (false);
        return false;
    }

    private void kbb() {
        if (this.aafd.isEmpty()) {
            return;
        }
        block4: for (SFEngineRelation sFEngineRelation : this.aafd.values()) {
            switch (sFEngineRelation.aafb) {
                case AWAITING_CREATION: {
                    if (!this.aab(sFEngineRelation)) continue block4;
                    this.aad(sFEngineRelation);
                    sFEngineRelation.aafb = SFEngineRelation$States.AWAITING_CREATION_RESPONSE;
                    continue block4;
                }
                case AWAITING_CREATION_RESPONSE: 
                case FAILED_TO_BE_CREATED: 
                case CREATED: 
                case REMOVED: {
                    continue block4;
                }
            }
            nhv.aav(5, "SFEngineRelationManager", "checkDelayedEngineRelations() Invalid state in relation: " + String.valueOf((Object)sFEngineRelation.aafb));
            nhv.aav(5, "SFEngineRelationManager", "checkDelayedEngineRelations() " + String.valueOf(sFEngineRelation));
            assert (false);
            return;
        }
    }

    private boolean aac(SFEngineRelation sFEngineRelation) {
        assert (sFEngineRelation != null);
        SFEngineRelation sFEngineRelation2 = (SFEngineRelation)this.aafd.get(sFEngineRelation.GUID);
        if (sFEngineRelation2 != null) {
            nhv.aav(5, "SFEngineRelationManager", "containsRelation() Relation: " + String.valueOf(sFEngineRelation));
            nhv.aav(5, "SFEngineRelationManager", "containsRelation() DelayedRelation: " + String.valueOf(sFEngineRelation2));
            return true;
        }
        SFEngineRelation sFEngineRelation3 = (SFEngineRelation)this.aafe.get(sFEngineRelation.GUID);
        if (sFEngineRelation3 != null) {
            nhv.aav(5, "SFEngineRelationManager", "containsRelation() Relation: " + String.valueOf(sFEngineRelation));
            nhv.aav(5, "SFEngineRelationManager", "containsRelation() CreatedRelation: " + String.valueOf(sFEngineRelation3));
            return true;
        }
        return false;
    }

    private SFGUID beg(SFGUID sFGUID) {
        if (sFGUID.getNodeID() == this.GUID.getNodeID()) {
            return sFGUID;
        }
        if (SFDarkfallConfig.saf()) {
            return net.aal(sFGUID, this.GUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        }
        return net.acu(sFGUID, this.GUID.getNodeID());
    }

    private void aad(SFEngineRelation sFEngineRelation) {
        assert (sFEngineRelation != null);
        assert (sFEngineRelation.aafb == SFEngineRelation$States.AWAITING_CREATION);
        switch (sFEngineRelation.RelationType) {
            case 1281: {
                dxr dxr2 = (dxr)sFEngineRelation;
                mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
                mlc2.afs = this.GUID;
                mlc2.njs = false;
                mlc2.ajnu = true;
                mlc2.RelationGUID = sFEngineRelation.GUID;
                mlc2.qqb = sFEngineRelation.aok;
                mlc2.qqc = sFEngineRelation.ssa;
                mlc2.ajlq = 1;
                mlc2.gpt = dxr2.gpt;
                mlc2.gpw = dxr2.gpw;
                mlc2.bgz = dxr2.bgz;
                mlc2.gpu = dxr2.gpu;
                mlc2.gpv = dxr2.gpv;
                mlc2.zrn = dxr.ano(dxr2.zrn);
                this.MessageDelegator.aaa(mlc2);
                this.aaff.put(mlc2.getGUID(), sFEngineRelation);
                break;
            }
            case 1282: {
                dxs dxs2 = (dxs)sFEngineRelation;
                mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
                mlg2.afs = this.GUID;
                mlg2.njs = false;
                mlg2.ajnu = true;
                mlg2.RelationGUID = sFEngineRelation.GUID;
                mlg2.qqb = sFEngineRelation.aok;
                mlg2.qqc = sFEngineRelation.ssa;
                mlg2.blzl = dxs2.gsu;
                mlg2.gsw = dxs2.gsw;
                mlg2.DeltaPos = dxs2.DeltaPos;
                mlg2.DeltaRot = dxs2.DeltaRot;
                this.MessageDelegator.aaa(mlg2);
                this.aaff.put(mlg2.getGUID(), sFEngineRelation);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "createRelationInEngine() Unhandled RelationType: " + sFEngineRelation.RelationType);
                assert (false);
                return;
            }
        }
        sFEngineRelation.aafb = SFEngineRelation$States.AWAITING_CREATION_RESPONSE;
    }

    private void aaa(mrb mrb2) {
        block17: {
            SFEngineRelation sFEngineRelation;
            block16: {
                sFEngineRelation = (SFEngineRelation)this.aaff.remove(mrb2.qvs());
                if (sFEngineRelation == null) {
                    nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() No relation mapped to " + String.valueOf(mrb2.qvs()));
                    assert (false);
                    return;
                }
                assert (this.aafd.containsKey(sFEngineRelation.GUID));
                assert (!this.aafe.containsKey(sFEngineRelation.GUID));
                SFEngineRelation sFEngineRelation2 = (SFEngineRelation)this.aafd.remove(sFEngineRelation.GUID);
                if (sFEngineRelation2 == null) {
                    nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() Relation not found in DelayedEngineRelationMap.");
                    nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() " + String.valueOf(sFEngineRelation));
                    assert (false);
                    return;
                }
                if (mrb2.kph() != 0) break block16;
                switch (sFEngineRelation.aafb) {
                    case AWAITING_CREATION_RESPONSE: {
                        this.aafe.put(sFEngineRelation.GUID, sFEngineRelation);
                        sFEngineRelation.aafb = SFEngineRelation$States.CREATED;
                        break block17;
                    }
                    case REMOVED: {
                        this.aafe.put(sFEngineRelation.GUID, sFEngineRelation);
                        sFEngineRelation.aafb = SFEngineRelation$States.CREATED;
                        this.bef(sFEngineRelation.GUID);
                        break block17;
                    }
                    default: {
                        nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() Invalid state in relation: " + String.valueOf((Object)sFEngineRelation.aafb));
                        nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() " + String.valueOf(sFEngineRelation));
                        assert (false);
                        return;
                    }
                }
            }
            nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() Relation " + String.valueOf(sFEngineRelation.GUID) + " failed to be created.");
            nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() " + String.valueOf(sFEngineRelation));
            switch (sFEngineRelation.aafb) {
                case AWAITING_CREATION_RESPONSE: {
                    sFEngineRelation.aafb = SFEngineRelation$States.FAILED_TO_BE_CREATED;
                    this.cqmz.put(sFEngineRelation.GUID, sFEngineRelation);
                    break;
                }
                case REMOVED: {
                    if (!this.aag(sFEngineRelation)) break;
                    nhv.aav(4, "SFEngineRelationManager", "handleRelationRespose() [#836] relation " + String.valueOf(sFEngineRelation.GUID) + " was removed while its creation failed; released the creature its owner was told about (" + String.valueOf(sFEngineRelation.ssa) + ")");
                    break;
                }
                default: {
                    nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() Invalid state in relation: " + String.valueOf((Object)sFEngineRelation.aafb));
                    nhv.aav(5, "SFEngineRelationManager", "handleRelationRespose() " + String.valueOf(sFEngineRelation));
                    assert (false);
                    return;
                }
            }
        }
    }

    private void aae(SFEngineRelation sFEngineRelation) {
        assert (sFEngineRelation != null);
        assert (sFEngineRelation.aafb == SFEngineRelation$States.CREATED);
        switch (sFEngineRelation.RelationType) {
            case 1281: {
                Object object;
                dxr dxr2 = (dxr)sFEngineRelation;
                cjc cjc2 = (cjc)this.aic.aad(sFEngineRelation.aok);
                cjc cjc3 = (cjc)this.aic.aad(sFEngineRelation.ssa);
                if (dxr2.cqnd) {
                    if (this.aag(sFEngineRelation) && (cjc2 == null || cjc3 == null)) {
                        nhv.aav(2, "SFEngineRelationManager", "removeRelationInEngine() [#836] relation " + String.valueOf(sFEngineRelation.GUID) + " removed after a mesh was gone (from " + (cjc2 != null) + ", to " + (cjc3 != null) + "); its owner was told the creature left");
                    }
                } else if (sFEngineRelation.gqp && cjc2 != null && cjc3 != null) {
                    object = null;
                    css css2 = null;
                    if (cjc2.gbc() != null && cjc2.gbc() instanceof cys) {
                        object = (cys)cjc2.gbc();
                    }
                    if (cjc3.gbc() != null && cjc3.gbc() instanceof css) {
                        css2 = (css)cjc3.gbc();
                    }
                    if (object != null && css2 != null) {
                        ((cys)object).aaf(css2);
                    }
                }
                object = (mlc)this.MessageDelegator.aae(775);
                ((mlc)object).afs = this.GUID;
                ((mlc)object).acom = true;
                ((mlc)object).ajnu = false;
                ((mlc)object).njs = false;
                ((mlc)object).ajlq = 2;
                ((mlc)object).RelationGUID = sFEngineRelation.GUID;
                ((mlc)object).qqb = sFEngineRelation.aok;
                ((mlc)object).qqc = sFEngineRelation.ssa;
                ((mlc)object).bgz = dxr2.bgz;
                this.MessageDelegator.aaa((mfr)object);
                break;
            }
            case 1282: {
                Object object;
                dxs dxs2 = (dxs)sFEngineRelation;
                cjc cjc4 = (cjc)this.aic.aad(sFEngineRelation.aok);
                cjc cjc5 = (cjc)this.aic.aad(sFEngineRelation.ssa);
                if (sFEngineRelation.gqp && cjc4 != null && cjc5 != null) {
                    object = null;
                    cys cys2 = null;
                    css css3 = null;
                    if (cjc4.gbc() != null && cjc4.gbc() instanceof cys) {
                        object = (cys)cjc4.gbc();
                    }
                    if (cjc5.gbc() != null && cjc5.gbc() instanceof cys) {
                        cys2 = (cys)cjc5.gbc();
                    }
                    if (cjc5.gbc() != null && cjc5.gbc() instanceof css) {
                        css3 = (css)cjc5.gbc();
                    }
                    if (object != null && cys2 != null) {
                        ((cys)object).aai(cys2);
                        cys2.aak((cys)object);
                    }
                    if (object != null && css3 != null) {
                        ((cys)object).aaf(css3);
                    }
                }
                object = (mlh)this.MessageDelegator.aae(778);
                ((mlh)object).afs = this.GUID;
                ((mlh)object).acom = true;
                ((mlh)object).ajnu = false;
                ((mlh)object).njs = false;
                ((mlh)object).blzl = 1;
                ((mlh)object).RelationGUID = sFEngineRelation.GUID;
                ((mlh)object).qqb = sFEngineRelation.aok;
                ((mlh)object).qqc = sFEngineRelation.ssa;
                this.MessageDelegator.aaa((mfr)object);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "removeRelationInEngine() Unhandled RelationType found: " + sFEngineRelation.RelationType);
                assert (false);
                return;
            }
        }
    }

    private void aaf(SFEngineRelation sFEngineRelation) {
        assert (sFEngineRelation != null);
        assert (sFEngineRelation.aafb == SFEngineRelation$States.CREATED);
        switch (sFEngineRelation.RelationType) {
            case 1282: {
                dxs dxs2 = (dxs)sFEngineRelation;
                mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
                mlh2.afs = this.GUID;
                mlh2.njs = false;
                mlh2.ajnu = false;
                mlh2.RelationGUID = sFEngineRelation.GUID;
                mlh2.qqb = sFEngineRelation.aok;
                mlh2.qqc = sFEngineRelation.ssa;
                mlh2.blzl = dxs2.gsv;
                mlh2.DeltaPos = dxs2.DeltaPos;
                mlh2.DeltaRot = dxs2.DeltaRot;
                this.MessageDelegator.aaa(mlh2);
                break;
            }
            default: {
                nhv.aav(5, "SFEngineRelationManager", "updateRelationInEngine() Unhandled RelationType: " + sFEngineRelation.RelationType);
                assert (false);
                return;
            }
        }
    }
}

