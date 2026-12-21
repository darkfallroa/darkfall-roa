// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dlu
extends dlr {
    private dmc xmu = null;

    public dlu(dlo dlo2, dmc dmc2) {
        super(dlo2);
        this.xmu = dmc2;
    }

    @Override
    public dly ixw() {
        return this.xmu;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.iyc();
    }

    @Override
    protected void handleLineContainmentResponse(mrn mrn2) {
        if (mrn2.qvs() == null) {
            return;
        }
        if (mrn2.ajev == null) {
            return;
        }
        if (mrn2.bncs == null) {
            return;
        }
        if (mrn2.bldl == null) {
            return;
        }
        if (mrn2.aghs == null) {
            return;
        }
        if (mrn2.ResourceTypes == null) {
            return;
        }
        if (mrn2.bnct == null) {
            return;
        }
        assert (this.xmu != null);
        if (ddt.txx) {
            this.iya();
            return;
        }
        SFGUID[] sFGUIDArray = mrn2.ajev;
        SFGUID[] sFGUIDArray2 = mrn2.bncs;
        float[] fArray = mrn2.bldl;
        SFVector3[] sFVector3Array = mrn2.aghs;
        int[] nArray = mrn2.ResourceTypes;
        int[] nArray2 = mrn2.bnct;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (fArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        if (sFGUIDArray.length > 0 && fArray.length > 0) {
            int n;
            int n2 = this.aaa(fArray, sFGUIDArray, sFGUIDArray2, nArray);
            if (n2 < 0) {
                this.ixz();
                return;
            }
            dog dog2 = new dog();
            dog2.dho = sFGUIDArray2[n2];
            dog2.ResourceType = nArray[n2];
            if (dog2.ResourceType <= 0 && (n = this.bbr(sFGUIDArray2[n2])) > 0) {
                dog2.ResourceType = n;
            }
            dog2.nev = sFVector3Array[n2];
            dog2.paj = fArray[n2];
            dog2.njz = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[n2]);
            dog2.hjo = this.xmu.iyj();
            dog2.xua = false;
            this.xmu.aae(dog2);
            if (sFGUIDArray2[n2].equals(net.boys)) {
                dog2.dho = sFGUIDArray[n2];
                dog2.nla = net.bpgj;
                this.xmu.bbt(dog2.dho);
                this.aab(new dog[]{dog2});
            } else {
                this.bbq(dog2.dho);
            }
        } else {
            this.ixz();
        }
    }

    @Override
    protected void aaa(gdw gdw2) {
        dog dog2 = this.xmu.bbs(gdw2.aej());
        if (dog2 == null) {
            return;
        }
        if (!dog2.dho.equals(gdw2.aej())) {
            return;
        }
        dog2.nla = gdw2.nla;
        this.xmu.bbt(dog2.dho);
        if (dog2.nla == null) {
            dog2.nla = net.bpgj;
        }
        this.aab(new dog[]{dog2});
    }

    @Override
    protected void baj(SFGUID sFGUID) {
        dog dog2 = this.xmu.bbs(sFGUID);
        if (dog2 == null) {
            return;
        }
        if (!dog2.dho.equals(sFGUID)) {
            return;
        }
        this.xmu.bbu(sFGUID);
        this.ixz();
    }

    private SFGUID iyc() {
        if (this.xmo != null && this.xmo.xop) {
            dog dog2 = new dog();
            dog2.dho = this.xmo.njt;
            dog2.ResourceType = this.xmo.TargetResourceType;
            dog2.nev = this.xmo.TargetPosition;
            dog2.paj = 10.0f;
            dog2.njz = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
            dog2.hjo = this.xmu.iyj();
            dog2.xua = true;
            dog2.nla = this.xmo.TargetObjectGUID;
            this.xmu.aae(dog2);
            if (this.xmo.TargetObjectGUID.equals(net.boys)) {
                dog2.nla = net.bpgj;
                this.xmu.bbt(dog2.dho);
                this.aab(new dog[]{dog2});
            } else {
                this.bbq(dog2.dho);
            }
            return null;
        }
        cjc cjc2 = this.xmn.ixu().isy().gdz();
        doa doa2 = (doa)this.xmu.iyf();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(4);
        mhp2.afs(this.xmu.iyg());
        if (this.xmu.iyi()) {
            mhp2.agl(dlq.xlq);
        } else {
            mhp2.agl(dlq.xlr);
        }
        mhp2.setRotation(this.xmu.iyh());
        mhp2.setLength(doa2.Length);
        boolean bl = this.xmu.iyk() instanceof rac;
        if (!bl && this.xmn.ixu().isy().haf().ikd > 0.0f) {
            mhp2.setLength(this.xmn.ixu().isy().haf().ikd);
        }
        this.MessageDelegator.aaa(mhp2);
        return mhp2.getGUID();
    }
}

