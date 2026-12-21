// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dlx
extends dlr
implements cgj {
    private static final int xmz = 2;
    private dmb xmr = null;
    private int xna = 2;
    private int xnb = 0;
    private SFVector3 xnc = null;
    private dln[] xnd = null;
    private double xne = 0.0;
    private double xnf = 0.0;
    private double xng = 0.0;

    public dlx(dlo dlo2, dmb dmb2) {
        super(dlo2);
        this.xmr = dmb2;
    }

    @Override
    public dly ixw() {
        return this.xmr;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.xna == 0) {
            this.Active = false;
            return;
        }
        int n = this.xnd.length;
        for (int i = 0; i < n; ++i) {
            if (this.xnd[i].xlj || !(sFGameTime.TotalTime >= this.xnd[i].lmr)) continue;
            this.aaa(this.xnd[i]);
            this.xnd[i].xlj = true;
            --this.xna;
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.ack();
    }

    @Override
    protected void aaa(gdw gdw2) {
        dog dog2 = this.xmr.bbs(gdw2.aej());
        if (dog2 == null) {
            return;
        }
        if (!dog2.dho.equals(gdw2.aej())) {
            return;
        }
        dog2.nla = gdw2.nla;
        this.xmr.bbt(dog2.dho);
        if (dog2.nla == null) {
            dog2.nla = net.bpgj;
        }
        if (this.xnb == 2) {
            assert (this.xmr.iyo() != null);
            if (this.xmr.iym()) {
                this.aab(this.xmr.iyo());
            }
        }
    }

    @Override
    protected void aaa(mrr mrr2) {
        if (mrr2.agm == null) {
            return;
        }
        if (mrr2.ajev == null) {
            return;
        }
        if (mrr2.bncs == null) {
            return;
        }
        if (mrr2.aghs == null) {
            return;
        }
        if (mrr2.ResourceTypes == null) {
            return;
        }
        if (mrr2.bnct == null) {
            return;
        }
        assert (this.xmr != null);
        if (ddt.txx) {
            this.iya();
            return;
        }
        ++this.xnb;
        SFGUID[] sFGUIDArray = mrr2.ajev;
        SFGUID[] sFGUIDArray2 = mrr2.bncs;
        SFVector3[] sFVector3Array = mrr2.aghs;
        int[] nArray = mrr2.ResourceTypes;
        int[] nArray2 = mrr2.bnct;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        int n = 0;
        if (sFGUIDArray.length > 0) {
            int n2 = sFGUIDArray.length;
            for (int i = 0; i < n2; ++i) {
                if (this.aah(sFGUIDArray[i], sFGUIDArray2[i], nArray[i])) {
                    ++n;
                    continue;
                }
                dog dog2 = new dog();
                if (sFGUIDArray2[i].equals(net.boys)) {
                    dog2.dho = sFGUIDArray[i];
                    dog2.nla = net.bpgj;
                } else {
                    dog2.dho = sFGUIDArray2[i];
                    dog2.nla = null;
                }
                if (this.xmr.bbv(dog2.dho)) continue;
                dog2.ResourceType = nArray[i];
                dog2.nev = sFVector3Array[i];
                dog2.njz = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i]);
                dog2.hjo = this.xmr.iyj();
                dog2.xua = false;
                this.xmr.aae(dog2);
                if (sFGUIDArray2[i].equals(net.boys)) {
                    this.xmr.bbt(dog2.dho);
                    continue;
                }
                this.bbq(dog2.dho);
            }
        }
        if (this.xnb == 2) {
            if (this.xmr.iyo() == null) {
                this.ixz();
            } else if (this.xmr.iym()) {
                this.aab(this.xmr.iyo());
            }
        }
    }

    @Override
    protected void baj(SFGUID sFGUID) {
        dog dog2 = this.xmr.bbs(sFGUID);
        if (dog2 == null) {
            return;
        }
        if (!dog2.dho.equals(sFGUID)) {
            return;
        }
        this.xmr.bbu(sFGUID);
        if (this.xmr.iyo() == null) {
            this.ixz();
        } else if (this.xmr.iym()) {
            this.aab(this.xmr.iyo());
        }
    }

    private void ack() {
        assert (this.xmr != null);
        assert (this.xmr.iyf() != null);
        assert (this.xmr.iyf() instanceof dof);
        assert (this.xmr.iyk() instanceof djy);
        djy djy2 = (djy)this.xmr.iyk();
        double d = djy2.aac(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (d <= 0.0) {
            return;
        }
        this.xne = this.MessageDelegator.fcs().TotalTime;
        this.xnf = this.xne + d;
        this.xng = d / (double)this.xna;
        float f = 2.0f;
        doi doi2 = this.xmn.ixu().isy().haf();
        if (doi2.ikd > 0.0f) {
            f = doi2.ikd;
        }
        float f2 = 360.0f / (float)this.xna / 360.0f * 2.0f * (float)Math.PI;
        nir nir2 = new nir(this.xmr.iyh());
        nir2.sho();
        this.xnc = nir2.akc(new SFVector3(0.0f, 1.0f, 0.0f));
        this.xnd = new dln[this.xna];
        int n = this.xnd.length;
        for (int i = 0; i < n; ++i) {
            this.xnd[i] = new dln();
            this.xnd[i].xlj = false;
            this.xnd[i].lmr = this.xne + this.xng * (double)i;
            this.xnd[i].xlk = 0.0f;
            this.xnd[i].xll = f;
        }
    }

    private void aaa(dln dln2) {
        assert (!dln2.xlj);
        assert (this.xna > 0);
        mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
        mhu2.afs = this.GUID;
        mhu2.bkqx = 0;
        mhu2.agbk = this.xmr.iyg();
        mhu2.SphereRadius = dln2.xll;
        mhu2.nkn = false;
        mhu2.bkta = 10;
        mhu2.bktb = false;
        this.MessageDelegator.aaa(mhu2);
    }
}

