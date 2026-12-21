// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ajc {
    private final boolean ebs = false;
    private final SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private final ntd ebt;
    private final aiq ebu;
    private static final dhj ebv = new dhj(true);
    protected ekm MessageDelegator = null;

    public ajc(ekm ekm2, aiq aiq2) {
        this.MessageDelegator = ekm2;
        this.ebu = aiq2;
        this.ebt = new ntd(this.MessageDelegator);
    }

    public void aac(mbe mbe2) {
        assert (this.MessageDelegator != null);
        if (SFDarkfallConfig.sah()) {
            // empty if block
        }
        this.aah(mbe2);
        this.aag(mbe2);
        this.ebu.aac(mbe2.bjbj);
        this.ebu.aad(mbe2.bjbk);
        this.ebu.aaa(mbe2.ckmh, mbe2.ckmi, mbe2.tzm);
        this.ebu.vzq();
        this.ebu.axm().vzy();
        this.ebu.vzr();
        ((cff)this.ebu.axi().hag().fgb().fme()).aaa(this.ebu);
        this.ebu.vin().vjl();
        this.ebu.uvx().vjl();
        this.ebu.axm().xgf();
        this.ebu.uwa().wus();
        rlu.aaa(this.ebu.axp());
        this.aaf(mbe2);
        this.aae(mbe2);
        this.ebu.axp().aam(9841, this.ebu.ava());
        this.ebu.axp().aam(9842, this.ebu.avb());
    }

    public void aad(mbe mbe2) {
        if (SFDarkfallConfig.sah()) {
            return;
        }
        mcc mcc2 = mbe2.qse();
        if (mcc2 != null) {
            this.aar(mbe2);
            return;
        }
        this.ebt.aaa(0, this.ebu);
    }

    private void aar(mbe mbe2) {
        if (nju.cjmg) {
            return;
        }
        int n = ajc.aai(mbe2.qse()) + ajc.aai(mbe2.bjbf) + ajc.aai(mbe2.bjbg);
        if (n > 0) {
            return;
        }
        nhv.aav(3, this.getClass().getSimpleName(), "ensureStarterWeapons() : " + this.ebu.awb() + " (" + String.valueOf(this.ebu.getGUID()) + ") holds no starter weapon - giving the starter set.");
        this.ebt.aax(this.ebu);
    }

    private static int aai(mcc mcc2) {
        if (mcc2 == null || mcc2.bjda == null) {
            return 0;
        }
        int n = 0;
        for (int i = 0; i < mcc2.bjda.length; ++i) {
            mcc mcc3 = mcc2.bjda[i];
            if (mcc3 == null) continue;
            njb njb2 = (njb)SFGamelogicInfo.sby().brf(mcc3.bjcx);
            if (njb2 != null && SFResourceConstants.buf(njb2.getType())) {
                ++n;
            }
            n += ajc.aai(mcc3);
        }
        return n;
    }

    private void aae(mbe mbe2) {
        mcc mcc2 = mbe2.bjbf;
        ajr ajr2 = this.ebu.axi().has();
        if (!(ajr2 instanceof SFSessionObjectPlayer)) {
            assert (false) : "SessionObject is not SFSessionObjectPlayer. Actual classname = " + ajr2.getClass().getSimpleName();
            return;
        }
        cxj cxj2 = ((SFSessionObjectPlayer)ajr2).bet();
        if (cxj2 != null && mcc2 != null) {
            ((cec)cxj2.hag().fgb()).bcl(this.ebu.ayn());
            mcc2.aaa(null);
            this.ebt.aaa(mcc2, cxj2);
        }
        mcc2 = mbe2.bjbg;
        cxj2 = ((SFSessionObjectPlayer)ajr2).beu();
        if (cxj2 != null && mcc2 != null) {
            ((cec)cxj2.hag().fgb()).bcl(this.ebu.ayn());
            mcc2.aaa(null);
            this.ebt.aaa(mcc2, cxj2);
        }
    }

    private void aaf(mbe mbe2) {
        afm[] afmArray = mbe2.bpj();
        if (afmArray == null || afmArray.length == 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "getCharacterTraitsAttributes() : Not Attributes in PSO!");
            return;
        }
        Map map2 = this.ebu.axi().gvx().anq();
        for (afm afm2 : afmArray) {
            afm afm3 = (afm)map2.get(afm2.getType());
            if (afm3 == null) {
                nhv.aav(4, this.getClass().getSimpleName(), "getCharacterTraitsAttributes() : PsoAttribute [" + afm2.ane() + "], [" + afm2.anh() + "] found in Persistence, but not on char. Attrib == null");
                continue;
            }
            if (afm3 instanceof afu) {
                Object object;
                if (afm2.getType() == 352 && afm2 instanceof afu) {
                    object = (Float)((afu)afm2).anl();
                    if ((double)((Float)object).floatValue() <= 20.0) {
                        object = new Float(20.0);
                    }
                    ((afu)afm3).aae(object);
                    continue;
                }
                if (SFAttributeTypes.aee(afm2.getType())) {
                    if (afm2 instanceof afu && ((afu)(object = (afu)afm2)).aom() < 20.0f) {
                        ((afu)object).aak(20.0f);
                    }
                    afm3.aae(afm2.anl());
                    continue;
                }
                ((afu)afm3).aae(((afu)afm2).anl());
                continue;
            }
            if (afm3 instanceof afx) {
                ((afx)afm3).aae(((afx)afm2).anl());
                if (afm2.getType() == 1296 || afm2.getType() != 4097) continue;
                continue;
            }
            if (afm3 instanceof agi) {
                ((agi)afm3).ach(((agi)afm2).aqc());
                if (afm2.getType() != 4096) continue;
                this.aaa((agi)afm2);
                continue;
            }
            if (afm3 instanceof afs) {
                ((afs)afm3).acc(((afs)afm2).aoa());
                continue;
            }
            nhv.aav(4, this.getClass().getSimpleName(), "getCharacterTraitsAttributes() : PsoAttribute [" + afm2.anh() + "] found in Persistence, but not supported. Attrib Class = " + afm3.getClass().getName() + ", PsoAttribClass = " + afm2.getClass().getSimpleName());
        }
    }

    private void aaa(agi agi2) {
        BigDecimal bigDecimal;
        try {
            bigDecimal = new BigDecimal(agi2.aqc());
        }
        catch (NumberFormatException numberFormatException) {
            bigDecimal = new BigDecimal("0");
        }
        this.ebu.axi().hag().fgb().fme().aae(bigDecimal);
    }

    private void aaa(int n, Map map2, Set set2, Map map3) {
        for (int[] nArray : rno.xgd()) {
            Object object;
            int n2 = nArray[0];
            if ((n & rno.fef(n2)) != 0 || set2.contains(n2) || map3 != null && map3.containsKey(n2)) continue;
            float[] fArray = new float[nArray.length - 1];
            float[] fArray2 = new float[nArray.length - 1];
            int n3 = 0;
            for (int i = 1; i < nArray.length; ++i) {
                Object object2 = object = set2.contains(nArray[i]) ? (dhf)map2.get(nArray[i]) : null;
                if (object == null) continue;
                fArray[n3] = ((dhf)object).cce();
                fArray2[n3] = rno.feg(nArray[i]);
                ++n3;
            }
            if (n3 == 0) continue;
            float f = rno.aaa(Arrays.copyOf(fArray, n3), Arrays.copyOf(fArray2, n3), rno.feh(n2));
            object = nArray;
            int n4 = ((Object)object).length;
            for (int i = 0; i < n4; ++i) {
                Object object3 = object[i];
                dhf dhf2 = (dhf)map2.get((int)object3);
                if (dhf2 != null) {
                    dhf2.aku(f);
                    continue;
                }
                dhf dhf3 = ebv.bxw((int)object3);
                if (dhf3 == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "mergeWeaponAbilityFamiliesOnce() : Could not create Skill [" + (int)object3 + "] !");
                    continue;
                }
                dhf3.setGUID(this.MessageDelegator.kbu());
                dhf3.aku(f);
                this.ebu.axi().aab(dhf3);
            }
            nhv.aav(2, this.getClass().getSimpleName(), "mergeWeaponAbilityFamiliesOnce() : character " + String.valueOf(this.ebu.getGUID()) + " " + SFGamelogicInfo.sbz().dww(n2) + " merged from " + n3 + " variant(s) " + Arrays.toString(Arrays.copyOf(fArray, n3)) + " to " + f);
        }
        this.ebu.eud(n | rno.xge());
    }

    private void aby(Map map2) {
        for (int[] nArray : rno.xgd()) {
            dhf dhf2;
            float f = 0.0f;
            for (int n : nArray) {
                dhf2 = (dhf)map2.get(n);
                if (dhf2 == null) continue;
                f = Math.max(f, dhf2.cce());
            }
            if (f <= 0.0f) continue;
            for (int n : nArray) {
                dhf2 = (dhf)map2.get(n);
                if (dhf2 != null) {
                    if (!(dhf2.cce() < f)) continue;
                    dhf2.aku(f);
                    continue;
                }
                dhf dhf3 = ebv.bxw(n);
                if (dhf3 == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "evenOutWeaponAbilityFamilies() : Could not create Skill [" + n + "] !");
                    continue;
                }
                dhf3.setGUID(this.MessageDelegator.kbu());
                dhf3.aku(f);
                this.ebu.axi().aab(dhf3);
            }
        }
    }

    private void aag(mbe mbe2) {
        this.ebu.eud(mbe2.cfwy);
        mbi mbi2 = mbe2.bpg();
        if (mbi2 == null || mbi2.xqc == null || mbi2.xqc.length == 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "getCharacterTraitsFromPSO() : Found not PSO Skills, so using default values on all skills!");
            return;
        }
        Map map2 = this.ebu.axm().axo();
        Map map3 = this.ebu.axi().had().itf();
        int[] nArray = mbi2.xqc;
        float[] fArray = mbi2.bjbo;
        if (nArray.length != fArray.length) {
            assert (false) : "SkillTypes.length [" + nArray.length + "] != SkillLevels.length [" + fArray.length + "]";
            return;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            int n2 = nArray[i];
            float f = fArray[i];
            if (n2 == 0) break;
            hashSet.add(n2);
            dhf dhf2 = (dhf)map3.get(n2);
            dhf dhf3 = (dhf)map2.get(n2);
            if (dhf2 != null) {
                if (dhf3 != null) {
                    dhf2.aku(Math.max(dhf3.cce(), f));
                    continue;
                }
                dhf2.aku(f);
                continue;
            }
            dhf dhf4 = ebv.bxw(n2);
            if (dhf4 != null) {
                dhf4.setGUID(this.MessageDelegator.kbu());
                if (dhf3 != null) {
                    dhf4.aku(Math.max(dhf3.cce(), f));
                } else {
                    dhf4.aku(f);
                }
                this.ebu.axi().aab(dhf4);
                continue;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "loadCharacterTraitsSkills() : Could not create Skill [" + nArray[i] + "] !");
        }
        this.aaa(mbe2.cfwy, map3, hashSet, map2);
        this.aby(map3);
        this.ebu.axm().aat(this.ebu.axi().had().itf());
    }

    private void aah(mbe mbe2) {
        if (SFDarkfallConfig.sah()) {
            return;
        }
        mcc mcc2 = mbe2.qse();
        if (mcc2 == null) {
            return;
        }
        int n = mcc2.aaa(null);
        ((cdx)this.ebu.axi().hag().fgb()).bce(n);
        this.ebt.aaa(mcc2, this.ebu.axi().hag().fgb());
    }

    public void aai(mbe mbe2) {
        block5: {
            block4: {
                assert (this.ebu != null);
                if (!SFDarkfallConfig.sah()) break block4;
                int[] nArray = (int[])SFGamelogicInfo.sdd().get(this.ebu.axi().has().bdu());
                if (nArray == null || nArray.length <= 0) break block5;
                for (int i = 0; i < nArray.length; ++i) {
                    this.aau(1, nArray[i]);
                }
                break block5;
            }
            mbf[] mbfArray = mbe2.qsc();
            if (mbfArray == null) {
                return;
            }
            for (mbf mbf2 : mbfArray) {
                int n = this.ResourceTree.arm(mbf2.bjbm);
                this.aau(1, n);
            }
        }
    }

    protected final void aau(int n, int n2) {
        assert (n2 > 0);
        foz foz2 = (foz)this.MessageDelegator.aap(9241, this.ebu.axi().has().getGUID(), this.ebu.axi().getGUID().getOSGUID());
        foz2.hig = SFFunctionConstants.nik;
        foz2.SourceObjectGUID = this.ebu.axi().getGUID();
        foz2.TargetObjectGUID = this.ebu.axi().getGUID();
        foz2.rjq = n;
        foz2.ResourceType = n2;
        foz2.Color = null;
        this.MessageDelegator.abd(foz2);
    }

    public mbe aaf(boolean bl, boolean bl2) {
        mbe mbe2 = new mbe();
        mbe2.dfe = this.ebu.getGUID().getObjectSpaceGUID();
        mbe2.bjay = false;
        if (this.ebu.axi() == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "saveCharacterTraitsInPSO() : PlayerObject is null!");
            return null;
        }
        mbe2.dfe = this.ebu.getGUID().getObjectSpaceGUID();
        mbe2.bjaz = System.currentTimeMillis();
        this.ebt.bqi(bl);
        this.aaa(mbe2, bl2);
        this.aal(mbe2);
        this.aak(mbe2);
        mbe2.aaa(new mbh[0]);
        this.aaj(mbe2);
        this.aab(mbe2, bl2);
        this.aam(mbe2);
        mbe2.bjbk = this.ebu.azn();
        mbe2.ckmh = this.ebu.ifp();
        mbe2.ckmi = this.ebu.vzo();
        mbe2.tzm = this.ebu.vzp();
        mbe2.cfwy = this.ebu.vux();
        this.ebt.bqi(false);
        return mbe2;
    }

    public void aaa(mbe mbe2, boolean bl) {
        mbe2.aah(this.ebt.aaa(this.ebu.axi().hag().fgb(), mbe2.dfe, bl));
    }

    private void aaj(mbe mbe2) {
        SFPaperdollConstants$LayerTypes[] sFPaperdollConstants$LayerTypesArray;
        ArrayList arrayList = ner.rzj();
        assert (this.ebu != null) : "PSO is null";
        cux cux2 = this.ebu.axi();
        assert (cux2 != null) : "PSO.getCharacterObject() is null.";
        cpx cpx2 = (cpx)this.ebu.axi().hcb();
        Map map2 = cpx2.gtu();
        if (map2 == null) {
            map2 = cpx2.gso();
        }
        for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes : sFPaperdollConstants$LayerTypesArray = SFPaperdollConstants.qol) {
            cpf cpf2 = (cpf)map2.get((Object)sFPaperdollConstants$LayerTypes);
            if (cpf2 == null) continue;
            mbf mbf2 = new mbf(cpf2.gqv());
            arrayList.add(mbf2);
        }
        mbe2.aab(arrayList.toArray(new mbf[arrayList.size()]));
    }

    public void aab(mbe mbe2, boolean bl) {
        mcc mcc2;
        cdb cdb2;
        ajr ajr2 = this.ebu.axi().has();
        if (!(ajr2 instanceof SFSessionObjectPlayer)) {
            assert (false) : "SessionObject is not SFSessionObjectPlayer. Actual classname = " + ajr2.getClass().getSimpleName();
            return;
        }
        cxj cxj2 = ((SFSessionObjectPlayer)ajr2).bet();
        if (cxj2 != null) {
            cdb2 = cxj2.hag().fgb();
            mcc2 = this.ebt.aaa(cxj2, mbe2.dfe, 56, bl);
            this.ebu.agp(((cec)cdb2).fqc());
            mbe2.bjbf = mcc2;
        }
        if ((cxj2 = ((SFSessionObjectPlayer)ajr2).beu()) != null) {
            cdb2 = cxj2.hag().fgb();
            mcc2 = this.ebt.aaa(cxj2, mbe2.dfe, 71, bl);
            this.ebu.agp(((cec)cdb2).fqc());
            mbe2.bjbg = mcc2;
        }
    }

    private void aaa(mbe mbe2, agi agi2) {
        mbe2.blm(agi2.aqc());
    }

    private void aak(mbe mbe2) {
        Map map2 = this.ebu.axi().hbg().itf();
        Collection collection = map2.values();
        Map map3 = this.ebu.axm().axo();
        int[] nArray = new int[collection.size()];
        float[] fArray = new float[collection.size()];
        int n = 0;
        for (dhf dhf2 : collection) {
            if (!(dhf2.getAdvancementRate() > 0.0f)) continue;
            nArray[n] = dhf2.aod();
            dhf dhf3 = (dhf)map3.get(dhf2.aod());
            if (dhf3 != null) {
                float f;
                fArray[n] = f = Math.max(dhf3.cce(), dhf2.cce());
                dhf3.aku(f);
            } else {
                fArray[n] = dhf2.cce();
                map3.put(dhf2.aod(), dhf2);
            }
            ++n;
        }
        mbi mbi2 = new mbi();
        mbi2.bjbo = fArray;
        mbi2.xqc = nArray;
        mbe2.aab(mbi2);
    }

    private void aal(mbe mbe2) {
        int[] nArray = SFAttributeTypes.cxb;
        ArrayList arrayList = ner.dwb(nArray.length);
        Map map2 = this.ebu.axi().gvx().anq();
        for (int n : nArray) {
            afm afm2 = (afm)map2.get(n);
            if (afm2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "saveCharacterTraitsAttributes() : Could not find AttributeType [" + n + "] for player = " + String.valueOf(mbe2));
                continue;
            }
            arrayList.add(afm2);
            if (!(afm2 instanceof agi) || afm2.getType() != 4096) continue;
            this.aaa(mbe2, (agi)afm2);
        }
        mbe2.aai(arrayList.toArray(new afm[0]));
    }

    private void aam(mbe mbe2) {
        List list = this.ebu.bbi();
        mbj[] mbjArray = new mbj[list.size()];
        int n = 0;
        for (arv arv2 : list) {
            mbjArray[n] = new mbj(arv2.getResourceType(), arv2.byd(), arv2.bye().ordinal(), arv2.byf());
            ++n;
        }
        mbe2.aab(mbjArray);
    }

    public mbe bdh() {
        mbe mbe2 = new mbe();
        mbe2.bjay = true;
        this.ebu.axm().aaq(mbe2);
        this.aam(mbe2);
        mbe2.bjaz = System.currentTimeMillis();
        return mbe2;
    }
}

