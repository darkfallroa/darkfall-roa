// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public final class rep {
    public static final String cmdk = "ff32.lvl";
    private static final String cmdl = "ff32_edge_";
    private static final String cmdm = "end_of_world_tile_";
    private static volatile req cmdn;
    private static final String[] cmdo;

    private rep() {
    }

    public static boolean wmo() {
        if (rep.wmr() || rep.wms()) {
            return true;
        }
        req req2 = rep.wmt();
        return req2 != null && req2.cmdq;
    }

    public static boolean wmp() {
        if (rep.wmr() || rep.wms()) {
            return true;
        }
        req req2 = rep.wmt();
        return req2 != null && req2.cmdq && req2.cmdr;
    }

    public static nem wmq() {
        ngk ngk2;
        nem nem2 = new nem();
        nem2.bopt = new SFVector3(SFDarkfallConfig.bpki);
        nem2.bopu = new SFVector3(SFDarkfallConfig.bpkj);
        if (rep.wmp() && (ngk2 = SFDarkfallConfig.cry("ff32")) != null) {
            float f = SFDarkfallConfig.bpkg.x;
            float f2 = SFDarkfallConfig.bpkg.z;
            nem2.bopt.x = (float)(ngk2.qdc() - SFDarkfallConfig.bpke.X) * f;
            nem2.bopu.x = nem2.bopt.x + f;
            nem2.bopu.z = (float)(SFDarkfallConfig.bpke.btfs - ngk2.qdd()) * f2;
            nem2.bopt.z = nem2.bopu.z - f2;
        }
        nem2.bopt.x += 1.0f;
        nem2.bopt.z += 1.0f;
        nem2.bopu.x -= 1.0f;
        nem2.bopu.z -= 1.0f;
        return nem2;
    }

    public static boolean alh(SFVector3 sFVector3) {
        if (sFVector3 == null || rep.wmo()) {
            return false;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            return false;
        }
        for (String string2 : cmdo) {
            if (!string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private static boolean wmr() {
        return nju.cjmg && nju.cjmp != null && "ff32".equalsIgnoreCase(nju.cjmp.trim());
    }

    private static boolean wms() {
        SFClientStateInfo sFClientStateInfo = SFClientStateInfo.kaj();
        if (sFClientStateInfo == null || !sFClientStateInfo.xqy()) {
            return false;
        }
        for (String string : sFClientStateInfo.xqx().split(",")) {
            if (!"ff32".equalsIgnoreCase(string.trim())) continue;
            return true;
        }
        return false;
    }

    private static req wmt() {
        String string = SFDarkfallConfig.bpks;
        if (string == null) {
            return null;
        }
        req req2 = cmdn;
        if (req2 != null && req2.cmdp.equals(string)) {
            return req2;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(string);
        if (cgb2 == null || cgb2.fux() == null) {
            return null;
        }
        boolean bl = false;
        boolean bl2 = true;
        for (cfp cfp2 : cgb2.fux()) {
            String string2;
            String string3 = string2 = cfp2 == null || cfp2.fuc() == null ? "" : cfp2.fuc().toLowerCase();
            if (string2.equals(cmdk)) {
                bl = true;
                continue;
            }
            if (string2.startsWith(cmdl) || string2.startsWith(cmdm)) continue;
            bl2 = false;
        }
        cmdn = req2 = new req(string, bl, bl2);
        return req2;
    }

    static {
        cmdo = new String[]{"ee31", "ee32", "ff31", "ff32"};
    }
}

