// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class enb
extends gea {
    private hit qK = null;

    public enb(hpi hpi2, hit hit2) {
        super(hpi2);
        this.qK = hit2;
    }

    @Override
    public cmz hd() {
        return this.qK;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aEU();
    }

    @Override
    protected void b(apm apm2) {
        lrp lrp2 = this.qK.bD(apm2.cC());
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals(apm2.cC())) {
            return;
        }
        lrp2.aau = apm2.aau;
        this.qK.bE(lrp2.bp);
        if (lrp2.aau == null) {
            lrp2.aau = bvd.cZl;
        }
        if (this.qK.Cu()) {
            this.a(this.qK.bqL());
        }
    }

    @Override
    protected void a(gtz gtz2) {
        if (gtz2.pt == null) {
            return;
        }
        if (gtz2.cKp == null) {
            return;
        }
        if (gtz2.cKq == null) {
            return;
        }
        if (gtz2.cKs == null) {
            return;
        }
        if (gtz2.ResourceTypes == null) {
            return;
        }
        if (gtz2.cKu == null) {
            return;
        }
        if (knm.kCh) {
            this.bco();
            return;
        }
        SFGUID[] sFGUIDArray = gtz2.cKp;
        SFGUID[] sFGUIDArray2 = gtz2.cKq;
        SFVector3[] sFVector3Array = gtz2.cKs;
        int[] nArray = gtz2.ResourceTypes;
        int[] nArray2 = gtz2.cKu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        int n2 = 0;
        if (sFGUIDArray.length > 0) {
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                if (this.e(sFGUIDArray[i2], sFGUIDArray2[i2], nArray[i2])) {
                    ++n2;
                    continue;
                }
                lrp lrp2 = new lrp();
                lrp2.bp = sFGUIDArray2[i2];
                lrp2.ResourceType = nArray[i2];
                lrp2.brV = sFVector3Array[i2];
                lrp2.IV = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i2]);
                lrp2.hQ = this.qK.BO();
                lrp2.lsQ = false;
                this.qK.a(lrp2);
                if (sFGUIDArray2[i2].equals(bvd.cVR)) {
                    lrp2.bp = sFGUIDArray[i2];
                    lrp2.aau = bvd.cZl;
                    this.qK.bE(lrp2.bp);
                    continue;
                }
                this.hN(lrp2.bp);
                btc btc2 = (btc)this.qK.Nc();
                float f2 = this.b(btc2);
                SFVector3 sFVector3 = new SFVector3(lrp2.brV);
                sFVector3.subtract(this.qK.ahN());
                sFVector3.y = 0.0f;
                sFVector3.normalize();
                if (sFVector3.isZero()) {
                    sFVector3 = new SFVector3(Math.random(), Math.random(), Math.random());
                    sFVector3.normalize();
                } else {
                    sFVector3.y += 1.0f;
                    sFVector3.normalize();
                }
                bla bla2 = (bla)this.MessageDelegator.a(4622, this.GUID, bvd.cXy);
                bla2.bp = lrp2.bp;
                bla2.Direction = sFVector3;
                bla2.cCz = f2;
                this.MessageDelegator.w(bla2);
            }
            if (this.qK.bqL() == null) {
                assert (n2 == sFGUIDArray.length);
                this.bcn();
            } else if (this.qK.Cu()) {
                this.a(this.qK.bqL());
            }
        } else {
            this.bcn();
        }
    }

    @Override
    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.qK.bD(sFGUID);
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals(sFGUID)) {
            return;
        }
        this.qK.bF(sFGUID);
        if (this.qK.bqL() == null) {
            this.bcn();
        } else if (this.qK.Cu()) {
            this.a(this.qK.bqL());
        }
    }

    private void aEU() {
        assert (this.qK != null);
        assert (this.qK.Nc() != null);
        assert (this.qK.Nc() instanceof btc);
        keb keb2 = this.hgh.bub().bWI().iH().LI();
        if (keb2.aYH() != 4) {
            this.bcn();
            return;
        }
        btc btc2 = (btc)this.qK.Nc();
        SFVector3 sFVector3 = this.a(btc2);
        float f2 = btc2.Radius;
        czo czo2 = (czo)this.MessageDelegator.ef(2819);
        czo2.ada = this.GUID;
        czo2.hdj = 0;
        czo2.eiH = sFVector3;
        czo2.SphereRadius = f2;
        czo2.dzf = true;
        czo2.eiI = 10;
        czo2.eiJ = false;
        this.MessageDelegator.a(czo2);
    }

    private SFVector3 a(btc btc2) {
        assert (this.qK != null);
        assert (this.qK.Nc() != null);
        SFVector3 sFVector3 = this.c(btc2);
        jei jei2 = new jei(this.qK.ahO());
        jei jei3 = new jei(0.0f, (float)Math.PI, 0.0f);
        sFVector3 = jei3.cx(sFVector3);
        SFVector3 sFVector32 = jei2.cx(sFVector3);
        sFVector32.y += btc2.cPK;
        SFVector3 sFVector33 = new SFVector3(this.qK.ahN());
        sFVector33.add(sFVector32);
        return sFVector33;
    }

    private float b(btc btc2) {
        int n2 = this.a(this.hgh.bub());
        switch (n2) {
            case 1: 
            case 2: 
            case 5: {
                return 0.5f;
            }
            case 3: 
            case 4: {
                return 2.0f;
            }
        }
        return 1.0f;
    }

    private SFVector3 c(btc btc2) {
        int n2 = this.a(this.hgh.bub());
        SFVector3 sFVector3 = null;
        switch (n2) {
            case 1: {
                sFVector3 = new SFVector3(-1.0f, 0.0f, 0.75f);
                sFVector3.multiply(btc2.cPF);
                break;
            }
            case 2: {
                sFVector3 = new SFVector3(1.0f, 0.0f, 0.75f);
                sFVector3.multiply(btc2.cPF);
                break;
            }
            case 3: {
                sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
                sFVector3.multiply(btc2.cPG);
                break;
            }
            case 4: {
                sFVector3 = new SFVector3(0.0f, 0.0f, -1.0f);
                sFVector3.multiply(btc2.cPH);
                break;
            }
            case 5: {
                sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
                sFVector3.multiply(btc2.cPI);
                sFVector3.y += btc2.cPJ;
                break;
            }
            default: {
                sFVector3 = new SFVector3();
            }
        }
        return sFVector3;
    }

    private int a(kcf kcf2) {
        keb keb2 = kcf2.bWI().iH().LI();
        if (keb2.aYH() != 4) {
            return 3;
        }
        switch (keb2.bXI()) {
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 3: {
                if (kcf2.bWI() instanceof beo) {
                    gfo gfo2 = ((beo)kcf2.bWI()).cdd().csc();
                    if (gfo2.bdt()) {
                        return 4;
                    }
                    if (gfo2.bdu()) {
                        return 5;
                    }
                    return 3;
                }
                return 3;
            }
        }
        return -1;
    }
}

