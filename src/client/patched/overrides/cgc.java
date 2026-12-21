// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNStub;

public class cgc
extends cgf
implements cgj {
    public static boolean ova = true;
    private SFSpecialEffectAtomFactory ovb = new SFSpecialEffectAtomFactory();
    private SFSpecialEffectRenderEffect2DAtom ovc = null;
    private SFSpecialEffectRenderEffect2DAtom ovd = null;
    private SFSpecialEffectRenderEffect2DAtom ove = null;
    private SFSpecialEffect2DTextAtom ovf = null;
    private SFSpecialEffect2DTextAtom ovg = null;
    private static final float ovh = 1920.0f;
    private static final int ovi = 800;
    private static final int ovj = 19;
    private static final int ovk = 1;
    private static final boolean ovl = false;
    private static final String ovm = "Arial";
    private static final float ovn = 0.0f;
    private static final float ovo = 0.05f;
    private static final int ovp = 400;
    private static final int ovq = 28;
    private static final int ovr = 0;
    private static final boolean ovs = false;
    private static final String ovt = "Times New Roman";
    private static final float ovu = 0.0f;
    private static final float ovv = 0.04f;
    private final String ovw = "loading_screen_agon.dds";
    private String ovx = "loading_screen_agon.dds";
    private int ovy = 1920;
    private int ovz = 1080;
    private String owa = "loading_screen_rotater.dds";
    private int owb = 128;
    private int owc = 128;
    private String owd = "loading_screen_title.dds";
    private int owe = 2560;
    private int owf = 1440;
    private float owg = Math.abs(0.01f);
    private boolean owh = false;
    private float owi = 0.01f;
    private List owj = null;
    private List owk = null;
    private static int owl = 4000;
    private int owm = 0;
    private int own = 0;
    private String owo = null;
    private String owp = null;
    private String[] owq = new String[]{"loading_screen_sanguine_01.dds", "loading_screen_sanguine_02.dds", "loading_screen_sanguine_03.dds"};
    private String[] owr = new String[]{"loading_screen_flaming_skull_01.dds", "loading_screen_flaming_skull_02.dds"};
    private String[] ows = new String[]{"loading_screen_shoal_01.dds", "loading_screen_shoal_02.dds"};
    private String[] owt = new String[]{"loading_screen_charybdis_01.dds", "loading_screen_charybdis_02.dds", "loading_screen_charybdis_03.dds"};
    private String[] owu = new String[]{"loading_screen_red_moon_01.dds", "loading_screen_red_moon_02.dds", "loading_screen_red_moon_03.dds"};
    private String[] owv = new String[]{"loading_screen_ymirs_tear_01.dds", "loading_screen_ymirs_tear_02.dds"};
    private String[] oww = new String[]{"loading_screen_central_agon_01.dds", "loading_screen_central_agon_02.dds"};
    private String[] owx = new String[]{"loading_screen_cairn_01.dds", "loading_screen_cairn_02.dds", "loading_screen_cairn_03.dds", "loading_screen_cairn_04.dds"};
    private String[] owy = new String[]{"loading_screen_rubaiyat_01.dds", "loading_screen_rubaiyat_02.dds"};
    private String[] owz = new String[]{"loading_screen_niflheim_01.dds", "loading_screen_niflheim_02.dds", "loading_screen_niflheim_03.dds", "loading_screen_niflheim_04.dds"};
    private String[] oxa = new String[]{"loading_screen_yssam_01.dds", "loading_screen_yssam_02.dds", "loading_screen_yssam_03.dds"};
    private static Map oxb = new HashMap();
    private static List oxc;
    private static List oxd;
    private static List oxe;
    private static List oxf;
    private static List oxg;
    private SFSpecialEffectRenderEffect2DAtom etTownLabel;

    public void cds(String string) {
        this.owp = string;
    }

    public cgc() {
        this.GUID = net.boyw;
        this.fva();
    }

    public void initialize() {
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
            this.cqz();
        }
    }

    public void fva() {
        String string = "xml-files/client/gui/tips.xml";
        Document document = null;
        try {
            document = lrq.bfw((String)string);
            if (document == null) {
                return;
            }
        }
        catch (Exception exception) {
            nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("parseTipsFile() : Exception encountered while creating XML document object!!! Exception Message = " + exception.getMessage()));
            assert (false);
            return;
        }
        this.owj = new ArrayList();
        Element element = document.getDocumentElement();
        NodeList nodeList = element.getElementsByTagName("tipGroup");
        if (nodeList != null) {
            for (int i = 0; i < nodeList.getLength(); ++i) {
                Element element2 = (Element)nodeList.item(i);
                NodeList nodeList2 = element2.getElementsByTagName("tip");
                ArrayList<String> arrayList = new ArrayList<String>();
                for (int j = 0; j < nodeList2.getLength(); ++j) {
                    Element element3 = (Element)nodeList2.item(j);
                    String string2 = new nmc(element3.getAttribute("text")).fjh();
                    arrayList.add(string2);
                }
                this.owj.add(arrayList);
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (!this.owh || SFDarkfallConfig.sal() || SFDarkfallConfig.sam()) {
            return;
        }
        if (this.ovc != null) {
            if (this.owo != null) {
                this.ovc.setTextureName(this.owo);
            }
            this.fvg();
        }
        if (this.ovd != null) {
            this.fvh();
        }
        if (this.ovf != null) {
            this.ovf.setRectStop(new SFVector2((float)SFDarkfallConfig.bpja, (float)SFDarkfallConfig.bpjb));
            this.ovf.setDisplayMethod(32);
            this.ovf.setZPos(2.0f);
        }
        if (this.ovf != null && sFGameTime.TickCount > this.owm) {
            if (this.owk != null && !this.owk.isEmpty()) {
                String string = (String)this.owk.remove(0);
                this.ovf.setText(string);
            } else {
                int n = niu.six().ajx(0, this.owj.size() - 1);
                while (n == this.own) {
                    n = niu.six().ajx(0, this.owj.size() - 1);
                }
                this.owk = new ArrayList((Collection)this.owj.get(n));
                this.own = n;
                String string = (String)this.owk.remove(0);
                this.ovf.setText(string);
            }
            this.owm = sFGameTime.TickCount + owl;
        }
        if (this.ovg != null) {
            this.ovg.setRectStop(new SFVector2((float)SFDarkfallConfig.bpja, (float)SFDarkfallConfig.bpjb));
            this.ovg.setDisplayMethod(32);
            this.ovg.setZPos(2.0f);
            if (this.owp != null) {
                this.etTownLabel = null;
            }
        }
        if (this.ove != null) {
            float f = (float)SFDarkfallConfig.bpja * 0.04f;
            float f2 = (float)this.owb * this.ove.getScaling().x;
            SFVector2 sFVector2 = new SFVector2((float)SFDarkfallConfig.bpja - f2 - f, (float)SFDarkfallConfig.bpjb - f2 - f);
            if (sFVector2.y + f > (float)SFDarkfallConfig.bpjb) {
                SFVector2 sFVector22 = new SFVector2();
                sFVector22.x = (float)SFDarkfallConfig.bpjb - ((float)SFDarkfallConfig.bpjb * f2 + f);
                sFVector22.y = (float)SFDarkfallConfig.bpjb - ((float)SFDarkfallConfig.bpjb * f2 + f);
                if (sFVector22.y > sFVector22.x) {
                    sFVector22.y = sFVector22.x;
                } else if (sFVector22.x > sFVector22.y) {
                    sFVector22.x = sFVector22.y;
                }
                this.ove.setScaling(sFVector22);
            }
            sFVector2 = new SFVector2(sFVector2);
            sFVector2.x += (float)this.owb * this.ove.getScaling().x / 2.0f;
            sFVector2.y += (float)this.owc * this.ove.getScaling().y / 2.0f;
            this.ove.setTranslation(sFVector2);
            f2 = (float)this.owb * this.ove.getScaling().x;
            if (f2 + f > (float)SFDarkfallConfig.bpja) {
                float f3 = (float)SFDarkfallConfig.bpja - f2 - 0.04f;
                sFVector2 = new SFVector2(this.ove.getTranslation());
                sFVector2.x += f3;
                this.ove.setTranslation(sFVector2);
            }
            float cfr_ignored_0 = this.ove.getRotation() - this.owi;
            this.ove.setRotation(LocalBootLoading.rotation());
            LocalBootLoading.ready(this.owp, this.owo);
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 11072) {
            this.aaa((gya)sFMessageBase);
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aaa(gya gya2) {
        if (gya2.akcn) {
            this.cqz();
        } else {
            this.cqy();
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    public void cleanUp() {
        super.cleanUp();
    }

    public void aaa(String string, String string2, boolean bl) {
        if (string != null && string2 != null) {
            this.ovx = this.owo = this.aag(string, bl);
            this.owp = bl ? (oxb.containsKey(string) ? string2.toUpperCase() + " SEWERS" : string2.toUpperCase() + " DUNGEON") : string2.toUpperCase();
        }
        this.cqz();
    }

    public void cqz() {
        if (this.owh || SFDarkfallConfig.sal() || SFDarkfallConfig.sam()) {
            return;
        }
        nsf.sum().setLoadScreenVisible(true);
        if (!ova) {
            return;
        }
        SFJNStub.setGUIScaling((float)1.0f, (boolean)false);
        this.fvb();
        this.fvc();
        this.fvd();
        this.fvf();
        this.fve();
        this.owh = true;
    }

    public void cqy() {
        nsf.sum().setLoadScreenVisible(false);
        if (!ova) {
            return;
        }
        if (!this.owh || SFDarkfallConfig.sal() || SFDarkfallConfig.sam()) {
            return;
        }
        SFJNStub.setGUIScaling((float)SFDarkfallConfig.bpjc, (boolean)false);
        this.owh = false;
        this.MessageDelegator.aoi(this.ovc.getGUID());
        this.MessageDelegator.aoi(this.ovd.getGUID());
        this.MessageDelegator.aoi(this.ove.getGUID());
        this.MessageDelegator.aoi(this.ovf.getGUID());
        this.MessageDelegator.aoi(this.ovg.getGUID());
        this.etTownLabel = null;
    }

    public boolean isEnabled() {
        return this.owh;
    }

    private String aag(String string, boolean bl) {
        if (string != null) {
            if (oxb.containsKey(string)) {
                String string2 = (String)oxb.get(string);
                if (bl) {
                    return this.amh(string2);
                }
                if (string2.equals("Sanguine")) {
                    return this.aao(this.owq);
                }
                if (string2.equals("Flaming Skull")) {
                    return this.aao(this.owr);
                }
                if (string2.equals("Shoal")) {
                    return this.aao(this.ows);
                }
                if (string2.equals("Charybdis")) {
                    return this.aao(this.owt);
                }
                if (string2.equals("Red Moon")) {
                    return this.aao(this.owu);
                }
                if (string2.equals("Ymir's Tear")) {
                    return this.aao(this.owv);
                }
            } else {
                if (oxc.contains(string)) {
                    return this.aao(this.oww);
                }
                if (oxd.contains(string)) {
                    return this.aao(this.owx);
                }
                if (oxe.contains(string)) {
                    return this.aao(this.owy);
                }
                if (oxf.contains(string)) {
                    return this.aao(this.owz);
                }
                if (oxg.contains(string)) {
                    return this.aao(this.oxa);
                }
            }
        }
        return "loading_screen_agon.dds";
    }

    private String aao(String[] stringArray) {
        if (stringArray.length == 0) {
            return this.ovx;
        }
        if (stringArray.length == 1) {
            return stringArray[0];
        }
        int n = niu.six().ajx(0, stringArray.length - 1);
        if (n < 0 || n >= stringArray.length) {
            n = stringArray.length - 1;
        }
        return stringArray[n];
    }

    private void fvb() {
        this.ovc = (SFSpecialEffectRenderEffect2DAtom)this.ovb.createSpecialEffectAtom(15);
        this.ovc.setTextureName(this.ovx);
        this.ovc.setVisible(true);
        this.ovc.setUseClipping(false);
        this.ovc.setUseRotation(false);
        this.ovc.setUseScaling(true);
        this.fvg();
        this.ovc.setColor(SFColorRGBA.BRIGHT_WHITE);
        this.ovc.setGUID(this.MessageDelegator.kbu());
        this.ovc.setZ(0.0f + this.owg);
        this.MessageDelegator.aaa((SFObject)this.ovc);
    }

    private void fvc() {
        this.ovd = (SFSpecialEffectRenderEffect2DAtom)this.ovb.createSpecialEffectAtom(15);
        this.ovd.setTextureName(this.owd);
        this.ovd.setVisible(true);
        this.ovd.setTranslation(new SFVector2(0.0f, 0.0f));
        this.ovd.setUseClipping(false);
        this.ovd.setUseRotation(false);
        this.ovd.setUseScaling(true);
        this.fvh();
        this.ovd.setColor(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        this.ovd.setGUID(this.MessageDelegator.kbu());
        this.ovd.setZ(0.0f + this.owg * 2.0f);
        this.MessageDelegator.aaa((SFObject)this.ovd);
    }

    private void fvd() {
        float f = this.fvi();
        int n = (int)(19.0f * f);
        this.ovf = (SFSpecialEffect2DTextAtom)this.ovb.createSpecialEffectAtom(27);
        this.ovf.setGUID(this.MessageDelegator.kbu());
        this.ovf.setFontWeight(800);
        this.ovf.setFontPitch(1);
        this.ovf.setTheFont(ovm);
        this.ovf.setItalic(false);
        this.ovf.setFontSize(n);
        int n2 = niu.six().ajx(0, this.owj.size() - 1);
        this.owk = new ArrayList((Collection)this.owj.get(n2));
        this.own = n2;
        String string = (String)this.owk.remove(0);
        this.ovf.setText(string);
        this.ovf.setColor(new SFColorRGBA(1.0f, 1.0f, 1.0f));
        this.ovf.setZPos(2.0f);
        this.ovf.setDisplayMethod(32);
        this.ovf.setPosition(new SFVector2((float)SFDarkfallConfig.bpja * 0.0f * f, (float)SFDarkfallConfig.bpjb * 0.05f * f));
        this.ovf.setRectStop(new SFVector2((float)SFDarkfallConfig.bpja, (float)SFDarkfallConfig.bpjb));
        this.ovf.setUsePostClippingRectangle(false);
        this.ovf.setStartTime(0.0);
        this.MessageDelegator.aaa((SFObject)this.ovf);
    }

    private void fve() {
        float f = this.fvi();
        int n = (int)(28.0f * f);
        this.ovg = (SFSpecialEffect2DTextAtom)this.ovb.createSpecialEffectAtom(27);
        this.ovg.setGUID(this.MessageDelegator.kbu());
        this.ovg.setFontWeight(400);
        this.ovg.setFontPitch(0);
        this.ovg.setTheFont("Georgia");
        this.ovg.setItalic(false);
        this.ovg.setFontSize(n);
        this.ovg.setText("AGON");
        this.ovg.setColor(new SFColorRGBA(0.91f, 0.92f, 0.93f));
        this.ovg.setZPos(2.0f);
        this.ovg.setDisplayMethod(32);
        this.ovg.setPosition(new SFVector2((float)SFDarkfallConfig.bpja * 0.0f * f, (float)SFDarkfallConfig.bpjb - ((float)n * f + 30.0f)));
        this.ovg.setRectStop(new SFVector2((float)SFDarkfallConfig.bpja, (float)SFDarkfallConfig.bpjb));
        this.ovg.setUsePostClippingRectangle(false);
        this.ovg.setStartTime(0.0);
        this.MessageDelegator.aaa((SFObject)this.ovg);
    }

    private void fvf() {
        this.ove = (SFSpecialEffectRenderEffect2DAtom)this.ovb.createSpecialEffectAtom(15);
        this.ove.setTextureName(this.owa);
        this.ove.setVisible(true);
        this.ove.setTranslation(new SFVector2(0.0f, 0.0f));
        this.ove.setUseClipping(false);
        this.ove.setUseRotation(true);
        this.ove.setUseScaling(true);
        this.ove.setColor(new SFColorRGBA(0.85f, 0.78f, 0.78f));
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)this.owb / 2.0f;
        sFVector3.y = (float)this.owc / 2.0f;
        sFVector3.z = 0.0f;
        this.ove.setRotationCenter(sFVector3);
        this.ove.setZ(0.0f + this.owg * 4.0f);
        this.ove.setGUID(this.MessageDelegator.kbu());
        this.ove.setRotation(0.0f);
        this.MessageDelegator.aaa((SFObject)this.ove);
    }

    private void fvg() {
        SFVector2 sFVector2 = new SFVector2();
        SFVector2 sFVector22 = new SFVector2();
        sFVector2.x = (float)SFDarkfallConfig.bpja / (float)this.ovy;
        sFVector2.y = (float)SFDarkfallConfig.bpjb / (float)this.ovz;
        if (sFVector2.y > sFVector2.x) {
            sFVector2.x = sFVector2.y;
            float f = (float)this.ovy * sFVector2.x;
            sFVector22.x = ((float)SFDarkfallConfig.bpja - f) / 2.0f;
            this.ovc.setTranslation(sFVector22);
        } else if (sFVector2.x > sFVector2.y) {
            sFVector2.y = sFVector2.x;
            float f = (float)this.ovz * sFVector2.y;
            sFVector22.y = ((float)SFDarkfallConfig.bpjb - f) / 2.0f;
            this.ovc.setTranslation(sFVector22);
        }
        this.ovc.setScaling(sFVector2);
        LocalLoadingFrame.layout(this.ovc);
    }

    private void fvh() {
        SFVector2 sFVector2 = new SFVector2();
        sFVector2.x = (float)SFDarkfallConfig.bpja / (float)this.owe;
        sFVector2.y = (float)SFDarkfallConfig.bpjb / (float)this.owf;
        this.ovd.setScaling(sFVector2);
        this.ovd.setTranslation(new SFVector2(0.0f, (float)SFDarkfallConfig.bpjb * 0.8611111f));
    }

    private float fvi() {
        return (float)SFDarkfallConfig.bpja / 1920.0f;
    }

    private String amh(String string) {
        return "loading_screen_" + string.toLowerCase().replace(" ", "_").replace("'", "") + "_sewer.dds";
    }

    private boolean aaa(SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom, boolean bl, SFGameTime sFGameTime, float f, float f2, float f3) {
        SFColorRGBA sFColorRGBA = sFSpecialEffectRenderEffect2DAtom.getColor();
        if (bl) {
            float f4 = sFColorRGBA.a + f3;
            if (f4 > f) {
                f4 = f;
                bl = false;
            }
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f4, true);
            sFSpecialEffectRenderEffect2DAtom.setColor(sFColorRGBA);
        } else {
            float f5 = sFColorRGBA.a - f3;
            if (f5 <= f2) {
                f5 = f2;
                bl = true;
            }
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f5, true);
            sFSpecialEffectRenderEffect2DAtom.setColor(sFColorRGBA);
        }
        return bl;
    }

    static {
        oxb.put("u19", "Sanguine");
        oxb.put("v13", "Flaming Skull");
        oxb.put("n23", "Shoal");
        oxb.put("h18", "Charybdis");
        oxb.put("j12", "Red Moon");
        oxb.put("p09", "Ymir's Tear");
        oxc = Arrays.asList("n16", "n17", "n18", "o16", "o17", "o18", "p16", "p17", "p18", "q16", "q17", "q18");
        oxd = Arrays.asList("s25", "t25", "u25", "v25", "w25", "x25", "y25", "z25", "s26", "t26", "u26", "v26", "w26", "x26", "y26", "z26", "s27", "t27", "u27", "v27", "w27", "x27", "y27", "z27", "s28", "t28", "u28", "v28", "w28", "x28", "y28", "z28", "s29", "t29", "u29", "v29", "w29", "x29", "y29", "z29", "s30", "t30", "u30", "v30", "w30", "x30", "y30", "z30", "s31", "t31", "u31", "v31", "w31", "x31", "y31", "z31");
        oxe = Arrays.asList("b27", "c27", "d27", "e27", "f27", "g27", "h27", "i27", "b28", "c28", "d28", "e28", "f28", "g28", "h28", "i28", "b29", "c29", "d29", "e29", "f29", "g29", "h29", "i29", "b30", "c30", "d30", "e30", "f30", "g30", "h30", "i30", "b31", "c31", "d31", "e31", "f31", "g31", "h31", "i31", "b32", "c32", "d32", "e32", "f32", "g32", "h32", "i32");
        oxf = Arrays.asList("a03", "b03", "c03", "d03", "e03", "f03", "g03", "h03", "i03", "j03", "k03", "a04", "b04", "c04", "d04", "e04", "f04", "g04", "h04", "i04", "j04", "k04", "a05", "b05", "c05", "d05", "e05", "f05", "g05", "h05", "i05", "j05", "k05", "a06", "b06", "c06", "d06", "e06", "f06", "g06", "h06", "i06", "j06", "k06", "a07", "b07", "c07", "d07", "e07", "f07", "g07", "h07", "i07", "j07", "k07", "a08", "b08", "c08", "d08", "e08", "f08", "g08", "h08");
        oxg = Arrays.asList("u03", "v03", "w03", "x03", "y03", "z03", "aa03", "bb03", "cc03", "dd03", "ee03", "u04", "v04", "w04", "x04", "y04", "z04", "aa04", "bb04", "cc04", "dd04", "ee04", "u05", "v05", "w05", "x05", "y05", "z05", "aa05", "bb05", "cc05", "dd05", "ee05", "u06", "v06", "w06", "x06", "y06", "z06", "aa06", "bb06", "cc06", "dd06", "ee06", "u07", "v07", "w07", "x07", "y07", "z07", "aa07", "bb07", "cc07", "dd07", "ee07", "u08", "v08", "w08", "x08", "y08", "z08", "aa08", "bb08", "cc08", "dd08", "ee08", "bb09", "cc09", "dd09", "ee09", "bb10", "cc10", "dd10", "ee10", "bb11", "cc11", "dd11", "ee11", "bb12", "cc12", "dd12", "ee12");
    }
}

