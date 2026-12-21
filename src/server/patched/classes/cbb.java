// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cbb
extends gea
implements lct {
    private static final int dvS = 2;
    private hit qK = null;
    private int dvT = 2;
    private int dvU = 0;
    private SFVector3 dvV = null;
    private lgo[] dvW = null;
    private double dvX = 0.0;
    private double dvY = 0.0;
    private double dvZ = 0.0;

    public cbb(hpi hpi2, hit hit2) {
        super(hpi2);
        this.qK = hit2;
    }

    public cmz hd() {
        return this.qK;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.dvT == 0) {
            this.Active = false;
            return;
        }
        int n = this.dvW.length;
        for (int i = 0; i < n; ++i) {
            if (this.dvW[i].liD || !(sFGameTime.TotalTime >= this.dvW[i].liE)) continue;
            this.a(this.dvW[i]);
            this.dvW[i].liD = true;
            --this.dvT;
        }
    }

    public void initialize() {
        super.initialize();
        this.init();
    }

    protected void b(apm apm2) {
        lrp lrp2 = this.qK.bD(apm2.cC());
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals((Object)apm2.cC())) {
            return;
        }
        lrp2.aau = apm2.aau;
        this.qK.bE(lrp2.bp);
        if (lrp2.aau == null) {
            lrp2.aau = bvd.cZl;
        }
        if (this.dvU == 2) {
            assert (this.qK.bqL() != null);
            if (this.qK.Cu()) {
                this.a(this.qK.bqL());
            }
        }
    }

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
        assert (this.qK != null);
        if (knm.kCh) {
            this.bco();
            return;
        }
        ++this.dvU;
        SFGUID[] sFGUIDArray = gtz2.cKp;
        SFGUID[] sFGUIDArray2 = gtz2.cKq;
        SFVector3[] sFVector3Array = gtz2.cKs;
        int[] nArray = gtz2.ResourceTypes;
        int[] nArray2 = gtz2.cKu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        int n = 0;
        if (sFGUIDArray.length > 0) {
            int n2 = sFGUIDArray.length;
            for (int i = 0; i < n2; ++i) {
                if (this.e(sFGUIDArray[i], sFGUIDArray2[i], nArray[i])) {
                    ++n;
                    continue;
                }
                lrp lrp2 = new lrp();
                if (sFGUIDArray2[i].equals((Object)bvd.cVR)) {
                    lrp2.bp = sFGUIDArray[i];
                    lrp2.aau = bvd.cZl;
                } else {
                    lrp2.bp = sFGUIDArray2[i];
                    lrp2.aau = null;
                }
                if (this.qK.iU(lrp2.bp)) continue;
                lrp2.ResourceType = nArray[i];
                lrp2.brV = sFVector3Array[i];
                lrp2.IV = SFSkillConstants.HitLocationTypes.getHitLocationTypeForHitLocation((int)nArray2[i]);
                lrp2.hQ = this.qK.BO();
                lrp2.lsQ = false;
                this.qK.a(lrp2);
                if (sFGUIDArray2[i].equals((Object)bvd.cVR)) {
                    this.qK.bE(lrp2.bp);
                    continue;
                }
                this.hN(lrp2.bp);
            }
        }
        if (this.dvU == 2) {
            if (this.qK.bqL() == null) {
                this.bcn();
            } else if (this.qK.Cu()) {
                this.a(this.qK.bqL());
            }
        }
    }

    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.qK.bD(sFGUID);
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals((Object)sFGUID)) {
            return;
        }
        this.qK.bF(sFGUID);
        if (this.qK.bqL() == null) {
            this.bcn();
        } else if (this.qK.Cu()) {
            this.a(this.qK.bqL());
        }
    }

    private void init() {
        assert (this.qK != null);
        assert (this.qK.Nc() != null);
        assert (this.qK.Nc() instanceof hnw);
        assert (this.qK.ahQ() instanceof bib);
        bib bib2 = (bib)this.qK.ahQ();
        double d = bib2.i(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
        if (d <= 0.0) {
            return;
        }
        this.dvX = this.MessageDelegator.yx().TotalTime;
        this.dvY = this.dvX + d;
        this.dvZ = d / (double)this.dvT;
        float f = 2.0f;
        imm imm2 = this.hgh.bub().bWI().atA();
        if (imm2.exq > 0.0f) {
            f = imm2.exq;
        }
        float f2 = 360.0f / (float)this.dvT / 360.0f * 2.0f * (float)Math.PI;
        jei jei2 = new jei(this.qK.ahO());
        jei2.bOZ();
        this.dvV = jei2.cx(new SFVector3(0.0f, 1.0f, 0.0f));
        this.dvW = new lgo[this.dvT];
        int n = this.dvW.length;
        for (int i = 0; i < n; ++i) {
            this.dvW[i] = new lgo();
            this.dvW[i].liD = false;
            this.dvW[i].liE = this.dvX + this.dvZ * (double)i;
            this.dvW[i].liF = 0.0f;
            this.dvW[i].dpc = f;
        }
    }

    private void a(lgo lgo2) {
        assert (!lgo2.liD);
        assert (this.dvT > 0);
        czo czo2 = (czo)this.MessageDelegator.ef(2819);
        czo2.ada = this.GUID;
        czo2.hdj = 0;
        czo2.eiH = this.qK.ahN();
        czo2.SphereRadius = lgo2.dpc;
        czo2.dzf = false;
        czo2.eiI = 10;
        czo2.eiJ = false;
        czo czo3 = czo2;
        DfMeleeView.tag((jad)czo3, this);
        this.MessageDelegator.a((jad)czo3);
    }
}

