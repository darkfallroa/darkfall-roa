// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.objectspace.SFEngineRelation$States;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class hpe
extends esw
implements lct {
    private Map itV = kvs.cgz();
    private Map itW = kvs.cgz();
    private Map itX = kvs.cgz();
    private SFObjectSpaceManager gcl = null;

    public void a(ego ego2) {
        assert (ego2 != null);
        assert (ego2.RelationType > 0);
        assert (ego2.GUID != null);
        assert (ego2.gO != null);
        assert (ego2.vj != null);
        switch (ego2.RelationType) {
            case 1281: {
                gp gp2 = (gp)ego2;
                assert (gp2.lh >= 0);
                assert (gp2.li != null);
                assert (gp2.lj != null);
                assert (gp2.lk != null);
                if (this.c(ego2)) {
                    dkh.c(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.itV.put(ego2.GUID, ego2);
                break;
            }
            case 1282: {
                foh foh2 = (foh)ego2;
                assert (foh2.fWo > 0);
                assert (foh2.DeltaPos != null);
                assert (foh2.DeltaRot != null);
                if (this.c(ego2)) {
                    dkh.c(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.itV.put(ego2.GUID, ego2);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "createEngineRelation() Unhandled RelationType: " + ego2.RelationType);
                assert (false);
                return;
            }
        }
    }

    public void a(int n2, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, enm[] enmArray) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (enmArray != null);
        switch (n2) {
            case 1281: {
                gp gp2 = new gp();
                gp2.RelationType = n2;
                gp2.GUID = this.jh(sFGUID);
                gp2.gO = this.jh(sFGUID2);
                gp2.vj = this.jh(sFGUID3);
                int n3 = enmArray.length;
                block20: for (int i2 = 0; i2 < n3; ++i2) {
                    switch (enmArray[i2].tj) {
                        case 3: {
                            gp2.qH = ((hkz)enmArray[i2]).dYy;
                            continue block20;
                        }
                        case 4: {
                            gp2.lh = ((kyx)enmArray[i2]).Value;
                            continue block20;
                        }
                        case 5: {
                            gp2.li = ((cho)enmArray[i2]).Value;
                            continue block20;
                        }
                        case 6: {
                            gp2.lj = ((gne)enmArray[i2]).blw;
                            continue block20;
                        }
                        case 7: {
                            gp2.lk = ((gne)enmArray[i2]).blw;
                            continue block20;
                        }
                        case 8: {
                            gp2.ll = ((hkz)enmArray[i2]).dYy;
                        }
                    }
                }
                assert (gp2.lh >= 0);
                assert (gp2.li != null);
                assert (gp2.lj != null);
                assert (gp2.lk != null);
                if (this.c(gp2)) {
                    dkh.c(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.itV.put(gp2.GUID, gp2);
                break;
            }
            case 1282: {
                foh foh2 = new foh();
                foh2.RelationType = n2;
                foh2.GUID = this.jh(sFGUID);
                foh2.gO = this.jh(sFGUID2);
                foh2.vj = this.jh(sFGUID3);
                int n4 = enmArray.length;
                block21: for (int i3 = 0; i3 < n4; ++i3) {
                    switch (enmArray[i3].tj) {
                        case 3: {
                            foh2.qH = ((hkz)enmArray[i3]).dYy;
                            continue block21;
                        }
                        case 4: {
                            foh2.fWo = ((kyx)enmArray[i3]).Value;
                            continue block21;
                        }
                        case 5: {
                            foh2.ekm = ((kyx)enmArray[i3]).Value;
                            continue block21;
                        }
                        case 6: {
                            foh2.fWp = ((hkz)enmArray[i3]).dYy;
                            continue block21;
                        }
                        case 7: {
                            foh2.DeltaPos = ((gne)enmArray[i3]).blw;
                            continue block21;
                        }
                        case 8: {
                            foh2.DeltaRot = ((bhw)enmArray[i3]).ctt;
                        }
                    }
                }
                assert (foh2.fWo > 0);
                assert (foh2.DeltaPos != null);
                assert (foh2.DeltaRot != null);
                if (this.c(foh2)) {
                    dkh.c(5, "SFEngineRelationManager", "createEngineRelation() Relation already exists.");
                    return;
                }
                this.itV.put(foh2.GUID, foh2);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "createEngineRelation() Unhandled RelationType: " + n2);
                assert (false);
                return;
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.btO();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gcl = this.MessageDelegator.aKm().bkz();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 768: {
                this.a((gbx)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void jg(SFGUID sFGUID) {
        block15: {
            block14: {
                assert (sFGUID != null);
                ego ego2 = (ego)this.itV.get(sFGUID);
                if (ego2 != null) {
                    switch (ego2.flu) {
                        case AWAITING_CREATION: {
                            this.itV.remove(sFGUID);
                            break;
                        }
                        case AWAITING_CREATION_RESPONSE: {
                            ego2.flu = SFEngineRelation$States.REMOVED;
                            break;
                        }
                        case FAILED_TO_BE_CREATED: {
                            ego2.flu = SFEngineRelation$States.REMOVED;
                            this.itV.remove(sFGUID);
                            break;
                        }
                        default: {
                            dkh.c(5, "SFEngineRelationManager", "removeEngineRelation() Invalid state in delayed relation: " + (Object)((Object)ego2.flu));
                            dkh.c(5, "SFEngineRelationManager", "removeEngineRelation() " + ego2);
                            assert (false);
                            break;
                        }
                    }
                    return;
                }
                ego2 = (ego)this.itW.get(sFGUID);
                if (ego2 == null) break block14;
                switch (ego2.flu) {
                    case CREATED: {
                        this.e(ego2);
                        ego2.flu = SFEngineRelation$States.REMOVED;
                        this.itW.remove(sFGUID);
                        break block15;
                    }
                    case REMOVED: {
                        dkh.c(5, "SFEngineRelationManager", "removeEngineRelation() Relation " + ego2.GUID + " is already removed.");
                        assert (false);
                        break block15;
                    }
                    default: {
                        dkh.c(5, "SFEngineRelationManager", "removeEngineRelation() Invalid state in delayed relation: " + (Object)((Object)ego2.flu));
                        dkh.c(5, "SFEngineRelationManager", "removeEngineRelation() " + ego2);
                        assert (false);
                        break block15;
                    }
                }
            }
            dkh.c(5, "SFEngineRelationManager", "removeEngineRelation() Could not find relation " + sFGUID);
        }
    }

    public void a(int n2, SFGUID sFGUID, enm[] enmArray) {
        ego ego2 = (ego)this.itW.get(sFGUID = this.jh(sFGUID));
        if (ego2 == null && (ego2 = (ego)this.itV.get(sFGUID)) == null) {
            dkh.c(5, "SFEngineRelationManager", "updateEngineRelation() Could not find relation " + sFGUID);
            return;
        }
        switch (n2) {
            case 1282: {
                foh foh2 = (foh)ego2;
                int n3 = enmArray.length;
                block13: for (int i2 = 0; i2 < n3; ++i2) {
                    switch (enmArray[i2].tj) {
                        case 5: {
                            foh2.ekm = ((kyx)enmArray[i2]).Value;
                            continue block13;
                        }
                        case 7: {
                            foh2.DeltaPos = ((gne)enmArray[i2]).blw;
                            continue block13;
                        }
                        case 8: {
                            foh2.DeltaRot = ((bhw)enmArray[i2]).ctt;
                        }
                    }
                }
                assert (foh2.DeltaPos != null);
                assert (foh2.DeltaRot != null);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "updateEngineRelation() Unhandled RelationType: " + n2);
                assert (false);
                return;
            }
        }
        switch (ego2.flu) {
            case AWAITING_CREATION: 
            case AWAITING_CREATION_RESPONSE: {
                break;
            }
            case CREATED: {
                this.f(ego2);
                break;
            }
            case REMOVED: {
                dkh.c(5, "SFEngineRelationManager", "updateEngineRelation() Skip updating removed relation.");
                dkh.c(5, "SFEngineRelationManager", "updateEngineRelation() " + ego2);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "updateEngineRelation() Invalid state in relation: " + (Object)((Object)ego2.flu));
                dkh.c(5, "SFEngineRelationManager", "updateEngineRelation() " + ego2);
                assert (false);
                break;
            }
        }
    }

    private boolean b(ego ego2) {
        assert (ego2 != null);
        assert (ego2.flu == SFEngineRelation$States.AWAITING_CREATION);
        switch (ego2.RelationType) {
            case 1281: {
                bdf bdf2 = (bdf)this.gcl.br(ego2.gO);
                if (bdf2 == null || !bdf2.isReadyToRun()) {
                    return false;
                }
                bdf bdf3 = (bdf)this.gcl.br(ego2.vj);
                if (bdf3 == null || !bdf3.isReadyToRun()) {
                    return false;
                }
                if (ego2.qH) {
                    gp gp2 = (gp)ego2;
                    mp mp2 = null;
                    drx drx2 = null;
                    if (bdf2.Jv() != null && bdf2.Jv() instanceof mp) {
                        mp2 = (mp)bdf2.Jv();
                    }
                    if (bdf3.Jv() != null && bdf3.Jv() instanceof drx) {
                        drx2 = (drx)bdf3.Jv();
                    }
                    if (mp2 != null && drx2 != null) {
                        if (!drx2.eS()) {
                            gp2.ll = true;
                        }
                        mp2.a(drx2, gp2.lj, gp2.lk);
                    }
                }
                return true;
            }
            case 1282: {
                bdf bdf4 = (bdf)this.gcl.br(ego2.gO);
                if (bdf4 == null || !bdf4.isReadyToRun()) {
                    return false;
                }
                bdf bdf5 = (bdf)this.gcl.br(ego2.vj);
                if (bdf5 == null || !bdf5.isReadyToRun()) {
                    return false;
                }
                if (ego2.qH) {
                    foh foh2 = (foh)ego2;
                    mp mp3 = null;
                    mp mp4 = null;
                    drx drx3 = null;
                    if (bdf4.Jv() != null && bdf4.Jv() instanceof mp) {
                        mp3 = (mp)bdf4.Jv();
                        mp3.a(ego2.GUID, ego2.gO, ego2.vj, new SFVector3(foh2.DeltaPos), new jei(foh2.DeltaRot), bdf5);
                    }
                    if (bdf5.Jv() != null && bdf5.Jv() instanceof mp) {
                        mp4 = (mp)bdf5.Jv();
                        mp4.a(ego2.GUID, ego2.gO, ego2.vj, new SFVector3(foh2.DeltaPos), new jei(foh2.DeltaRot), bdf4);
                    } else if (bdf5.Jv() != null && bdf5.Jv() instanceof drx) {
                        drx3 = (drx)bdf5.Jv();
                    }
                    if (mp4 != null && mp3 != null) {
                        mp3.b(mp4);
                        mp4.d(mp3);
                    }
                    if (mp3 != null && drx3 != null) {
                        mp3.a(drx3, foh2.DeltaPos, foh2.DeltaRot);
                    }
                }
                return true;
            }
        }
        dkh.c(5, "SFEngineRelationManager", "canRelationBeCreated() Unhandled RelationType: " + ego2.RelationType);
        assert (false);
        return false;
    }

    private void btO() {
        if (this.itV.isEmpty()) {
            return;
        }
        block4: for (ego ego2 : this.itV.values()) {
            switch (ego2.flu) {
                case AWAITING_CREATION: {
                    if (!this.b(ego2)) continue block4;
                    this.d(ego2);
                    ego2.flu = SFEngineRelation$States.AWAITING_CREATION_RESPONSE;
                    continue block4;
                }
                case AWAITING_CREATION_RESPONSE: 
                case FAILED_TO_BE_CREATED: 
                case CREATED: {
                    return;
                }
            }
            dkh.c(5, "SFEngineRelationManager", "checkDelayedEngineRelations() Invalid state in relation: " + (Object)((Object)ego2.flu));
            dkh.c(5, "SFEngineRelationManager", "checkDelayedEngineRelations() " + ego2);
            assert (false);
            return;
        }
    }

    private boolean c(ego ego2) {
        assert (ego2 != null);
        ego ego3 = (ego)this.itV.get(ego2.GUID);
        if (ego3 != null) {
            dkh.c(5, "SFEngineRelationManager", "containsRelation() Relation: " + ego2);
            dkh.c(5, "SFEngineRelationManager", "containsRelation() DelayedRelation: " + ego3);
            return true;
        }
        ego ego4 = (ego)this.itW.get(ego2.GUID);
        if (ego4 != null) {
            dkh.c(5, "SFEngineRelationManager", "containsRelation() Relation: " + ego2);
            dkh.c(5, "SFEngineRelationManager", "containsRelation() CreatedRelation: " + ego4);
            return true;
        }
        return false;
    }

    private SFGUID jh(SFGUID sFGUID) {
        if (sFGUID.getNodeID() == this.GUID.getNodeID()) {
            return sFGUID;
        }
        if (hip.bqy()) {
            return bvd.f(sFGUID, this.GUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        }
        return bvd.i(sFGUID, this.GUID.getNodeID());
    }

    private void d(ego ego2) {
        assert (ego2 != null);
        assert (ego2.flu == SFEngineRelation$States.AWAITING_CREATION);
        switch (ego2.RelationType) {
            case 1281: {
                gp gp2 = (gp)ego2;
                hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
                hgf2.ada = this.GUID;
                hgf2.V = false;
                hgf2.awP = true;
                hgf2.RelationGUID = ego2.GUID;
                hgf2.amv = ego2.gO;
                hgf2.amw = ego2.vj;
                hgf2.hWN = 1;
                hgf2.lh = gp2.lh;
                hgf2.ll = gp2.ll;
                hgf2.li = gp2.li;
                hgf2.lj = gp2.lj;
                hgf2.lk = gp2.lk;
                hgf2.bhH = new SFVector3(1.0f, 1.0f, 1.0f);
                this.MessageDelegator.a(hgf2);
                this.itX.put(hgf2.getGUID(), ego2);
                break;
            }
            case 1282: {
                foh foh2 = (foh)ego2;
                lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
                lcu2.ada = this.GUID;
                lcu2.V = false;
                lcu2.awP = true;
                lcu2.RelationGUID = ego2.GUID;
                lcu2.amv = ego2.gO;
                lcu2.amw = ego2.vj;
                lcu2.dIO = foh2.fWo;
                lcu2.fWp = foh2.fWp;
                lcu2.DeltaPos = foh2.DeltaPos;
                lcu2.DeltaRot = foh2.DeltaRot;
                this.MessageDelegator.a(lcu2);
                this.itX.put(lcu2.getGUID(), ego2);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "createRelationInEngine() Unhandled RelationType: " + ego2.RelationType);
                assert (false);
                return;
            }
        }
        ego2.flu = SFEngineRelation$States.AWAITING_CREATION_RESPONSE;
    }

    private void a(gbx gbx2) {
        block17: {
            ego ego2;
            block16: {
                ego2 = (ego)this.itX.remove(gbx2.gJ());
                if (ego2 == null) {
                    dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() No relation mapped to " + gbx2.gJ());
                    assert (false);
                    return;
                }
                assert (this.itV.containsKey(ego2.GUID));
                assert (!this.itW.containsKey(ego2.GUID));
                ego ego3 = (ego)this.itV.remove(ego2.GUID);
                if (ego3 == null) {
                    dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() Relation not found in DelayedEngineRelationMap.");
                    dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() " + ego2);
                    assert (false);
                    return;
                }
                if (gbx2.getResult() != 0) break block16;
                switch (ego2.flu) {
                    case AWAITING_CREATION_RESPONSE: {
                        this.itW.put(ego2.GUID, ego2);
                        ego2.flu = SFEngineRelation$States.CREATED;
                        break block17;
                    }
                    case REMOVED: {
                        this.itW.put(ego2.GUID, ego2);
                        ego2.flu = SFEngineRelation$States.CREATED;
                        this.jg(ego2.GUID);
                        break block17;
                    }
                    default: {
                        dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() Invalid state in relation: " + (Object)((Object)ego2.flu));
                        dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() " + ego2);
                        assert (false);
                        return;
                    }
                }
            }
            dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() Relation " + ego2.GUID + " failed to be created.");
            dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() " + ego2);
            switch (ego2.flu) {
                case AWAITING_CREATION_RESPONSE: {
                    ego2.flu = SFEngineRelation$States.FAILED_TO_BE_CREATED;
                    break;
                }
                case REMOVED: {
                    break;
                }
                default: {
                    dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() Invalid state in relation: " + (Object)((Object)ego2.flu));
                    dkh.c(5, "SFEngineRelationManager", "handleRelationRespose() " + ego2);
                    assert (false);
                    return;
                }
            }
        }
    }

    private void e(ego ego2) {
        assert (ego2 != null);
        assert (ego2.flu == SFEngineRelation$States.CREATED);
        switch (ego2.RelationType) {
            case 1281: {
                Object object;
                gp gp2 = (gp)ego2;
                bdf bdf2 = (bdf)this.gcl.br(ego2.gO);
                bdf bdf3 = (bdf)this.gcl.br(ego2.vj);
                if (ego2.qH && bdf2 != null && bdf3 != null) {
                    object = null;
                    drx drx2 = null;
                    if (bdf2.Jv() != null && bdf2.Jv() instanceof mp) {
                        object = (mp)bdf2.Jv();
                    }
                    if (bdf3.Jv() != null && bdf3.Jv() instanceof drx) {
                        drx2 = (drx)bdf3.Jv();
                    }
                    if (object != null && drx2 != null) {
                        ((mp)object).a(drx2);
                    }
                }
                object = (hgf)this.MessageDelegator.ef(775);
                ((hgf)object).ada = this.GUID;
                ((hgf)object).jse = true;
                ((hgf)object).awP = false;
                ((hgf)object).V = false;
                ((hgf)object).hWN = 2;
                ((hgf)object).RelationGUID = ego2.GUID;
                ((hgf)object).amv = ego2.gO;
                ((hgf)object).amw = ego2.vj;
                ((hgf)object).li = gp2.li;
                this.MessageDelegator.a((jad)object);
                break;
            }
            case 1282: {
                Object object;
                foh foh2 = (foh)ego2;
                bdf bdf4 = (bdf)this.gcl.br(ego2.gO);
                bdf bdf5 = (bdf)this.gcl.br(ego2.vj);
                if (ego2.qH && bdf4 != null && bdf5 != null) {
                    object = null;
                    mp mp2 = null;
                    drx drx3 = null;
                    if (bdf4.Jv() != null && bdf4.Jv() instanceof mp) {
                        object = (mp)bdf4.Jv();
                    }
                    if (bdf5.Jv() != null && bdf5.Jv() instanceof mp) {
                        mp2 = (mp)bdf5.Jv();
                    }
                    if (bdf5.Jv() != null && bdf5.Jv() instanceof drx) {
                        drx3 = (drx)bdf5.Jv();
                    }
                    if (object != null && mp2 != null) {
                        ((mp)object).c(mp2);
                        mp2.e((mp)object);
                    }
                    if (object != null && drx3 != null) {
                        ((mp)object).a(drx3);
                    }
                }
                object = (clc)this.MessageDelegator.ef(778);
                ((clc)object).ada = this.GUID;
                ((clc)object).jse = true;
                ((clc)object).awP = false;
                ((clc)object).V = false;
                ((clc)object).dIO = 1;
                ((clc)object).RelationGUID = ego2.GUID;
                ((clc)object).amv = ego2.gO;
                ((clc)object).amw = ego2.vj;
                this.MessageDelegator.a((jad)object);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "removeRelationInEngine() Unhandled RelationType found: " + ego2.RelationType);
                assert (false);
                return;
            }
        }
    }

    private void f(ego ego2) {
        assert (ego2 != null);
        assert (ego2.flu == SFEngineRelation$States.CREATED);
        switch (ego2.RelationType) {
            case 1282: {
                foh foh2 = (foh)ego2;
                clc clc2 = (clc)this.MessageDelegator.ef(778);
                clc2.ada = this.GUID;
                clc2.V = false;
                clc2.awP = false;
                clc2.RelationGUID = ego2.GUID;
                clc2.amv = ego2.gO;
                clc2.amw = ego2.vj;
                clc2.dIO = foh2.ekm;
                clc2.DeltaPos = foh2.DeltaPos;
                clc2.DeltaRot = foh2.DeltaRot;
                this.MessageDelegator.a(clc2);
                break;
            }
            default: {
                dkh.c(5, "SFEngineRelationManager", "updateRelationInEngine() Unhandled RelationType: " + ego2.RelationType);
                assert (false);
                return;
            }
        }
    }
}

