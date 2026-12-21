// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class dlv
extends dlr {
    private dmb xmr = null;
    private int SkillType = -1;
    private SFVector3 xmw = new SFVector3();
    private Map njv = ner.rzk();
    private aiq aop = null;

    public dlv(dlo dlo2, dmb dmb2, int n, aiq aiq2) {
        super(dlo2);
        this.xmr = dmb2;
        this.SkillType = n;
        this.aop = aiq2;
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
    protected void aaa(erz erz2) {
        if (erz2.aek() != null) {
            dog dog2 = (dog)this.njv.get(erz2.aek().getObjectSpaceGUID());
            if (dog2 == null) {
                return;
            }
            if (erz2.krr() || this.aop.bam() > 0.0) {
                return;
            }
            boolean bl = this.aop.isLawful();
            nhv.acv("SFTargetHarvesterMount", "handleCharacterNamedPropertiesResponseMessage(): Checking if mount knockback is allowed");
            if (!SFDarkfallAlignmentRules.aaa(bl, erz2.isLawful(), erz2.ayv(), this.aop.axs(), erz2.axs(), SFGamelogicInfo$TileRating.valueByOrdinal(erz2.krp()), this.aop.bbf().che(), erz2.bbf().che())) {
                return;
            }
            nhv.acv("SFTargetHarvesterMount", "handleCharacterNamedPropertiesResponseMessage(): Mount knockback is allowed, requesting force");
            this.aad(dog2);
        }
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
                float f;
                SFVector3 sFVector3;
                if (this.aah(sFGUIDArray[i], sFGUIDArray2[i], nArray[i])) {
                    ++n;
                    continue;
                }
                dog dog2 = new dog();
                dog2.dho = sFGUIDArray2[i];
                dog2.ResourceType = nArray[i];
                dog2.nev = sFVector3Array[i];
                dog2.njz = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i]);
                SFVector3 sFVector32 = this.xmr.iyg();
                float f2 = sFVector32.distanceLength(sFVector3 = dog2.nev);
                if (f2 < (f = sFVector32.distanceLength(this.xmw))) {
                    if (dog2.njz.equals((Object)SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT)) {
                        dog2.njz = SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK;
                    } else if (dog2.njz.equals((Object)SFSkillConstants$HitLocationTypes.HIT_IN_THE_BACK)) {
                        dog2.njz = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
                    }
                }
                dog2.hjo = this.xmr.iyj();
                dog2.xua = false;
                this.xmr.aae(dog2);
                if (sFGUIDArray2[i].equals(net.boys)) {
                    dog2.dho = sFGUIDArray[i];
                    dog2.nla = net.bpgj;
                    this.xmr.bbt(dog2.dho);
                    continue;
                }
                if (this.aop != null) {
                    this.njv.put(dog2.dho.getObjectSpaceGUID(), dog2);
                    SFGUID sFGUID = net.bmt(dog2.dho);
                    ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
                    this.MessageDelegator.abd(ery2);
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

    private void aac(dog dog2) {
        this.bbq(dog2.dho);
    }

    private void aad(dog dog2) {
        float f = this.iyd();
        SFVector3 sFVector3 = new SFVector3(dog2.nev);
        sFVector3.subtract(this.xmr.iyg());
        sFVector3.y = 0.0f;
        sFVector3.normalize();
        if (sFVector3.isZero()) {
            sFVector3 = new SFVector3(Math.random(), Math.random(), Math.random());
            sFVector3.normalize();
        } else {
            sFVector3.y += 1.0f;
            sFVector3.normalize();
        }
        gqs gqs2 = (gqs)this.MessageDelegator.aap(4622, this.GUID, net.bpck);
        gqs2.dho = dog2.dho;
        gqs2.Direction = sFVector3;
        gqs2.xtt = f;
        this.MessageDelegator.abd(gqs2);
    }

    @Override
    protected void aab(fcm fcm2) {
        dog dog2 = (dog)this.njv.get(fcm2.hqo());
        if (dog2 == null) {
            return;
        }
        if (fcm2.agrp != SFClanPoliticsTypes.ENEMY.ordinal()) {
            return;
        }
        this.aad(dog2);
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        fcl fcl2 = (fcl)this.MessageDelegator.aap(13886, this.GUID, sFGUID);
        fcl2.avf(true);
        fcl2.nhn = 1;
        fcl2.esz = sFGUID2;
        fcl2.blt(n);
        this.MessageDelegator.abd(fcl2);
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

    private void iyb() {
        assert (this.xmr != null);
        assert (this.xmr.iyf() != null);
        assert (this.xmr.iyf() instanceof doc);
        cnw cnw2 = this.xmn.ixu().isy().hah().goy();
        if (cnw2.gnm() != 4) {
            this.ixz();
            return;
        }
        doc doc2 = (doc)this.xmr.iyf();
        this.xmw = this.aaa(doc2);
        float f = doc2.Radius;
        mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
        mhu2.afs = this.GUID;
        mhu2.bkqx = 0;
        mhu2.agbk = this.xmw;
        mhu2.SphereRadius = f;
        mhu2.nkn = true;
        mhu2.bkta = 10;
        mhu2.bktb = false;
        mhu2.bksb = true;
        this.MessageDelegator.aaa(mhu2);
    }

    private SFVector3 aaa(doc doc2) {
        assert (this.xmr != null);
        assert (this.xmr.iyf() != null);
        SFVector3 sFVector3 = this.aab(doc2);
        nir nir2 = new nir(this.xmr.iyh());
        nir nir3 = new nir(0.0f, (float)Math.PI, 0.0f);
        sFVector3 = nir3.akc(sFVector3);
        SFVector3 sFVector32 = nir2.akc(sFVector3);
        sFVector32.y += doc2.xtz;
        SFVector3 sFVector33 = new SFVector3(this.xmr.iyg());
        sFVector33.add(sFVector32);
        return sFVector33;
    }

    private float iyd() {
        int n = this.aab(this.xmn.ixu());
        switch (n) {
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

    private SFVector3 aab(doc doc2) {
        int n = this.aab(this.xmn.ixu());
        SFVector3 sFVector3 = null;
        switch (n) {
            case 1: {
                sFVector3 = new SFVector3(-1.0f, 0.0f, 1.0f);
                sFVector3.multiply(doc2.xtu);
                break;
            }
            case 2: {
                sFVector3 = new SFVector3(1.0f, 0.0f, 1.0f);
                sFVector3.multiply(doc2.xtu);
                break;
            }
            case 3: {
                sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
                sFVector3.multiply(doc2.xtv);
                break;
            }
            case 4: {
                sFVector3 = new SFVector3(0.0f, 0.0f, -1.0f);
                sFVector3.multiply(doc2.xtw);
                break;
            }
            case 5: {
                sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
                if (SFSkillConstants.bxa(this.SkillType)) {
                    sFVector3.multiply(doc2.xtx);
                } else {
                    sFVector3 = SFVector3.ZERO;
                }
                sFVector3.y += doc2.xty;
                break;
            }
            default: {
                sFVector3 = new SFVector3();
            }
        }
        return sFVector3;
    }

    private int aab(diz diz2) {
        cnw cnw2 = diz2.isy().hah().goy();
        if (cnw2.gnm() != 4) {
            return 3;
        }
        switch (cnw2.gnj()) {
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 3: {
                if (diz2.isy() instanceof cux) {
                    cmg cmg2 = ((cux)diz2.isy()).hfk().gps();
                    if (cmg2.glu()) {
                        return 4;
                    }
                    if (cmg2.glv()) {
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

