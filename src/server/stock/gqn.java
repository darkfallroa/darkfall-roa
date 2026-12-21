// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gqn
extends izh {
    public static final int hAY = 1;
    public static final int hAZ = 2;
    public static final int hBa = 3;
    public static final int hBb = 1;
    public static final int hBc = 2;
    protected int hBd = 0;
    protected int hBe = 1;
    protected List hBf = kvs.cgy();
    protected List hBg = kvs.cgy();
    protected List hBh = kvs.cgy();
    protected Map hBi = kvs.cgz();
    protected String hBj = null;
    protected boolean hBk = true;
    protected boolean hBl = true;
    protected boolean hBm = false;
    protected cnp hBn = null;
    protected boolean bX = false;
    private boolean hBo = false;

    public gqn() {
        this.ObjectType = 29;
    }

    public void kH(boolean bl2) {
        this.hBo = bl2;
    }

    public List bib() {
        return this.hBh;
    }

    public boolean bic() {
        return this.hBo;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (!this.ObjectDescriptionFilename.equals("n/a")) assert (false);
            if (this.MessageDelegator != null && this.hBk) {
                int n2 = this.hBf.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    Object e2 = this.hBf.get(i2);
                    if (this.Rotation == null || !(e2 instanceof esw) || this.hBm || e2 instanceof bnz) {
                        // empty if block
                    }
                    if (e2 instanceof kof) {
                        esw esw2 = (esw)e2;
                        this.MessageDelegator.a(esw2);
                        continue;
                    }
                    if (!(e2 instanceof lqg)) continue;
                    assert (false) : "SFSpecialEffectNodeObject no longer supported!";
                    this.a((lqg)e2);
                }
            }
            if (hip.iep) {
                this.ObjectDescriptionFilename = "gizmos\\gizmo_collection_01.xml";
                this.ahW();
            } else {
                this.gdW = true;
            }
            this.hBm = false;
            this.Initialized = true;
        }
    }

    private void a(lqg lqg2) {
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.setDuration(-2.0);
        gmp2.setTargetPosition(lqg2.getTargetPosition());
        int n2 = 8;
        if (lqg2.getSourcePosition() != null) {
            gmp2.setSourcePosition(lqg2.getSourcePosition());
            n2 |= 2;
        }
        gmp2.wC(n2);
        gmp2.setSpecialEffectType(lut.Q(lqg2.getSpecialEffectName()));
        this.MessageDelegator.w(gmp2);
    }

    public boolean bid() {
        return this.hBk;
    }

    public void kI(boolean bl2) {
        this.hBk = bl2;
    }

    public boolean ic(SFGUID sFGUID) {
        return this.hBi.containsKey(sFGUID);
    }

    public void bie() {
        this.bim();
        int n2 = this.hBf.size();
        this.hBi.clear();
        for (int i2 = 0; i2 < n2; ++i2) {
            kof kof2 = (kof)this.hBf.get(0);
            if (kof2 instanceof esw) {
                esw esw2 = (esw)kof2;
                esw2.removeObserverObject(this.getGUID());
            }
            this.hBf.remove(0);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.Initialized) {
            // empty if block
        }
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 9475: {
                this.a((khn)sFMessageBase);
                return;
            }
            case 9476: {
                this.a((hdk)sFMessageBase);
                return;
            }
            case 1025: {
                this.a((enl)sFMessageBase);
                return;
            }
            case 1027: {
                this.handleObjectRemoveMessage((aon)sFMessageBase);
                return;
            }
            case 3330: {
                this.a((iln)sFMessageBase);
                break;
            }
            case 6913: {
                this.a((ahp)sFMessageBase);
                break;
            }
            default: {
                kof kof2 = null;
                int n3 = this.hBf.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    kof2 = (kof)this.hBf.get(i2);
                    if (!(kof2 instanceof esw)) continue;
                    ((esw)kof2).receiveMessage(sFMessageBase);
                }
            }
        }
    }

    protected void a(ahp ahp2) {
        esw esw2 = null;
        int n2 = this.hBf.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            esw2 = (esw)this.hBf.get(i2);
            if (!esw2.isInitialized()) continue;
            ahp ahp3 = (ahp)this.MessageDelegator.a(6913, ahp2.cC(), esw2.getGUID());
            ahp3.dJ(ahp2.wb());
            ahp3.dL(ahp2.wd());
            ahp3.setShaderName(ahp2.kG());
            ahp3.p(ahp2.aQ());
            ahp3.c(ahp2.aj());
            ahp3.lF(ahp2.caD());
            esw2.receiveMessage(ahp3);
        }
    }

    protected void a(iln iln2) {
        for (kof kof2 : this.hBf) {
            if (kof2.getGUID().equals(this.GUID) || !(kof2 instanceof bnz)) continue;
            dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
            dkg2.ob(dkg.ets);
            dkg2.d(new SFVector3[]{new SFVector3(((bnz)((Object)kof2)).getPosition())});
            dkg2.c(iln2.aj());
            dkg2.i(kof2.getGUID());
            this.MessageDelegator.a(dkg2);
        }
    }

    protected void a(hdk hdk2) {
        if (hdk2.boS() == 1) {
            if (!hdk2.boT()) {
                hdk2.le(true);
                this.bim();
                this.MessageDelegator.w(hdk2);
            } else {
                int n2 = this.hBf.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    this.b((kof)this.hBf.get(0), false);
                }
                this.MessageDelegator.bv(this.GUID);
            }
        } else if (hdk2.boS() == 3) {
            this.ObjectDescriptionFilename = null;
        }
    }

    protected void a(khn khn2) {
        kof kof2 = khn2.caZ();
        if (kof2 != null) {
            this.a(kof2);
        } else if (khn2.cba() != null && (kof2 = this.MessageDelegator.br(khn2.cba())) != null) {
            this.a(kof2);
        }
    }

    @Override
    protected final void handleObjectRemoveMessage(aon aon2) {
        if (aon2.aj() != null) {
            if (aon2.aj().equals(this.GUID)) {
                this.MessageDelegator.bv(this.GUID);
            } else {
                this.o(aon2.aj(), true);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 4868) {
            SFVector3 sFVector3 = new SFVector3();
            bwu bwu2 = (bwu)sFResponseBase;
            for (int i2 = 0; i2 < bwu2.Yl().length; ++i2) {
                if (!bwu2.Yl()[i2]) continue;
                SFVector3 sFVector32 = bwu2.Ym()[i2];
                sFVector3.y = sFVector32.y - this.Position.y;
                enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, this.GUID);
                enl2.qT(2);
                enl2.setPosition(sFVector3);
                enl2.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
                this.MessageDelegator.w(enl2);
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 1) {
            if (((exm)sFResourceResponseBase).getResult() == 0) {
                this.bil();
                if (this.Scale != 1.0f) assert (false);
                if (this.jpT != null) {
                    int n2 = this.jpT.size();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        this.receiveMessage((SFMessageBase)this.jpT.get(i2));
                    }
                    this.jpT.clear();
                    this.jpT = null;
                }
                super.receiveResourceResponse(sFResourceResponseBase);
            } else {
                this.MessageDelegator.bv(this.GUID);
            }
        }
    }

    public void a(kof kof2) {
        this.a(kof2, true);
    }

    public void a(kof kof2, boolean bl2) {
        esw esw2;
        if (kof2 instanceof esw) {
            esw2 = (esw)kof2;
            esw2.addObserverObject(this.GUID);
        }
        if (this.bX) {
            // empty if block
        }
        if (this.hBi.containsKey(kof2.getGUID())) {
            return;
        }
        this.hBf.add(kof2);
        this.hBi.put(kof2.getGUID(), kof2);
        if (this.Initialized && this.MessageDelegator != null && !this.hBo && this.MessageDelegator.br(kof2.getGUID()) == null) {
            this.MessageDelegator.a(kof2);
        }
        if (kof2 instanceof esw) {
            esw2 = (esw)kof2;
            if (kof2 instanceof bnz && !this.Initialized && (this.Rotation.x != 0.0f || this.Rotation.y != 0.0f || this.Rotation.z != 0.0f && !this.hBm)) {
                this.a(esw2, this.getRotation(), this.Position);
            }
            if (kof2 instanceof bnz && this.Initialized) {
                bnz bnz2 = (bnz)((Object)kof2);
                SFVector3 sFVector3 = new SFVector3(bnz2.getPosition());
                sFVector3.subtract(this.Position);
                SFVector3 sFVector32 = new SFVector3(bnz2.uX());
                SFGUID sFGUID = kof2.getGUID();
                if (bl2) {
                    this.a(sFGUID, sFVector3, sFVector32);
                }
            }
        } else {
            return;
        }
    }

    protected void a(esw esw2, jei jei2, SFVector3 sFVector3) {
        if (this.MessageDelegator != null && jei2 != null && esw2 != null) {
            caa caa2 = null;
            caa2 = (caa)this.MessageDelegator.a(1030, this.GUID, esw2.getGUID());
            caa2.kC(32);
            caa2.setRotation(jei2.bPb());
            caa2.r(jei2);
            caa2.ad(sFVector3);
            if (this.hBk) {
                this.MessageDelegator.w(caa2);
            } else {
                esw2.receiveMessage(caa2);
            }
        }
    }

    public int bv(SFGUID sFGUID) {
        return this.o(sFGUID, true);
    }

    private int o(SFGUID sFGUID, boolean bl2) {
        kof kof2 = (kof)this.hBi.get(sFGUID);
        if (kof2 != null) {
            return this.b(kof2, bl2);
        }
        return -1;
    }

    private int b(kof kof2, boolean bl2) {
        if (this.hBf.contains(kof2)) {
            this.hBf.remove(kof2);
        }
        this.hBi.remove(kof2.getGUID());
        if (bl2) {
            this.MessageDelegator.bv(kof2.getGUID());
        }
        if (kof2 instanceof esw) {
            ((esw)kof2).removeObserverObject(this.getGUID());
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
            int n2;
            int n3;
            if (this.bX) {
                // empty if block
            }
            Object var2_2 = null;
            bnz bnz2 = null;
            SFVector3 sFVector32 = null;
            if (this.Position != null && (this.Position.x != 0.0f || this.Position.y != 0.0f || this.Position.z != 0.0f)) {
                n3 = this.hBf.size();
                for (n2 = 0; n2 < n3; ++n2) {
                    var2_2 = this.hBf.get(n2);
                    if (!(var2_2 instanceof bnz)) continue;
                    bnz2 = var2_2;
                    sFVector32 = bnz2.getPosition();
                    sFVector32.subtract(this.Position);
                    bnz2.setPosition(sFVector32);
                }
            }
            this.Position = sFVector3;
            if (this.bX) {
                // empty if block
            }
            n3 = this.hBf.size();
            for (n2 = 0; n2 < n3; ++n2) {
                var2_2 = this.hBf.get(n2);
                if (!(var2_2 instanceof bnz)) continue;
                bnz2 = var2_2;
                sFVector32 = bnz2.getPosition();
                sFVector32.add(this.Position);
                bnz2.setPosition(sFVector32);
            }
        } else {
            super.setPosition(sFVector3);
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        int n2 = this.hBf.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            this.b((kof)this.hBf.get(0), true);
        }
        if (hip.iep) {
            dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
            dyu2.i(this.GUID);
            dyu2.eE(dyu.aMk);
            dyu2.c(this.GUID);
            this.MessageDelegator.a(dyu2);
        }
    }

    @Override
    public void cleanUp() {
    }

    public int bif() {
        return this.hBd;
    }

    public void wY(int n2) {
        this.hBd = n2;
    }

    @Override
    public float getScale() {
        return this.Scale;
    }

    public String big() {
        return this.hBj;
    }

    public void kK(String string) {
        this.hBj = string;
    }

    public List bih() {
        return this.hBf;
    }

    public Map bii() {
        return this.hBi;
    }

    public boolean bij() {
        return this.hBl;
    }

    public void kJ(boolean bl2) {
        this.hBl = bl2;
    }

    @Override
    protected void setDefaultState() {
        this.hBm = true;
    }

    public int bik() {
        return this.hBe;
    }

    public void wZ(int n2) {
        if (n2 == 2 || n2 == 1) {
            this.hBe = n2;
            if (n2 == 2) {
                this.i(this.Position, new SFVector3());
                this.bim();
                this.kK(true);
            } else if (n2 == 1) {
                this.bil();
                this.kK(false);
            }
        } else assert (false);
        this.hBe = n2;
    }

    public void bil() {
        SFGUID sFGUID = null;
        Object var2_2 = null;
        izh izh2 = null;
        Object var4_4 = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        int n2 = this.hBf.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.hBf.get(i2) instanceof izh)) continue;
            izh2 = (izh)this.hBf.get(i2);
            sFVector3 = new SFVector3(izh2.getPosition());
            sFVector3.subtract(this.Position);
            sFVector32 = new SFVector3(izh2.uX());
            sFGUID = izh2.getGUID();
            this.a(sFGUID, sFVector3, sFVector32);
        }
    }

    public void a(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32) {
        SFGUID sFGUID2 = this.MessageDelegator.DT();
        if (this.bX) {
            // empty if block
        }
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.amv = this.GUID;
        lcu2.amw = sFGUID;
        lcu2.DeltaPos = sFVector3;
        lcu2.DeltaRot = new jei(sFVector32);
        lcu2.RelationGUID = sFGUID2;
        lcu2.dIO = 64;
        lcu2.ada = this.GUID;
        this.MessageDelegator.a(lcu2);
        abg abg2 = new abg(this.GUID, sFGUID, 768);
        abg2.setGUID(sFGUID2);
        this.hBg.add(abg2);
        this.hBh.add(new cxw(this, sFGUID, sFVector3, sFVector32));
    }

    public static void a(SFVector3 sFVector3, jei jei2, SFVector3 sFVector32, jei jei3, SFVector3 sFVector33, jei jei4) {
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector32);
        SFVector3 sFVector35 = jei.a(jei3, sFVector34);
        sFVector35.add(sFVector32);
        jei jei5 = jei.c(jei3, jei2);
        sFVector33.copyFrom(sFVector35);
        jei4.O(jei5);
    }

    public static void b(SFVector3 sFVector3, jei jei2, SFVector3 sFVector32, jei jei3, SFVector3 sFVector33, jei jei4) {
        sFVector33.copyFrom(sFVector3);
        jei4.O(jei2);
        SFVector3 sFVector34 = jei4.cx(sFVector32);
        sFVector33.add(sFVector34);
        jei jei5 = jei.c(jei2, jei3);
        jei4.O(jei5);
    }

    public void bim() {
        abg abg2 = null;
        int n2 = this.hBg.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            abg2 = (abg)this.hBg.get(i2);
            clc clc2 = (clc)this.MessageDelegator.ef(778);
            clc2.amv = abg2.rG();
            clc2.amw = abg2.rH();
            clc2.DeltaPos = new SFVector3();
            clc2.DeltaRot = new jei();
            clc2.RelationGUID = abg2.getGUID();
            clc2.dIO = 1;
            clc2.ada = this.GUID;
            this.MessageDelegator.a(clc2);
        }
        this.hBg.clear();
        this.hBh.clear();
    }

    protected void kK(boolean bl2) {
    }

    @Override
    public void reset() {
        super.reset();
        this.ObjectDescriptionFilename = "n/a";
    }
}

