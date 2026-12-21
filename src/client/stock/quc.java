// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Motion;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public class quc {
    private static final double cirj = 10.0;
    private static final double cirk = 0.7;
    private static final int cirl = 4;
    private static final int cmrm = 200;
    private static final int cirm = 42;
    private static final int cirn = 15;
    private static final int ciro = 24;
    private static final int cirp = 11;
    private static final int cirq = 500;
    private static final int cirr = 900;
    private static final float cirs = 17.0f;
    private static final float cirt = 32.0f;
    private static final float ciru = 260.0f;
    private static final float cirv = 2.3f;
    private static final float clcp = 100.0f;
    private static final float clcq = 10000.0f;
    private static final float[] clcr = new float[]{30.0f, 55.0f, 100.0f};
    private static final float[] clcs = new float[]{1.0f, 0.75f, 0.55f};
    private static final int clct = 8;
    static final SFColorRGBA cirw = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final String cexq = "gui/background/background.dds";
    private static final float cfkg = 256.0f;
    private static final float cixb = 14.0f;
    private static final float cixc = 12.0f;
    private static final float cixd = 6.0f;
    private static final float cixe = 0.72f;
    private static final SFColorRGBA cixf = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final float cixg = 0.004f;
    private static final String cixh = "gui/border/frame_captionless/";
    static final String[] cixi = new String[]{"nw", "n", "ne", "w", "e", "sw", "s", "se"};
    private static final int cixj = 0;
    private static final int cixk = 1;
    private static final int cixl = 2;
    private static final int cixm = 3;
    private static final int cixn = 4;
    private static final int cixo = 5;
    private static final int cixp = 6;
    private static final float cixq = 4.0f;
    private static final float cixr = 4.0f;
    private static final float cixs = 12.0f;
    private static final float cixt = 4.0f;
    private static final float cixu = 0.006f;
    private static final float clcu = 0.01f;
    private static final float clcv = 0.004f;
    private static final float clcw = 1.5E-4f;
    private static final float clcx = 6.0E-4f;
    private static final int clcy = 12;
    private static final float cixv = 0.55f;
    private static final int clpn = 346;
    private static final double cirx = 8.0;
    private static final double ciry = 4.0;
    private static final double cirz = 0.9;
    private static final double cisa = 4.0;
    private static final double cisb = 37.0;
    private static final double cisc = 41.0;
    private static final double cisd = 1.8;
    private static final double cmrn = 35.0;
    private static final double cmro = 130.0;
    private static final double cise = 6.0;
    private final ekm cisf;
    private final SFSpecialEffectAtomFactory AtomFactory = new SFSpecialEffectAtomFactory();
    private final Map cisg = new HashMap();

    public quc(ekm ekm2) {
        this.cisf = ekm2;
    }

    public void aaa(SFGUID sFGUID, String string, SFColorRGBA sFColorRGBA, SFChatTextModifier sFChatTextModifier, double d, double d2) {
        this.aaa(sFGUID, string, sFColorRGBA, sFChatTextModifier, d, d2, -1);
    }

    public void aaa(SFGUID sFGUID, String string, SFColorRGBA sFColorRGBA, SFChatTextModifier sFChatTextModifier, double d, double d2, int n) {
        if (sFGUID == null || string == null || string.trim().length() == 0) {
            return;
        }
        if ((string = rgq.cjk(string)) == null || string.trim().length() == 0) {
            return;
        }
        boolean bl = sFChatTextModifier != null && sFChatTextModifier.cmrl;
        SFChatTextModifier$Motion sFChatTextModifier$Motion = sFChatTextModifier != null ? sFChatTextModifier.cira : SFChatTextModifier$Motion.NONE;
        boolean bl2 = sFChatTextModifier$Motion == SFChatTextModifier$Motion.NONE || sFChatTextModifier$Motion == SFChatTextModifier$Motion.SCROLL;
        List list = quc.aaa(string, quc.aab(sFChatTextModifier), sFChatTextModifier != null && sFChatTextModifier.cird ? 900 : 500, bl, bl2 ? 200 : 4);
        if (list.isEmpty()) {
            return;
        }
        int n2 = quc.aab(sFChatTextModifier);
        int n3 = sFChatTextModifier != null && sFChatTextModifier.cird ? 900 : 500;
        que que2 = (que)this.cisg.get(sFGUID);
        if (que2 == null) {
            que2 = new que();
            this.cisg.put(sFGUID, que2);
        }
        que2.clda.clear();
        que2.clda.addAll(list);
        que2.cldb = n2;
        que2.cldc = n3;
        que2.cmrq = bl;
        que2.cldd = -1;
        if (!this.aaa(que2, list, n2, n3, bl)) {
            this.cisg.remove(sFGUID);
            return;
        }
        que2.StartTime = d;
        que2.ciya = d2 > 0.0 ? d2 : 10.0;
        que2.Color = sFColorRGBA != null ? sFColorRGBA : cirw;
        que2.cira = bl2 && list.size() > 4 ? SFChatTextModifier$Motion.SCROLL : sFChatTextModifier$Motion;
        que2.circ = sFChatTextModifier != null && sFChatTextModifier.circ;
        que2.cldi = n >= 0 ? Math.max(0.0f, Math.min(1.0f, (float)n / 100.0f)) : 0.72f;
    }

    private boolean aaa(que que2, List list, int n, int n2, boolean bl) {
        float f;
        if (!(que2.cisj.isEmpty() || que2.cisl == n && que2.cism == n2 && que2.cmrr == bl)) {
            this.aaa(que2);
        }
        que2.cisl = n;
        que2.cism = n2;
        que2.cmrr = bl;
        while (que2.cisj.size() < list.size()) {
            SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = this.aad("", n, n2, bl);
            if (sFSpecialEffect2DTextAtom == null) {
                this.aaa(que2);
                return false;
            }
            que2.cisj.add(sFSpecialEffect2DTextAtom);
        }
        while (que2.cisj.size() > list.size()) {
            int n3 = que2.cisj.size() - 1;
            this.aaa((SFSpecialEffectAtom)que2.cisj.get(n3));
            que2.cisj.remove(n3);
        }
        for (int i = 0; i < list.size(); ++i) {
            ((SFSpecialEffect2DTextAtom)que2.cisj.get(i)).setText((String)list.get(i));
        }
        que2.cisk = 17.0f * ((float)n / 15.0f);
        float f2 = 0.0f;
        for (String string : list) {
            f = quc.aac(string, n, n2, bl);
            if (!(f > f2)) continue;
            f2 = f;
        }
        float f3 = (float)n / 15.0f;
        float f4 = 14.0f * f3;
        f = 12.0f * f3;
        float f5 = 6.0f * f3;
        que2.cmrp = f2;
        que2.cixy = Math.round(f2 + (f4 + f5) * 2.0f);
        que2.cixz = Math.round((float)Math.min(list.size(), 4) * que2.cisk + (f + f5) * 2.0f);
        if (que2.cixw == null) {
            que2.cixw = this.vmq();
        }
        for (int i = 0; i < que2.cixx.length; ++i) {
            if (que2.cixx[i] != null) continue;
            que2.cixx[i] = this.aah(cixh + cixi[i] + ".dds", 0.006f);
        }
        return true;
    }

    private static int bfa(float f) {
        for (int i = 0; i < clcr.length; ++i) {
            if (!(f <= clcr[i] * clcr[i])) continue;
            return i;
        }
        return clcr.length - 1;
    }

    private void aab(que que2, float f) {
        int n = quc.bfa(f);
        if (n == que2.cldd) {
            return;
        }
        int n2 = Math.round((float)que2.cldb * clcs[n]);
        if (n2 < 8) {
            n2 = 8;
        }
        if (n2 != que2.cisl) {
            this.aaa(que2, que2.clda, n2, que2.cldc, que2.cmrq);
        }
        que2.cldd = n;
    }

    private static float aac(String string, int n, int n2, boolean bl) {
        try {
            SFSize sFSize = SFJNIUtils.bvkt.getSinglelineTextSize("Arial", n, n2, bl, string);
            if (sFSize != null && sFSize.W > 0) {
                return sFSize.W;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return (float)string.length() * ((float)n * 0.55f);
    }

    private static int aab(SFChatTextModifier sFChatTextModifier) {
        if (sFChatTextModifier == null) {
            return 15;
        }
        switch (sFChatTextModifier.cire) {
            case BIG: {
                return 24;
            }
            case SMALL: {
                return 11;
            }
        }
        return 15;
    }

    public void aej(double d) {
        if (this.cisg.isEmpty()) {
            return;
        }
        dou dou2 = SFSpecialEffect.getSpecialEffectCameraManager();
        if (dou2 == null || dou2.jcs() == null) {
            return;
        }
        SFVector3 sFVector3 = dou2.getCameraReadOnlyPosition();
        Iterator iterator = this.cisg.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            que que2 = (que)entry.getValue();
            que2.cldg = false;
            double d2 = d - que2.StartTime;
            if (d2 >= que2.ciya) {
                this.aaa(que2);
                iterator.remove();
                continue;
            }
            Object object = this.brc((SFGUID)entry.getKey());
            if (object == null) {
                this.aaa(que2);
                iterator.remove();
                continue;
            }
            que2.cldf = object;
            que2.clde = Float.MAX_VALUE;
            if (sFVector3 != null) {
                float f = ((SFVector3)object).x - sFVector3.x;
                float f2 = ((SFVector3)object).y + 2.3f - sFVector3.y;
                float f3 = ((SFVector3)object).z - sFVector3.z;
                que2.clde = f * f + f2 * f2 + f3 * f3;
            }
            que2.cldg = true;
        }
        for (que que2 : this.cisg.values()) {
            if (!que2.cldg) continue;
            int n = 0;
            for (Object object : this.cisg.values()) {
                if (!((que)object).cldg || object == que2 || !(((que)object).clde < que2.clde)) continue;
                ++n;
            }
            if (n > 11) {
                n = 11;
            }
            que2.cldh = 11 - n;
            this.aaa(que2, que2.cldf, dou2, d - que2.StartTime, d);
        }
    }

    public void clear() {
        for (que que2 : this.cisg.values()) {
            this.aaa(que2);
        }
        this.cisg.clear();
    }

    private void aaa(que que2, SFVector3 sFVector3, dou dou2, double d, double d2) {
        int n;
        float f;
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.y += 2.3f;
        SFVector3 sFVector33 = dou2.getCameraReadOnlyPosition();
        if (sFVector33 != null) {
            float f2 = sFVector32.x - sFVector33.x;
            float f3 = sFVector32.y - sFVector33.y;
            f = sFVector32.z - sFVector33.z;
            float f4 = f2 * f2 + f3 * f3 + f * f;
            if (f4 > 10000.0f) {
                if (!que2.clcz) {
                    quc.aaa(que2, 0.0f);
                    SFColorRGBA sFColorRGBA = que2.Color;
                    for (int i = 0; i < que2.cisj.size(); ++i) {
                        SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)que2.cisj.get(i);
                        if (sFSpecialEffect2DTextAtom == null) continue;
                        sFSpecialEffect2DTextAtom.setColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 0.0f));
                    }
                    que2.clcz = true;
                }
                return;
            }
            que2.clcz = false;
            this.aab(que2, f4);
        }
        SFVector3 sFVector34 = nsk.aaa(sFVector32, dou2.jcs().jhz(), dou2.jcs().jia());
        boolean bl = !(sFVector34.z < 0.0f) && !(sFVector34.z > 1.0f);
        f = 1.0f;
        double d3 = d / que2.ciya;
        if (d3 > 0.7) {
            f = (float)(1.0 - (d3 - 0.7) / 0.30000000000000004);
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (!bl) {
            f = 0.0f;
        }
        if (que2.cira == SFChatTextModifier$Motion.FLASH) {
            f *= (float)(0.55 + 0.45 * Math.sin(d2 * 8.0));
        }
        int n2 = que2.cisj.size();
        int n3 = Math.min(n2, 4);
        float f5 = f * que2.cldi;
        quc.aaa(que2, f5);
        float f6 = 0.004f + (float)que2.cldh * 6.0E-4f;
        if (que2.cixw != null) {
            que2.cixw.setZ(f6);
        }
        for (n = 0; n < que2.cixx.length; ++n) {
            if (que2.cixx[n] == null) continue;
            que2.cixx[n].setZ(f6 + 1.5E-4f);
        }
        for (n = 0; n < que2.cisj.size(); ++n) {
            SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)que2.cisj.get(n);
            if (sFSpecialEffect2DTextAtom == null) continue;
            sFSpecialEffect2DTextAtom.setZPos(f6 + 3.0E-4f);
        }
        if (que2.cixw != null && bl) {
            float f7 = 18.0f * ((float)que2.cisl / 15.0f);
            float f8 = Math.round(sFVector34.y - (float)n3 * que2.cisk - f7);
            float f9 = Math.round(sFVector34.x - que2.cixy * 0.5f);
            que2.cixw.setTranslation(new SFVector2(f9, f8));
            que2.cixw.setScaling(new SFVector2(que2.cixy / 256.0f, que2.cixz / 256.0f));
            quc.aaa(que2, f9, f8);
        }
        for (int i = 0; i < n2; ++i) {
            float f10;
            SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)que2.cisj.get(i);
            SFColorRGBA sFColorRGBA = que2.circ ? quc.aad(d2, i) : que2.Color;
            sFSpecialEffect2DTextAtom.setColor(new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f));
            if (!bl) continue;
            float f11 = sFVector34.x;
            float f12 = sFVector34.y - (float)(n2 - i) * que2.cisk;
            float f13 = 18.0f * ((float)que2.cisl / 15.0f);
            float f14 = sFVector34.x - que2.cixy * 0.5f;
            float f15 = sFVector34.y - (float)n3 * que2.cisk - f13;
            int n4 = Math.round(f15 + 4.0f);
            int n5 = Math.round(f15 + que2.cixz - 4.0f);
            int n6 = Math.round(f14 + 4.0f);
            int n7 = Math.round(f14 + que2.cixy - 4.0f);
            boolean bl2 = que2.cira == SFChatTextModifier$Motion.SCROLL || que2.cira == SFChatTextModifier$Motion.SCROLL2;
            switch (que2.cira) {
                case WAVE: {
                    f12 += (float)(Math.sin(d2 * 4.0 + (double)i * 0.9) * 4.0);
                    break;
                }
                case SHAKE: {
                    f11 += (float)(Math.sin(d2 * 37.0 + (double)i) * 1.8);
                    f12 += (float)(Math.cos(d2 * 41.0 + (double)i) * 1.8);
                    break;
                }
                case SCROLL: {
                    f10 = (float)n2 * que2.cisk;
                    float f16 = Math.max(1.0f, que2.cixz - 8.0f);
                    float f17 = f16 + f10;
                    float f18 = (float)((d2 - que2.StartTime) * 35.0 % (double)f17);
                    f12 = (float)n5 - f18 + (float)i * que2.cisk;
                    break;
                }
                case SCROLL2: {
                    f10 = Math.max(1.0f, que2.cixy - 8.0f);
                    float f16 = f10 + que2.cmrp;
                    float f17 = (float)((d2 - que2.StartTime) * 130.0 % (double)f16);
                    f11 = (float)n7 + que2.cmrp * 0.5f - f17;
                    break;
                }
            }
            sFSpecialEffect2DTextAtom.setUsePostClippingRectangle(bl2);
            if (bl2) {
                f10 = f11 - 260.0f;
                sFSpecialEffect2DTextAtom.setPostClippingRectangleLeft(Math.round((float)n6 - f10));
                sFSpecialEffect2DTextAtom.setPostClippingRectangleRight(Math.round((float)n7 - f10));
                sFSpecialEffect2DTextAtom.setPostClippingRectangleTop(Math.round((float)n4 - f12));
                sFSpecialEffect2DTextAtom.setPostClippingRectangleBottom(Math.round((float)n5 - f12));
            }
            sFSpecialEffect2DTextAtom.setPosition(new SFVector2(f11 - 260.0f, f12));
            sFSpecialEffect2DTextAtom.setRectStop(new SFVector2(f11 + 260.0f, f12 + 32.0f));
        }
    }

    private static SFColorRGBA aad(double d, int n) {
        int n2;
        int n3;
        String[] stringArray = SFChatTextModifier.vmc();
        SFColorRGBA sFColorRGBA = hyl.aaa(stringArray[n3 = ((n2 = (int)Math.floor(d * 6.0) + n) % stringArray.length + stringArray.length) % stringArray.length], null);
        return sFColorRGBA != null ? sFColorRGBA : cirw;
    }

    private SFVector3 brc(SFGUID sFGUID) {
        try {
            SFObject sFObject = this.cisf.kbw().kbs().aad(sFGUID);
            if (!(sFObject instanceof SFPhysicalObject)) {
                return null;
            }
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)sFObject;
            if (sFPhysicalObject.gdz() == null) {
                return null;
            }
            return sFPhysicalObject.gdz().gav();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private SFSpecialEffect2DTextAtom aad(String string, int n, int n2, boolean bl) {
        try {
            SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom = (SFSpecialEffect2DTextAtom)this.AtomFactory.createSpecialEffectAtom(27);
            if (sFSpecialEffect2DTextAtom == null) {
                return null;
            }
            sFSpecialEffect2DTextAtom.setGUID(this.cisf.kbu());
            sFSpecialEffect2DTextAtom.setFontSize(n);
            sFSpecialEffect2DTextAtom.setFontWeight(n2);
            sFSpecialEffect2DTextAtom.setFontPitch(0);
            sFSpecialEffect2DTextAtom.setTheFont("Arial");
            sFSpecialEffect2DTextAtom.setItalic(bl);
            sFSpecialEffect2DTextAtom.setText(string);
            sFSpecialEffect2DTextAtom.setColor(cirw);
            sFSpecialEffect2DTextAtom.setDisplayMethod(32);
            sFSpecialEffect2DTextAtom.setZPos(0.01f);
            sFSpecialEffect2DTextAtom.setPosition(new SFVector2(-10000.0f, -10000.0f));
            sFSpecialEffect2DTextAtom.setRectStop(new SFVector2(-9480.0f, -9968.0f));
            sFSpecialEffect2DTextAtom.setUsePostClippingRectangle(false);
            this.cisf.aaa(sFSpecialEffect2DTextAtom);
            return sFSpecialEffect2DTextAtom;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private SFSpecialEffectRenderEffect2DAtom vmq() {
        return this.aah(cexq, 0.004f);
    }

    private static void aaa(que que2, float f) {
        SFColorRGBA sFColorRGBA = new SFColorRGBA(quc.cixf.r, quc.cixf.g, quc.cixf.b, f);
        if (que2.cixw != null) {
            que2.cixw.setColor(sFColorRGBA);
        }
        for (int i = 0; i < que2.cixx.length; ++i) {
            if (que2.cixx[i] == null) continue;
            que2.cixx[i].setColor(sFColorRGBA);
        }
    }

    private static void aaa(que que2, float f, float f2) {
        float f3 = que2.cixy - 8.0f;
        float f4 = que2.cixz - 8.0f;
        if (f3 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        float f5 = f - 4.0f;
        float f6 = f + que2.cixy - 4.0f;
        float f7 = f2 - 12.0f;
        float f8 = f2 + que2.cixz - 4.0f;
        float f9 = f + 4.0f;
        float f10 = f2 + 4.0f;
        for (int i = 0; i < que2.cixx.length; ++i) {
            float f11;
            float f12;
            SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom = que2.cixx[i];
            if (sFSpecialEffectRenderEffect2DAtom == null) continue;
            float f13 = 1.0f;
            float f14 = 1.0f;
            switch (i) {
                case 0: {
                    f12 = f5;
                    f11 = f7;
                    break;
                }
                case 2: {
                    f12 = f6;
                    f11 = f7;
                    break;
                }
                case 5: {
                    f12 = f5;
                    f11 = f8;
                    break;
                }
                case 1: {
                    f12 = f9;
                    f11 = f7;
                    f13 = f3 / 4.0f;
                    break;
                }
                case 6: {
                    f12 = f9;
                    f11 = f8;
                    f13 = f3 / 4.0f;
                    break;
                }
                case 3: {
                    f12 = f5;
                    f11 = f10;
                    f14 = f4 / 4.0f;
                    break;
                }
                case 4: {
                    f12 = f6;
                    f11 = f10;
                    f14 = f4 / 4.0f;
                    break;
                }
                default: {
                    f12 = f6;
                    f11 = f8;
                }
            }
            sFSpecialEffectRenderEffect2DAtom.setTranslation(new SFVector2(f12, f11));
            sFSpecialEffectRenderEffect2DAtom.setScaling(new SFVector2(f13, f14));
        }
    }

    private SFSpecialEffectRenderEffect2DAtom aah(String string, float f) {
        try {
            SFSpecialEffectRenderEffect2DAtom sFSpecialEffectRenderEffect2DAtom = (SFSpecialEffectRenderEffect2DAtom)this.AtomFactory.createSpecialEffectAtom(15);
            if (sFSpecialEffectRenderEffect2DAtom == null) {
                return null;
            }
            sFSpecialEffectRenderEffect2DAtom.setGUID(this.cisf.kbu());
            sFSpecialEffectRenderEffect2DAtom.setTextureName(string);
            sFSpecialEffectRenderEffect2DAtom.setVisible(true);
            sFSpecialEffectRenderEffect2DAtom.setUseScaling(true);
            sFSpecialEffectRenderEffect2DAtom.setUseRotation(false);
            sFSpecialEffectRenderEffect2DAtom.setUseClipping(false);
            sFSpecialEffectRenderEffect2DAtom.setColor(new SFColorRGBA(quc.cixf.r, quc.cixf.g, quc.cixf.b, 0.0f));
            sFSpecialEffectRenderEffect2DAtom.setZ(0.0f + f);
            sFSpecialEffectRenderEffect2DAtom.setTranslation(new SFVector2(-10000.0f, -10000.0f));
            this.cisf.aaa(sFSpecialEffectRenderEffect2DAtom);
            return sFSpecialEffectRenderEffect2DAtom;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private void brd(SFGUID sFGUID) {
        que que2 = (que)this.cisg.remove(sFGUID);
        if (que2 != null) {
            this.aaa(que2);
        }
    }

    private void aaa(que que2) {
        for (SFSpecialEffect2DTextAtom sFSpecialEffect2DTextAtom : que2.cisj) {
            this.aaa(sFSpecialEffect2DTextAtom);
        }
        que2.cisj.clear();
        if (que2.cixw != null) {
            this.aaa(que2.cixw);
            que2.cixw = null;
        }
        for (int i = 0; i < que2.cixx.length; ++i) {
            if (que2.cixx[i] == null) continue;
            this.aaa(que2.cixx[i]);
            que2.cixx[i] = null;
        }
    }

    private void aaa(SFSpecialEffectAtom sFSpecialEffectAtom) {
        try {
            this.cisf.aoi(sFSpecialEffectAtom.getGUID());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static List aaa(String string, int n, int n2, boolean bl, int n3) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        String string2 = string.trim();
        while (string2.length() > 0 && arrayList.size() < n3) {
            if (quc.aac(string2, n, n2, bl) <= 346.0f) {
                arrayList.add(string2);
                string2 = "";
                break;
            }
            int n4 = quc.aae(string2, n, n2, bl);
            int n5 = string2.lastIndexOf(32, n4);
            if (n5 > 0) {
                n4 = n5;
            }
            if (n4 <= 0) {
                n4 = 1;
            }
            arrayList.add(string2.substring(0, n4).trim());
            string2 = string2.substring(n4).trim();
        }
        if (string2.length() > 0 && !arrayList.isEmpty()) {
            String string3 = (String)arrayList.get(arrayList.size() - 1);
            while (string3.length() > 0 && quc.aac(string3 + "...", n, n2, bl) > 346.0f) {
                string3 = string3.substring(0, string3.length() - 1);
            }
            arrayList.set(arrayList.size() - 1, string3.trim() + "...");
        }
        return arrayList;
    }

    private static int aae(String string, int n, int n2, boolean bl) {
        int n3 = 0;
        int n4 = string.length();
        while (n3 < n4) {
            int n5 = (n3 + n4 + 1) / 2;
            if (quc.aac(string.substring(0, n5), n, n2, bl) <= 346.0f) {
                n3 = n5;
                continue;
            }
            n4 = n5 - 1;
        }
        return n3;
    }
}

