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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class dwu
extends duw {
    private static boolean aabp = false;
    private boolean aabq = false;
    private static boolean aabr = false;
    private static dwu aabs = null;
    private cfy aabt = new cfy();
    private SFSpecialEffectAudio3DAtom aabu = null;
    private boolean aabv = false;
    private SFGUID aabw = null;
    private SFGUID aabx = null;
    private SFGUID aaby = null;
    private SFGUID aabz = null;
    int aaca = 0;
    boolean aacb = SFWorldbuilderGlobals.bvyu;

    public dwu() {
        this.ObjectType = 144;
    }

    @Override
    public void aab(duz duz2) {
        super.aab(duz2);
        dwu dwu2 = (dwu)duz2;
        DocumentBuilder documentBuilder = null;
        try {
            documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "copyValues() :" + String.valueOf(exception));
            return;
        }
        Document document = documentBuilder.newDocument();
        Node node = this.aabt.aaa(document, new lrs());
        dwu2.jzf().aaj(node);
    }

    @Override
    public void initialize() {
        if (!SFDarkfallConfig.bpli) {
            nhv.aav(5, this.getClass().getName(), "initialize() : Represantation objects should only be created from the worldbuilder");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_sound_emitter_01.xml";
        if (this.Rotation == null) {
            this.Rotation = new nir();
        }
        super.initialize();
        this.ObjectDescriptionFilename = this.aabt.fur();
        this.aabx = this.MessageDelegator.kbu();
        this.aaby = this.MessageDelegator.kbu();
        this.aabw = this.MessageDelegator.kbu();
        this.bdz(this.aabx);
    }

    private void bdy(SFGUID sFGUID) {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.bjk(true);
        mjc2.blu(this.GUID);
        mjc2.cqn(mjc.aiux);
        mjc2.ahm(sFGUID);
        this.MessageDelegator.aaa(mjc2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
        if (sFResponseBase.roa() == 1024) {
            ++this.aaca;
            if (this.aaca == 1) {
                this.bdz(this.aaby);
            } else if (this.aaca == 2) {
                this.jzd();
            }
        }
    }

    private void bdz(SFGUID sFGUID) {
        mji mji2 = (mji)this.MessageDelegator.aae(1033);
        mji2.bjk(true);
        mji2.blu(this.GUID);
        mji2.ahm(sFGUID);
        mji2.apk(0.0f);
        mji2.apl(0.0f);
        mji2.apm(0.0f);
        mji2.setRadius(1.0f);
        mji2.apj(0.0f);
        mji2.cez(20);
        mji2.cfa(20);
        mji2.cfb(0);
        mji2.cfc(0);
        mji2.cvr(1);
        mji2.setPosition(this.Position);
        mji2.setRotation(this.cob());
        this.MessageDelegator.aaa(mji2);
    }

    public String getDisplayName() {
        if (this.aabt != null) {
            return this.aabt.fur();
        }
        return super.getObjectDescriptionFilename();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (aabp != this.aacb) {
            this.jzd();
            this.aacb = aabp;
        }
        if (aabr && aabs != this && !this.aabv) {
            this.aabv = true;
            this.jze();
        }
        if ((aabs == this || !aabr) && this.aabv) {
            this.aabv = false;
            this.jze();
        }
    }

    @Override
    public void setRotation(nir nir2) {
        super.setRotation(nir2);
        if (this.MessageDelegator == null) {
            return;
        }
        if (this.aaca > 2 && this.aabz != null) {
            miw miw2 = (miw)this.MessageDelegator.aae(1031);
            miw2.ahm(this.aabz);
            miw2.blu(this.GUID);
            miw2.bjk(false);
            miw2.ayg(false);
            miw2.setRotation(this.Rotation);
            miw2.dqi(128);
            this.MessageDelegator.aaa(miw2);
        }
        this.jze();
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (this.aaca > 0) {
            this.aak(this.aabx, sFVector3);
            if (this.aaca > 1) {
                this.aak(this.aaby, sFVector3);
            }
        }
        if (this.aaca > 2 && this.aabz != null) {
            miw miw2 = (miw)this.MessageDelegator.aae(1031);
            miw2.ahm(this.aabz);
            miw2.blu(this.GUID);
            miw2.bjk(false);
            miw2.ayg(false);
            miw2.setPosition(sFVector3);
            miw2.dqi(64);
            this.MessageDelegator.aaa(miw2);
        }
        if (this.aabu != null) {
            this.aabu.setAudioPosition(sFVector3);
        }
    }

    private void aak(SFGUID sFGUID, SFVector3 sFVector3) {
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        miz2.bbm = this.Rotation.x;
        miz2.bbn = this.Rotation.y;
        miz2.bbo = this.Rotation.z;
        miz2.blag = this.Rotation.btms;
        miz2.ahm(sFGUID);
        miz2.blu(this.GUID);
        miz2.bjk(false);
        miz2.blac = 8;
        this.MessageDelegator.aaa(miz2);
    }

    private void aan(SFGUID sFGUID, float f) {
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.cqm(1);
        mjb2.blu(this.GUID);
        mjb2.bjk(false);
        mjb2.ahm(sFGUID);
        mjb2.setScale(f);
        this.MessageDelegator.aaa(mjb2);
    }

    public void jzd() {
        if (this.aaca > 0) {
            this.aan(this.aabx, aabp ? this.aabt.fus() : 0.0f);
            if (this.aaca > 1) {
                this.aan(this.aaby, this.aabq ? this.aabt.getMaxRadius() : 0.0f);
            }
            if (this.aaca > 1) {
                float f;
                int n;
                miw miw2 = (miw)this.MessageDelegator.aae(1031);
                miw2.bjk(false);
                miw2.ayg(false);
                miw2.blu(this.GUID);
                if (this.aabz == null) {
                    this.aabz = this.MessageDelegator.kbu();
                    miw2.bjk(true);
                    miw2.dqi(1);
                    miw2.setGlobalColor(new SFColorRGBA(1.0f, 0.0f, 0.0f));
                    miw2.setPosition(this.getPosition());
                    miw2.setRotation(this.getRotation());
                    miw2.setTextureName("");
                    miw2.setLineWidth(0.06f);
                    miw2.setConstantSize(false);
                    miw2.setTransformPoints(true);
                } else {
                    miw2.dqi(8);
                }
                miw2.ahm(this.aabz);
                SFVector3[] sFVector3Array = new SFVector3[84];
                int n2 = 0;
                float f2 = (float)Math.cos(Math.toRadians(this.aabt.fup() / 2));
                float f3 = (float)Math.sin(Math.toRadians(this.aabt.fup() / 2));
                float f4 = (float)Math.cos(Math.toRadians(this.aabt.fun() / 2));
                float f5 = (float)Math.sin(Math.toRadians(this.aabt.fun() / 2));
                f2 *= this.aabt.fus() * 2.0f;
                f3 *= this.aabt.fus() * 2.0f;
                int n3 = 0;
                for (n = 0; n <= 10; ++n) {
                    f = (float)Math.toRadians(n3);
                    if (n != 0) {
                        sFVector3Array[n2++] = new SFVector3((double)f3 * Math.cos(f), (double)f2, (double)f3 * Math.sin(f));
                    }
                    sFVector3Array[n2++] = new SFVector3((double)f3 * Math.cos(f), (double)f2, (double)f3 * Math.sin(f));
                    sFVector3Array[n2++] = new SFVector3(0.0f, 0.0f, 0.0f);
                    if (n != 10) {
                        sFVector3Array[n2++] = new SFVector3((double)f3 * Math.cos(f), (double)f2, (double)f3 * Math.sin(f));
                    }
                    n3 += 36;
                }
                f4 *= this.aabt.fus() * 2.0f;
                f5 *= this.aabt.fus() * 2.0f;
                n3 = 0;
                for (n = 0; n <= 10; ++n) {
                    f = (float)Math.toRadians(n3);
                    if (n != 0) {
                        sFVector3Array[n2++] = new SFVector3((double)f5 * Math.cos(f), (double)f4, (double)f5 * Math.sin(f));
                    }
                    sFVector3Array[n2++] = new SFVector3((double)f5 * Math.cos(f), (double)f4, (double)f5 * Math.sin(f));
                    sFVector3Array[n2++] = new SFVector3(0.0f, 0.0f, 0.0f);
                    if (n != 10) {
                        sFVector3Array[n2++] = new SFVector3((double)f5 * Math.cos(f), (double)f4, (double)f5 * Math.sin(f));
                    }
                    n3 += 36;
                }
                miw2.aak(sFVector3Array);
                if (miw2.reu() == 1 || this.aaca > 2) {
                    this.MessageDelegator.aaa(miw2);
                }
            }
        }
        this.jze();
    }

    private void jze() {
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = this.aabu;
        if (sFSpecialEffectAudio3DAtom == null) {
            SFSpecialEffectAtomFactory sFSpecialEffectAtomFactory = new SFSpecialEffectAtomFactory();
            sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)sFSpecialEffectAtomFactory.createSpecialEffectAtom(4);
            sFSpecialEffectAudio3DAtom.setGUID(this.aabw);
            sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
        }
        this.aabt.aaf(this.getRotation());
        sFSpecialEffectAudio3DAtom.setConeOrientation(this.aabt.fuo());
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(this.aabt.getConeOutsideVolume());
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(this.aabt.fun());
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(this.aabt.fup());
        sFSpecialEffectAudio3DAtom.setAudioPosition(this.getPosition());
        sFSpecialEffectAudio3DAtom.setLooping(true);
        sFSpecialEffectAudio3DAtom.setXMLFileName(this.aabt.fur());
        sFSpecialEffectAudio3DAtom.setMinDistance(this.aabv ? 0.0f : this.aabt.fus());
        sFSpecialEffectAudio3DAtom.setMaxDistance(this.aabt.getMaxRadius());
        sFSpecialEffectAudio3DAtom.setRollOffType(this.aabt.getRollOffType());
        if (this.aabu == null) {
            this.aabu = sFSpecialEffectAudio3DAtom;
            this.MessageDelegator.aaa(this.aabu);
        }
        this.ObjectDescriptionFilename = this.aabt.fur();
    }

    @Override
    public void cleanUp() {
        if (this.aaca > 0) {
            this.bdy(this.aabx);
        }
        if (this.aaca > 1) {
            this.bdy(this.aaby);
        }
        if (this.aaca > 2) {
            miw miw2 = (miw)this.MessageDelegator.aae(1031);
            miw2.ahm(this.aabz);
            miw2.blu(this.GUID);
            miw2.bjk(false);
            miw2.ayg(false);
            miw2.dqi(256);
            this.MessageDelegator.aaa(miw2);
        }
        if (this.aabu != null) {
            this.MessageDelegator.aoi(this.aabu.getGUID());
        }
        super.cleanUp();
    }

    public cfy jzf() {
        return this.aabt;
    }

    public void aaa(cfy cfy2) {
        this.aabt = cfy2;
    }

    public boolean jzg() {
        return this.aabq;
    }

    public void aui(boolean bl) {
        this.aabq = bl;
    }

    public static boolean jzh() {
        return aabr;
    }

    public static void auj(boolean bl) {
        aabr = bl;
    }

    public static dwu jzi() {
        return aabs;
    }

    public static void aaa(dwu dwu2) {
        aabs = dwu2;
    }

    public static boolean jzj() {
        return aabp;
    }

    public static void auk(boolean bl) {
        aabp = bl;
    }
}

