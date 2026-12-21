// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bwy
extends bvy {
    private fom nnb;
    private dro nmm = null;
    private aft nnc = null;
    private SFPhysicalObject nnd;
    private SFPhysicalObject nne = null;
    private float nnf;

    public bwy() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SLOT_GEM;
    }

    @Override
    public void aaa(int n, foo foo2) {
        if (foo2.kor() != 9256) {
            nhv.aav(5, "SFSlotGemFO", "doFunction() Invalid message provided " + String.valueOf(foo2.getClass()));
            this.fdb();
            return;
        }
        this.nnb = (fom)foo2;
        this.nnd = (SFPhysicalObject)this.MessageDelegator.aad(this.nnb.TargetObjectGUID);
        if (this.nnd == null) {
            nhv.aav(5, "SFSlotGemFO", "doFunction() could not find object " + String.valueOf(this.nnb.ahwk));
            this.fdb();
            return;
        }
        this.nnc = this.nnb.ahwm;
        if (this.nnc.getType() == 1616) {
            dex dex2 = (dex)SFGamelogicInfo.scr().get(this.nnd.gwa());
            if (dex2 == null) {
                nhv.aav(5, "SFSlotGemFO", "doFunction() Could not find weaponpropertyinfo for " + this.nnd.gwa());
                this.fdb();
                return;
            }
            this.nnf = this.nnb.nnf;
            this.aho(this.nnb.ahwn);
        } else {
            this.fei();
            this.fdb();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 11266: {
                this.aaa((hdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gny gny2) {
        Object object;
        afm afm2;
        this.nne = gny2.ajmn;
        if (this.nne == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleResourceCreateResponse() Resource created is null.");
            this.fdb();
            return;
        }
        if (this.nne.gvv() != 1) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleResourceCreateResponse() Quantity of resource " + this.nne.gwa() + " is invalid.");
            this.nne.bho(1);
        }
        if (!SFResourceConstants.buv(this.nne.getResourceType())) {
            afm2 = this.nne.gvx().adl(1360);
            if (afm2 == null) {
                afm2 = new agi();
                afm2.setType(1360);
                this.nne.gvx().aab(afm2);
            }
            ((agi)afm2).ach(this.nnb.ahwj);
        }
        if ((afm2 = this.nne.gvx().acz(12592)) == null) {
            afm2 = new afs();
            afm2.setType(12592);
            this.nne.gvx().aab(afm2);
        }
        ((afs)afm2).acc(true);
        bwu bwu2 = new bwu();
        bwu2.aaa(this.nnd, this.nne, this.nnb.nnf);
        bww.aaa(this.nnd, this.nne);
        bww.aab(this.nnd, this.nne);
        bww.aaa(this.nne, this.nnb.ahwo);
        aft aft2 = (aft)this.nnc.anj();
        this.nne.gvx().aab(aft2);
        int[] nArray = new int[]{1600, 1584, 1468, 1451};
        for (int i = 0; i < nArray.length; ++i) {
            object = this.nnd.gvx().acx(nArray[i]);
            if (object == null) continue;
            this.aaa(this.nne, (aft)((afm)object).anj());
        }
        cdi cdi2 = this.aag(this.nne);
        if (cdi2 == null) {
            nhv.aav(5, "SFSlotGemFO", "handleResourceCreateResponse() could not create inventoryItem for resource " + this.nne.gwa());
            this.fdb();
            return;
        }
        object = (gtm)this.MessageDelegator.aap(3596, this.GUID, net.bpgk);
        ((gtm)object).dbz = net.bmt(this.nnb.SourceObjectGUID);
        ((gtm)object).mvz = this.nnb.afsi;
        ((gtm)object).ajvq = false;
        ((gtm)object).ajmz = this.aah(this.nnd);
        ((gtm)object).gdu = this.nnd.getResourceType();
        ((gtm)object).ajvs = (aft)this.nnc.anj();
        ((gtm)object).hgz = this.nnb.ahwo;
        ((gtm)object).ajvr = this.aaj(this.nnd) ? this.aah(this.nne) : this.nne.gwa();
        this.MessageDelegator.abd((SFMessageBase)object);
        this.MessageDelegator.aaa(this.nne);
        ceo ceo2 = new ceo();
        ceo2.orf = cdi2;
        ceo2.ork = SFEnchantmentConstants$EnchantmentSlotTypes.ITEM.ordinal();
        this.nmm = new dro();
        this.nmm.yzr = this.MessageDelegator.kbu();
        this.nmm.afs = this.GUID;
        this.nmm.yzs = this.nnb.ahwe;
        this.nmm.yzt = this.nnb.ahwe;
        this.nmm.odg = this.nnb.ahwg;
        this.nmm.gpb = this.nnb.ewp;
        this.nmm.yzv = new ceo[]{ceo2};
        this.aaa(this.nnb.ahwg, this.nnb.ahwk, this.nnb.ahwl);
    }

    private boolean aaj(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject == null) {
            return false;
        }
        aft aft2 = (aft)sFPhysicalObject.gvx().acx(1600);
        if (aft2 != null) {
            return true;
        }
        aft2 = (aft)sFPhysicalObject.gvx().acx(1584);
        return aft2 != null;
    }

    private String aah(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        Object object = SFResourceConstants.brt(sFPhysicalObject.getResourceType());
        aft aft2 = (aft)sFPhysicalObject.gvx().acx(1600);
        if (aft2 != null && aft2.getEnchantmentInfo() != null) {
            object = aft2.getEnchantmentInfo().PrefixName + " " + (String)object;
        }
        if ((aft2 = (aft)sFPhysicalObject.gvx().acx(1584)) != null && aft2.getEnchantmentInfo() != null) {
            object = (String)object + " " + aft2.getEnchantmentInfo().PostfixName;
        }
        return object;
    }

    private void aaa(fwl fwl2) {
        if (fwl2.rjq == 2) {
            if (fwl2.agf) {
                // empty if block
            }
            this.aaa(this.nmm);
        } else {
            nhv.aav(5, "SFEnchantingFO", "handleInventoryOperationReceiptMessage() Receipt for unhandled operation received: " + fwl2.rjq);
        }
    }

    private void aaa(hdk hdk2) {
        if (hdk2.yzi == null) {
            nhv.aav(5, "SFEnchantingFO", "handleTransactionResponse() Info is null.");
            return;
        }
        if (this.nnb.lbw()) {
            this.aaa(this.nnb, true);
        }
        if (hdk2.yzi.yzr != null) {
            this.MessageDelegator.bel(hdk2.yzi.yzr);
        }
        this.fdb();
    }

    private void fei() {
        if (this.nne == null) {
            this.aaa(this.nnd, (aft)this.nnc.anj());
        }
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, aft aft2) {
        assert (sFPhysicalObject != null);
        assert (aft2 != null);
        sFPhysicalObject.gvx().aab(aft2);
        if (aft2.getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
            SFEnchantmentInfoItemAlteration sFEnchantmentInfoItemAlteration = (SFEnchantmentInfoItemAlteration)aft2.getEnchantmentInfo();
            azz azz2 = new azz();
            azz2.aiu(this.MessageDelegator.kbu());
            azz2.abc(-2.0);
            azz2.aou(2);
            azz2.aov(0);
            azz2.aow(0);
            azz2.aiv(this.nnb.SourceObjectGUID);
            azz2.aox(this.nnb.hjl);
            azz2.aoy(SFSkillConstants.wdp);
            azz2.aoz(bsb.mpv);
            azz2.apa(1);
            azz2.aot(sFEnchantmentInfoItemAlteration.AttributeType);
            azz2.ack(aft2.aog());
            azz2.acl(0.0f);
            azz2.acm(aft2.aog());
            this.aaa(sFPhysicalObject.getGUID(), true, new baa[]{azz2});
            this.aac(sFPhysicalObject.getGUID(), aft2.getType(), azz2.cik());
        }
    }

    private void aac(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (sFGUID2 != null);
        eoe eoe2 = (eoe)this.MessageDelegator.aap(10758, this.GUID, sFGUID);
        eoe2.AttributeType = n;
        eoe2.cxi = sFGUID2;
        this.MessageDelegator.abd(eoe2);
    }

    private void aho(int n) {
        gnx gnx2 = (gnx)this.MessageDelegator.aap(6145, this.GUID, net.bpch);
        gnx2.nhn = -1;
        gnx2.ResourceType = n;
        gnx2.aino = 1;
        gnx2.dpj = this.GUID.getOSGUID();
        gnx2.gjm = 1;
        this.MessageDelegator.abd(gnx2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, ngg ngg2) {
        fws fws2 = (fws)this.MessageDelegator.aap(7940, this.GUID, sFGUID);
        fws2.ili = sFGUID2;
        fws2.ord = ngg2;
        fws2.aikh = true;
        fws2.aikj = false;
        fws2.aiki = false;
        this.MessageDelegator.abd(fws2);
    }
}

