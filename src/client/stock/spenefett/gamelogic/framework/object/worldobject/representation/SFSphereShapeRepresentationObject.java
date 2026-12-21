// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.worldobject.representation;

import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject$RepresentationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class SFSphereShapeRepresentationObject
extends duw {
    private SFSphereShapeRepresentationObject$RepresentationTypes aaci = SFSphereShapeRepresentationObject$RepresentationTypes.NORMAL;
    private float Radius = 10.0f;
    private SFGUID aacj;
    private boolean aack = false;

    public SFSphereShapeRepresentationObject() {
        switch (this.aaci.ordinal()) {
            case 0: {
                this.ObjectDescriptionFilename = "gizmos\\gizmo_arrows01.xml";
                break;
            }
            case 1: {
                this.ObjectDescriptionFilename = "gizmos\\gizmo_clan_city_marker_01.xml";
            }
        }
        this.ObjectType = 106;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jzs();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.aack) {
            this.jzs();
            this.aack = false;
        }
    }

    @Override
    public void aaa(mrx mrx2) {
        super.aaa(mrx2);
        this.jzs();
    }

    @Override
    public void aaa(mtk mtk2) {
        super.aaa(mtk2);
        this.jzs();
    }

    private void jzs() {
        if (this.aacj != null) {
            this.jzt();
        }
        this.aacj = this.MessageDelegator.kbu();
        dve dve2 = new dve();
        dve2.setGUID(this.aacj);
        dve2.cfd(1);
        dve2.setScale(1.0f);
        dve2.apk(0.0f);
        dve2.apl(0.0f);
        dve2.apm(0.0f);
        dve2.setRadius(this.Radius);
        dve2.apj(0.0f);
        dve2.cfc(0);
        dve2.cfb(0);
        dve2.cez(20);
        dve2.cfa(20);
        dve2.setPosition(new SFVector3(this.Position));
        dve2.setRotation(new nir(this.Rotation));
        this.MessageDelegator.aaa(dve2);
    }

    private void jzt() {
        if (this.aacj != null) {
            this.MessageDelegator.aoi(this.aacj);
            this.aacj = null;
        }
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
        this.aack = true;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.jzt();
    }
}

