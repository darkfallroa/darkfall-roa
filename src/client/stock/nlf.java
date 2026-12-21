// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class nlf {
    private static final nhw buad = new nhw("Util");
    public static final DecimalFormatSymbols buae = new DecimalFormatSymbols(Locale.US);
    private static final Map buaf = new HashMap();

    public static String cea(String string) {
        if (string == null) {
            return null;
        }
        return string.replace('\u202f', ' ').replace('\u00a0', ' ');
    }

    public static final boolean aai(dhf dhf2, int n) {
        deh deh2 = dhc.aeb(dhf2.aod(), n);
        if (deh2 == null) {
            return false;
        }
        return dhc.aaf(dhf2, deh2);
    }

    public static final boolean aaj(dhf dhf2, int n) {
        if (dhf2 == null || n == -1) {
            return false;
        }
        if (!dhc.aab(dhf2, n)) {
            return false;
        }
        deh deh2 = dhc.aeb(dhf2.aod(), n);
        if (deh2 == null) {
            return false;
        }
        ddz[] ddzArray = dhc.aac(dhf2, deh2);
        if (ddzArray == null) {
            return false;
        }
        int[] nArray = dhc.aaa(dhf2, deh2);
        if (nArray == null) {
            return false;
        }
        if (ddzArray.length != nArray.length) {
            return false;
        }
        for (int i = 0; i < ddzArray.length; ++i) {
            if (nArray[i] >= ddzArray[i].gjm) continue;
            return false;
        }
        return true;
    }

    public static final boolean aaa(nky nky2, dhf dhf2, cfm cfm2) {
        cfm cfm3 = (cfm)nky2.abw(cfm2);
        if (cfm3 == null) {
            return nlf.aaj(dhf2, cfm2.getType());
        }
        while (cfm3 != null) {
            if (nlf.aaa(nky2, dhf2, cfm3)) {
                return true;
            }
            cfm3 = (cfm)nky2.abx(cfm3);
        }
        return false;
    }

    public static final afm[] dyn(int n) {
        dem dem2 = SFResourceConstants.bsp(n);
        if (dem2 == null) {
            return new afm[0];
        }
        assert (dem2.ubt == n);
        return dem2.bpj();
    }

    private static byte[] btg(String string) {
        byte[] byArray = lqq.bev(string);
        if (byArray == null) {
            throw new FileNotFoundException(string);
        }
        return byArray;
    }

    private static final nei bth(String string) {
        lqm lqm2 = new lqm();
        byte[] byArray = nlf.btg(string);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        lqm2.aaa(byteArrayInputStream);
        if (lqm2.qlq() != 1) {
            throw new Exception(string + " is not one-bit-per-pixel!");
        }
        return lqm2.qls();
    }

    public static final nei bti(String string) {
        nei nei2 = (nei)buaf.get(string);
        if (nei2 == null) {
            nei2 = nlf.bth(string);
        }
        buaf.put(string, nei2);
        return nei2;
    }

    public static final nei btj(String string) {
        try {
            return nlf.bti(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            return null;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

