// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ihz
extends alc
implements bba,
djv {
    private hcz iSG = new bmm(this);
    private hcz iSH = new bmo(this);
    public static final SFSize iSI = new SFSize(32, 32);
    public final bcs aK;
    private final boolean iSJ;
    private int iSK;
    private att cIJ;
    private gmj[] iSL;
    private hw eAF;
    private SFGUID aNO;
    private SFGUID iSM;
    private Map iSN = kvs.cgJ();
    private Map iSO = kvs.cgJ();

    public ihz(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize);
        this.iSJ = bl2;
        this.aK = bcs2;
        this.iSK = bcs2.bAJ.sP().getValue();
        this.cIJ = new att((hnf)bcs2, (String)null, SFPoint.ZERO, sFSize, bcs2.byg.kct);
        this.c(this.cIJ);
        this.iSL = new gmj[this.iSK];
        for (int i2 = 0; i2 < this.iSK; ++i2) {
            int n2;
            int n3;
            if (this.iSJ) {
                n3 = i2 * ihz.iSI.W;
                n2 = 0;
            } else {
                n3 = 0;
                n2 = i2 * ihz.iSI.H;
            }
            gmj gmj2 = new gmj(this.aK, null, new SFPoint(n3, n2), iSI, this);
            this.c(gmj2);
            this.iSL[i2] = gmj2;
        }
        this.eAF = new hw(this);
    }

    @Override
    public void A() {
        super.A();
        this.aK.bAJ.sP().gO().a(true, this.iSG);
        this.eAF.fA();
        jdo jdo2 = (jdo)this.eAF.getMessageDelegator().a(11011, this.eAF.getGUID(), bvd.cUM);
        this.eAF.getMessageDelegator().d(jdo2);
        this.aK.JP.a(this.iSH);
    }

    @Override
    public void B() {
        super.B();
        this.aK.bAJ.sP().gO().a(false, this.iSG);
        if (this.eAF != null) {
            if (this.aNO != null) {
                csd csd2 = (csd)this.eAF.getMessageDelegator().a(12290, this.eAF.getGUID(), this.aNO);
                csd2.bsq = 1;
                this.eAF.getMessageDelegator().d(csd2);
                this.aNO = null;
            }
            this.eAF.fB();
            this.eAF = null;
        }
    }

    private void bEO() {
        int n2 = this.aK.bAJ.sP().getValue();
        if (n2 == this.iSK) {
            return;
        }
        gmj[] gmjArray = new gmj[n2];
        if (n2 < this.iSK) {
            int n3;
            for (n3 = 0; n3 < n2; ++n3) {
                gmjArray[n3] = this.iSL[n3];
            }
            for (n3 = n2; n3 < this.iSK; ++n3) {
                this.iSL[n3].remove();
            }
        } else {
            int n4;
            for (n4 = 0; n4 < this.iSK; ++n4) {
                gmjArray[n4] = this.iSL[n4];
            }
            for (n4 = this.iSK; n4 < n2; ++n4) {
                int n5 = this.iSJ ? n4 * ihz.iSI.W : 0;
                int n6 = this.iSJ ? 0 : n4 * ihz.iSI.H;
                gmj gmj2 = new gmj(this.aK, null, new SFPoint(n5, n6), iSI, this);
                this.c(gmj2);
                gmjArray[n4] = gmj2;
            }
        }
        this.iSL = gmjArray;
        this.iSK = n2;
        this.adjustSize();
    }

    private void adjustSize() {
        SFSize sFSize = dju.b(this.aK, this.iSJ);
        this.aFV().e(sFSize);
        this.aFV().aFV().a((eqi)this.aFV(), 3000.0f);
        SFSize sFSize2 = this.iSJ ? new SFSize(ihz.iSI.W * this.iSK, ihz.iSI.H) : new SFSize(ihz.iSI.W, ihz.iSI.H * this.iSK);
        this.cIJ.e(sFSize2);
    }

    private void c(bqw bqw2) {
        if (this.eAF == null) {
            return;
        }
        if (bqw2.bmf == null || bqw2.bmf.faW == null || bqw2.bmf.faX == null) {
            jdo jdo2 = (jdo)this.eAF.getMessageDelegator().a(11011, this.eAF.getGUID(), bvd.cUM);
            this.eAF.getMessageDelegator().d(jdo2);
            return;
        }
        this.aNO = bqw2.bmf.faW;
        this.iSM = bqw2.bmf.faX;
        SFMessageBase sFMessageBase = (baj)this.eAF.getMessageDelegator().a(12289, this.eAF.getGUID(), this.aNO);
        sFMessageBase.bsq = 1;
        sFMessageBase.iW = 1;
        this.eAF.getMessageDelegator().d(sFMessageBase);
        sFMessageBase = (cnm)this.eAF.getMessageDelegator().a(7944, this.eAF.getGUID(), this.aNO);
        this.eAF.getMessageDelegator().d(sFMessageBase);
    }

    private void c(ghz ghz2) {
        if (this.eAF == null) {
            return;
        }
        if (ghz2.iW == 1 && this.aNO != null) {
            cnm cnm2 = (cnm)this.eAF.getMessageDelegator().a(7944, this.eAF.getGUID(), this.aNO);
            this.eAF.getMessageDelegator().d(cnm2);
        }
    }

    private void a(ivz ivz2) {
        if (this.aNO != null && ivz2.cC().equals(this.aNO)) {
            this.iSO.clear();
            this.iSN.clear();
            for (fbg fbg2 : ivz2.jjO.values()) {
                if (fbg2 == null || !(fbg2 instanceof hkl)) continue;
                hkl hkl2 = (hkl)fbg2;
                int n2 = hkl2.eo() != 0 ? hkl2.eo() : 1;
                boolean bl2 = this.iSM != null && hkl2.rL().equals(this.iSM);
                Map map2 = bl2 ? this.iSO : this.iSN;
                Integer n3 = (Integer)map2.get(hkl2.br());
                n3 = n3 == null ? Integer.valueOf(n2) : Integer.valueOf(n3 + n2);
                map2.put(hkl2.br(), n3);
            }
            for (int i2 = 0; i2 < this.iSL.length; ++i2) {
                this.iSL[i2].bfL();
            }
        }
    }

    int CH(int n2) {
        Integer n3 = (Integer)this.iSN.get(n2);
        if (n3 == null) {
            return 0;
        }
        return n3;
    }

    int CI(int n2) {
        Integer n3 = (Integer)this.iSO.get(n2);
        if (n3 == null) {
            return 0;
        }
        return n3;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        int n2;
        if (sFPersistence.isReading()) {
            for (n2 = 0; n2 < this.iSK; ++n2) {
                this.iSL[n2].S(sFPersistence.persist("Item" + n2, -1));
            }
        }
        if (sFPersistence.isWriting()) {
            for (n2 = 0; n2 < this.iSK; ++n2) {
                sFPersistence.persist("Item" + n2, this.iSL[n2].br());
            }
        }
        return true;
    }

    @Override
    public boolean a(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean b(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11012: {
                this.c((bqw)sFMessageBase);
                return true;
            }
            case 12291: {
                this.c((ghz)sFMessageBase);
                return true;
            }
            case 7945: {
                this.a((ivz)sFMessageBase);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean a(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean a(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }

    @Override
    public boolean a(SFResponseBase sFResponseBase) {
        return false;
    }

    static /* synthetic */ void a(ihz ihz2) {
        ihz2.bEO();
    }

    static /* synthetic */ void b(ihz ihz2) {
        ihz2.adjustSize();
    }
}

