// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dls
extends dlr {
    private dmb xmr = null;

    public dls(dlo dlo2, dmb dmb2) {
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
        this.iyb();
    }

    @Override
    protected void aaa(mrk mrk2) {
        if (mrk2.qvs() == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() RequestGUID is null.");
            return;
        }
        if (mrk2.ajev == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (mrk2.bncs == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (mrk2.aghs == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() Positions array is null.");
            return;
        }
        if (mrk2.ResourceTypes == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (mrk2.bnct == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() HitLocations array is null.");
            return;
        }
        assert (this.xmr != null);
        if (ddt.txx) {
            this.iya();
            return;
        }
        SFGUID[] sFGUIDArray = mrk2.ajev;
        SFGUID[] sFGUIDArray2 = mrk2.bncs;
        SFVector3[] sFVector3Array = mrk2.aghs;
        int[] nArray = mrk2.ResourceTypes;
        int[] nArray2 = mrk2.bnct;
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
    protected void aaa(gdw gdw2) {
        dog dog2 = this.xmr.bbs(gdw2.aej());
        if (dog2 == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleObjectInfoGUIDResponse() TargetObjectInfo is null for meshobjectGUID " + String.valueOf(gdw2.aej()));
            return;
        }
        if (!dog2.dho.equals(gdw2.aej())) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleObjectInfoGUIDResponse() TOI.MeshObjectGUID=" + String.valueOf(dog2.dho) + " FromGUID=" + String.valueOf(gdw2.aej()));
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
    protected void baj(SFGUID sFGUID) {
        dog dog2 = this.xmr.bbs(sFGUID);
        if (dog2 == null) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleMeshObjectNotFound() TargetObjectInfo is null for MeshObjectGUID " + String.valueOf(sFGUID));
            return;
        }
        if (!dog2.dho.equals(sFGUID)) {
            nhv.aav(5, "SFTargetHarvesterDisc", "handleMeshObjectNotFound() TOI.MeshObjectGUID=" + String.valueOf(dog2.dho) + " MeshObjectGUID=" + String.valueOf(sFGUID));
            return;
        }
        this.xmr.bbu(sFGUID);
        if (this.xmr.iyo() == null) {
            this.ixz();
        } else if (this.xmr.iym()) {
            this.aab(this.xmr.iyo());
        }
    }

    private void iyb() {
        cjc cjc2 = this.xmn.ixu().isy().gdz();
        dny dny2 = (dny)this.xmr.iyf();
        nir nir2 = new nir(this.xmr.iyh());
        SFVector3 sFVector3 = nir2.akc(new SFVector3(0.0f, 1.0f, 0.0f));
        SFVector3 sFVector32 = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
        if (this.xmn.ixu().isy().haa()) {
            sFVector3 = nir2.akc(new SFVector3(1.0f, 0.0f, 0.0f));
        }
        float f = 2.0f;
        float f2 = 60.0f;
        doi doi2 = this.xmn.ixu().isy().haf();
        if (doi2.ikd > 0.0f) {
            f = doi2.ikd;
        }
        float f3 = dlq.abc(this.xmn.ixu().isy().getResourceType(), f);
        f += f3;
        if (doi2.vkq > 0.0f) {
            f2 = doi2.vkq;
        }
        mhl mhl2 = (mhl)this.MessageDelegator.aae(2821);
        mhl2.afs = this.GUID;
        mhl2.bkqx = 0;
        mhl2.bkrc = this.xmr.iyg();
        mhl2.xnc = sFVector3;
        mhl2.bkrd = sFVector32;
        mhl2.xll = f;
        mhl2.xlk = nhd.axz(f2);
        if (this.ixy()) {
            mhl2.bkrf = -38849;
        }
        if (SFDarkfallConfig.sah()) {
            SFGUID sFGUID = net.aal(cjc2.getGUID(), this.xmn.ixu().isy().hbg().axt(), this.GUID.getObjectSpaceGUID());
            mhl2.bkrg = new SFGUID[]{cjc2.gau(), sFGUID};
        } else {
            mhl2.bkrg = new SFGUID[]{cjc2.gau()};
        }
        this.MessageDelegator.aaa(mhl2);
    }
}

