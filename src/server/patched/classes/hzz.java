// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hzz
extends kna {
    private static final int iHF = 1000000000;
    private static final int iHG = 1000;
    private static final int iHH = 1000000;
    private ifq iHI = null;

    public hzz() {
        this(true);
    }

    public hzz(boolean bl) {
        super(bl ? 8 : 0);
        this.setObjectType(63);
    }

    public final ifq bAe() {
        return this.iHI;
    }

    @Override
    public final boolean a(jyq jyq2, aji aji2) {
        assert (!this.Initialized);
        if (jyq2 == null) {
            return false;
        }
        if (aji2 == null) {
            return false;
        }
        if (this.kBf.fn(jyq2.getGUID())) {
            return false;
        }
        if (jyq2 instanceof jzy && ((jzy)jyq2).br() == lft.las) {
            return false;
        }
        if (jyq2 instanceof jzy) {
            return this.a((jzy)jyq2, this.kBf.api(), true);
        }
        if (jyq2 instanceof hha) {
            return this.a((hha)jyq2, this.kBf.api(), true);
        }
        return super.a(jyq2, aji2);
    }

    public final void hG(float f) {
        assert (f > 0.0f);
        for (aji aji2 : this.kBf.aoX().values()) {
            if (!(aji2.xA() instanceof jzy)) continue;
            jzy jzy2 = (jzy)aji2.xA();
            float f2 = 0.0f;
            f2 = (int)(jzy2.mV() * f);
            jzy2.al(DfWorldVendorPrices.effective(f2, jzy2.wbGoldPrice));
            bgh bgh2 = (bgh)this.MessageDelegator.a(12050, this.GUID, bvd.cVY);
            bgh2.aGI = 10;
            bgh2.cpU = 1;
            bgh2.Mb = jzy2.getGUID();
            bgh2.oM = jzy2.mV();
            this.MessageDelegator.d((SFMessageBase)bgh2);
        }
    }

    @Override
    protected final void hE() {
        assert (this.Initialized);
        super.hE();
        if (this.ServerObject) {
            aji aji2 = this.kBf.api();
            this.kBf.reset();
            aji aji3 = this.kBf.api();
            aji3.xA().setGUID(this.GUID);
            this.bAf();
            this.a(aji2, aji3);
        }
    }

    private void a(aji aji2, aji aji3) {
        assert (aji2 != null);
        assert (aji3 != null);
        if (!aji2.xB()) {
            return;
        }
        List list = aji2.xz();
        for (int i = 0; i < list.size(); ++i) {
            aji aji4 = (aji)list.get(i);
            if (aji4.xA() instanceof jzy) {
                this.a((jzy)aji4.xA(), aji3, false);
                continue;
            }
            if (!(aji4.xA() instanceof hha)) continue;
            this.a((hha)aji4.xA(), aji3, false);
        }
    }

    private void bAf() {
        assert (this.Initialized);
        assert (this.kBf.api() != null);
        this.iHI = new ifq();
        this.iHI.S(lft.las);
        this.iHI.setGUID(this.MessageDelegator.DT());
        this.iHI.aa(0);
        this.iHI.g(null);
        this.iHI.BS(0);
        this.b((jyq)this.iHI, this.kBf.api());
        this.iHI.aa(1000000);
    }

    @Override
    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7937: {
                this.a((gvj)jnu2);
                break;
            }
            case 7938: {
                this.a((huu)jnu2);
                break;
            }
            case 7940: {
                this.a((acy)jnu2);
                break;
            }
            case 7953: {
                this.a((gyo)jnu2);
                break;
            }
            case 7939: {
                this.a((fhe)jnu2);
                break;
            }
            default: {
                super.a(jnu2);
            }
        }
    }

    private void a(acy acy2) {
        assert (this.Initialized);
        assert (this.ServerObject);
        if (acy2.Mb == null) {
            return;
        }
        if (acy2.ahZ == null) {
            return;
        }
        boolean bl = true;
        SFGUID sFGUID = acy2.Mb;
        jyq jyq2 = this.fo(sFGUID);
        if (jyq2 == null) {
            bl = false;
        } else if (!this.kBg.b(sFGUID, acy2.ahZ)) {
            bl = false;
        }
        if (!bl) {
            this.b(acy2.cC(), 2, false, acy2.ac());
            return;
        }
        boolean bl2 = false;
        bl2 = jyq2 instanceof jzy ? this.a((jzy)jyq2) : (jyq2 instanceof hha ? this.a((hha)jyq2) : false);
        if (bl2) {
            this.b(acy2.cC(), 2, true, acy2.ac());
            if (acy2.aic) {
                ng ng2 = new ng();
                ng2.GT = jyq2;
                iyi iyi2 = (iyi)this.MessageDelegator.a(7941, this.GUID, acy2.cC());
                this.MessageDelegator.a((SFMessageBase)acy2, (SFMessageBase)iyi2);
                iyi2.jlX = ng2;
                this.MessageDelegator.w((SFMessageBase)iyi2);
            }
        } else {
            this.b(acy2.cC(), 2, false, acy2.ac());
        }
    }

    private void p(int n, SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.ServerObject);
        bgh bgh2 = (bgh)this.MessageDelegator.a(12050, this.GUID, bvd.cVY);
        bgh2.aGI = 4;
        bgh2.cpU = n;
        bgh2.Mb = sFGUID;
        this.MessageDelegator.d((SFMessageBase)bgh2);
    }

    public final boolean Bz(int n) {
        assert (this.Initialized);
        assert (this.iHI != null);
        assert (this.iHI.br() == lft.las);
        assert (this.iHI.eo() >= 0);
        assert (n != 0);
        if (n < 0) assert (this.iHI.eo() >= n);
        this.iHI.aa(this.iHI.eo() + n);
        if (this.iHI.eo() >= 1000000000) {
            this.iHI.aa(this.iHI.eo() - 1000000);
        } else if (this.iHI.eo() <= 1000) {
            this.iHI.aa(this.iHI.eo() + 1000000);
        }
        return true;
    }

    private void a(fhe fhe2) {
        assert (this.Initialized);
        assert (this.iHI != null);
        assert (this.iHI.getGUID() != null);
        if (fhe2.Mb == null) {
            return;
        }
        if (fhe2.ahZ == null) {
            return;
        }
        if (fhe2.gcq == 0) {
            return;
        }
        boolean bl = true;
        ifq ifq2 = (ifq)this.fo(fhe2.Mb);
        if (ifq2 == null) {
            bl = false;
        } else if (!this.iHI.getGUID().equals((Object)ifq2.getGUID())) {
            bl = false;
        } else if (this.iHI.eo() <= 0) {
            bl = false;
        } else if (fhe2.gcq < 0 && this.iHI.eo() < fhe2.gcq) {
            bl = false;
        } else if (!this.kBg.b(fhe2.Mb, fhe2.ahZ)) {
            bl = false;
        }
        if (!bl) {
            this.b(fhe2.cC(), 15, false, fhe2.ac());
            return;
        }
        boolean bl2 = this.Bz(fhe2.gcq);
        this.b(fhe2.cC(), 15, bl2, fhe2.ac());
    }

    public final jzy jx(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        jyq jyq2 = this.fo(sFGUID);
        if (jyq2 == null) {
            return null;
        }
        if (jyq2 instanceof jzy) {
            return (jzy)jyq2;
        }
        return null;
    }

    private void a(gvj gvj2) {
        assert (this.Initialized);
        assert (this.ServerObject);
        if (gvj2.Mb == null) {
            return;
        }
        if (gvj2.hJW == null) {
            return;
        }
        boolean bl = true;
        if (this.lZ(gvj2.Mb)) {
            bl = false;
        } else if (!this.kBg.b(this.GUID, gvj2.hJW)) {
            bl = false;
        }
        if (!bl) {
            this.b(gvj2.cC(), 1, false, gvj2.ac());
            return;
        }
        jzy jzy2 = new jzy();
        jzy2.setGUID(gvj2.Mb);
        jzy2.S(gvj2.ResourceType);
        jzy2.aa(gvj2.jW);
        jzy2.al(gvj2.oM);
        jzy2.setWeight(gvj2.oN);
        boolean bl2 = this.a(jzy2, this.kBf.api(), false);
        this.b(gvj2.cC(), 1, bl2, gvj2.ac());
    }

    private void a(gyo gyo2) {
        assert (this.Initialized);
        if (gyo2.Mb == null) {
            return;
        }
        if (gyo2.ahZ == null) {
            return;
        }
        if (gyo2.hNM <= 0) {
            return;
        }
        boolean bl = true;
        jzy jzy2 = this.jx(gyo2.Mb);
        if (jzy2 == null) {
            bl = false;
        } else if (jzy2.eo() < gyo2.hNM) {
            bl = false;
        } else if (!this.kBg.b(gyo2.Mb, gyo2.ahZ)) {
            bl = false;
        }
        if (!bl) {
            this.b(gyo2.cC(), 7, false, gyo2.ac());
            return;
        }
        boolean bl2 = this.a(jzy2, gyo2.hNM);
        this.b(gyo2.cC(), 7, bl2, gyo2.ac());
        if (gyo2.hNN) {
            jzy jzy3 = (jzy)jzy2.aLR();
            jzy3.setGUID(null);
            jzy3.aa(gyo2.hNM);
            fad fad2 = (fad)this.MessageDelegator.a(7954, this.GUID, gyo2.cC());
            this.MessageDelegator.a((SFMessageBase)gyo2, (SFMessageBase)fad2);
            fad2.GT = jzy3;
            this.MessageDelegator.w((SFMessageBase)fad2);
        }
    }

    private boolean a(jzy jzy2, aji aji2, boolean bl) {
        assert (jzy2 != null);
        assert (aji2 != null);
        assert (jzy2.mV() > 0.0f);
        this.b(jzy2, aji2);
        if (bl) {
            return true;
        }
        if (this.ServerObject) {
            bgh bgh2 = (bgh)this.MessageDelegator.a(12050, this.GUID, bvd.cVY);
            bgh2.aGI = 1;
            bgh2.cpU = 1;
            bgh2.Mb = jzy2.getGUID();
            bgh2.ResourceType = jzy2.br();
            bgh2.jW = jzy2.eo();
            bgh2.oM = jzy2.mV();
            bgh2.oN = jzy2.getWeight();
            this.MessageDelegator.d((SFMessageBase)bgh2);
        }
        return true;
    }

    private boolean a(jzy jzy2, int n) {
        assert (this.Initialized);
        assert (jzy2 != null);
        assert (jzy2.eo() >= n);
        assert (n > 0);
        jzy2.aa(jzy2.eo() - n);
        assert (jzy2.eo() >= 0);
        if (jzy2.eo() != 0) {
            bgh bgh2 = (bgh)this.MessageDelegator.a(12050, this.GUID, bvd.cVY);
            bgh2.aGI = 18;
            bgh2.cpU = 1;
            bgh2.Mb = jzy2.getGUID();
            bgh2.jW = jzy2.eo();
            this.MessageDelegator.d((SFMessageBase)bgh2);
        }
        return true;
    }

    private boolean a(jzy jzy2) {
        assert (this.Initialized);
        assert (jzy2 != null);
        boolean bl = this.ma(jzy2.getGUID());
        if (bl && this.ServerObject) {
            this.p(1, jzy2.getGUID());
        }
        return bl;
    }

    public final hha jy(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        jyq jyq2 = this.fo(sFGUID);
        if (jyq2 == null) {
            return null;
        }
        if (jyq2 instanceof hha) {
            return (hha)jyq2;
        }
        return null;
    }

    private void a(huu huu2) {
        assert (this.Initialized);
        assert (this.ServerObject);
        if (huu2.Mb == null) {
            return;
        }
        if (huu2.hJW == null) {
            return;
        }
        boolean bl = true;
        if (this.lZ(huu2.Mb)) {
            bl = false;
        } else if (!this.kBg.b(this.GUID, huu2.hJW)) {
            bl = false;
        }
        if (!bl) {
            this.b(huu2.cC(), 1, false, huu2.ac());
            return;
        }
        hha hha2 = new hha();
        hha2.setGUID(huu2.Mb);
        hha2.au(huu2.SkillType);
        hha2.cq(huu2.SkillLevel);
        hha2.al(huu2.oM);
        boolean bl2 = this.a(hha2, this.kBf.api(), false);
        this.b(huu2.cC(), 1, bl2, huu2.ac());
    }

    private boolean a(hha hha2, aji aji2, boolean bl) {
        assert (hha2 != null);
        assert (aji2 != null);
        assert (hha2.mV() > 0.0f);
        this.b((jyq)hha2, aji2);
        if (bl) {
            return true;
        }
        if (this.ServerObject) {
            bgh bgh2 = (bgh)this.MessageDelegator.a(12050, this.GUID, bvd.cVY);
            bgh2.aGI = 1;
            bgh2.cpU = 2;
            bgh2.Mb = hha2.getGUID();
            bgh2.SkillType = hha2.gQ();
            bgh2.SkillLevel = hha2.NM();
            bgh2.oM = hha2.mV();
            this.MessageDelegator.d((SFMessageBase)bgh2);
        }
        return true;
    }

    private boolean a(hha hha2) {
        assert (this.Initialized);
        assert (hha2 != null);
        boolean bl = this.ma(hha2.getGUID());
        if (bl && this.ServerObject) {
            this.p(2, hha2.getGUID());
        }
        return bl;
    }

    @Override
    protected void b(enm enm2) {
        assert (enm2 != null);
        if (enm2.tj < 160) {
            super.b(enm2);
            return;
        }
        switch (enm2.ftF) {
            case 25: {
                this.a((jf)enm2);
                break;
            }
            case 33: {
                this.a((hnu)enm2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(jf jf2) {
        jzy jzy2;
        assert (jf2 != null);
        jf2.GUID = this.eI(jf2.GUID);
        boolean bl = false;
        if ((jf2.aGI & 1) > 0) {
            jzy2 = new jzy();
            jzy2.setGUID(jf2.GUID);
            jzy2.S(jf2.ResourceType);
            jzy2.aa(jf2.jW);
            jzy2.al(jf2.oM);
            jzy2.setWeight(jf2.oN);
            this.a(jzy2, this.kBf.api(), false);
            bl = true;
        }
        if ((jf2.aGI & 8) > 0) {
            jzy2 = (jzy)this.fo(jf2.GUID);
            if (jzy2 == null) {
                return;
            }
            if ((jf2.aGI & 0x80) > 0) {
                jzy2.aa(jf2.jW);
            }
            if ((jf2.aGI & 0x10) > 0) {
                jzy2.al(jf2.oM);
            }
            bl = true;
        }
        if ((jf2.aGI & 4) > 0) {
            jzy2 = (jzy)this.fo(jf2.GUID);
            if (jzy2 == null) {
                return;
            }
            this.a(jzy2);
            bl = true;
        }
        if (bl) {
            this.cS(1);
        }
    }

    private void a(hnu hnu2) {
        hha hha2;
        assert (hnu2 != null);
        hnu2.GUID = this.eI(hnu2.GUID);
        if ((hnu2.aGI & 1) > 0) {
            hha2 = new hha();
            hha2.setGUID(hnu2.GUID);
            hha2.au(hnu2.SkillType);
            hha2.cq(hnu2.SkillLevel);
            hha2.al(hnu2.oM);
            this.a(hha2, this.kBf.api(), false);
        }
        if ((hnu2.aGI & 8) > 0) {
            hha2 = (hha)this.fo(hnu2.GUID);
            if (hha2 == null) {
                return;
            }
            hha2.cq(hnu2.SkillLevel);
            hha2.al(hnu2.oM);
        }
        if ((hnu2.aGI & 4) > 0) {
            hha2 = (hha)this.fo(hnu2.GUID);
            if (hha2 == null) {
                return;
            }
            this.a(hha2);
        }
    }
}

