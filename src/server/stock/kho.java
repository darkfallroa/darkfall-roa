// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class kho {
    public static void u(gcu gcu2) {
        if (lft.Ko(gcu2.br())) {
            kho.w(gcu2);
        }
    }

    public static void v(gcu gcu2) {
    }

    private static void w(gcu gcu2) {
        avv avv2;
        if (!gcu2.isServerObject()) {
            return;
        }
        dsy dsy2 = gcu2.baZ().js(10976);
        if (dsy2 == null) {
            avv2 = new avv();
            avv2.setType(10976);
            avv2.M(new SFVector3(SFVector3.ZERO));
            gcu2.baZ().d(avv2);
            dsy2 = avv2;
        }
        if (!(dsy2 instanceof avv)) {
            dkh.c(5, "SFPhysicalObjectSetup", "initTreasureMap(): MAP_POSITION isn't a Vector3 attribute");
            assert (false);
            return;
        }
        avv2 = (avv)dsy2;
        if (avv2.FD() == null) {
            dkh.c(5, "SFPhysicalObjectSetup", "initTreasureMap(): MAP_POSITION attribute contains null Vector3");
            avv2.M(new SFVector3(SFVector3.ZERO));
        }
        if (eoq.f(avv2.FD(), SFVector3.ZERO)) {
            hlu hlu2 = (hlu)gcu2.getMessageDelegator().a(6165, gcu2.getGUID(), bvd.cWp);
            gcu2.getMessageDelegator().d(hlu2);
        }
    }
}

