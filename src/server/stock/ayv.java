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

public class ayv {
    private static final aej aP = new aej("Util");
    public static final DecimalFormatSymbols brb = new DecimalFormatSymbols(Locale.US);
    private static final Map brc = new HashMap();

    public static final boolean a(kor kor2, int n2) {
        if (kor2 == null || n2 == -1) {
            return false;
        }
        if (!euj.g(kor2, n2)) {
            return false;
        }
        aax aax2 = euj.aN(kor2.gQ(), n2);
        if (aax2 == null) {
            return false;
        }
        hou[] houArray = euj.n(kor2, aax2);
        if (houArray == null) {
            return false;
        }
        int[] nArray = euj.l(kor2, aax2);
        if (nArray == null) {
            return false;
        }
        if (houArray.length != nArray.length) {
            return false;
        }
        for (int i2 = 0; i2 < houArray.length; ++i2) {
            if (nArray[i2] >= houArray[i2].jW) continue;
            return false;
        }
        return true;
    }

    public static final boolean a(ge ge2, kor kor2, amb amb2) {
        amb amb3 = (amb)ge2.a(amb2);
        if (amb3 == null) {
            return ayv.a(kor2, amb2.getType());
        }
        while (amb3 != null) {
            if (ayv.a(ge2, kor2, amb3)) {
                return true;
            }
            amb3 = (amb)ge2.b(amb3);
        }
        return false;
    }

    public static final dsy[] gF(int n2) {
        ltj ltj2 = lft.JF(n2);
        if (ltj2 == null) {
            return new dsy[0];
        }
        assert (ltj2.ResourceType == n2);
        return ltj2.ey();
    }

    private static byte[] dd(String string) {
        byte[] byArray = kqo.qD(string);
        if (byArray == null) {
            throw new FileNotFoundException(string);
        }
        return byArray;
    }

    private static final kyi de(String string) {
        hpg hpg2 = new hpg();
        byte[] byArray = ayv.dd(string);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        hpg2.read(byteArrayInputStream);
        if (hpg2.btX() != 1) {
            throw new Exception(string + " is not one-bit-per-pixel!");
        }
        return hpg2.btZ();
    }

    public static final kyi df(String string) {
        kyi kyi2 = (kyi)brc.get(string);
        if (kyi2 == null) {
            kyi2 = ayv.de(string);
        }
        brc.put(string, kyi2);
        return kyi2;
    }

    public static final kyi dg(String string) {
        try {
            return ayv.df(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            return null;
        }
        catch (Exception exception) {
            return null;
        }
    }
}

