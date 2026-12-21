// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtomFactory;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ibx
extends izh {
    private static boolean iJB = false;
    private boolean iJC = false;
    private static boolean iJD = false;
    private static ibx iJE = null;
    private bia iJF = new bia();
    private SFSpecialEffectAudio3DAtom iJG = null;
    private boolean iJH = false;
    private SFGUID iJI = null;
    private SFGUID iJJ = null;
    private SFGUID iJK = null;
    private SFGUID iJL = null;
    int iJM = 0;
    boolean iJN = act.ahB;

    public ibx() {
        this.ObjectType = 144;
    }

    @Override
    public void a(lzg lzg2) {
        super.a(lzg2);
        ibx ibx2 = (ibx)lzg2;
        DocumentBuilder documentBuilder = null;
        try {
            documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "copyValues() :" + exception);
            return;
        }
        Document document = documentBuilder.newDocument();
        Node node = this.iJF.a(document, new cuj());
        ibx2.bAV().E(node);
    }

    @Override
    public void initialize() {
        if (!hip.iep) {
            dkh.c(5, this.getClass().getName(), "initialize() : Represantation objects should only be created from the worldbuilder");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_sound_emitter_01.xml";
        if (this.Rotation == null) {
            this.Rotation = new jei();
        }
        super.initialize();
        this.ObjectDescriptionFilename = this.iJF.MY();
        this.iJJ = this.MessageDelegator.DT();
        this.iJK = this.MessageDelegator.DT();
        this.iJI = this.MessageDelegator.DT();
        this.jG(this.iJJ);
    }

    private void jF(SFGUID sFGUID) {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.ey(true);
        dyu2.i(this.GUID);
        dyu2.eE(dyu.aMj);
        dyu2.c(sFGUID);
        this.MessageDelegator.a(dyu2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
        if (sFResponseBase.azW() == 1024) {
            ++this.iJM;
            if (this.iJM == 1) {
                this.jG(this.iJK);
            } else if (this.iJM == 2) {
                this.bAT();
            }
        }
    }

    private void jG(SFGUID sFGUID) {
        ayr ayr2 = (ayr)this.MessageDelegator.ef(1033);
        ayr2.ey(true);
        ayr2.i(this.GUID);
        ayr2.c(sFGUID);
        ayr2.setWidth(0.0f);
        ayr2.bT(0.0f);
        ayr2.bU(0.0f);
        ayr2.setRadius(1.0f);
        ayr2.bS(0.0f);
        ayr2.gA(20);
        ayr2.gB(20);
        ayr2.gC(0);
        ayr2.gD(0);
        ayr2.gz(1);
        ayr2.setPosition(this.Position);
        ayr2.setRotation(this.uX());
        this.MessageDelegator.a(ayr2);
    }

    public String getDisplayName() {
        if (this.iJF != null) {
            return this.iJF.MY();
        }
        return super.getObjectDescriptionFilename();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (iJB != this.iJN) {
            this.bAT();
            this.iJN = iJB;
        }
        if (iJD && iJE != this && !this.iJH) {
            this.iJH = true;
            this.bAU();
        }
        if ((iJE == this || !iJD) && this.iJH) {
            this.iJH = false;
            this.bAU();
        }
    }

    @Override
    public void setRotation(jei jei2) {
        super.setRotation(jei2);
        if (this.MessageDelegator == null) {
            return;
        }
        if (this.iJM > 2 && this.iJL != null) {
            hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
            hnc2.c(this.iJL);
            hnc2.i(this.GUID);
            hnc2.ey(false);
            hnc2.b(false);
            hnc2.setRotation(this.Rotation);
            hnc2.zQ(128);
            this.MessageDelegator.a(hnc2);
        }
        this.bAU();
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (this.iJM > 0) {
            this.f(this.iJJ, sFVector3);
            if (this.iJM > 1) {
                this.f(this.iJK, sFVector3);
            }
        }
        if (this.iJM > 2 && this.iJL != null) {
            hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
            hnc2.c(this.iJL);
            hnc2.i(this.GUID);
            hnc2.ey(false);
            hnc2.b(false);
            hnc2.setPosition(sFVector3);
            hnc2.zQ(64);
            this.MessageDelegator.a(hnc2);
        }
        if (this.iJG != null) {
            this.iJG.setAudioPosition(sFVector3);
        }
    }

    private void f(SFGUID sFGUID, SFVector3 sFVector3) {
        bog bog2 = (bog)this.MessageDelegator.ef(1025);
        bog2.cIC = sFVector3.x;
        bog2.cID = sFVector3.y;
        bog2.cIE = sFVector3.z;
        bog2.cym = this.Rotation.x;
        bog2.cyn = this.Rotation.y;
        bog2.cyo = this.Rotation.z;
        bog2.cIF = this.Rotation.jxk;
        bog2.c(sFGUID);
        bog2.i(this.GUID);
        bog2.ey(false);
        bog2.cIB = 8;
        this.MessageDelegator.a(bog2);
    }

    private void h(SFGUID sFGUID, float f2) {
        kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
        kwa2.Fs(1);
        kwa2.i(this.GUID);
        kwa2.ey(false);
        kwa2.c(sFGUID);
        kwa2.setScale(f2);
        this.MessageDelegator.a(kwa2);
    }

    public void bAT() {
        if (this.iJM > 0) {
            this.h(this.iJJ, iJB ? this.iJF.MZ() : 0.0f);
            if (this.iJM > 1) {
                this.h(this.iJK, this.iJC ? this.iJF.getMaxRadius() : 0.0f);
            }
            if (this.iJM > 1) {
                float f2;
                int n2;
                hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
                hnc2.ey(false);
                hnc2.b(false);
                hnc2.i(this.GUID);
                if (this.iJL == null) {
                    this.iJL = this.MessageDelegator.DT();
                    hnc2.ey(true);
                    hnc2.zQ(1);
                    hnc2.setGlobalColor(new SFColorRGBA(1.0f, 0.0f, 0.0f));
                    hnc2.setPosition(this.getPosition());
                    hnc2.setRotation(this.getRotation());
                    hnc2.setTextureName("");
                    hnc2.setLineWidth(0.06f);
                    hnc2.setConstantSize(false);
                    hnc2.setTransformPoints(true);
                } else {
                    hnc2.zQ(8);
                }
                hnc2.c(this.iJL);
                SFVector3[] sFVector3Array = new SFVector3[84];
                int n3 = 0;
                float f3 = (float)Math.cos(Math.toRadians(this.iJF.MW() / 2));
                float f4 = (float)Math.sin(Math.toRadians(this.iJF.MW() / 2));
                float f5 = (float)Math.cos(Math.toRadians(this.iJF.MU() / 2));
                float f6 = (float)Math.sin(Math.toRadians(this.iJF.MU() / 2));
                f3 *= this.iJF.MZ() * 2.0f;
                f4 *= this.iJF.MZ() * 2.0f;
                int n4 = 0;
                for (n2 = 0; n2 <= 10; ++n2) {
                    f2 = (float)Math.toRadians(n4);
                    if (n2 != 0) {
                        sFVector3Array[n3++] = new SFVector3((double)f4 * Math.cos(f2), (double)f3, (double)f4 * Math.sin(f2));
                    }
                    sFVector3Array[n3++] = new SFVector3((double)f4 * Math.cos(f2), (double)f3, (double)f4 * Math.sin(f2));
                    sFVector3Array[n3++] = new SFVector3(0.0f, 0.0f, 0.0f);
                    if (n2 != 10) {
                        sFVector3Array[n3++] = new SFVector3((double)f4 * Math.cos(f2), (double)f3, (double)f4 * Math.sin(f2));
                    }
                    n4 += 36;
                }
                f5 *= this.iJF.MZ() * 2.0f;
                f6 *= this.iJF.MZ() * 2.0f;
                n4 = 0;
                for (n2 = 0; n2 <= 10; ++n2) {
                    f2 = (float)Math.toRadians(n4);
                    if (n2 != 0) {
                        sFVector3Array[n3++] = new SFVector3((double)f6 * Math.cos(f2), (double)f5, (double)f6 * Math.sin(f2));
                    }
                    sFVector3Array[n3++] = new SFVector3((double)f6 * Math.cos(f2), (double)f5, (double)f6 * Math.sin(f2));
                    sFVector3Array[n3++] = new SFVector3(0.0f, 0.0f, 0.0f);
                    if (n2 != 10) {
                        sFVector3Array[n3++] = new SFVector3((double)f6 * Math.cos(f2), (double)f5, (double)f6 * Math.sin(f2));
                    }
                    n4 += 36;
                }
                hnc2.g(sFVector3Array);
                if (hnc2.bsE() == 1 || this.iJM > 2) {
                    this.MessageDelegator.a(hnc2);
                }
            }
        }
        this.bAU();
    }

    private void bAU() {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = this.iJG;
        if (sFSpecialEffectAudio3DAtom == null) {
            SFSpecialEffectAtomFactory sFSpecialEffectAtomFactory = new SFSpecialEffectAtomFactory();
            sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)sFSpecialEffectAtomFactory.createSpecialEffectAtom(4);
            sFSpecialEffectAudio3DAtom.setGUID(this.iJI);
            sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
        }
        this.iJF.n(this.getRotation());
        sFSpecialEffectAudio3DAtom.setConeOrientation(this.iJF.MV());
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(this.iJF.getConeOutsideVolume());
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(this.iJF.MU());
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(this.iJF.MW());
        sFSpecialEffectAudio3DAtom.setAudioPosition(this.getPosition());
        sFSpecialEffectAudio3DAtom.setLooping(true);
        sFSpecialEffectAudio3DAtom.setXMLFileName(this.iJF.MY());
        sFSpecialEffectAudio3DAtom.setMinDistance(this.iJH ? 0.0f : this.iJF.MZ());
        sFSpecialEffectAudio3DAtom.setMaxDistance(this.iJF.getMaxRadius());
        sFSpecialEffectAudio3DAtom.setRollOffType(this.iJF.getRollOffType());
        if (this.iJG == null) {
            this.iJG = sFSpecialEffectAudio3DAtom;
            this.MessageDelegator.a(this.iJG);
        }
        this.ObjectDescriptionFilename = this.iJF.MY();
    }

    @Override
    public void cleanUp() {
        if (this.iJM > 0) {
            this.jF(this.iJJ);
        }
        if (this.iJM > 1) {
            this.jF(this.iJK);
        }
        if (this.iJM > 2) {
            hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
            hnc2.c(this.iJL);
            hnc2.i(this.GUID);
            hnc2.ey(false);
            hnc2.b(false);
            hnc2.zQ(256);
            this.MessageDelegator.a(hnc2);
        }
        if (this.iJG != null) {
            this.MessageDelegator.bv(this.iJG.getGUID());
        }
        super.cleanUp();
    }

    public bia bAV() {
        return this.iJF;
    }

    public void a(bia bia2) {
        this.iJF = bia2;
    }

    public boolean bAW() {
        return this.iJC;
    }

    public void lM(boolean bl2) {
        this.iJC = bl2;
    }

    public static boolean bAX() {
        return iJD;
    }

    public static void lN(boolean bl2) {
        iJD = bl2;
    }

    public static ibx bAY() {
        return iJE;
    }

    public static void b(ibx ibx2) {
        iJE = ibx2;
    }

    public static boolean bAZ() {
        return iJB;
    }

    public static void lO(boolean bl2) {
        iJB = bl2;
    }
}

