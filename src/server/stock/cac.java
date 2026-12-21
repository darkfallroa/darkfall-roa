// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class cac {
    public static final int dsn = 160;
    public static final int dso = 159;
    public static final int dsp = 0;
    public static final int dsq = 1;
    public static final int dsr = 2;
    public static final int dss = 3;
    public static final int dst = 4;
    public static final int dsu = 5;
    public static final int dsv = 6;
    public static final int dsw = 7;
    public static final int uX = 1;
    public static final int dsx = 2;
    public static final int dsy = 1;
    public static final int dsz = 2;
    public static final int dsA = 3;
    public static final int dsB = 1;
    public static final int dsC = 2;
    public static final int dsD = 3;
    public static final int dsE = 3;
    public static final int dsF = 4;
    public static final int dsG = 5;
    public static final int dsH = 6;
    public static final int dsI = 7;
    public static final int dsJ = 8;
    public static final int dsK = 9;
    public static final int dsL = 4;
    public static final int dsM = 5;
    public static final int dsN = 6;
    public static final int dsO = 7;
    public static final int dsP = 8;
    public static final int dsQ = 9;
    public static final int dsR = 1;
    public static final int dsS = 2;
    public static final int dsT = 3;
    public static final int dsU = 4;
    public static final int dsV = 5;
    public static final int dsW = 5;
    public static final int dsX = 6;
    public static final int dsY = 7;
    public static final int dsZ = 5;
    public static final int dta = 6;
    public static final int dtb = 6;
    public static final int dtc = 7;
    public static final int dtd = 8;
    public static final int dte = 1;
    public static final int dtf = 2;
    public static final int dtg = 3;
    public static final int dth = 4;
    public static final int dti = 1;
    public static final int dtj = 2;
    public static final int dtk = 3;
    public static final int dtl = 4;
    public static final int dtm = 5;
    public static final int dtn = 6;
    public static final int dto = 7;
    public static final int dtp = 8;
    public static final int dtq = 9;
    public static final int dtr = 10;
    public static final int dts = 11;
    public static final int dtt = 1;
    public static final int dtu = 2;
    public static final int dtv = 3;
    public static final int dtw = 4;
    public static final int dtx = 5;
    public static final int dty = 6;
    public static final int dtz = 7;
    public static final int dtA = 8;
    public static final int dtB = 9;
    public static final int dtC = 10;
    public static final int dtD = 1;
    public static final int dtE = 2;
    public static final int dtF = 3;
    public static final int dtG = 4;
    public static final int dtH = 1;
    public static final int dtI = 2;
    public static final int dtJ = 1;
    public static final int dtK = 2;
    public static final int dtL = 3;
    public static final int dtM = 3;
    public static final int dtN = 4;
    public static final int dtO = 5;
    public static final int dtP = 6;
    public static final int dtQ = 7;
    public static final int dtR = 3;
    public static final int dtS = 3;
    public static final int dtT = 4;
    public static final int dtU = 5;
    public static final int dtV = 3;
    public static final int dtW = 4;
    public static final int dtX = 3;
    public static final int dtY = 3;
    public static final int dtZ = 4;
    public static final int dua = 5;
    public static final int dub = 6;
    public static final int duc = 7;
    public static final int dud = 5;
    public static final int due = 6;
    public static final int duf = 1;
    public static final int dug = 2;
    public static final int duh = 1;
    public static final int dui = 2;
    public static final int duj = 1;
    public static final int duk = 2;
    public static final int dul = 3;
    public static final int dum = 4;
    public static final int dun = 5;
    public static final int duo = 6;
    public static final int dup = 7;
    public static final int duq = 8;
    public static final int dur = 9;
    public static final int dus = 10;
    public static final int dut = 11;
    public static final int duu = 12;
    public static final int duv = 3;
    public static final int duw = 4;
    public static final int dux = 1;
    public static final int duy = 2;
    public static final int duz = 3;
    public static final int duA = 4;
    public static final int duB = 5;
    public static final int duC = 6;
    public static final int duD = 3;
    public static final int duE = 4;
    public static final int duF = 3;
    public static final int duG = 4;

    private cac() {
    }

    public static final String a(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n2) {
        if (sFStateObjectConstants$StateObjectTypes == null) {
            dkh.c(5, "SFPropertyIDConstants", "getFixedPropertyName() StateObjectType is null.");
            return null;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFPropertyIDConstants", "getFixedPropertyName() PropertyID is invalid.");
            return null;
        }
        if (n2 >= 159) {
            dkh.c(5, "SFPropertyIDConstants", "getFixedPropertyName() PropertyID is invalid.");
            return null;
        }
        gct gct2 = new idd(null).a(sFStateObjectConstants$StateObjectTypes, null);
        if (gct2 == null) {
            dkh.c(5, "SFPropertyIDConstants", "getFixedPropertyName() SO is null.");
            return null;
        }
        return gct2.av(n2);
    }
}

