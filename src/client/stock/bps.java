// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bps
extends duw {
    public static final int mcm = 1;
    public static final int mcn = 2;
    public static final int mco = 3;
    public static final int mcp = 1;
    public static final int mcq = 2;
    protected int mcr = 0;
    protected int mcs = 1;
    protected List mct = ner.rzj();
    protected List mcu = ner.rzj();
    protected List mcv = ner.rzj();
    protected Map mcw = ner.rzk();
    protected String mcx = null;
    protected boolean mcy = true;
    protected boolean mcz = true;
    protected boolean mda = false;
    protected dve mdb = null;
    protected boolean abf = false;
    private boolean mdc = false;

    public bps() {
        this.ObjectType = 29;
    }

    public void aiy(boolean bl) {
        this.mdc = bl;
    }

    public List esg() {
        return this.mcv;
    }

    public boolean esh() {
        return this.mdc;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (!this.ObjectDescriptionFilename.equals("n/a")) assert (false);
            if (this.MessageDelegator != null && this.mcy) {
                int n = this.mct.size();
                for (int i = 0; i < n; ++i) {
                    Object e = this.mct.get(i);
                    if (this.Rotation == null || !(e instanceof cgf) || this.mda || e instanceof bbj) {
                        // empty if block
                    }
                    if (e instanceof SFObject) {
                        cgf cgf2 = (cgf)e;
                        this.MessageDelegator.aaa(cgf2);
                        continue;
                    }
                    if (!(e instanceof njt)) continue;
                    assert (false) : "SFSpecialEffectNodeObject no longer supported!";
                    this.aaa((njt)e);
                }
            }
            if (SFDarkfallConfig.bpli) {
                this.ObjectDescriptionFilename = "gizmos\\gizmo_collection_01.xml";
                this.jrs();
            } else {
                this.rno = true;
            }
            this.mda = false;
            this.Initialized = true;
        }
    }

    private void aaa(njt njt2) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.setDuration(-2.0);
        gsk2.adm(njt2.ske());
        int n = 8;
        if (njt2.skc() != null) {
            gsk2.adl(njt2.skc());
            n |= 2;
        }
        gsk2.ctm(n);
        gsk2.setSpecialEffectType(SFSpecialEffectConstants.ago(njt2.skd()));
        this.MessageDelegator.abd(gsk2);
    }

    public boolean esi() {
        return this.mcy;
    }

    public void aiz(boolean bl) {
        this.mcy = bl;
    }

    public boolean aoh(SFGUID sFGUID) {
        return this.mcw.containsKey(sFGUID);
    }

    public void esj() {
        this.esr();
        int n = this.mct.size();
        this.mcw.clear();
        for (int i = 0; i < n; ++i) {
            SFObject sFObject = (SFObject)this.mct.get(0);
            if (sFObject instanceof cgf) {
                cgf cgf2 = (cgf)sFObject;
                cgf2.removeObserverObject(this.getGUID());
            }
            this.mct.remove(0);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.Initialized) {
            // empty if block
        }
        int n = sFMessageBase.kor();
        switch (n) {
            case 9475: {
                this.aaa((fdu)sFMessageBase);
                return;
            }
            case 9476: {
                this.aaa((fds)sFMessageBase);
                return;
            }
            case 1025: {
                this.aaa((gda)sFMessageBase);
                return;
            }
            case 1027: {
                this.handleObjectRemoveMessage((gdg)sFMessageBase);
                return;
            }
            case 3330: {
                this.aaa((fhq)sFMessageBase);
                break;
            }
            case 6913: {
                this.aaa((gqb)sFMessageBase);
                break;
            }
            default: {
                SFObject sFObject = null;
                int n2 = this.mct.size();
                for (int i = 0; i < n2; ++i) {
                    sFObject = (SFObject)this.mct.get(i);
                    if (!(sFObject instanceof cgf)) continue;
                    ((cgf)sFObject).receiveMessage(sFMessageBase);
                }
            }
        }
    }

    protected void aaa(gqb gqb2) {
        cgf cgf2 = null;
        int n = this.mct.size();
        for (int i = 0; i < n; ++i) {
            cgf2 = (cgf)this.mct.get(i);
            if (!cgf2.isInitialized()) continue;
            gqb gqb3 = (gqb)this.MessageDelegator.aap(6913, gqb2.aej(), cgf2.getGUID());
            gqb3.ctb(gqb2.lmd());
            gqb3.cgq(gqb2.kfb());
            gqb3.setShaderName(gqb2.gtz());
            gqb3.bgu(gqb2.gra());
            gqb3.ahm(gqb2.bsf());
            gqb3.bga(gqb2.kot());
            cgf2.receiveMessage(gqb3);
        }
    }

    protected void aaa(fhq fhq2) {
        for (SFObject sFObject : this.mct) {
            if (sFObject.getGUID().equals(this.GUID) || !(sFObject instanceof bbj)) continue;
            mht mht2 = (mht)this.MessageDelegator.aae(2820);
            mht2.cnf(mht.ahld);
            mht2.aaj(new SFVector3[]{new SFVector3(((bbj)((Object)sFObject)).getPosition())});
            mht2.ahm(fhq2.bsf());
            mht2.blu(sFObject.getGUID());
            this.MessageDelegator.aaa(mht2);
        }
    }

    protected void aaa(fds fds2) {
        if (fds2.kwq() == 1) {
            if (!fds2.kwr()) {
                fds2.awk(true);
                this.esr();
                this.MessageDelegator.abd(fds2);
            } else {
                int n = this.mct.size();
                for (int i = 0; i < n; ++i) {
                    this.aab((SFObject)this.mct.get(0), false);
                }
                this.MessageDelegator.aoi(this.GUID);
            }
        } else if (fds2.kwq() == 3) {
            this.ObjectDescriptionFilename = null;
        }
    }

    protected void aaa(fdu fdu2) {
        SFObject sFObject = fdu2.kwx();
        if (sFObject != null) {
            this.aaa(sFObject);
        } else if (fdu2.kwy() != null && (sFObject = this.MessageDelegator.aad(fdu2.kwy())) != null) {
            this.aaa(sFObject);
        }
    }

    @Override
    protected final void handleObjectRemoveMessage(gdg gdg2) {
        if (gdg2.bsf() != null) {
            if (gdg2.bsf().equals(this.GUID)) {
                this.MessageDelegator.aoi(this.GUID);
            } else {
                this.aas(gdg2.bsf(), true);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 4868) {
            SFVector3 sFVector3 = new SFVector3();
            mrq mrq2 = (mrq)sFResponseBase;
            for (int i = 0; i < mrq2.roi().length; ++i) {
                if (!mrq2.roi()[i]) continue;
                SFVector3 sFVector32 = mrq2.roj()[i];
                sFVector3.y = sFVector32.y - this.Position.y;
                gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, this.GUID);
                gda2.cqj(2);
                gda2.setPosition(sFVector3);
                gda2.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
                this.MessageDelegator.abd(gda2);
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 1) {
            if (((mqd)sFResourceResponseBase).kph() == 0) {
                this.esq();
                if (this.Scale != 1.0f) assert (false);
                if (this.zmj != null) {
                    int n = this.zmj.size();
                    for (int i = 0; i < n; ++i) {
                        this.receiveMessage((SFMessageBase)this.zmj.get(i));
                    }
                    this.zmj.clear();
                    this.zmj = null;
                }
                super.receiveResourceResponse(sFResourceResponseBase);
            } else {
                this.MessageDelegator.aoi(this.GUID);
            }
        }
    }

    public void aaa(SFObject sFObject) {
        this.aaa(sFObject, true);
    }

    public void aaa(SFObject sFObject, boolean bl) {
        cgf cgf2;
        if (sFObject instanceof cgf) {
            cgf2 = (cgf)sFObject;
            cgf2.addObserverObject(this.GUID);
        }
        if (this.abf) {
            // empty if block
        }
        if (this.mcw.containsKey(sFObject.getGUID())) {
            return;
        }
        this.mct.add(sFObject);
        this.mcw.put(sFObject.getGUID(), sFObject);
        if (this.Initialized && this.MessageDelegator != null && !this.mdc && this.MessageDelegator.aad(sFObject.getGUID()) == null) {
            this.MessageDelegator.aaa(sFObject);
        }
        if (sFObject instanceof cgf) {
            cgf2 = (cgf)sFObject;
            if (sFObject instanceof bbj && !this.Initialized && (this.Rotation.x != 0.0f || this.Rotation.y != 0.0f || this.Rotation.z != 0.0f && !this.mda)) {
                this.aaa(cgf2, this.getRotation(), this.Position);
            }
            if (sFObject instanceof bbj && this.Initialized) {
                bbj bbj2 = (bbj)((Object)sFObject);
                SFVector3 sFVector3 = new SFVector3(bbj2.getPosition());
                sFVector3.subtract(this.Position);
                SFVector3 sFVector32 = new SFVector3(bbj2.cob());
                SFGUID sFGUID = sFObject.getGUID();
                if (bl) {
                    this.aaa(sFGUID, sFVector3, sFVector32);
                }
            }
        } else {
            return;
        }
    }

    protected void aaa(cgf cgf2, nir nir2, SFVector3 sFVector3) {
        if (this.MessageDelegator != null && nir2 != null && cgf2 != null) {
            gdj gdj2 = null;
            gdj2 = (gdj)this.MessageDelegator.aap(1030, this.GUID, cgf2.getGUID());
            gdj2.cqo(32);
            gdj2.setRotation(nir2.shq());
            gdj2.abz(nir2);
            gdj2.ahg(sFVector3);
            if (this.mcy) {
                this.MessageDelegator.abd(gdj2);
            } else {
                cgf2.receiveMessage(gdj2);
            }
        }
    }

    public int aoi(SFGUID sFGUID) {
        return this.aas(sFGUID, true);
    }

    private int aas(SFGUID sFGUID, boolean bl) {
        SFObject sFObject = (SFObject)this.mcw.get(sFGUID);
        if (sFObject != null) {
            return this.aab(sFObject, bl);
        }
        return -1;
    }

    private int aab(SFObject sFObject, boolean bl) {
        if (this.mct.contains(sFObject)) {
            this.mct.remove(sFObject);
        }
        this.mcw.remove(sFObject.getGUID());
        if (bl) {
            this.MessageDelegator.aoi(sFObject.getGUID());
        }
        if (sFObject instanceof cgf) {
            ((cgf)sFObject).removeObserverObject(this.getGUID());
        }
        return 0;
    }

    @Override
    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        if (!this.Initialized) {
            int n;
            int n2;
            if (this.abf) {
                // empty if block
            }
            Object var2_2 = null;
            bbj bbj2 = null;
            SFVector3 sFVector32 = null;
            if (this.Position != null && (this.Position.x != 0.0f || this.Position.y != 0.0f || this.Position.z != 0.0f)) {
                n2 = this.mct.size();
                for (n = 0; n < n2; ++n) {
                    var2_2 = this.mct.get(n);
                    if (!(var2_2 instanceof bbj)) continue;
                    bbj2 = var2_2;
                    sFVector32 = bbj2.getPosition();
                    sFVector32.subtract(this.Position);
                    bbj2.setPosition(sFVector32);
                }
            }
            this.Position = sFVector3;
            if (this.abf) {
                // empty if block
            }
            n2 = this.mct.size();
            for (n = 0; n < n2; ++n) {
                var2_2 = this.mct.get(n);
                if (!(var2_2 instanceof bbj)) continue;
                bbj2 = var2_2;
                sFVector32 = bbj2.getPosition();
                sFVector32.add(this.Position);
                bbj2.setPosition(sFVector32);
            }
        } else {
            super.setPosition(sFVector3);
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        int n = this.mct.size();
        for (int i = 0; i < n; ++i) {
            this.aab((SFObject)this.mct.get(0), true);
        }
        if (SFDarkfallConfig.bpli) {
            mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
            mjc2.blu(this.GUID);
            mjc2.cqn(mjc.aiuy);
            mjc2.ahm(this.GUID);
            this.MessageDelegator.aaa(mjc2);
        }
    }

    @Override
    public void cleanUp() {
    }

    public int esk() {
        return this.mcr;
    }

    public void awz(int n) {
        this.mcr = n;
    }

    @Override
    public float getScale() {
        return this.Scale;
    }

    public String esl() {
        return this.mcx;
    }

    public void akg(String string) {
        this.mcx = string;
    }

    public List esm() {
        return this.mct;
    }

    public Map esn() {
        return this.mcw;
    }

    public boolean eso() {
        return this.mcz;
    }

    public void aja(boolean bl) {
        this.mcz = bl;
    }

    @Override
    protected void setDefaultState() {
        this.mda = true;
    }

    public int esp() {
        return this.mcs;
    }

    public void axa(int n) {
        if (n == 2 || n == 1) {
            this.mcs = n;
            if (n == 2) {
                this.aam(this.Position, new SFVector3());
                this.esr();
                this.ajb(true);
            } else if (n == 1) {
                this.esq();
                this.ajb(false);
            }
        } else assert (false);
        this.mcs = n;
    }

    public void esq() {
        SFGUID sFGUID = null;
        Object var2_2 = null;
        duw duw2 = null;
        Object var4_4 = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        int n = this.mct.size();
        for (int i = 0; i < n; ++i) {
            if (!(this.mct.get(i) instanceof duw)) continue;
            duw2 = (duw)this.mct.get(i);
            sFVector3 = new SFVector3(duw2.getPosition());
            sFVector3.subtract(this.Position);
            sFVector32 = new SFVector3(duw2.cob());
            sFGUID = duw2.getGUID();
            this.aaa(sFGUID, sFVector3, sFVector32);
        }
    }

    public void aaa(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32) {
        SFGUID sFGUID2 = this.MessageDelegator.kbu();
        if (this.abf) {
            // empty if block
        }
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.qqb = this.GUID;
        mlg2.qqc = sFGUID;
        mlg2.DeltaPos = sFVector3;
        mlg2.DeltaRot = new nir(sFVector32);
        mlg2.RelationGUID = sFGUID2;
        mlg2.blzl = 64;
        mlg2.afs = this.GUID;
        this.MessageDelegator.aaa(mlg2);
        dyr dyr2 = new dyr(this.GUID, sFGUID, 768);
        dyr2.setGUID(sFGUID2);
        this.mcu.add(dyr2);
        this.mcv.add(new bpt(this, sFGUID, sFVector3, sFVector32));
    }

    public static void aaa(SFVector3 sFVector3, nir nir2, SFVector3 sFVector32, nir nir3, SFVector3 sFVector33, nir nir4) {
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector32);
        SFVector3 sFVector35 = nir.aaa(nir3, sFVector34);
        sFVector35.add(sFVector32);
        nir nir5 = nir.aac(nir3, nir2);
        sFVector33.copyFrom(sFVector35);
        nir4.acm(nir5);
    }

    public static void aab(SFVector3 sFVector3, nir nir2, SFVector3 sFVector32, nir nir3, SFVector3 sFVector33, nir nir4) {
        sFVector33.copyFrom(sFVector3);
        nir4.acm(nir2);
        SFVector3 sFVector34 = nir4.akc(sFVector32);
        sFVector33.add(sFVector34);
        nir nir5 = nir.aac(nir2, nir3);
        nir4.acm(nir5);
    }

    public void esr() {
        dyr dyr2 = null;
        int n = this.mcu.size();
        for (int i = 0; i < n; ++i) {
            dyr2 = (dyr)this.mcu.get(i);
            mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
            mlh2.qqb = dyr2.ccb();
            mlh2.qqc = dyr2.ccc();
            mlh2.DeltaPos = new SFVector3();
            mlh2.DeltaRot = new nir();
            mlh2.RelationGUID = dyr2.getGUID();
            mlh2.blzl = 1;
            mlh2.afs = this.GUID;
            this.MessageDelegator.aaa(mlh2);
        }
        this.mcu.clear();
        this.mcv.clear();
    }

    protected void ajb(boolean bl) {
    }

    @Override
    public void reset() {
        super.reset();
        this.ObjectDescriptionFilename = "n/a";
    }
}

