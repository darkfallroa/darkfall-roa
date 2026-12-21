// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.util.SFTilePropertyFinder$TestingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage$ResponseTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class jpx
extends esw
implements lct {
    private SFTilePropertyFinder$TestingStates jNL = SFTilePropertyFinder$TestingStates.IDLE;
    private Map JN = kvs.cgz();
    private hom[] jNM;
    int jNN = -1;
    int jNO = 100;
    SFGUID jNP;

    public jpx() {
        egs egs2 = new egs();
        this.jNM = egs2.aCC();
        for (int i2 = 0; i2 < this.jNM.length; ++i2) {
            hom hom2 = this.jNM[i2];
            this.JN.put(hom2.getName(), hom2);
        }
        this.GUID = bvd.cVU;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.jNL) {
            case IDLE: {
                if (this.jNN < this.jNO) {
                    this.bTu();
                    break;
                }
                this.jNL = SFTilePropertyFinder$TestingStates.TEST_COMPLETE;
                break;
            }
            case LOADING_TILE: {
                break;
            }
            case TILE_LOADED: {
                this.bTv();
                break;
            }
            case SENT_RAYS: {
                this.bTu();
                break;
            }
            case TEST_COMPLETE: {
                this.bTt();
            }
        }
    }

    private void bTt() {
        dkh.c(0, this.getClass().getSimpleName(), "unloadMe() : Test Finished!");
        for (hom hom2 : this.JN.values()) {
            if (hom2.btG()) continue;
            dkh.c(0, this.getClass().getSimpleName(), "wrapUpTest() : " + hom2.getName() + " is Sea tile");
        }
        this.MessageDelegator.bv(this.GUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9475: {
                this.a((khn)sFMessageBase);
                break;
            }
            case 11538: {
                this.a((bs)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(bs bs2) {
        if (bs2.cx == SFIOLoadResponseMessage$ResponseTypes.LOAD_FAILED) {
            dkh.c(5, this.getClass().getSimpleName(), "handleLoadResponseMessage() : Could not find tile =" + bs2.ms());
            this.jNL = SFTilePropertyFinder$TestingStates.IDLE;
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
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void bTu() {
        ++this.jNN;
        hom hom2 = this.jNM[this.jNN];
        this.jNL = SFTilePropertyFinder$TestingStates.LOADING_TILE;
        String string = "xml/terrain/terrain_" + hom2.getName();
        this.jNP = this.MessageDelegator.DT();
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.GUID, bvd.cUQ);
        iqx2.aL(string);
        iqx2.aH(this.jNP);
        iqx2.setPosition(new SFVector3());
        iqx2.setRotation(new SFVector3());
        iqx2.kh(this.GUID);
        iqx2.setServerObject(false);
        iqx2.mo(true);
        iqx2.mq(true);
        iqx2.d(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
        this.MessageDelegator.w(iqx2);
    }

    private void a(khn khn2) {
        kof kof2 = khn2.caZ();
        this.MessageDelegator.a(kof2);
        this.jNL = SFTilePropertyFinder$TestingStates.TILE_LOADED;
    }

    private void bTv() {
        int n2 = 1022;
        int n3 = 230;
        int n4 = -511;
        int n5 = -511;
        int n6 = 3000;
        int n7 = 4;
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < n7; ++i2) {
            for (int i3 = 0; i3 < 4; ++i3) {
                int n8 = -511 + i2 * 230;
                int n9 = -511 + i3 * 230;
                SFVector3 sFVector3 = new SFVector3(n8, 3000.0f, n9);
                arrayList.add(sFVector3);
            }
        }
        SFVector3[] sFVector3Array = arrayList.toArray(new SFVector3[arrayList.size()]);
        dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
        dkg2.ob(dkg.ets);
        dkh.c(0, this.getClass().getName(), "This is GUID:" + dkg2.getGUID());
        dkg2.d(sFVector3Array);
        dkg2.c(this.jNP);
        dkg2.i(this.GUID);
        this.MessageDelegator.a(dkg2);
        this.jNL = SFTilePropertyFinder$TestingStates.SENT_RAYS;
    }

    private void a(bwu bwu2) {
        Object object;
        act.ahd.add(bwu2);
        if (bwu2.getResult() != 0) {
            dkh.c(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + bwu2.getResult());
            return;
        }
        boolean bl2 = false;
        for (int i2 = 0; i2 < bwu2.Yl().length; ++i2) {
            if (bwu2.Yl()[i2]) {
                object = bwu2.Ym()[i2];
                dkh.c(0, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : HitPoint = " + ((SFVector3)object).y);
                if (!(((SFVector3)object).y > 215.0f)) continue;
                bl2 = true;
                break;
            }
            dkh.c(4, this.getClass().getSimpleName(), "receiveResponse() Ray didnt intersect with object! Intersectiing[" + bwu2.Yl()[i2] + "], Result=[" + bwu2.getResult() + "], Value [" + bwu2.Ym()[i2] + "]");
        }
        String string = this.MessageDelegator.br(this.jNP).getObjectDescriptionFilename();
        object = (hom)this.JN.get(string = string.substring(string.lastIndexOf("_") + 1).toLowerCase());
        if (object == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : OMG");
            return;
        }
        ((hom)object).lu(bl2);
        if (bl2) {
            dkh.c(0, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : Tile [" + ((hom)object).getName() + "] is Land Tile");
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : Tile [" + ((hom)object).getName() + "] is Sea Tile");
        }
        this.MessageDelegator.bv(this.jNP);
        this.jNP = null;
        this.jNL = SFTilePropertyFinder$TestingStates.IDLE;
    }
}

