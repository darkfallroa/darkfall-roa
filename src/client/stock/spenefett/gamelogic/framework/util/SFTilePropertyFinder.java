// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.util;

import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.util.SFTilePropertyFinder$TestingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage$ResponseTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFTilePropertyFinder
extends cgf
implements cgj {
    private SFTilePropertyFinder$TestingStates aaxl = SFTilePropertyFinder$TestingStates.IDLE;
    private Map kyi = ner.rzk();
    private pxg[] aaxm;
    int aaxn = -1;
    int aaxo = 100;
    SFGUID aaxp;

    public SFTilePropertyFinder() {
        pxh pxh2 = new pxh();
        this.aaxm = pxh2.ugm();
        for (int i = 0; i < this.aaxm.length; ++i) {
            pxg pxg2 = this.aaxm[i];
            this.kyi.put(pxg2.ugg(), pxg2);
        }
        this.GUID = net.boyv;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.aaxl.ordinal()) {
            case 0: {
                if (this.aaxn < this.aaxo) {
                    this.kit();
                    break;
                }
                this.aaxl = SFTilePropertyFinder$TestingStates.TEST_COMPLETE;
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.kiu();
                break;
            }
            case 3: {
                this.kit();
                break;
            }
            case 4: {
                this.kis();
            }
        }
    }

    private void kis() {
        nhv.aav(0, this.getClass().getSimpleName(), "unloadMe() : Test Finished!");
        for (pxg pxg2 : this.kyi.values()) {
            if (pxg2.ugi()) continue;
            nhv.aav(0, this.getClass().getSimpleName(), "wrapUpTest() : " + pxg2.ugg() + " is Sea tile");
        }
        this.MessageDelegator.aoi(this.GUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9475: {
                this.aaa((fdu)sFMessageBase);
                break;
            }
            case 11538: {
                this.aaa((SFIOLoadResponseMessage)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(SFIOLoadResponseMessage sFIOLoadResponseMessage) {
        if (sFIOLoadResponseMessage.aimv == SFIOLoadResponseMessage$ResponseTypes.LOAD_FAILED) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleLoadResponseMessage() : Could not find tile =" + sFIOLoadResponseMessage.lfj());
            this.aaxl = SFTilePropertyFinder$TestingStates.IDLE;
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
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void kit() {
        ++this.aaxn;
        pxg pxg2 = this.aaxm[this.aaxn];
        this.aaxl = SFTilePropertyFinder$TestingStates.LOADING_TILE;
        String string = "xml/terrain/terrain_" + pxg2.ugg();
        this.aaxp = this.MessageDelegator.kbu();
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo(string);
        fxx2.bhv(this.aaxp);
        fxx2.setPosition(new SFVector3());
        fxx2.setRotation(new SFVector3());
        fxx2.bhw(this.GUID);
        fxx2.ams(false);
        fxx2.axg(true);
        fxx2.axj(true);
        fxx2.aae(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
        this.MessageDelegator.abd(fxx2);
    }

    private void aaa(fdu fdu2) {
        SFObject sFObject = fdu2.kwx();
        this.MessageDelegator.aaa(sFObject);
        this.aaxl = SFTilePropertyFinder$TestingStates.TILE_LOADED;
    }

    private void kiu() {
        int n = 1022;
        int n2 = 230;
        int n3 = -511;
        int n4 = -511;
        int n5 = 3000;
        int n6 = 4;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < n6; ++i) {
            for (int j = 0; j < 4; ++j) {
                int n7 = -511 + i * 230;
                int n8 = -511 + j * 230;
                SFVector3 sFVector3 = new SFVector3(n7, 3000.0f, n8);
                arrayList.add(sFVector3);
            }
        }
        SFVector3[] sFVector3Array = arrayList.toArray(new SFVector3[arrayList.size()]);
        mht mht2 = (mht)this.MessageDelegator.aae(2820);
        mht2.cnf(mht.ahld);
        nhv.aav(0, this.getClass().getName(), "This is GUID:" + String.valueOf(mht2.getGUID()));
        mht2.aaj(sFVector3Array);
        mht2.ahm(this.aaxp);
        mht2.blu(this.GUID);
        this.MessageDelegator.aaa(mht2);
        this.aaxl = SFTilePropertyFinder$TestingStates.SENT_RAYS;
    }

    private void aaa(mrq mrq2) {
        SFObject sFObject;
        Object object;
        SFWorldbuilderGlobals.bvxw.add(mrq2);
        if (mrq2.kph() != 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + mrq2.kph());
            return;
        }
        boolean bl = false;
        for (int i = 0; i < mrq2.roi().length; ++i) {
            if (mrq2.roi()[i]) {
                object = mrq2.roj()[i];
                nhv.aav(0, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : HitPoint = " + ((SFVector3)object).y);
                if (!(((SFVector3)object).y > 214.0f)) continue;
                bl = true;
                break;
            }
            nhv.aav(4, this.getClass().getSimpleName(), "receiveResponse() Ray didnt intersect with object! Intersectiing[" + mrq2.roi()[i] + "], Result=[" + mrq2.kph() + "], Value [" + String.valueOf(mrq2.roj()[i]) + "]");
        }
        if ((sFObject = this.MessageDelegator.aad(this.aaxp)) == null) {
            nhv.aav(5, "SFTilePropertyFinder", "handleRayObjectContainmentResponse() tile " + String.valueOf(this.aaxp) + " is not on this node - terrain type unresolved");
            return;
        }
        object = sFObject.getObjectDescriptionFilename();
        if (object == null || ((String)object).lastIndexOf("_") < 0) {
            nhv.aav(5, "SFTilePropertyFinder", "handleRayObjectContainmentResponse() tile " + String.valueOf(this.aaxp) + " has no usable description filename: " + (String)object);
            return;
        }
        pxg pxg2 = (pxg)this.kyi.get(object = ((String)object).substring(((String)object).lastIndexOf("_") + 1).toLowerCase());
        if (pxg2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : OMG");
            return;
        }
        pxg2.bsl(bl);
        if (bl) {
            nhv.aav(0, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : Tile [" + pxg2.ugg() + "] is Land Tile");
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "handleRayObjectContainmentResponse() : Tile [" + pxg2.ugg() + "] is Sea Tile");
        }
        this.MessageDelegator.aoi(this.aaxp);
        this.aaxp = null;
        this.aaxl = SFTilePropertyFinder$TestingStates.IDLE;
    }
}

