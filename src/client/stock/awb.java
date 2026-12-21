// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class awb {
    public static final int gtg = 160;
    public static final int gth = 159;
    public static final int gti = 0;
    public static final int gtj = 1;
    public static final int gtk = 2;
    public static final int gtl = 3;
    public static final int gtm = 4;
    public static final int gtn = 5;
    public static final int gto = 6;
    public static final int gtp = 7;
    public static final int gtq = 1;
    public static final int gtr = 2;
    public static final int gts = 1;
    public static final int gtt = 2;
    public static final int gtu = 3;
    public static final int gtv = 1;
    public static final int gtw = 2;
    public static final int gtx = 3;
    public static final int gty = 3;
    public static final int gtz = 4;
    public static final int gua = 5;
    public static final int gub = 6;
    public static final int guc = 7;
    public static final int gud = 8;
    public static final int gue = 9;
    public static final int guf = 4;
    public static final int gug = 5;
    public static final int guh = 6;
    public static final int gui = 7;
    public static final int guj = 8;
    public static final int guk = 9;
    public static final int gul = 1;
    public static final int gum = 2;
    public static final int gun = 3;
    public static final int guo = 4;
    public static final int gup = 5;
    public static final int guq = 5;
    public static final int gur = 6;
    public static final int gus = 7;
    public static final int gut = 5;
    public static final int guu = 6;
    public static final int guv = 6;
    public static final int guw = 7;
    public static final int ded = 8;
    public static final int gux = 9;
    public static final int guy = 1;
    public static final int guz = 2;
    public static final int gva = 3;
    public static final int gvb = 4;
    public static final int gvc = 1;
    public static final int gvd = 2;
    public static final int gve = 3;
    public static final int gvf = 4;
    public static final int gvg = 5;
    public static final int gvh = 6;
    public static final int gvi = 7;
    public static final int gvj = 8;
    public static final int gvk = 9;
    public static final int gvl = 10;
    public static final int gvm = 11;
    public static final int gvn = 1;
    public static final int gvo = 2;
    public static final int gvp = 3;
    public static final int gvq = 4;
    public static final int gvr = 5;
    public static final int gvs = 6;
    public static final int gvt = 7;
    public static final int gvu = 8;
    public static final int gvv = 9;
    public static final int cljc = 10;
    public static final int gvw = 11;
    public static final int gvx = 1;
    public static final int gvy = 2;
    public static final int gvz = 3;
    public static final int gwa = 4;
    public static final int gwb = 1;
    public static final int gwc = 2;
    public static final int gwd = 1;
    public static final int gwe = 2;
    public static final int gwf = 3;
    public static final int gwg = 3;
    public static final int gwh = 4;
    public static final int gwi = 5;
    public static final int gwj = 6;
    public static final int gwk = 7;
    public static final int gwl = 3;
    public static final int gwm = 4;
    public static final int gwn = 5;
    public static final int gwo = 6;
    public static final int gwp = 7;
    public static final int gwq = 3;
    public static final int gwr = 3;
    public static final int gws = 3;
    public static final int gwt = 4;
    public static final int gwu = 5;
    public static final int gwv = 3;
    public static final int gww = 4;
    public static final int gwx = 3;
    public static final int gwy = 3;
    public static final int gwz = 4;
    public static final int gxa = 5;
    public static final int gxb = 6;
    public static final int gxc = 7;
    public static final int gxd = 5;
    public static final int gxe = 6;
    public static final int gxf = 1;
    public static final int gxg = 2;
    public static final int gxh = 1;
    public static final int gxi = 2;
    public static final int gxj = 1;
    public static final int gxk = 2;
    public static final int gxl = 3;
    public static final int gxm = 4;
    public static final int gxn = 5;
    public static final int gxo = 6;
    public static final int gxp = 7;
    public static final int gxq = 8;
    public static final int gxr = 9;
    public static final int gxs = 10;
    public static final int gxt = 11;
    public static final int gxu = 12;
    public static final int gxv = 3;
    public static final int gxw = 4;
    public static final int gxx = 1;
    public static final int gxy = 2;
    public static final int gxz = 3;
    public static final int gya = 4;
    public static final int gyb = 5;
    public static final int gyc = 6;
    public static final int gyd = 7;
    public static final int gye = 8;
    public static final int gyf = 3;
    public static final int gyg = 4;
    public static final int gyh = 3;
    public static final int gyi = 4;
    public static final int gyj = 1;
    public static final int gyk = 2;
    public static final int cmda = 3;
    public static final int gyl = 4;

    private awb() {
    }

    public static final String aaa(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n) {
        if (sFStateObjectConstants$StateObjectTypes == null) {
            nhv.aav(5, "SFPropertyIDConstants", "getFixedPropertyName() StateObjectType is null.");
            return null;
        }
        if (n <= 0) {
            nhv.aav(5, "SFPropertyIDConstants", "getFixedPropertyName() PropertyID is invalid.");
            return null;
        }
        if (n >= 159) {
            nhv.aav(5, "SFPropertyIDConstants", "getFixedPropertyName() PropertyID is invalid.");
            return null;
        }
        awk awk2 = new awm(null).aaa(sFStateObjectConstants$StateObjectTypes, null);
        if (awk2 == null) {
            nhv.aav(5, "SFPropertyIDConstants", "getFixedPropertyName() SO is null.");
            return null;
        }
        return awk2.ald(n);
    }
}

