// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class nih {
    public static final int btkk = 1;
    public static final int btkl = 2;
    public static final int btkm = 4;
    public static final int btkn = 8;
    public static final int btko = 16;
    public static final int btkp = 32;
    public static final int btkq = 64;
    public static final int btkr = 128;
    public static final int btks = 256;
    public static final int btkt = 512;
    public static final int btku = 1024;
    public static final int btkv = 2048;
    public static final int btkw = 4096;
    public static final int btkx = 8192;
    public static final int btky = 16384;
    public static final int btkz = 32768;
    public static final int btla = 65536;
    public static final int btlb = 131072;
    public static final int btlc = 262144;
    public static final int btld = 524288;
    public static final int btle = 0x100000;
    public static final int btlf = -1;
    public static final int btlg = -1966273;
    public static final int btlh = 2015168;
    public static final int btli = 40480;
    public static final int btlj = 14;
    public static final int btlk = 786496;
    public static final int btll = 2040030;
    public static final int btlm = 0;
    public static final int btln = 1;
    public static final int btlo = 2;
    public static final int btlp = 3;
    public static final int btlq = 4;
    public static final int cjwt = 256;
    private static Map btlr = ner.rzk();
    private static boolean btls = true;

    public static final int dxt(int n) {
        if (btls) {
            Integer n2 = (Integer)btlr.get(n);
            if (n2 != null) {
                return n2;
            }
            int n3 = nih.dxu(n);
            btlr.put(n, n3);
            return n3;
        }
        return nih.dxu(n);
    }

    private static final int dxu(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.utq)) {
            return 2;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uub)) {
            return 3;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uco)) {
            return 1;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uch)) {
            return 1;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucd)) {
            return 1;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucw)) {
            return 4;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucg)) {
            return 0;
        }
        assert (false) : "Unknown ResourceType for enums: " + SFGamelogicInfo.sby().dww(n);
        return 1;
    }
}

