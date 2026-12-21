// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFRecipeEnchantment;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bww
extends bvy {
    private Map nmg = SFGamelogicInfo.scf();
    private Map hgq = SFEnchantmentConstants.chi();
    private fnq nmh = null;
    private azo[] nmi = null;
    private int[] nmj = null;
    private SFPhysicalObject nmk = null;
    private SFPhysicalObject nml = null;
    private dro nmm = null;
    private int nmn = 1;
    private int nmo = 0;
    private List nmp = null;
    private List nmq = null;
    private boolean nmr = false;
    private boolean nms = false;
    private boolean nmt = false;
    private int nmu = 0;
    private List nmv = null;
    private List nmw = null;

    public bww() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.ENCHANTING;
    }

    @Override
    public void aaa(int n, foo foo2) {
        try {
            int n2;
            this.nmh = null;
            this.nmp = null;
            this.nmq = null;
            this.nmr = false;
            this.nms = false;
            this.nmt = false;
            this.nmu = 0;
            this.nmv = null;
            this.nmw = null;
            if (foo2.kor() != 9228) {
                nhv.aav(5, "SFEnchantingFO", "doFunction() Invalid message provided: " + foo2.getClass().getName());
                this.fdb();
                return;
            }
            this.nmh = (fnq)foo2;
            this.nmi = this.nmh.nmi;
            if (this.nmh.ahuu) {
                if (this.fdy()) {
                    this.fdz();
                } else {
                    this.fdb();
                }
                return;
            }
            boolean bl = true;
            if (this.nmh.ili == null) {
                nhv.aav(5, "SFEnchantingFO", "doFunction() ItemGUID is null.");
                bl = false;
            } else if (this.nmh.nmi == null) {
                nhv.aav(5, "SFEnchantingFO", "doFunction() EnchantmentParams array is null.");
                bl = false;
            } else if (this.nmh.nmi[0].edw == 0 && !SFResourceConstants.bri(this.nmh.ahur)) {
                if (this.nmh.dqb == null) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() PlayerName is null.");
                    bl = false;
                } else if (this.nmh.pyg <= 0) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() PlayerResourceType is invalid.");
                    bl = false;
                } else if (this.nmh.odg == null) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() InventoryGUID is null.");
                    bl = false;
                } else if (this.nmh.ord == null) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() ItemLockID is null.");
                    bl = false;
                } else if (this.nmh.ahuq < 0.0f) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() TransmutingLevel is invalid.");
                    bl = false;
                }
            }
            if (!bl) {
                this.fdx();
                return;
            }
            azo[] azoArray = new azo[3];
            for (azo azoArray[this.nmi[n3].edw] : this.nmi) {
            }
            this.nmi = azoArray;
            this.nmk = (SFPhysicalObject)this.MessageDelegator.aad(this.nmh.ili);
            int n3 = this.nmh.ahur;
            int n4 = n2 = SFResourceConstants.bri(n3) || this.nmk != null && SFResourceConstants.bri(this.nmk.getResourceType()) ? 1 : 0;
            if (n2 != 0) {
                int n5 = SFResourceConstants.bri(n3) ? n3 : this.nmk.getResourceType();
                azl azl2 = (azl)this.hgq.get(n5);
                if (azl2 == null) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() Could not find target gem type for gem RT=" + n5);
                    this.fdx();
                    return;
                }
                int n6 = azl2.chg();
                if (this.nmi[0] != null) {
                    SFRecipeTransmutation sFRecipeTransmutation = (SFRecipeTransmutation)SFGamelogicInfo.sce().get(this.nmi[0].hgy);
                    if (sFRecipeTransmutation == null) {
                        nhv.aav(5, "SFEnchantingFO", "doFunction() Could not find recipe with EnchantmentRecipeType=" + this.nmi[0].hgy);
                        this.fdx();
                        return;
                    }
                    this.nmj = sFRecipeTransmutation.IngredientResourceTypes;
                }
                this.nmo = n6;
                this.nmn = this.nmh.gjm > 0 ? this.nmh.gjm : 1;
                this.nmp = new ArrayList();
                this.nmq = new ArrayList();
                this.aak(n6, this.nmh.TargetObjectGUID);
                return;
            }
            if (this.nmk == null) {
                nhv.aav(5, "SFEnchantingFO", "doFunction() Could not find object " + String.valueOf(this.nmh.ili));
                this.fdb();
                return;
            }
            int n7 = 0;
            if (this.nmi[n7] != null) {
                SFRecipeTransmutation sFRecipeTransmutation = (SFRecipeTransmutation)SFGamelogicInfo.sce().get(this.nmi[n7].hgy);
                if (sFRecipeTransmutation == null) {
                    nhv.aav(5, "SFEnchantingFO", "doFunction() Could not find recipe with EnchantmentRecipeType=" + this.nmi[n7].hgy);
                    this.fdb();
                    return;
                }
                this.nmj = sFRecipeTransmutation.IngredientResourceTypes;
                this.aak(sFRecipeTransmutation.TargetResourceType, this.nmh.ili);
            } else {
                this.aac(this.nmk, true);
                this.aqa(this.nmh.odg);
                this.fdb();
            }
        }
        catch (Throwable throwable) {
            this.aab("doFunction", throwable);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        try {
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
                    break;
                }
            }
        }
        catch (Throwable throwable) {
            this.aab("receiveMessage", throwable);
        }
    }

    private void aab(String string, Throwable throwable) {
        nhv.aav(5, "SFEnchantingFO", string + "() Aborting enchant on unexpected error: " + String.valueOf(throwable));
        if (!this.nmr) {
            this.fef();
            if (!this.nmt && this.nmh != null && this.fdy()) {
                this.fdz();
                return;
            }
        }
        this.fec();
        if (this.nmh != null && this.nmh.lbw()) {
            this.aaa(this.nmh, false);
        }
        this.fdb();
    }

    private void fdx() {
        if (!this.nmr) {
            this.fef();
        }
        if (!this.nmt && this.nmh != null && this.fdy()) {
            this.fdz();
            return;
        }
        this.fec();
        if (this.nmh != null && this.nmh.lbw()) {
            this.aaa(this.nmh, false);
        }
        this.fdb();
    }

    private boolean fdy() {
        return this.nmh.ahus != null && this.nmh.ahut != null && this.nmh.ahus.length > 0 && this.nmh.ahus.length == this.nmh.ahut.length;
    }

    private void fdz() {
        int n;
        this.nmt = true;
        this.nms = true;
        this.nmv = new ArrayList();
        this.nmw = new ArrayList();
        int[] nArray = this.nmh.ahus;
        int[] nArray2 = this.nmh.ahut;
        this.nmu = 0;
        int n2 = nArray.length;
        for (n = 0; n < n2; ++n) {
            if (nArray[n] <= 0 || nArray2[n] <= 0) continue;
            ++this.nmu;
        }
        if (this.nmu <= 0) {
            this.ajs(false);
            return;
        }
        n2 = nArray.length;
        for (n = 0; n < n2; ++n) {
            if (nArray[n] <= 0 || nArray2[n] <= 0) continue;
            this.aaa(-1, nArray[n], this.GUID, nArray2[n]);
        }
    }

    private void aae(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject != null) {
            this.MessageDelegator.aaa(sFPhysicalObject);
            cdi cdi2 = this.aag(sFPhysicalObject);
            if (cdi2 != null) {
                ceo ceo2 = new ceo();
                ceo2.orf = cdi2;
                this.nmv.add(ceo2);
                this.nmw.add(sFPhysicalObject);
            } else {
                nhv.aav(5, "SFEnchantingFO", "handleRefundResourceCreated() Could not create inventoryitem for refund resource '" + sFPhysicalObject.gwa() + "'");
            }
        } else {
            nhv.aav(5, "SFEnchantingFO", "handleRefundResourceCreated() Refund resource create returned null.");
        }
        --this.nmu;
        if (this.nmu <= 0) {
            this.fea();
        }
    }

    private void fea() {
        if (this.nmv.isEmpty()) {
            this.ajs(false);
            return;
        }
        this.nmm = new dro();
        this.nmm.yzr = this.MessageDelegator.kbu();
        this.nmm.afs = this.GUID;
        this.nmm.yzs = this.nmh.pyg;
        this.nmm.yzt = this.nmh.pyg;
        this.nmm.odg = this.nmh.odg;
        this.nmm.gpb = this.nmh.odg;
        this.nmm.yzv = this.nmv.toArray(new ceo[this.nmv.size()]);
        this.aaa(this.nmm);
    }

    private void ajs(boolean bl) {
        if (!bl) {
            nhv.aav(5, "SFEnchantingFO", "finishRefund() Refund add did not complete; dropping re-created resources.");
            this.feb();
        }
        if (this.nmh == null || !this.nmh.ahuu) {
            this.fec();
            if (this.nmh != null && this.nmh.lbw()) {
                this.aaa(this.nmh, false);
            }
        }
        this.fdb();
    }

    private void feb() {
        if (this.nmw == null) {
            return;
        }
        int n = this.nmw.size();
        for (int i = 0; i < n; ++i) {
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.nmw.get(i);
            if (sFPhysicalObject == null) continue;
            this.MessageDelegator.aoi(sFPhysicalObject.getGUID());
        }
        this.nmw.clear();
    }

    private void fec() {
        if (this.nmh == null || this.nmh.SourceObjectGUID == null) {
            return;
        }
        if (this.nmh.ahur > 0) {
            this.aae(this.nmh.SourceObjectGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED, SFResourceConstants.bru(this.nmh.ahur));
        } else {
            this.aae(this.nmh.SourceObjectGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED, null);
        }
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, aft aft2, boolean bl, float f) {
        Object object;
        assert (sFPhysicalObject != null);
        assert (aft2 != null);
        if (bl) assert (f > 0.0f);
        String string = this.aah(sFPhysicalObject);
        sFPhysicalObject.gvx().aab(aft2);
        if (bl) {
            object = (gtm)this.MessageDelegator.aap(3596, this.GUID, net.bpgk);
            ((gtm)object).dbz = net.bmt(this.nmh.SourceObjectGUID);
            ((gtm)object).mvz = this.nmh.mvz;
            ((gtm)object).gdu = this.nml != null ? this.nml.getResourceType() : this.nmk.getResourceType();
            ((gtm)object).ajvs = (aft)aft2.anj();
            ((gtm)object).ajvq = true;
            ((gtm)object).ajmz = string;
            ((gtm)object).ajvr = this.aah(sFPhysicalObject);
            ((gtm)object).hgz = f;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        if (aft2.getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration && !ResourceTree.adz(sFPhysicalObject.getResourceType(), SFResourceConstants.umi)) {
            object = (SFEnchantmentInfoItemAlteration)aft2.getEnchantmentInfo();
            azz azz2 = new azz();
            azz2.aiu(this.MessageDelegator.kbu());
            azz2.abc(-2.0);
            azz2.aou(2);
            azz2.aov(0);
            azz2.aow(0);
            azz2.aiv(this.nmh.SourceObjectGUID);
            azz2.aox(this.nmh.hjl);
            azz2.aoy(SFSkillConstants.wdp);
            azz2.aoz(bsb.mpv);
            azz2.apa(1);
            azz2.aot(((SFEnchantmentInfoItemAlteration)object).AttributeType);
            azz2.ack(aft2.aog());
            azz2.acl(0.0f);
            azz2.acm(aft2.aog());
            this.aaa(sFPhysicalObject.getGUID(), azz2);
            this.aac(sFPhysicalObject.getGUID(), aft2.getType(), azz2.cik());
        }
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

    private void aac(SFPhysicalObject sFPhysicalObject, boolean bl) {
        assert (sFPhysicalObject != null);
        assert (this.nmi != null);
        int n = this.nmi.length;
        for (int i = 1; i < n; ++i) {
            if (this.nmi[i] == null) continue;
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(this.nmi[i].hgy);
            if (sFRecipeEnchantment == null) {
                nhv.aav(5, "SFEnchantingFO", "createEnchantmentAttributes() Could not find recipe with EnchantmentRecipeType=" + this.nmi[i].hgy);
                return;
            }
            azm azm2 = (azm)this.nmg.get(sFRecipeEnchantment.EnchantmentType);
            if (azm2 == null) {
                nhv.aav(5, "SFEnchantingFO", "createEnchantmentAttributes() Could not find enchantmentinfo with Type=" + sFRecipeEnchantment.EnchantmentType);
                return;
            }
            aft aft2 = new aft();
            aft2.aeo(sFRecipeEnchantment.EnchantmentType);
            aft2.aai(this.nmi[i].cxh);
            aft2.aaa(sFRecipeEnchantment.IngredientResourceTypes);
            switch (i) {
                case 1: {
                    aft2.setType(1600);
                    break;
                }
                case 2: {
                    aft2.setType(1584);
                    break;
                }
                default: {
                    nhv.aav(5, "SFEnchantingFO", "createEnchantmentAttributes() Invalid index found: " + i);
                    assert (false);
                    return;
                }
            }
            this.aaa(sFPhysicalObject, aft2, bl, this.nmi[i].hgz);
        }
    }

    private aft aai(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        assert (this.nmi != null);
        aft aft2 = null;
        int n = this.nmi.length;
        for (int i = 1; i < n; ++i) {
            if (this.nmi[i] == null) continue;
            assert (i == 1 || i == 2);
            int n2 = SFEnchantmentConstants.aok(i);
            afm afm2 = sFPhysicalObject.gvx().acx(n2);
            if (afm2 != null) {
                nhv.aav(5, "SFEnchantingFO", "Magical Gem shouldn't have attribute " + SFAttributeTypes.adx(i));
                this.fdb();
                return null;
            }
            SFRecipeEnchantment sFRecipeEnchantment = (SFRecipeEnchantment)SFGamelogicInfo.scd().get(this.nmi[i].hgy);
            if (sFRecipeEnchantment == null) {
                nhv.aav(5, "SFEnchantingFO", "createEnchantmentAttributes() Could not find recipe with EnchantmentRecipeType=" + this.nmi[i].hgy);
                continue;
            }
            azm azm2 = (azm)this.nmg.get(sFRecipeEnchantment.EnchantmentType);
            if (azm2 == null) {
                nhv.aav(5, "SFEnchantingFO", "createEnchantmentAttributes() Could not find enchantmentinfo with Type=" + sFRecipeEnchantment.EnchantmentType);
                continue;
            }
            if (n2 == 1600) {
                if (azm2.PrefixName == null) {
                    n2 = 1584;
                } else if (azm2.PostfixName != null) {
                    n2 = 1584;
                }
            }
            if (azm2.PostfixName == null && n2 == 1584) {
                n2 = 1600;
            }
            aft aft3 = new aft();
            aft3.setType(n2);
            aft3.aeo(sFRecipeEnchantment.EnchantmentType);
            aft3.aai(this.nmi[i].cxh);
            aft3.aaa(sFRecipeEnchantment.IngredientResourceTypes);
            sFPhysicalObject.gvx().aab(aft3);
            aft2 = (aft)aft3.anj();
        }
        return aft2;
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

    private void aaa(gny gny2) {
        boolean bl;
        afm afm2;
        if (this.nms) {
            this.aae(gny2);
            return;
        }
        assert (this.nmh != null);
        assert (this.nmk != null);
        this.nml = gny2.ajmn;
        if (this.nml == null) {
            nhv.aav(5, "SFEnchantingFO", "handleResourceCreateResponse() Resource returned from resourcemanager is null.");
            this.fdx();
            return;
        }
        assert (this.nml.gdz() == null);
        assert (this.nml.gvw() != null);
        if (this.nml.gvv() != 1) {
            nhv.aav(5, "SFEnchantingFO", "handleResourceCreateResponse() Quantity of resource '" + this.nml.gwa() + "' is invalid.");
            assert (false);
            this.nml.bho(1);
        }
        String string = "";
        if (!SFResourceConstants.buv(this.nml.getResourceType())) {
            afm2 = (agi)this.nml.gvx().acx(1360);
            if (afm2 == null) {
                afm2 = new agi();
                afm2.setType(1360);
                this.nml.gvx().aab(afm2);
            }
            string = this.nmh.dqb;
            ((agi)afm2).ach(string);
        }
        if ((afm2 = this.nml.gvx().acz(12592)) == null) {
            afm2 = new afs();
            afm2.setType(12592);
            this.nml.gvx().aab(afm2);
        }
        ((afs)afm2).acc(true);
        boolean bl2 = bl = SFResourceConstants.bri(this.nmh.ahur) || this.nmk != null && SFResourceConstants.bri(this.nmk.getResourceType());
        if (bl && ResourceTree.adz(this.nml.getResourceType(), SFResourceConstants.umi)) {
            this.fed();
            return;
        }
        bwu bwu2 = new bwu();
        bwu2.aaa(this.nmk, this.nml, this.nmh.ahuq);
        bww.aaa(this.nmk, this.nml);
        bww.aab(this.nmk, this.nml);
        bww.aaa(this.nml, this.nmi[0].hgz);
        cdi cdi2 = this.aag(this.nml);
        if (cdi2 == null) {
            nhv.aav(5, "SFEnchantingFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + this.nml.gwa() + "'");
            this.fdx();
            return;
        }
        aft aft2 = new aft();
        aft2.setType(1616);
        aft2.aeo(0);
        aft2.aai(this.nmi[0].cxh);
        aft2.aaa(this.nmj);
        this.nml.gvx().aab(aft2);
        aft aft3 = (aft)aft2.anj();
        aft2 = (aft)this.nmk.gvx().acx(1600);
        if (aft2 != null) {
            if (this.nmi[1] != null) {
                nhv.aav(5, "SFEnchantingFO", "handleResourceCreateResponse() OldResource '" + this.nmk.gwa() + "' contains 'Prefix Enchantment' while INDEX_OF_PREFIX is not null.");
                this.fdx();
                return;
            }
            this.aaa(this.nml, (aft)aft2.anj(), false, 0.0f);
        }
        if ((aft2 = (aft)this.nmk.gvx().acx(1584)) != null) {
            if (this.nmi[2] != null) {
                nhv.aav(5, "SFEnchantingFO", "handleResourceCreateResponse() OldResource '" + this.nmk.gwa() + "' contains 'Postfix Enchantment' while INDEX_OF_POSTFIX is not null.");
                this.fdx();
                return;
            }
            this.aaa(this.nml, (aft)aft2.anj(), false, 0.0f);
        }
        this.aac(this.nml, true);
        gtm gtm2 = (gtm)this.MessageDelegator.aap(3596, this.GUID, net.bpgk);
        gtm2.dbz = net.bmt(this.nmh.SourceObjectGUID);
        gtm2.mvz = this.nmh.mvz;
        gtm2.ajvq = false;
        gtm2.ajmz = this.aah(this.nmk);
        gtm2.gdu = this.nmk.getResourceType();
        gtm2.ajvs = aft3;
        gtm2.hgz = this.nmi[0].hgz;
        gtm2.ajvr = this.aaj(this.nmk) ? this.aah(this.nml) : this.nml.gwa();
        this.MessageDelegator.abd(gtm2);
        this.MessageDelegator.aaa(this.nml);
        ceo ceo2 = new ceo();
        ceo2.orf = cdi2;
        this.nmm = new dro();
        this.nmm.yzr = this.MessageDelegator.kbu();
        this.nmm.afs = this.GUID;
        this.nmm.yzs = this.nmh.pyg;
        this.nmm.yzt = this.nmh.pyg;
        this.nmm.odg = this.nmh.odg;
        this.nmm.gpb = this.nmh.odg;
        this.nmm.yzv = new ceo[]{ceo2};
        this.aaa(this.nmh.odg, this.nmh.ili, this.nmh.ord);
    }

    static void aaa(SFPhysicalObject sFPhysicalObject, SFPhysicalObject sFPhysicalObject2) {
        if (!SFGamelogicInfo.sby().adz(sFPhysicalObject.getResourceType(), SFResourceConstants.ugn)) {
            return;
        }
        afx afx2 = sFPhysicalObject.gvx().adi(12608);
        if (afx2 == null) {
            return;
        }
        int n = afx2.aop();
        if (n < SFResourceConstants.vij || n > SFResourceConstants.viq) {
            return;
        }
        afm[] afmArray = sFPhysicalObject2.gvx().anq().values().toArray(new afm[0]);
        afm[] afmArray2 = dec.aaa(afmArray, n, false);
        for (int i = 0; i < afmArray2.length; ++i) {
            if (afmArray2[i] == null || afmArray2[i].getType() != 12608 || sFPhysicalObject2.gvx().acw(12608)) continue;
            sFPhysicalObject2.gvx().aab(afmArray2[i]);
        }
    }

    static void aab(SFPhysicalObject sFPhysicalObject, SFPhysicalObject sFPhysicalObject2) {
        dex dex2 = (dex)SFGamelogicInfo.scr().get(sFPhysicalObject.gwa());
        if (dex2 == null) {
            return;
        }
        afx afx2 = sFPhysicalObject.gvx().adi(12608);
        int n = afx2 != null ? afx2.aop() : 0;
        float f = SFEnchantmentConstants.aaj(sFPhysicalObject.getResourceType(), n, dex2.vkr);
        afx afx3 = new afx();
        afx3.setType(12624);
        afx3.aet(Math.round(f));
        sFPhysicalObject2.gvx().aab(afx3);
        afx afx4 = new afx();
        afx4.setType(12656);
        afx4.aet(sFPhysicalObject.getResourceType());
        sFPhysicalObject2.gvx().aab(afx4);
    }

    static void aaa(SFPhysicalObject sFPhysicalObject, float f) {
        afx afx2 = new afx();
        afx2.setType(12640);
        afx2.aet(Math.round(f / 5.0f));
        sFPhysicalObject.gvx().aab(afx2);
    }

    private void fed() {
        Object object;
        Object object2;
        Object object3;
        aft aft2 = null;
        if (this.nmi[0] != null) {
            object3 = (SFRecipeTransmutation)SFGamelogicInfo.sce().get(this.nmi[0].hgy);
            if (object3 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleMagicalGemCreated() Transmut Recipe is null");
                this.fdx();
                return;
            }
            if (this.nml.gvx().acx(1616) != null) {
                nhv.aav(5, this.getClass().getSimpleName(), "Magical shouldn't have a transmut attribute already!");
                this.fdx();
                return;
            }
            object2 = new aft();
            ((afm)object2).setType(1616);
            ((aft)object2).aeo(0);
            ((aft)object2).aai(this.nmi[0].cxh);
            ((aft)object2).aaa(this.nmj);
            this.nml.gvx().aab((afm)object2);
            aft2 = (aft)((aft)object2).anj();
            afx afx2 = this.nml.gvx().adi(11056);
            if (afx2 == null || afx2.aop() != 0) {
                nhv.aav(5, this.getClass().getSimpleName(), "Magical Gem doesn't have target group type attribute or it has an invalid value!");
                this.fdx();
                return;
            }
            if (!((SFRecipeTransmutation)object3).isGemRecipe()) {
                afx2.aet(((SFRecipeTransmutation)object3).TargetResourceType);
            }
        }
        object3 = this.aai(this.nml);
        object2 = this.aag(this.nml);
        if (object2 == null) {
            nhv.aav(5, "SFEnchantingFO", "handleResourceCreateResponse() Could not create inventoryitem for resource '" + this.nml.gwa() + "'");
            this.fdx();
            return;
        }
        float f = this.feg();
        if (f != 0.0f) {
            afu afu2 = this.nml.gvx().adb(11040);
            if (afu2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "Magical Gem doesn't have enchantment quality attribute!");
                this.fdx();
                return;
            }
            afu2.aak(f);
        }
        int n = 0;
        dej dej2 = null;
        for (int i = 0; i < this.nmi.length; ++i) {
            object = this.nmi[i];
            if (object == null) continue;
            switch (i) {
                case 1: 
                case 2: {
                    dej2 = (dej)SFGamelogicInfo.scd().get(((azo)object).hgy);
                    break;
                }
                case 0: {
                    dej2 = (dej)SFGamelogicInfo.sce().get(((azo)object).hgy);
                }
            }
            ++n;
        }
        if (n != 1 || dej2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "There is more that one recipe type, aborting!");
            this.fdx();
            return;
        }
        agi agi2 = this.nml.gvx().adl(11072);
        if (agi2 == null || !agi2.aqc().equals("")) {
            nhv.aav(5, this.getClass().getSimpleName(), "Magical Gem doesn't have target resource group name attribute or it has an invalid value!");
            this.fdx();
            return;
        }
        agi2.ach(dej2.ResourceGroupName);
        object = (gtm)this.MessageDelegator.aap(3596, this.GUID, net.bpgk);
        ((gtm)object).dbz = net.bmt(this.nmh.SourceObjectGUID);
        ((gtm)object).mvz = this.nmh.mvz;
        ((gtm)object).ajvq = object3 != null;
        ((gtm)object).ajmz = this.nmk != null ? this.nmk.gwo() : SFResourceConstants.brt(this.nmh.ahur);
        ((gtm)object).ajvr = this.aah(this.nml);
        ((gtm)object).gdu = this.nml.getResourceType();
        ((gtm)object).ajvs = object3 == null ? aft2 : object3;
        ((gtm)object).hgz = f * 5.0f * 3.0f;
        this.MessageDelegator.abd((SFMessageBase)object);
        this.MessageDelegator.aaa(this.nml);
        ceo ceo2 = new ceo();
        ceo2.orf = object2;
        this.nmp.add(ceo2);
        this.nmq.add(this.nml);
        --this.nmn;
        if (this.nmn > 0) {
            this.nml = null;
            this.aak(this.nmo, this.nmh.TargetObjectGUID);
            return;
        }
        this.fee();
    }

    private void fee() {
        this.nmm = new dro();
        this.nmm.yzr = this.MessageDelegator.kbu();
        this.nmm.afs = this.GUID;
        this.nmm.yzs = this.nmh.pyg;
        this.nmm.yzt = this.nmh.pyg;
        this.nmm.odg = this.nmh.odg;
        this.nmm.gpb = this.nmh.odg;
        this.nmm.yzv = this.nmp.toArray(new ceo[this.nmp.size()]);
        this.nmr = true;
        this.aaa(this.nmm);
    }

    private void fef() {
        if (this.nmq == null) {
            return;
        }
        int n = this.nmq.size();
        for (int i = 0; i < n; ++i) {
            SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.nmq.get(i);
            if (sFPhysicalObject == null) continue;
            this.MessageDelegator.aoi(sFPhysicalObject.getGUID());
        }
        this.nmq.clear();
    }

    private float feg() {
        if (this.nmi.length <= 0) {
            return 0.0f;
        }
        float f = 0.0f;
        int n = 0;
        for (int i = 0; i < this.nmi.length; ++i) {
            azo azo2 = this.nmi[i];
            if (azo2 == null) continue;
            float f2 = azo2.hgz;
            f2 /= 5.0f;
            f = (f + (f2 /= 3.0f)) / (float)(++n);
        }
        return f;
    }

    private void aaa(hdk hdk2) {
        if (this.nms) {
            if (hdk2.yzi != null && hdk2.yzi.yzr != null) {
                this.MessageDelegator.bel(hdk2.yzi.yzr);
            }
            this.ajs(hdk2.aigr);
            return;
        }
        if (hdk2.yzi == null) {
            nhv.aav(5, "SFEnchantingFO", "handleTransactionResponse() Info is null.");
            this.fec();
            if (this.nmh != null && this.nmh.lbw()) {
                this.aaa(this.nmh, false);
            }
            this.fdb();
            return;
        }
        if (hdk2.yzi.yzr != null) {
            this.MessageDelegator.bel(hdk2.yzi.yzr);
        }
        if (!hdk2.aigr) {
            boolean bl;
            this.fef();
            boolean bl2 = bl = this.nmp == null || this.nmp.size() <= 1;
            if (!this.nmt && bl && this.fdy()) {
                nhv.aav(5, "SFEnchantingFO", "handleTransactionResponse() Gem delivery add failed for source RT=" + (this.nmh != null ? this.nmh.ahur : 0) + "; refunding consumed materials.");
                this.fdz();
                return;
            }
            nhv.aav(5, "SFEnchantingFO", "handleTransactionResponse() Gem delivery add failed (bulk, gems=" + (this.nmp != null ? this.nmp.size() : 0) + "); notifying without refund to avoid duping any partially-added gems.");
            this.fec();
        } else if (this.nmh.ahuv) {
            this.feh();
        }
        if (this.nmh.lbw()) {
            this.aaa(this.nmh, hdk2.aigr);
        }
        this.fdb();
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

    private void aqa(SFGUID sFGUID) {
        assert (sFGUID != null);
        fve fve2 = (fve)this.MessageDelegator.aap(7987, this.GUID, sFGUID);
        fve2.goc = 2;
        this.MessageDelegator.abd(fve2);
    }

    private void aaa(SFGUID sFGUID, aft aft2) {
        assert (sFGUID != null);
        assert (aft2 != null);
        enz enz2 = (enz)this.MessageDelegator.aap(10754, this.GUID, sFGUID);
        enz2.gqd = aft2;
        this.MessageDelegator.abd(enz2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, ngg ngg2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (ngg2 != null);
        fws fws2 = (fws)this.MessageDelegator.aap(7940, this.GUID, sFGUID);
        fws2.ili = sFGUID2;
        fws2.ord = ngg2;
        fws2.aikh = true;
        fws2.aikj = false;
        fws2.aiki = false;
        this.MessageDelegator.abd(fws2);
    }

    private void feh() {
        if (this.nmh.odg == null || this.nmh.ili == null) {
            nhv.aav(5, "SFEnchantingFO", "sendDeferredSourceDecrease() Missing inventory/item; cannot decrement source gem.");
            return;
        }
        fvy fvy2 = (fvy)this.MessageDelegator.aap(7953, this.GUID, this.nmh.odg);
        fvy2.ili = this.nmh.ili;
        fvy2.aiic = 1;
        fvy2.aiid = false;
        this.MessageDelegator.abd(fvy2);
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
}

