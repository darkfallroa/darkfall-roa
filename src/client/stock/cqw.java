// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFVector3;

public class cqw {
    public static void aaq(SFPhysicalObject sFPhysicalObject) {
        if (SFResourceConstants.bur(sFPhysicalObject.getResourceType())) {
            cqw.aas(sFPhysicalObject);
        }
    }

    public static void aar(SFPhysicalObject sFPhysicalObject) {
    }

    private static void aas(SFPhysicalObject sFPhysicalObject) {
        agj agj2;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (!sFPhysicalObject.gvu()) {
            return;
        }
        afm afm2 = sFPhysicalObject.gvz().acx(10976);
        if (afm2 == null) {
            agj2 = new agj();
            agj2.setType(10976);
            agj2.aat(new SFVector3(sFVector3));
            sFPhysicalObject.gvz().aab(agj2);
            afm2 = agj2;
        }
        if (!(afm2 instanceof agj)) {
            nhv.aav(5, "SFPhysicalObjectSetup", "initTreasureMap(): MAP_POSITION isn't a Vector3 attribute");
            assert (false);
            return;
        }
        agj2 = (agj)afm2;
        if (agj2.aqe() == null) {
            nhv.aav(5, "SFPhysicalObjectSetup", "initTreasureMap(): MAP_POSITION attribute contains null Vector3");
            agj2.aat(new SFVector3(sFVector3));
        }
        if (nle.aaj(agj2.aqe(), sFVector3)) {
            gop gop2 = (gop)sFPhysicalObject.getMessageDelegator().aap(6165, sFPhysicalObject.getGUID(), net.bozq);
            sFPhysicalObject.getMessageDelegator().abc(gop2);
        }
    }
}

