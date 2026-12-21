// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gui.darkfall.SFGuiDarkfall$CombatColor;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public final class rol {
    private static final double cpbn = 20.0;
    private static final float cpbo = 2.0f;
    private static final float cpbp = 4.0f;
    private static final float cpbq = 60.0f;
    private static final float cpbr = 3600.0f;
    private static final int cpbs = 16;
    private static final int cpbt = 12;
    private static final double cpbu = 0.25;
    private static final float cpbv = 2.15f;
    private static final float cpbw = 1.0f;
    private static final String cpbx = "mob_healthbar_heights.txt";
    private static final long cpby = 500L;
    private static final float cpbz = 120.0f;
    private static final float cpca = 7.5f;
    private static final float cpcb = 1.0f;
    private static final float cpcc = 12.0f;
    private static final float cpcd = 0.82f;
    private static final float cpce = 1.0f;
    private static final float cpcf = 0.75f;
    private static final float cpcg = 2.0f;
    private static final String cpch = "gui/progressbar/resizable/background_middle.dds";
    private static final float cpci = 32.0f;
    private static final float cpcj = 16.0f;
    private static final String cpck = "gui/progressbar/resizable/foreground.dds";
    private static final float cpcl = 4.0f;
    private static final float cpcm = 16.0f;
    private static final float cpcn = 0.0035f;
    private static final float cpco = 0.0045f;
    private static final float cpcp = 0.0055f;
    private static final float cpcq = 16.0f;
    private static final float cpcr = 3.0f;
    private static final float cpcs = 1.0f;
    private static final float cpct = 3.0f;
    private static final float cpcu = 2.0f;
    private static final float cpcv = 32.0f;
    private static final SFColorRGBA cpcw = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.6f);
    private static final SFColorRGBA cpcx = new SFColorRGBA(0.055f, 0.055f, 0.07f, 0.95f);
    private static final SFColorRGBA cpcy = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.92f);
    private static final SFColorRGBA cpcz = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.12f);
    static final SFColorRGBA cpda = new SFColorRGBA(0.47058824f, 0.45882353f, 0.42745098f, 1.0f);
    private static final String cpdb = "Arial";
    private static final int cpdc = 12;
    private static final int cpdd = 700;
    private static final int cpde = 11;
    private static final int cpdf = 600;
    private static final SFColorRGBA cpdg = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final SFColorRGBA cpdh = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final SFColorRGBA cpdi = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.8f);
    private static final float cpdj = 6.0f;
    private static final float cpdk = 30.0f;
    private static final float cpdl = 32.0f;
    private static final float cpdm = 0.005f;
    private static final float cpdn = 0.0062f;
    private static final float cpdo = 0.0055f;
    private static final float cpdp = 0.006f;
    private static final float cpdq = 0.0065f;
    private static final float cpdr = 0.0065f;
    private static final float cpds = 0.007f;
    private static final float cpdt = 0.0075f;
    private static final Map cpdu = new HashMap();
    private static final Map cpdv = new HashMap();
    private static final Map cpdw = new HashMap();
    private static final SFColorRGBA cpdx = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.75f);
    private static final SFColorRGBA cpdy = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.9f);
    private static final SFColorRGBA cpdz = new SFColorRGBA(1.0f, 0.19607843f, 0.19607843f, 1.0f);
    private static final rtv cpea = new rtv(cpdz);
    private final Map cpeb = new HashMap();
    private float cpec = 2.15f;
    private float cped = 1.0f;
    private float cpee = 120.0f;
    private float cpef = 7.5f;
    private double cpeg = 20.0;
    private long cpeh;
    private long cpei;
    private double cpej;
    private final Map cpek = new HashMap();
    private final SFSpecialEffectAtomFactory cpel = new SFSpecialEffectAtomFactory();
    private final ekm cpem;
    private rok cpen;
    private static float cpeo = -1.0f;

    public rol(ekm ekm2) {
        this.cpem = ekm2;
        try {
            this.cpen = new rok();
            this.cpen.setGUID(this.cpem.kbu());
            this.cpem.aaa(this.cpen);
        }
        catch (Throwable throwable) {
            this.cpen = null;
        }
    }

    public void aal(SFVector3 sFVector3, double d) {
        try {
            if (sFVector3 == null || !rol.xiu()) {
                return;
            }
            ctn ctn2 = this.anf(sFVector3);
            if (ctn2 == null) {
                return;
            }
            SFGUID sFGUID = ctn2.getGUID();
            if (sFGUID == null) {
                return;
            }
            rom rom2 = (rom)this.cpek.get(sFGUID);
            if (rom2 == null) {
                if (this.cpek.size() >= 16 && !this.xix()) {
                    return;
                }
                rom2 = new rom();
                this.cpek.put(sFGUID, rom2);
            }
            rom2.cchy = d;
            rom2.cpfo = true;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static boolean xiu() {
        try {
            if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
                return true;
            }
            return SFGuiManagerDarkfall.aoff.mkz().anvb.xte().sse();
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private static SFColorRGBA xiv() {
        try {
            if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
                return cpdz;
            }
            return cpea.aaa((SFGuiDarkfall$CombatColor)SFGuiManagerDarkfall.aoff.mkz().anvb.xsr().sss(), 1.0f);
        }
        catch (Throwable throwable) {
            return cpdz;
        }
    }

    private static boolean xiw() {
        try {
            if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
                return true;
            }
            return SFGuiManagerDarkfall.aoff.mkz().anvb.xtf().sse();
        }
        catch (Throwable throwable) {
            return true;
        }
    }

    private boolean xix() {
        for (Map.Entry entry : this.cpek.entrySet()) {
            if (((rom)entry.getValue()).cpfo) continue;
            this.aah((rom)entry.getValue());
            this.cpek.remove(entry.getKey());
            return true;
        }
        return false;
    }

    private void amx(double d) {
        SFVector3 sFVector3;
        if (!rol.xiw()) {
            return;
        }
        if (d - this.cpej < 0.25) {
            return;
        }
        this.cpej = d;
        dou dou2 = SFSpecialEffect.getSpecialEffectCameraManager();
        SFVector3 sFVector32 = sFVector3 = dou2 == null ? null : dou2.getCameraReadOnlyPosition();
        if (sFVector3 == null) {
            return;
        }
        dxg dxg2 = this.cpem.kbw();
        if (dxg2 == null) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = dxg2.kbs();
        if (sFObjectSpaceManager == null) {
            return;
        }
        Map map2 = sFObjectSpaceManager.aby();
        if (map2 == null) {
            return;
        }
        for (dxg dxg3 : map2.values()) {
            Collection collection;
            if (dxg3 == null || (collection = dxg3.kbr()) == null) continue;
            Object[] objectArray = collection.toArray();
            for (int i = 0; i < objectArray.length; ++i) {
                float f;
                float f2;
                float f3;
                SFVector3 sFVector33;
                ctn ctn2;
                SFGUID sFGUID;
                if (!(objectArray[i] instanceof ctn) || (sFGUID = (ctn2 = (ctn)objectArray[i]).getGUID()) == null || this.cpek.containsKey(sFGUID)) continue;
                if (this.cpek.size() >= 12) {
                    return;
                }
                if (rol.abh(ctn2) <= 0.0f) continue;
                cjc cjc2 = ctn2.gdz();
                SFVector3 sFVector34 = sFVector33 = cjc2 == null ? null : cjc2.gav();
                if (sFVector33 == null || (f3 = sFVector33.x - sFVector3.x) * f3 + (f2 = sFVector33.y - sFVector3.y) * f2 + (f = sFVector33.z - sFVector3.z) * f > 3600.0f) continue;
                this.cpek.put(sFGUID, new rom());
            }
        }
    }

    private static void aaa(rom rom2, SFPhysicalObject sFPhysicalObject, double d) {
        float f;
        float f2 = rol.abh(sFPhysicalObject);
        if (f2 <= 0.0f) {
            rom2.cpfd = 0.0f;
            rom2.cpff = -1.0f;
            return;
        }
        int n = rol.abg(sFPhysicalObject);
        if (n != rom2.cpfg) {
            rom2.cpfg = n;
            rom2.cpfh = n > 0 ? rol.fgx(n) : "";
            rom2.cpfi = rol.cmq(rom2.cpfh);
            rom2.cpfj = rol.fgy(n);
            rom2.cpfk = rol.fgz(n);
            if (rom2.cpez != null) {
                rom2.cpez.setText(rom2.cpfh);
                rom2.cpfa.setText(rom2.cpfh);
            }
        }
        if (rom2.cpfd != f2) {
            rom2.cpfd = f2;
            rom2.cpfe = d;
        }
        float f3 = (f = rol.abf(sFPhysicalObject)) > 0.0f ? (float)(((double)f2 - ((double)f - d)) / (double)f2) : (float)((d - rom2.cpfe) / (double)f2);
        rom2.cpff = rol.aax(f3, 0.0f, 1.0f);
        rom2.cpfm = f2 * (1.0f - rom2.cpff);
    }

    private static float abf(SFPhysicalObject sFPhysicalObject) {
        try {
            if (sFPhysicalObject.gvu() || !sFPhysicalObject.gvx().acw(12896)) {
                return 0.0f;
            }
            return sFPhysicalObject.gvx().adf(12896);
        }
        catch (Throwable throwable) {
            return 0.0f;
        }
    }

    private static int abg(SFPhysicalObject sFPhysicalObject) {
        try {
            if (sFPhysicalObject.gvu() || !sFPhysicalObject.gvx().acw(12912)) {
                return 0;
            }
            return sFPhysicalObject.gvx().adj(12912);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    public static String fgx(int n) {
        if (n <= 0) {
            return "";
        }
        Integer n2 = n;
        String string = (String)cpdu.get(n2);
        if (string != null) {
            return string;
        }
        String string2 = "";
        try {
            String string3 = SFGamelogicInfo.sbz().dww(n);
            if (string3 != null && string3.length() > 0) {
                String string4 = new nmc(string3).fjh();
                string2 = string4 != null && string4.length() > 0 && !string4.equals(string3) ? string4 : (string3.startsWith("s_") ? string3.substring(2) : string3).replace('_', ' ');
            }
        }
        catch (Throwable throwable) {
            string2 = "";
        }
        cpdu.put(n2, string2);
        return string2;
    }

    public static SFColorRGBA fgy(int n) {
        if (n <= 0) {
            return cpda;
        }
        Integer n2 = n;
        SFColorRGBA sFColorRGBA = (SFColorRGBA)cpdv.get(n2);
        if (sFColorRGBA != null) {
            return sFColorRGBA;
        }
        SFColorRGBA sFColorRGBA2 = cpda;
        try {
            int n3 = n;
            for (int i = 0; i < 8 && n3 > 0; ++i) {
                SFColorRGBA sFColorRGBA3;
                String string = SFGamelogicInfo.sbz().dww(n3);
                SFColorRGBA sFColorRGBA4 = sFColorRGBA3 = string == null ? null : rol.cmp(string);
                if (sFColorRGBA3 != null) {
                    sFColorRGBA2 = sFColorRGBA3;
                    break;
                }
                n3 = SFGamelogicInfo.sbz().dxi(n3);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        cpdv.put(n2, sFColorRGBA2);
        return sFColorRGBA2;
    }

    private static SFColorRGBA cmp(String string) {
        if (!string.endsWith("_Spells")) {
            return null;
        }
        String string2 = string.toLowerCase();
        if (string2.contains("fire")) {
            return rol.acc(187, 89, 34);
        }
        if (string2.contains("water")) {
            return rol.acc(54, 122, 175);
        }
        if (string2.contains("air")) {
            return rol.acc(102, 119, 136);
        }
        if (string2.contains("earth")) {
            return rol.acc(92, 127, 49);
        }
        if (string2.contains("necromancy")) {
            return rol.acc(155, 83, 209);
        }
        if (string2.contains("greater")) {
            return rol.acc(143, 112, 47);
        }
        if (string2.contains("lesser")) {
            return rol.acc(70, 121, 162);
        }
        if (string2.contains("wild")) {
            return rol.acc(207, 66, 84);
        }
        if (string2.contains("arcane")) {
            return rol.acc(148, 93, 189);
        }
        if (string2.contains("witchcraft")) {
            return rol.acc(76, 129, 69);
        }
        if (string2.contains("chant")) {
            return rol.acc(130, 116, 75);
        }
        return cpda;
    }

    private static SFColorRGBA acc(int n, int n2, int n3) {
        return new SFColorRGBA((float)n / 255.0f, (float)n2 / 255.0f, (float)n3 / 255.0f, 1.0f);
    }

    private static float cmq(String string) {
        if (string == null || string.length() == 0) {
            return 0.0f;
        }
        try {
            SFSize sFSize = SFJNIUtils.bvkt.getSinglelineTextSize(cpdb, 12, 700, false, string);
            if (sFSize != null && sFSize.W > 0) {
                return sFSize.W;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return (float)string.length() * 7.2000003f;
    }

    private static float xiy() {
        if (cpeo > 0.0f) {
            return cpeo;
        }
        float f = 20.400002f;
        try {
            SFSize sFSize = SFJNIUtils.bvkt.getSinglelineTextSize(cpdb, 12, 700, false, "Ag0.9");
            if (sFSize != null && sFSize.H > 0) {
                cpeo = f = (float)sFSize.H;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return f;
    }

    public static String fgz(int n) {
        if (n <= 0) {
            return "";
        }
        Integer n2 = n;
        String string = (String)cpdw.get(n2);
        if (string != null) {
            return string;
        }
        String string2 = "";
        try {
            nkh nkh2;
            ngx ngx2 = SFGamelogicInfo.sbz().dxj(n);
            if (ngx2 instanceof njq && (nkh2 = ((njq)ngx2).fja()) != null && nkh2.btxv != null && nkh2.btxv.indexOf(47) >= 0) {
                string2 = nkh2.btxv.replace("//", "/");
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        cpdw.put(n2, string2);
        return string2;
    }

    private static float abh(SFPhysicalObject sFPhysicalObject) {
        try {
            if (sFPhysicalObject.gvu() || !sFPhysicalObject.gvx().acw(12880)) {
                return 0.0f;
            }
            return sFPhysicalObject.gvx().adf(12880);
        }
        catch (Throwable throwable) {
            return 0.0f;
        }
    }

    public void aej(double d) {
        try {
            if (!rol.xiu()) {
                if (!this.cpek.isEmpty()) {
                    for (rom rom2 : this.cpek.values()) {
                        this.aah(rom2);
                    }
                    this.cpek.clear();
                }
                return;
            }
            this.xiz();
            this.amx(d);
            dou dou2 = SFSpecialEffect.getSpecialEffectCameraManager();
            if (dou2 == null || dou2.jcs() == null) {
                return;
            }
            SFVector3 sFVector3 = dou2.getCameraReadOnlyPosition();
            Iterator iterator = this.cpek.entrySet().iterator();
            while (iterator.hasNext()) {
                SFVector3 sFVector32;
                Map.Entry entry = iterator.next();
                rom rom3 = (rom)entry.getValue();
                rom3.cldg = false;
                if (rom3.cpfo && d - rom3.cchy >= this.cpeg) {
                    this.aah(rom3);
                    iterator.remove();
                    continue;
                }
                SFPhysicalObject sFPhysicalObject = this.bwo((SFGUID)entry.getKey());
                if (sFPhysicalObject == null) {
                    this.aah(rom3);
                    iterator.remove();
                    continue;
                }
                cjc cjc2 = sFPhysicalObject.gdz();
                SFVector3 sFVector33 = sFVector32 = cjc2 == null ? null : cjc2.gav();
                if (sFVector32 == null) {
                    this.aah(rom3);
                    iterator.remove();
                    continue;
                }
                if (rol.aaj(cjc2)) {
                    this.aah(rom3);
                    iterator.remove();
                    continue;
                }
                float f = rol.abj(sFPhysicalObject);
                if (rom3.cpfo && f < 0.0f) continue;
                rom3.cpfr = rol.aax(cjc2.gaz(), 0.75f, 2.0f);
                rom3.cpfs = f;
                rom3.cpfp = sFPhysicalObject;
                if (!(rom3.cpfo || !(rol.abh(sFPhysicalObject) <= 0.0f) && rol.xiw())) {
                    this.aah(rom3);
                    iterator.remove();
                    continue;
                }
                if (this.cpen != null) {
                    this.cpen.abe(sFPhysicalObject);
                }
                rol.aaa(rom3, sFPhysicalObject, d);
                SFVector3 sFVector34 = new SFVector3(sFVector32);
                sFVector34.y += this.abi(sFPhysicalObject);
                rom3.cpfq = sFVector34;
                rom3.clde = Float.MAX_VALUE;
                if (sFVector3 != null) {
                    float f2 = sFVector34.x - sFVector3.x;
                    float f3 = sFVector34.y - sFVector3.y;
                    float f4 = sFVector34.z - sFVector3.z;
                    rom3.clde = f2 * f2 + f3 * f3 + f4 * f4;
                }
                rom3.cldg = true;
            }
            for (rom rom3 : this.cpek.values()) {
                if (!rom3.cldg) continue;
                this.aaa(rom3, dou2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void xiz() {
        try {
            double d;
            float f;
            float f2;
            float f3;
            float f4;
            HashMap<Integer, Float> hashMap;
            block22: {
                long l = System.currentTimeMillis();
                if (l - this.cpeh < 500L) {
                    return;
                }
                this.cpeh = l;
                File file = new File(cpbx);
                if (!file.isFile()) {
                    if (this.cpei != 0L) {
                        this.cpei = 0L;
                        this.cpeb.clear();
                        this.cpec = 2.15f;
                        this.cped = 1.0f;
                        this.cpee = 120.0f;
                        this.cpef = 7.5f;
                        this.cpeg = 20.0;
                    }
                    return;
                }
                long l2 = file.lastModified();
                if (l2 == this.cpei) {
                    return;
                }
                this.cpei = l2;
                hashMap = new HashMap<Integer, Float>();
                f4 = 2.15f;
                f3 = 1.0f;
                f2 = 120.0f;
                f = 7.5f;
                d = 20.0;
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                block11: while (true) {
                    String string;
                    while ((string = bufferedReader.readLine()) != null) {
                        int n;
                        if ((string = string.trim()).length() == 0 || string.charAt(0) == '#' || (n = string.indexOf(61)) <= 0) continue;
                        String string2 = string.substring(0, n).trim();
                        String string3 = string.substring(n + 1).trim();
                        try {
                            float f5 = Float.parseFloat(string3);
                            if ("default".equalsIgnoreCase(string2)) {
                                f4 = f5;
                                continue block11;
                            }
                            if ("boxfactor".equalsIgnoreCase(string2)) {
                                f3 = f5;
                                continue block11;
                            }
                            if ("barwidth".equalsIgnoreCase(string2)) {
                                f2 = f5;
                                continue block11;
                            }
                            if ("barheight".equalsIgnoreCase(string2)) {
                                f = f5;
                                continue block11;
                            }
                            if ("holdseconds".equalsIgnoreCase(string2)) {
                                d = f5;
                                continue block11;
                            }
                            hashMap.put(Integer.parseInt(string2), Float.valueOf(f5));
                            continue block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                        }
                    }
                    break block22;
                    {
                        continue block11;
                        break;
                    }
                    break;
                }
                finally {
                    try {
                        bufferedReader.close();
                    }
                    catch (Throwable throwable) {}
                }
            }
            this.cpeb.clear();
            this.cpeb.putAll(hashMap);
            this.cpec = f4;
            this.cped = f3;
            this.cpee = f2;
            this.cpef = f;
            this.cpeg = d;
            nhv.aav(2, "SFOverheadHealthDisplay", "reloaded mob_healthbar_heights.txt: default=" + this.cpec + " boxfactor=" + this.cped + " bar=" + this.cpee + "x" + this.cpef + " hold=" + this.cpeg + "s, " + this.cpeb.size() + " override(s)");
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private float abi(SFPhysicalObject sFPhysicalObject) {
        try {
            Float f;
            Integer n = sFPhysicalObject.getResourceType();
            Float f2 = (Float)this.cpeb.get(n);
            if (f2 != null) {
                return f2.floatValue();
            }
            if (this.cpen != null && (f = this.cpen.fgw(n)) != null) {
                return f.floatValue() * this.cped;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return this.cpec;
    }

    public void clear() {
        for (rom rom2 : this.cpek.values()) {
            this.aah(rom2);
        }
        this.cpek.clear();
        if (this.cpen != null && this.cpen.getGUID() != null) {
            try {
                this.cpem.aoi(this.cpen.getGUID());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            this.cpen = null;
        }
    }

    private static boolean aaj(cjc cjc2) {
        try {
            if (!(cjc2 instanceof SFAnimatedMeshObjectClient)) {
                return false;
            }
            neg neg2 = ((SFAnimatedMeshObjectClient)cjc2).gct();
            if (neg2 == null || neg2.booy == null) {
                return false;
            }
            int n = nnk.dzj(neg2.booy.soi());
            if (nnk.dzg(n) == 0x160000) {
                return true;
            }
            return n == nnk.dzj(590190) || n == nnk.dzj(590191);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static float abj(SFPhysicalObject sFPhysicalObject) {
        try {
            if (sFPhysicalObject.gvu()) {
                return -1.0f;
            }
            if (!sFPhysicalObject.gvx().acw(352) || !sFPhysicalObject.gvx().acw(354)) {
                return -1.0f;
            }
            float f = sFPhysicalObject.gvx().adf(352);
            float f2 = sFPhysicalObject.gvx().adf(354);
            if (f2 <= 0.0f) {
                return -1.0f;
            }
            return rol.aax(f / f2, 0.0f, 1.0f);
        }
        catch (Throwable throwable) {
            return -1.0f;
        }
    }

    private void aaa(rom rom2, dou dou2) {
        boolean bl;
        if (rom2.clde > 3600.0f) {
            this.aaa(rom2);
            return;
        }
        SFVector3 sFVector3 = nsk.aaa(rom2.cpfq, dou2.jcs().jhz(), dou2.jcs().jia());
        if (sFVector3 == null || sFVector3.z < 0.0f || sFVector3.z > 1.0f) {
            this.aaa(rom2);
            return;
        }
        if (rom2.cpep == null) {
            if (!this.aad(rom2)) {
                return;
            }
            this.abk(rom2.cpfp);
        }
        float f = (float)Math.sqrt(rom2.clde);
        float f2 = rol.aax(12.0f / Math.max(f, 0.1f), 0.82f, 1.0f);
        float f3 = Math.max(0.82f, f2 * rom2.cpfr);
        float f4 = Math.round(this.cpee * f3);
        float f5 = this.cpef * f3;
        float f6 = 1.0f;
        boolean bl2 = rom2.cpff >= 0.0f && rol.xiw();
        boolean bl3 = bl = f <= 32.0f;
        if (bl2 && bl && rom2.cpfi > 0.0f) {
            f4 = Math.max(f4, (float)Math.round(rom2.cpfi + 12.0f));
        }
        float f7 = Math.round(16.0f * f3);
        if (bl2 && bl) {
            f7 = Math.max(f7, (float)Math.ceil(rol.xiy()) + 2.0f);
        }
        float f8 = bl2 ? (rom2.cpfo ? f5 + 3.0f * f3 + f7 : f7) : 0.0f;
        float f9 = bl2 ? (float)Math.round(3.0f * f3) : 0.0f;
        float f10 = Math.round(sFVector3.x - (f4 + f9 + f8) * 0.5f);
        float f11 = Math.round(sFVector3.y - f5 * 0.5f);
        if (rom2.cpfo) {
            rol.aaa(rom2.cpep, f10 - f6, f11 - f6, f4 + f6 * 2.0f, f5 + f6 * 2.0f, cpdy, 32.0f, 16.0f);
            rol.aaa(rom2.cpeq, f10, f11, f4, f5, cpdx, 32.0f, 16.0f);
            rol.aaa(rom2.cper, f10, f11, f4 * rom2.cpfs, f5, rol.xiv(), 4.0f, 16.0f);
        } else {
            rol.aaa(rom2.cpep, cpdy, 0.0f);
            rol.aaa(rom2.cpeq, cpdx, 0.0f);
            rol.aaa(rom2.cper, cpdz, 0.0f);
        }
        if (bl2) {
            if (rom2.cpet == null) {
                this.aae(rom2);
            }
            float f12 = rom2.cpfo ? (float)Math.round(f11 + f5 + 3.0f * f3) : f11;
            this.aaa(rom2, f10, f12, Math.round(f4), f7, bl);
            this.aaa(rom2, f10 + (float)Math.round(f4) + f9, f11, f8);
        } else {
            rol.aab(rom2);
        }
        rom2.cpft = false;
    }

    private static void aaa(SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom, float f, float f2, float f3, float f4, SFColorRGBA sFColorRGBA, float f5, float f6) {
        if (sFSpecialEffectRenderEffect2DAtom == null) {
            return;
        }
        if (f3 <= 0.0f || f4 <= 0.0f) {
            sFSpecialEffectRenderEffect2DAtom.setColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 0.0f));
            return;
        }
        sFSpecialEffectRenderEffect2DAtom.setTranslation(new SFVector2(f, f2));
        sFSpecialEffectRenderEffect2DAtom.setScaling(new SFVector2(f3 / f5, f4 / f6));
        sFSpecialEffectRenderEffect2DAtom.setColor(sFColorRGBA);
    }

    private void aaa(rom rom2) {
        if (rom2.cpft) {
            return;
        }
        rol.aaa(rom2.cpep, cpdy, 0.0f);
        rol.aaa(rom2.cpeq, cpdx, 0.0f);
        rol.aaa(rom2.cper, cpdz, 0.0f);
        rol.aab(rom2);
        rom2.cpft = true;
    }

    private void aaa(rom rom2, float f, float f2, float f3, float f4, boolean bl) {
        String string;
        rol.aaa(rom2.cpes, f - 1.0f, f2 - 1.0f, f3 + 2.0f, f4 + 2.0f, cpcw, 32.0f, 16.0f);
        rol.aaa(rom2.cpet, f, f2, f3, f4, cpcx, 32.0f, 16.0f);
        float f5 = Math.round(f3 * rom2.cpff);
        rol.aaa(rom2.cpeu, f, f2, f5, f4, rom2.cpfj, 4.0f, 16.0f);
        rol.aaa(rom2.cpew, f, f2, f5, Math.round(f4 * 0.5f), cpcz, 32.0f, 16.0f);
        if (rom2.cpff > 0.0f && rom2.cpff < 1.0f && f5 >= 2.0f) {
            rol.aaa(rom2.cpev, f + f5 - 2.0f, f2, 2.0f, f4, cpcy, 4.0f, 16.0f);
        } else {
            rol.aaa(rom2.cpev, cpcy, 0.0f);
        }
        if (!bl || rom2.cpez == null) {
            rol.aac(rom2);
            return;
        }
        boolean bl2 = rom2.cpfi + 12.0f + 30.0f <= f3;
        String string2 = string = bl2 && rom2.cpff < 1.0f && rom2.cpfm >= 0.05f ? String.format(Locale.ROOT, "%.1f", Float.valueOf(rom2.cpfm)) : "";
        if (!string.equals(rom2.cpfn)) {
            rom2.cpfn = string;
            rom2.cpfb.setText(string);
            rom2.cpfc.setText(string);
        }
        rol.aaa(rom2.cpez, rom2.cpfa, f + 6.0f, f2, f + f3 - 6.0f - (string.length() > 0 ? 30.0f : 0.0f), f2 + f4, cpdg);
        rol.aaa(rom2.cpfb, rom2.cpfc, f + 6.0f, f2, f + f3 - 6.0f, f2 + f4, cpdh);
    }

    private void aaa(rom rom2, float f, float f2, float f3) {
        if (!rom2.cpfk.equals(rom2.cpfl) || rom2.cpey == null) {
            this.aaf(rom2);
        }
        f3 = Math.round(f3);
        rol.aaa(rom2.cpex, f - 1.0f, f2 - 1.0f, f3 + 2.0f, f3 + 2.0f, cpcw, 32.0f, 16.0f);
        if (rom2.cpfl.length() > 0) {
            rol.aaa(rom2.cpey, f, f2, f3, f3, new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f), 32.0f, 32.0f);
        } else {
            rol.aaa(rom2.cpey, f, f2, f3, f3, rom2.cpfj, 4.0f, 16.0f);
        }
    }

    private static void aaa(SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom, SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom2, float f, float f2, float f3, float f4, SFColorRGBA sFColorRGBA) {
        sFSpecialEffect2DTextAtom2.setPosition(new SFVector2(f + 1.0f, f2 + 1.0f));
        sFSpecialEffect2DTextAtom2.setRectStop(new SFVector2(f3 + 1.0f, f4 + 1.0f));
        sFSpecialEffect2DTextAtom2.setColor(cpdi);
        sFSpecialEffect2DTextAtom.setPosition(new SFVector2(f, f2));
        sFSpecialEffect2DTextAtom.setRectStop(new SFVector2(f3, f4));
        sFSpecialEffect2DTextAtom.setColor(sFColorRGBA);
    }

    private static void aab(rom rom2) {
        rol.aaa(rom2.cpes, cpcw, 0.0f);
        rol.aaa(rom2.cpet, cpcx, 0.0f);
        rol.aaa(rom2.cpeu, cpda, 0.0f);
        rol.aaa(rom2.cpev, cpcy, 0.0f);
        rol.aaa(rom2.cpew, cpcz, 0.0f);
        rol.aaa(rom2.cpey, cpda, 0.0f);
        rol.aaa(rom2.cpex, cpcw, 0.0f);
        rol.aac(rom2);
    }

    private static void aac(rom rom2) {
        SFSpecialEffect2DTextAtom[] sFSpecialEffect2DTextAtomArray;
        for (SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom : sFSpecialEffect2DTextAtomArray = new SFSpecialEffect2DTextAtom[]{rom2.cpez, rom2.cpfa, rom2.cpfb, rom2.cpfc}) {
            if (sFSpecialEffect2DTextAtom == null) continue;
            sFSpecialEffect2DTextAtom.setColor(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f));
        }
    }

    private static void aaa(SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom, SFColorRGBA sFColorRGBA, float f) {
        if (sFSpecialEffectRenderEffect2DAtom != null) {
            sFSpecialEffectRenderEffect2DAtom.setColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f));
        }
    }

    private void abk(SFPhysicalObject sFPhysicalObject) {
    }

    private boolean aad(rom rom2) {
        rom2.cpep = this.aah(cpch, 0.0035f);
        rom2.cpeq = this.aah(cpch, 0.0045f);
        rom2.cper = this.aah(cpck, 0.0055f);
        if (rom2.cpep == null || rom2.cpeq == null || rom2.cper == null) {
            this.aah(rom2);
            return false;
        }
        return true;
    }

    private void aae(rom rom2) {
        rom2.cpes = this.aah(cpch, 0.005f);
        rom2.cpet = this.aah(cpch, 0.0055f);
        rom2.cpeu = this.aah(cpck, 0.006f);
        rom2.cpev = this.aah(cpck, 0.0065f);
        rom2.cpew = this.aah(cpch, 0.0062f);
        rom2.cpex = this.aah(cpch, 0.005f);
        int n = 276;
        int n2 = 280;
        rom2.cpfa = this.aaa(rom2.cpfh, 12, 700, n, 0.007f);
        rom2.cpez = this.aaa(rom2.cpfh, 12, 700, n, 0.0075f);
        rom2.cpfc = this.aaa("", 11, 600, n2, 0.007f);
        rom2.cpfb = this.aaa("", 11, 600, n2, 0.0075f);
        rom2.cpfn = "";
        if (rom2.cpes == null || rom2.cpet == null || rom2.cpeu == null || rom2.cpev == null || rom2.cpew == null || rom2.cpex == null || rom2.cpez == null || rom2.cpfa == null || rom2.cpfb == null || rom2.cpfc == null) {
            this.aag(rom2);
        }
    }

    private void aaf(rom rom2) {
        this.aaa(rom2.cpey);
        rom2.cpey = this.aah(rom2.cpfk.length() > 0 ? rom2.cpfk : cpck, 0.0065f);
        rom2.cpfl = rom2.cpey != null ? rom2.cpfk : "";
    }

    private void aag(rom rom2) {
        this.aaa(rom2.cpes);
        this.aaa(rom2.cpet);
        this.aaa(rom2.cpeu);
        this.aaa(rom2.cpev);
        this.aaa(rom2.cpew);
        this.aaa(rom2.cpex);
        this.aaa(rom2.cpey);
        this.aaa(rom2.cpez);
        this.aaa(rom2.cpfa);
        this.aaa(rom2.cpfb);
        this.aaa(rom2.cpfc);
        rom2.cpey = null;
        rom2.cpex = null;
        rom2.cpew = null;
        rom2.cpev = null;
        rom2.cpeu = null;
        rom2.cpet = null;
        rom2.cpes = null;
        rom2.cpfc = null;
        rom2.cpfb = null;
        rom2.cpfa = null;
        rom2.cpez = null;
        rom2.cpfl = "";
    }

    private SFSpecialEffect2DTextAtom aaa(String string, int n, int n2, int n3, float f) {
        try {
            SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)this.cpel.createSpecialEffectAtom(27);
            if (sFSpecialEffect2DTextAtom == null) {
                return null;
            }
            sFSpecialEffect2DTextAtom.setGUID(this.cpem.kbu());
            sFSpecialEffect2DTextAtom.setFontSize(n);
            sFSpecialEffect2DTextAtom.setFontWeight(n2);
            sFSpecialEffect2DTextAtom.setFontPitch(0);
            sFSpecialEffect2DTextAtom.setTheFont(cpdb);
            sFSpecialEffect2DTextAtom.setItalic(false);
            sFSpecialEffect2DTextAtom.setText(string);
            sFSpecialEffect2DTextAtom.setColor(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f));
            sFSpecialEffect2DTextAtom.setDisplayMethod(n3);
            sFSpecialEffect2DTextAtom.setZPos(0.0f + f);
            sFSpecialEffect2DTextAtom.setPosition(new SFVector2(-10000.0f, -10000.0f));
            sFSpecialEffect2DTextAtom.setRectStop(new SFVector2(-9880.0f, -9984.0f));
            sFSpecialEffect2DTextAtom.setUsePostClippingRectangle(false);
            this.cpem.aaa(sFSpecialEffect2DTextAtom);
            return sFSpecialEffect2DTextAtom;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private SFSpecialEffectRenderEffect2DAtom aah(String string, float f) {
        try {
            SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom = (SFSpecialEffectRenderEffect2DAtom)this.cpel.createSpecialEffectAtom(15);
            if (sFSpecialEffectRenderEffect2DAtom == null) {
                return null;
            }
            sFSpecialEffectRenderEffect2DAtom.setGUID(this.cpem.kbu());
            sFSpecialEffectRenderEffect2DAtom.setTextureName(string);
            sFSpecialEffectRenderEffect2DAtom.setVisible(true);
            sFSpecialEffectRenderEffect2DAtom.setUseScaling(true);
            sFSpecialEffectRenderEffect2DAtom.setUseRotation(false);
            sFSpecialEffectRenderEffect2DAtom.setUseClipping(false);
            sFSpecialEffectRenderEffect2DAtom.setColor(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f));
            sFSpecialEffectRenderEffect2DAtom.setZ(0.0f + f);
            sFSpecialEffectRenderEffect2DAtom.setTranslation(new SFVector2(-10000.0f, -10000.0f));
            this.cpem.aaa(sFSpecialEffectRenderEffect2DAtom);
            return sFSpecialEffectRenderEffect2DAtom;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private void aah(rom rom2) {
        this.aaa(rom2.cpep);
        this.aaa(rom2.cpeq);
        this.aaa(rom2.cper);
        this.aag(rom2);
        rom2.cpep = null;
        rom2.cpeq = null;
        rom2.cper = null;
    }

    private void aaa(SFSpecialEffectAtom sFSpecialEffectAtom) {
        if (sFSpecialEffectAtom == null) {
            return;
        }
        try {
            this.cpem.aoi(sFSpecialEffectAtom.getGUID());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private SFPhysicalObject bwo(SFGUID sFGUID) {
        try {
            dxg dxg2 = this.cpem.kbw();
            if (dxg2 == null) {
                return null;
            }
            SFObjectSpaceManager sFObjectSpaceManager = dxg2.kbs();
            if (sFObjectSpaceManager == null) {
                return null;
            }
            SFObject sFObject = sFObjectSpaceManager.aad(sFGUID);
            return sFObject instanceof ctn ? (SFPhysicalObject)sFObject : null;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private ctn anf(SFVector3 sFVector3) {
        dxg dxg2 = this.cpem.kbw();
        if (dxg2 == null) {
            return null;
        }
        SFObjectSpaceManager sFObjectSpaceManager = dxg2.kbs();
        if (sFObjectSpaceManager == null) {
            return null;
        }
        Map map2 = sFObjectSpaceManager.aby();
        if (map2 == null) {
            return null;
        }
        ctn ctn2 = null;
        float f = 4.0f;
        for (dxg dxg3 : map2.values()) {
            Collection collection;
            if (dxg3 == null || (collection = dxg3.kbr()) == null) continue;
            Object[] objectArray = collection.toArray();
            for (int i = 0; i < objectArray.length; ++i) {
                float f2;
                float f3;
                float f4;
                float f5;
                SFVector3 sFVector32;
                if (!(objectArray[i] instanceof ctn)) continue;
                ctn ctn3 = (ctn)objectArray[i];
                cjc cjc2 = ctn3.gdz();
                SFVector3 sFVector33 = sFVector32 = cjc2 == null ? null : cjc2.gav();
                if (sFVector32 == null || !((f5 = (f4 = sFVector32.x - sFVector3.x) * f4 + (f3 = sFVector32.y - sFVector3.y) * f3 + (f2 = sFVector32.z - sFVector3.z) * f2) < f)) continue;
                f = f5;
                ctn2 = ctn3;
            }
        }
        return ctn2;
    }

    private static float aax(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        if (f > f3) {
            return f3;
        }
        return f;
    }
}

