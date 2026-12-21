// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dlw
extends dlr {
    private dmb xmr = null;

    public dlw(dlo dlo2, dmb dmb2) {
        super(dlo2);
        this.xmr = dmb2;
    }

    @Override
    public dly ixw() {
        return this.xmr;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.iyc();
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
        if (this.xmr.iym()) {
            this.aab(this.xmr.iyo());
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
        if (ddt.txx) {
            this.iya();
            return;
        }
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
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                if (this.aah(sFGUIDArray[i], sFGUIDArray2[i], nArray[i])) {
                    ++n;
                    continue;
                }
                dog dog2 = new dog();
                dog2.dho = sFGUIDArray2[i];
                dog2.ResourceType = nArray[i];
                dog2.nev = sFVector3Array[i];
                dog2.njz = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i]);
                dog2.hjo = this.xmr.iyj();
                dog2.xua = false;
                this.xmr.aae(dog2);
                if (sFGUIDArray2[i].equals(net.boys)) {
                    dog2.dho = sFGUIDArray[i];
                    dog2.nla = net.bpgj;
                    this.xmr.bbt(dog2.dho);
                    continue;
                }
                this.bbq(dog2.dho);
            }
            if (this.xmr.iyo() == null) {
                assert (n == sFGUIDArray.length);
                this.ixz();
            } else if (this.xmr.iym()) {
                this.aab(this.xmr.iyo());
            }
        } else {
            this.ixz();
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

    private SFGUID iyc() {
        assert (this.xmr != null);
        assert (this.xmr.iyf() != null);
        assert (this.xmr.iyf() instanceof dod);
        dod dod2 = (dod)this.xmr.iyf();
        mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
        mhu2.afs = this.GUID;
        mhu2.bkqx = 0;
        mhu2.agbk = this.xmr.iyg();
        mhu2.SphereRadius = dod2.Radius;
        mhu2.nkn = dod2.nkn;
        mhu2.bkta = 10;
        mhu2.bktb = false;
        mhu2.bkrg = new SFGUID[]{this.xmn.ixu().isy().gdz().gau()};
        this.MessageDelegator.aaa(mhu2);
        return mhu2.getGUID();
    }
}

