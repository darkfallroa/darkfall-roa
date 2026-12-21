// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class afq
extends afo {
    private static final Random cba = new Random();
    private final double cbb = 0.3;
    private agc cbc = new agc(this);
    private double cbd = 0.0;

    private boolean aai(azz azz2) {
        if (!(this.cau instanceof cux) || azz2.cif() != 352 || azz2.cii() <= 0.0f) {
            return false;
        }
        aiq aiq2 = ((cux)this.cau).bes();
        return aiq2 != null && aiq2.vin() != null && aiq2.vin().aao(azz2);
    }

    private void aaa(afu afu2, azz azz2, float f) {
        aiq aiq2;
        if (this.cau instanceof cux && (aiq2 = ((cux)this.cau).bes()) != null) {
            if (aiq2.vyk().aal(azz2)) {
                return;
            }
            aiq2.vyk().aam(azz2);
            if (azz2.cif() == 352) {
                f = aiq2.vyk().aaa(azz2, afu2.aom(), f);
                if (aiq2.vin() != null) {
                    f = aiq2.vin().aab(azz2, afu2.aom(), f);
                }
                if (aiq2.vin() != null) {
                    f = aiq2.vin().aab(azz2, f);
                }
            }
        }
        afu2.aaj(f);
    }

    public final void aaj(azz azz2) {
        if (azz2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "applyInstantModifier() Modifier is null.");
            return;
        }
        afu afu2 = this.adb(azz2.cif());
        if (afu2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "applyInstantModifier() Attribute '" + azz2.getAttributeName() + "' was not found in object " + String.valueOf(this.cau.getGUID()));
            return;
        }
        this.aaa(afu2, azz2, azz2.cih());
    }

    public afq(SFPhysicalObject sFPhysicalObject) {
        super(sFPhysicalObject);
    }

    public final agc ans() {
        return this.cbc;
    }

    public final void aaa(int n, SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeAdded() AttributeType is invalid.");
            return;
        }
        if (sFAttributeTypes$AttributeBlockingTypes == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeAdded() AttributeBlockingType is null.");
            return;
        }
        aga aga2 = (aga)this.adb(n);
        if (aga2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeAdded() Could not find attribute '" + SFAttributeTypes.adx(n) + "'");
            return;
        }
        aga2.aaa(sFAttributeTypes$AttributeBlockingTypes);
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime <= this.cbd) {
            return;
        }
        this.cbd = sFGameTime.TotalTime + 0.3 + cba.nextDouble() * 0.1;
        this.cbc.doTick(sFGameTime);
    }

    public final void ant() {
        assert (this.cau != null);
        if (this.car.isEmpty()) {
            return;
        }
        for (Object object : this.car.values()) {
            afr afr2 = SFAttributeTypes.aen(((afm)object).getType());
            if (afr2 == null || afr2.cbh != 2 || !afr2.cbi || !SFAttributeTypes.adq(((afm)object).getType())) continue;
            if (!(object instanceof afy)) {
                nhv.aav(5, "SFAttributeManagerServer", "initialize: Attribute " + ((afm)object).anm() + " is not a SFLimitedFloatAttribute but a " + object.getClass().getSimpleName());
                continue;
            }
            afy afy2 = (afy)object;
            int n = SFAttributeTypes.aan(((afm)object).getType(), 2);
            afu afu2 = this.adb(n);
            afy2.aab(afu2);
            n = SFAttributeTypes.aan(((afm)object).getType(), 1);
            afu2 = this.adb(n);
            afy2.aac(afu2);
            afy2 = (afy)afy2.aor();
            n = SFAttributeTypes.aan(((afm)object).getType(), 4);
            afu2 = this.adb(n);
            afy2.aab(afu2);
        }
        if (SFGamelogicInfo.sby().adz(this.cau.getResourceType(), SFResourceConstants.uky) && !SFGamelogicInfo.sby().adz(this.cau.getResourceType(), SFResourceConstants.umi)) {
            Object object;
            Object object2 = (aft)this.acx(1600);
            if (object2 != null && ((aft)object2).getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
                object = (SFEnchantmentInfoItemAlteration)((aft)object2).getEnchantmentInfo();
                this.aaa((aft)object2, (SFEnchantmentInfoItemAlteration)object);
            }
            if ((object2 = (aft)this.acx(1584)) != null && ((aft)object2).getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
                object = (SFEnchantmentInfoItemAlteration)((aft)object2).getEnchantmentInfo();
                this.aaa((aft)object2, (SFEnchantmentInfoItemAlteration)object);
            }
        }
    }

    @Override
    public final boolean ano() {
        return true;
    }

    @Override
    protected final void aac(afm afm2) {
        if (this.isInitialized()) {
            super.aac(afm2);
            if (SFAttributeTypes.aeg(afm2.getType())) {
                this.aab(1, afm2.ank());
            }
        }
    }

    @Override
    protected final void aad(afm afm2) {
        if (this.isInitialized()) {
            super.aad(afm2);
            if (SFAttributeTypes.aeg(afm2.getType())) {
                this.aab(3, afm2.ank());
            }
        }
    }

    @Override
    protected final void aae(afm afm2) {
        assert (afm2.ane() != 2);
        if (SFAttributeTypes.aeg(afm2.getType())) {
            this.aaf(afm2);
        }
        if (this.isInitialized()) {
            this.aaa(2, afm2);
        }
    }

    @Override
    protected final void aaa(afs afs2, boolean bl) {
        assert (afs2.ane() == 0);
        if (SFAttributeTypes.aeg(afs2.getType())) {
            this.aaf(afs2);
        }
        if (this.isInitialized()) {
            this.aaa(2, afs2);
            this.cau.aab(afs2, bl);
        }
    }

    protected final void aaa(afu afu2) {
        if (this.isInitialized()) {
            this.aaa(2, afu2);
            this.cau.aaa(afu2);
        }
    }

    protected final void aaa(afy afy2) {
        if (this.isInitialized()) {
            this.aaa(2, afy2.ank());
            if (afy2.getType() == 352) {
                afy2.acd(false);
            }
            this.cau.aaf(afy2);
        }
    }

    @Override
    protected final void aaa(afu afu2, float f) {
        assert (afu2.ane() == 2);
        if (SFAttributeTypes.aeg(afu2.getType())) {
            this.aaf(afu2);
        }
        float f2 = afu2.aom();
        if (SFAttributeTypes.adr(afu2.getType())) {
            int n = SFAttributeTypes.aan(afu2.getType(), 0);
            aga aga2 = (aga)this.acx(n);
            if (aga2 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "handleFloatAttributeUpdated() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
                assert (false);
            } else if (aga2.aon() > f2) {
                aga2.aak(f2);
            }
        } else if (SFAttributeTypes.ads(afu2.getType())) {
            int n = SFAttributeTypes.aan(afu2.getType(), 0);
            aga aga3 = (aga)this.acx(n);
            if (aga3 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "handleFloatAttributeUpdated() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
                assert (false);
            } else if (aga3.aon() < f2) {
                aga3.aak(f2);
            }
        }
        if (this.isInitialized()) {
            this.aaa(2, afu2);
            this.cau.aad(afu2, f);
        }
    }

    @Override
    protected final void aaa(afx afx2, int n) {
        aiq aiq2;
        assert (afx2.ane() == 3);
        if (SFAttributeTypes.aeg(afx2.getType())) {
            this.aaf(afx2);
        }
        if (afx2.getType() == 11104 && this.cau instanceof cux && (aiq2 = ((cux)this.cau).bes()) != null) {
            aiq2.aab(SFDarkfallConstants$PvpFlag.getFlag(afx2.aop()));
            ait ait2 = aiq2.bbh();
            if (ait2 != null) {
                ait2.ahb(afx2.aop());
            }
        }
        if (this.isInitialized()) {
            this.aaa(2, afx2);
        }
    }

    private void aaf(afm afm2) {
        assert (afm2 != null);
        if (!this.cau.isInitialized()) {
            return;
        }
        this.aab(2, afm2.ank());
    }

    private void aaa(aft aft2, SFEnchantmentInfoItemAlteration sFEnchantmentInfoItemAlteration) {
        assert (this.cau.isInitialized());
        assert (aft2 != null);
        assert (sFEnchantmentInfoItemAlteration != null);
        azz azz2 = new azz();
        azz2.aiu(this.cau.getMessageDelegator().kbu());
        azz2.abc(-2.0);
        azz2.aou(2);
        azz2.aov(0);
        azz2.aow(0);
        azz2.aiv(this.cau.getGUID());
        azz2.aox(this.cau.getResourceType());
        azz2.aoy(SFSkillConstants.wdp);
        azz2.aoz(bsb.mpv);
        azz2.apa(1);
        azz2.aot(sFEnchantmentInfoItemAlteration.AttributeType);
        azz2.ack(aft2.aog());
        azz2.acl(0.0f);
        azz2.acm(aft2.aog());
        this.aab(azz2);
        aft2.abj(azz2.cik());
    }

    private void aad(int n, float f) {
        assert (n > 0);
        assert (f != 0.0f);
        afr afr2 = SFAttributeTypes.aen(n);
        if (afr2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "createFloatAttribute() AttributeTypeInfo not found for attribute " + n);
            assert (false);
            return;
        }
        assert (afr2.cbh == 2);
        assert (afr2.cbi);
        aga aga2 = new aga();
        aga2.setType(n);
        aga2.aak(f);
        aga aga3 = new aga();
        aga3.setType(SFAttributeTypes.aan(n, 2));
        afu afu2 = new afu();
        afu2.setType(SFAttributeTypes.aan(n, 4));
        afu afu3 = new afu();
        afu3.setType(SFAttributeTypes.aan(n, 1));
        if (f > 0.0f) {
            aga3.aak(f);
            afu2.aak(f);
            afu3.aak(0.0f);
        } else {
            aga3.aak(0.0f);
            afu2.aak(0.0f);
            afu3.aak(f);
        }
        aga2.aab(aga3);
        aga2.aac(afu3);
        aga3.aab(afu2);
        this.aab(aga2);
        this.aab(aga3);
        this.aab(afu2);
        this.aab(afu3);
    }

    private void aag(afm afm2) {
        assert (this.cau != null);
        if (afm2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "updateAttribute() Attribute is null.");
            return;
        }
        afm afm3 = this.acx(afm2.getType());
        if (afm3 == null) {
            if (afm2.getType() == 12544) {
                this.aab(afm2);
                afm3 = this.acx(afm2.getType());
            }
            if (afm2.getType() == 12688) {
                this.aab(afm2);
                afm3 = this.acx(afm2.getType());
            }
            if (afm2.getType() == 10368) {
                this.aab(afm2);
                afm3 = this.acx(afm2.getType());
            }
        }
        if (afm3 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "updateAttribute() Attribute '" + afm2.anh() + "' was not found in object " + String.valueOf(this.cau.getGUID()));
            return;
        }
        switch (afm2.ane()) {
            case 0: {
                afm3.aae(afm2.anl());
                break;
            }
            case 2: {
                afm3.aae(afm2.anl());
                break;
            }
            case 1: {
                nhv.aav(5, "SFAttributeManagerServer", "updateAttribute() Enchantment attribute '" + afm2.anh() + "' can't be updated.");
                assert (false);
                break;
            }
            default: {
                afm3.aae(afm2.anl());
            }
        }
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5377: {
                this.aaa((gbd)sFMessageBase);
                break;
            }
            case 5378: {
                this.aaa((gbg)sFMessageBase);
                break;
            }
            case 5379: {
                this.aaa((gbh)sFMessageBase);
                break;
            }
            case 5380: {
                this.aaa((gbi)sFMessageBase);
                break;
            }
            case 10753: {
                this.aaa((eny)sFMessageBase);
                break;
            }
            case 10754: {
                this.aaa((enz)sFMessageBase);
                break;
            }
            case 10755: {
                this.aaa((eoc)sFMessageBase);
                break;
            }
            case 10756: {
                this.aaa((eod)sFMessageBase);
                break;
            }
            case 10757: {
                this.aaa((eof)sFMessageBase);
                break;
            }
            case 10758: {
                this.aaa((eoe)sFMessageBase);
                break;
            }
            case 23560: {
                this.aaa((fjf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fjf fjf2) {
        int n = this.cat == null ? 0 : this.cat.size();
        nhv.aav(0, "SFAttributeManagerServer", "[MIL-SERVER] handleModifierInfoListRequest ownerGUID=" + String.valueOf(this.cau.getGUID()) + " fromGUID=" + String.valueOf(fjf2.aej()) + " serverSize=" + n);
        fjg fjg2 = (fjg)this.cau.getMessageDelegator().aap(23561, this.cau.getGUID(), fjf2.aej());
        fjg2.ahna = this.cat == null || this.cat.isEmpty() ? new bab[0] : this.cat.toArray(new bab[this.cat.size()]);
        nhv.aav(0, "SFAttributeManagerServer", "[MIL-SERVER] sending response with " + fjg2.ahna.length + " entries to " + String.valueOf(fjf2.aej()));
        this.cau.getMessageDelegator().abc(fjg2);
    }

    private void aaa(eny eny2) {
        if (eny2.AttributeType <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeAddFloatAttributeMessage() AttributeType is invalid.");
            return;
        }
        if (this.acw(eny2.AttributeType)) {
            String string = SFAttributeTypes.adx(eny2.AttributeType);
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeAddFloatAttributeMessage() Attribute '" + string + "' already exists.");
            return;
        }
        afr afr2 = SFAttributeTypes.aen(eny2.AttributeType);
        if (afr2.cbi) {
            this.aad(eny2.AttributeType, eny2.AttributeValue);
        } else {
            afu afu2 = new afu();
            afu2.setType(eny2.AttributeType);
            afu2.aak(eny2.AttributeValue);
            this.aab(afu2);
        }
    }

    private void aaa(enz enz2) {
        assert (this.cau != null);
        if (enz2.gqd == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeAddMessage() Attribute is null.");
            return;
        }
        this.aab(enz2.gqd);
    }

    private void aaa(eoc eoc2) {
        assert (this.cau != null);
        if (eoc2.afrw <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() ModifyType is invalid.");
            return;
        }
        if (eoc2.AttributeType <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() AttributeType is invalid.");
            return;
        }
        afu afu2 = this.adb(eoc2.AttributeType);
        if (afu2 == null) {
            String string = SFAttributeTypes.adx(eoc2.AttributeType);
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Could not find attribute '" + string + "'");
            return;
        }
        switch (eoc2.afrw) {
            case 1: {
                afu2.aaj(eoc2.afrx);
                break;
            }
            case 2: {
                afu2.aak(eoc2.afrx);
                break;
            }
            case 3: {
                if (!SFAttributeTypes.aec(afu2.getType())) {
                    nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Attribute '" + afu2.anh() + "' does not have related types.");
                    return;
                }
                aga aga2 = (aga)afu2;
                aga2.aox();
                break;
            }
            case 4: {
                if (!SFAttributeTypes.aec(afu2.getType())) {
                    nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Attribute '" + afu2.anh() + "' does not have related types.");
                    return;
                }
                aga aga3 = (aga)afu2;
                aga3.aoy();
                break;
            }
            case 5: {
                if (!SFAttributeTypes.aec(afu2.getType())) {
                    nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Attribute '" + afu2.anh() + "' does not have related types.");
                    return;
                }
                aga aga4 = (aga)afu2;
                aga4.aoz();
                break;
            }
            default: {
                nhv.aav(5, "SFAttributeManagerServer", "handleAttributeModifyFloatAttributeMessage() Invalid modifytype provided: " + eoc2.afrw);
                return;
            }
        }
    }

    private void aaa(eod eod2) {
        if (eod2.AttributeType <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributePrintValueMessage() AttributeType is invalid.");
            return;
        }
        afm afm2 = this.acx(eod2.AttributeType);
        if (afm2 == null) {
            String string = SFAttributeTypes.adx(eod2.AttributeType);
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributePrintValueMessage() Could not find attribute '" + string + "'");
            return;
        }
        SFGUID sFGUID = net.acu(net.bpdb, eod2.aej().getNodeID());
        nly nly2 = new nly("Value of attribute '" + afm2.anh() + "' for " + String.valueOf(this.cau.getGUID()) + " is " + afm2.toString());
        euj euj2 = (euj)this.cau.getMessageDelegator().aap(2305, this.cau.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nly2};
        this.cau.getMessageDelegator().abd(euj2);
    }

    private void aaa(eof eof2) {
        assert (this.cau != null);
        if (eof2.gqd == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleAttributeUpdateMessage() Attribute is null.");
            return;
        }
        this.aag(eof2.gqd);
    }

    private void aaa(eoe eoe2) {
        assert (this.cau != null);
        if (eoe2.AttributeType <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() AttributeType is invalid.");
            return;
        }
        if (eoe2.cxi == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() ModifierGUID is null.");
            return;
        }
        aft aft2 = (aft)this.acx(eoe2.AttributeType);
        if (aft2 == null) {
            String string = SFAttributeTypes.adx(eoe2.AttributeType);
            nhv.aav(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() Could not find attribute '" + string + "'");
            return;
        }
        if (aft2.aoi() != null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() ModifierGUID is already set in attribute '" + aft2.anh() + "'");
            nhv.aav(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() Attribute.ModifierGUID=" + String.valueOf(aft2.aoi()));
            nhv.aav(5, "SFAttributeManagerServer", "handleUpdateEnchantmentAttributeMessage() Message.ModifierGUID=" + String.valueOf(eoe2.cxi));
            return;
        }
        aft2.abj(eoe2.cxi);
    }

    private void aab(int n, afm afm2) {
        assert (this.cau != null);
        assert (n > 0);
        assert (afm2 != null);
        this.aaa(new int[]{n}, new afm[]{afm2});
    }

    private void aaa(int[] nArray, afm[] afmArray) {
        assert (this.cau != null);
        assert (nArray != null);
        assert (nArray.length > 0);
        assert (afmArray != null);
        assert (afmArray.length > 0);
        assert (nArray.length == afmArray.length);
        hej hej2 = (hej)this.cau.getMessageDelegator().aap(12045, this.cau.getGUID(), net.boyy);
        hej2.afnn = 2;
        hej2.msu = nArray;
        hej2.caq = afmArray;
        this.cau.getMessageDelegator().abc(hej2);
    }

    private void aaa(boolean bl, bab bab2) {
        assert (this.cau != null);
        assert (bab2 != null);
        hej hej2 = (hej)this.cau.getMessageDelegator().aap(12045, this.cau.getGUID(), net.boyy);
        hej2.afnn = 4;
        hej2.msu = bl ? new int[]{4} : new int[]{5};
        hej2.aklk = new bab[]{bab2};
        this.cau.getMessageDelegator().abc(hej2);
    }

    public final void aaa(azx azx2) {
        if (azx2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeModifier() Modifier is null.");
            return;
        }
        if (azx2 instanceof azw) {
            this.aaa((azw)azx2);
        } else if (azx2 instanceof azz) {
            if (!this.acw(azx2.cif())) {
                azz azz2 = (azz)azx2;
                this.aad(azz2.cif(), azz2.cij());
            }
            this.aab((azz)azx2);
        } else if (azx2 instanceof azy) {
            if (!this.acw(azx2.cif())) {
                return;
            }
            this.aaa((azy)azx2);
        } else {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeModifier() Unhandled modifiertype provided: " + azx2.getClass().getName());
        }
    }

    public final void aaa(azz azz2) {
        Object object;
        if (azz2 != null && this.cau instanceof cux && (object = ((cux)this.cau).bes()) != null) {
            if (((aiq)object).vyk().aal(azz2)) {
                azz2.ack(0.0f);
                azz2.acl(0.0f);
                aga aga2 = (aga)this.acx(azz2.cif());
                if (aga2 != null) {
                    aga2.apm();
                }
                return;
            }
            ((aiq)object).vyk().aam(azz2);
        }
        if (azz2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierChanged() Modifier is null.");
            return;
        }
        object = (aga)this.acx(azz2.cif());
        if (object == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierChanged() Attribute '" + azz2.getAttributeName() + "' was not found.");
            return;
        }
        if (((aga)object).aae(azz2)) {
            return;
        }
        if (!this.aai(azz2)) {
            this.cau.aaa(12, azz2);
        }
        if (azz2.cjb()) {
            this.aaa((afu)object, azz2, azz2.cii());
            azz2.ack(0.0f);
        } else {
            ((aga)object).apm();
        }
    }

    public final void aaa(baa baa2) {
        if (baa2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierTimedOut() Modifier is null.");
            return;
        }
        if (baa2 instanceof azw) {
            azw azw2 = (azw)baa2;
            aga aga2 = (aga)this.acx(azw2.cif());
            if (aga2 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "handleModifierTimedOut() Attribute '" + azw2.getAttributeName() + "' was not found.");
                return;
            }
            aga2.abp(azw2.cik());
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        } else if (baa2 instanceof azy) {
            azy azy2 = (azy)baa2;
            afz afz2 = (afz)this.acx(azy2.cif());
            if (afz2 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "handleModifierTimedOut() Attribute '" + azy2.getAttributeName() + "' was not found.");
                return;
            }
            afz2.abn(azy2.cik());
        } else if (baa2 instanceof azz) {
            azz azz2 = (azz)baa2;
            aga aga3 = (aga)this.acx(azz2.cif());
            if (aga3 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "handleModifierTimedOut() Attribute '" + azz2.getAttributeName() + "' was not found.");
                return;
            }
            if (this.aac(azz2)) {
                aga3.acd(false);
                aga3.abp(azz2.cik());
                aga3.acd(true);
                this.cau.aaa(13, azz2);
                if (azz2.cih() != 0.0f) {
                    this.aaa(aga3, azz2, azz2.cih());
                }
            } else {
                aga3.abp(azz2.cik());
            }
        } else {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierTimedOut() Unhandled modifiertype provided: " + baa2.getClass().getName());
        }
    }

    public final void acb(boolean bl) {
        SFGUID sFGUID = this.cau.getGUID();
        agd agd2 = this.cbc.abs(sFGUID);
        if (agd2 == null) {
            return;
        }
        if (bl && agd2.cyv.cjg()) {
            return;
        }
        this.abi(sFGUID);
    }

    public final void abh(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifier() ModifierGUID is null.");
            return;
        }
        this.abi(sFGUID);
    }

    public final void aaa(azy azy2, int n) {
        if (azy2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Modifier is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() AttributeType is invalid.");
            return;
        }
        afz afz2 = (afz)this.acx(n);
        if (afz2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        azy azy3 = afz2.abn(azy2.cik());
        if (azy3 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Could not find modifier " + String.valueOf(azy2.cik()) + " in attribute '" + afz2.anh() + "'");
            return;
        }
    }

    public final float adp(int n) {
        if (this.cbc == null) {
            return 0.0f;
        }
        if (n < 0) {
            return 0.0f;
        }
        return this.cbc.aev(n);
    }

    public final void aaa(azz azz2, int n) {
        if (azz2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Modifier is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() AttributeType is invalid.");
            return;
        }
        aga aga2 = (aga)this.acx(n);
        if (aga2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Attribute '" + SFAttributeTypes.adx(n) + "' was not found.");
            return;
        }
        if (this.aac(azz2)) {
            aga2.acd(false);
            azz azz3 = aga2.abp(azz2.cik());
            if (azz3 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Could not find modifier " + String.valueOf(azz2.cik()) + " in attribute '" + aga2.anh() + "'");
                return;
            }
            aga2.acd(true);
            this.cau.aaa(13, azz2);
            if (azz2.cih() != 0.0f) {
                this.aaa(aga2, azz2, azz2.cih());
            }
        } else {
            azz azz4 = aga2.abp(azz2.cik());
            if (azz4 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "removeModifierFromAttribute() Could not find modifier " + String.valueOf(azz2.cik()) + " in attribute '" + aga2.anh() + "'");
                return;
            }
        }
    }

    public final void anu() {
        afz afz2 = (afz)this.acx(1376);
        if (afz2 == null) {
            String string = SFAttributeTypes.adx(1376);
            nhv.aav(5, "SFAttributeManagerServer", "removeReflectEffect() Could not find attribute '" + string + "'");
            return;
        }
        this.cbc.aex(afz2.getType());
        afz2.acc(false);
    }

    public final void anv() {
        afz afz2 = (afz)this.acx(1377);
        if (afz2 == null) {
            String string = SFAttributeTypes.adx(1377);
            nhv.aav(5, "SFAttributeManagerServer", "removeSafeFallEffect() Could not find attribute " + string);
            return;
        }
        this.cbc.aex(afz2.getType());
        afz2.acc(false);
    }

    private void aaa(azw azw2) {
        if (azw2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Modifier is null.");
            return;
        }
        if (SFAttributeTypes.adw(azw2.cif()) != 2) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Attribute '" + azw2.getAttributeName() + "' is not a float attribute.");
            return;
        }
        if (azw2.cil() <= 0.0 && azw2.cil() != -2.0) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Expirationtime is invalid.");
            return;
        }
        if (azw2.apk() == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() AttributeBlockingType is null.");
            return;
        }
        aga aga2 = (aga)this.acx(azw2.cif());
        if (aga2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Attribute '" + azw2.getAttributeName() + "' was not found.");
            assert (false);
            return;
        }
        boolean bl = this.cbc.aaf(azw2);
        if (!bl) {
            nhv.aav(5, "SFAttributeManagerServer", "addAttributeBlockingModifier() Modifier could not be registered.");
            return;
        }
        aga2.aaa(azw2.apk());
    }

    private void aaa(azy azy2) {
        if (azy2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Modifier is null.");
            return;
        }
        if (SFAttributeTypes.adw(azy2.cif()) != 0) {
            nhv.aav(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Attribute '" + azy2.getAttributeName() + "' is not a boolean attribute.");
            return;
        }
        if (azy2.cjc()) {
            nhv.aav(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Instant Modification is invalid for boolean attributes.");
            return;
        }
        afs afs2 = this.acz(azy2.cif());
        if (afs2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Attribute '" + azy2.getAttributeName() + "' was not found.");
            return;
        }
        boolean bl = this.cbc.aaf(azy2);
        if (!bl) {
            nhv.aav(5, "SFAttributeManagerServer", "addBooleanAttributeModifier() Modifier could not be registered.");
            return;
        }
        afz afz2 = (afz)afs2;
        afz2.aab(azy2);
    }

    private void aab(azz azz2) {
        if (azz2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "addFloatAttributeModifier() Modifier is null.");
            return;
        }
        if (SFAttributeTypes.adw(azz2.cif()) != 2) {
            nhv.aav(5, "SFAttributeManagerServer", "addFloatAttributeModifier() Attribute '" + azz2.getAttributeName() + "' is not a float attribute.");
            return;
        }
        if (azz2.bas() && azz2.cif() == 352 && azz2.cih() < 0.0f && SFResourceConstants.but(this.cau.getResourceType())) {
            return;
        }
        afu afu2 = this.adb(azz2.cif());
        if (afu2 == null) {
            this.aad(azz2.cif(), azz2.cij());
            afu2 = this.adb(azz2.cif());
            assert (afu2 != null);
        }
        if (azz2.cjc()) {
            this.aaa(afu2, azz2, azz2.cih());
        } else {
            boolean bl;
            aga aga2 = (aga)afu2;
            if (azz2.cih() > aga2.aov()) {
                azz2.ack(aga2.aov());
            }
            if (!(bl = this.cbc.aaf(azz2))) {
                nhv.aav(5, "SFAttributeManagerServer", "addFloatAttributeModifier() Modifier could not be registered.");
                return;
            }
            aga2.aad(azz2);
        }
    }

    private boolean aac(azz azz2) {
        if (!azz2.cjb()) {
            return false;
        }
        if (azz2.cif() != 352) {
            return true;
        }
        if (!this.ada(1344)) {
            return true;
        }
        return SFGamelogicInfo.sbv().adz(azz2.cit(), bsb.mpp);
    }

    private void aaa(gbd gbd2) {
        if (gbd2.airp == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierAddMessage() Modifiers array is null.");
            return;
        }
        if (!gbd2.airo) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierAddMessage() SkillModifiers is not handled by the attributemanager.");
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierAddMessage() GUID=" + String.valueOf(this.cau.getGUID()) + " ResourceType='" + this.cau.gwa() + "'");
            return;
        }
        baa[] baaArray = gbd2.airp;
        int n = baaArray.length;
        for (int i = 0; i < n; ++i) {
            assert (baaArray[i].ciq() > 0);
            if (baaArray[i] instanceof azw) {
                this.aaa((azw)baaArray[i]);
                continue;
            }
            if (baaArray[i] instanceof azy) {
                this.aaa((azy)baaArray[i]);
                continue;
            }
            if (baaArray[i] instanceof azz) {
                this.aab((azz)baaArray[i]);
                continue;
            }
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierAddMessage() Unhandled modifiertype provided: " + baaArray[i].getClass().getName());
        }
    }

    private void aaa(gbg gbg2) {
        if (gbg2.akyx > 0 && gbg2.mrx != null) {
            this.cbc.aae(gbg2.mrx, gbg2.akyx);
            return;
        }
        if (gbg2.EffectType <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierRemoveEffectMessage() EffectType is invalid.");
            return;
        }
        this.cbc.aey(gbg2.EffectType);
    }

    private void aaa(gbh gbh2) {
        if (gbh2.nlw == null || gbh2.nlw.length == 0) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() ModifierGUIDs array is null or empty.");
            return;
        }
        if (!gbh2.airo) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() SkillModifiers is not handled by the attributemanager.");
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() GUID=" + String.valueOf(this.cau.getGUID()) + " ResourceType='" + this.cau.gwa() + "'");
            return;
        }
        SFGUID[] sFGUIDArray = gbh2.nlw;
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            if (sFGUIDArray[i] == null) {
                nhv.aav(5, "SFAttributeManagerServer", "handleModifierRemoveMessage() ModifierGUID " + i + " is null.");
                continue;
            }
            this.abi(sFGUIDArray[i]);
        }
    }

    private void aaa(gbi gbi2) {
        if (gbi2.cxi == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierUpdateMessage() ModifierGUID is null.");
            return;
        }
        if (gbi2.hix == 0.0f) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierUpdateMessage() ModifierValue is invalid.");
            return;
        }
        agd agd2 = this.cbc.abs(gbi2.cxi);
        if (agd2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "handleModifierUpdateMessage() Could not find timer for modifier " + String.valueOf(gbi2.cxi));
            return;
        }
        azz azz2 = (azz)agd2.cyv;
        assert (azz2.cjg());
        assert (!azz2.cjf());
        azz2.ack(gbi2.hix);
        azz2.acm(gbi2.hix);
        this.aaa(azz2);
    }

    private void abi(SFGUID sFGUID) {
        assert (sFGUID != null);
        azx azx2 = this.cbc.abt(sFGUID);
        if (azx2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Modifier is null. Failed to remove modifier " + String.valueOf(sFGUID));
            return;
        }
        if (azx2 instanceof azw) {
            azw azw2 = (azw)azx2;
            aga aga2 = (aga)this.acx(azw2.cif());
            if (aga2 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Attribute '" + azw2.getAttributeName() + "' was not found.");
                return;
            }
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        } else if (azx2 instanceof azz) {
            aga aga3 = (aga)this.acx(azx2.cif());
            if (aga3 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Attribute '" + azx2.getAttributeName() + "' was not found.");
                return;
            }
            if (this.aac((azz)azx2)) {
                aga3.acd(false);
                azz azz2 = aga3.abp(sFGUID);
                if (azz2 == null) {
                    nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Could not find modifier " + String.valueOf(sFGUID) + " in attribute '" + aga3.anh() + "'");
                    return;
                }
                aga3.acd(true);
                this.cau.aaa(13, azz2);
                if (azz2.cih() != 0.0f) {
                    this.aaa(aga3, azz2, azz2.cih());
                }
            } else {
                azz azz3 = aga3.abp(sFGUID);
                if (azz3 == null) {
                    nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Could not find modifier " + String.valueOf(sFGUID) + " in attribute '" + aga3.anh() + "'");
                    return;
                }
            }
        } else if (azx2 instanceof azy) {
            azy azy2 = (azy)azx2;
            afz afz2 = (afz)this.acx(azy2.cif());
            if (afz2 == null) {
                nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Attribute '" + azy2.getAttributeName() + "' was not found.");
                return;
            }
            afz2.abn(azy2.cik());
        } else {
            nhv.aav(5, "SFAttributeManagerServer", "removeAttributeModifier() Unhandled modifiertype provided: " + azx2.getClass().getName());
        }
    }

    public final void aaa(baa baa2, int n) {
        if (baa2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "notifyModifierTimerAdded() Modifier is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "notifyModifierTimerAdded() ModifierTimerID is invalid.");
            return;
        }
        if (baa2 instanceof azw) {
            azw azw2 = (azw)baa2;
            this.aaa(azw2, n);
        } else if (baa2 instanceof azy) {
            azy azy2 = (azy)baa2;
            this.aaa((azx)azy2, n);
        } else if (baa2 instanceof azz) {
            azz azz2 = (azz)baa2;
            this.cau.aaa(10, azz2);
            this.aaa((azx)azz2, n);
        } else {
            nhv.aav(5, "SFAttributeManagerServer", "notifyModifierTimerAdded() Unhandled modifiertype provided: " + baa2.getClass().getName());
        }
    }

    public final void aab(baa baa2, int n) {
        if (baa2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "notifyModifierTimerRemoved() Modifier is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFAttributeManagerServer", "notifyModifierTimerRemoved() ModifierTimerID is invalid.");
            return;
        }
        if (baa2 instanceof azw) {
            azw azw2 = (azw)baa2;
            this.aab(azw2, n);
        } else if (baa2 instanceof azy) {
            azy azy2 = (azy)baa2;
            this.aab(azy2, n);
        } else if (baa2 instanceof azz) {
            azz azz2 = (azz)baa2;
            this.cau.aaa(11, azz2);
            this.aab(azz2, n);
        } else {
            nhv.aav(5, "SFAttributeManagerServer", "notifyModifierTimerRemoved() Unhandled modifiertype: " + baa2.getClass().getName());
        }
    }

    private void aaa(azx azx2, int n) {
        baa baa2;
        bab bab2;
        assert (this.isInitialized());
        assert (azx2 != null);
        agd agd2 = this.cbc.abs(azx2.cik());
        if (agd2 == null) {
            nhv.aav(5, "SFAttributeManagerServer", "createModifierInfo() ModifierTimer is null for modifier " + String.valueOf(azx2.cik()));
            return;
        }
        if (this.cat == null) {
            this.cat = ner.dwb(2);
        }
        if ((bab2 = this.aaa((baa2 = agd2.cyv).cip(), baa2.cit(), baa2.ciu(), agd2.StartTime)) == null) {
            bab2 = new bab();
            bab2.aiv(agd2.cyv.cip());
            bab2.ans(agd2.cyv.cit());
            bab2.apb(agd2.cyv.ciu());
            bab2.abd(agd2.StartTime);
            bab2.abe(agd2.cyv.cil());
            bab2.apc(n);
            this.cat.add(bab2);
            this.aaa(true, bab2);
            this.aad(baa2);
        } else {
            if (bab2.cjj() != agd2.cyv.cil()) {
                nhv.aav(5, "SFAttributeManagerServer", "createModifierInfo() Info.EffectDurationTime=" + bab2.cjj() + " ExpirationTime=" + agd2.cyv.cil());
                nhv.aav(5, "SFAttributeManagerServer", "createModifierInfo() " + String.valueOf(bab2));
                nhv.aav(5, "SFAttributeManagerServer", "createModifierInfo() " + String.valueOf(azx2));
                this.cbc.apu();
                int n2 = this.cat.size();
                for (int i = 0; i < n2; ++i) {
                    nhv.aav(0, "SFAttributeManagerServer", "createModifierInfo() " + String.valueOf(this.cat.get(i)));
                }
                assert (false);
            }
            bab2.apc(agd2.cyr);
        }
    }

    private bab aaa(SFGUID sFGUID, int n, int n2, double d) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (n2 > 0);
        assert (d > 0.0);
        if (this.cat.isEmpty()) {
            return null;
        }
        int n3 = this.cat.size();
        for (int i = 0; i < n3; ++i) {
            bab bab2 = (bab)this.cat.get(i);
            if (!bab2.aab(sFGUID, n, n2, d)) continue;
            return bab2;
        }
        return null;
    }

    private void aab(azx azx2, int n) {
        assert (this.isInitialized());
        assert (azx2 != null);
        assert (n > 0);
        int n2 = this.cat.size();
        for (int i = 0; i < n2; ++i) {
            bab bab2 = (bab)this.cat.get(i);
            if (!bab2.apd(n)) continue;
            assert (bab2.cip().equals(azx2.cip()));
            assert (bab2.cff() == azx2.cit());
            assert (bab2.cjh() == azx2.ciu());
            bab2.ape(n);
            if (bab2.cjp() == 0) {
                this.cat.remove(i);
                if (this.cat.isEmpty()) {
                    this.cat = null;
                }
                this.aaa(false, bab2);
                this.aae(azx2);
            }
            return;
        }
        nhv.aav(5, "SFAttributeManagerServer", "removeModifierInfo() ModifierInfo was not found for timed out modifier.");
        nhv.aav(5, "SFAttributeManagerServer", "removeModifierInfo() " + String.valueOf(azx2));
    }

    private void aab(baa baa2) {
        assert (baa2 != null);
        assert (baa2.getSpecialEffectType() > 0);
        assert (baa2.ciw() == null);
        SFGUID sFGUID = this.cau.getMessageDelegator().azx(net.bpfx);
        baa2.aix(sFGUID);
        gsk gsk2 = (gsk)this.cau.getMessageDelegator().aap(13057, this.cau.getGUID(), net.bpfx);
        gsk2.SpecialEffectType = baa2.getSpecialEffectType();
        gsk2.hjp = baa2.ciw();
        gsk2.TargetObjectGUID = this.cau.gdz().getGUID();
        gsk2.TargetPosition = this.cau.gdz().gav();
        gsk2.PowerRadius = qta.ety(this.cau.getResourceType());
        gsk2.ajtk |= 0x40;
        this.cau.getMessageDelegator().abd(gsk2);
    }

    private void aac(baa baa2) {
        assert (baa2 != null);
        assert (baa2.getSpecialEffectType() > 0);
        assert (baa2.ciw() != null);
        gsm gsm2 = (gsm)this.cau.getMessageDelegator().aap(13058, this.cau.getGUID(), net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = baa2.ciw();
        this.cau.getMessageDelegator().abd(gsm2);
        baa2.aix(null);
    }

    private void aad(baa baa2) {
        if (baa2.getSpecialEffectType() > 0) {
            this.aab(baa2);
        }
        if (baa2.cit() == bsb.mqq) {
            this.aab(1344, true);
        }
        if (baa2.cit() == bsb.mqr) {
            this.aab(4102, true);
        }
        if (baa2.cit() == bsb.cnbq) {
            this.aab(14688, true);
        }
    }

    private void aae(baa baa2) {
        if (baa2.getSpecialEffectType() > 0) {
            this.aac(baa2);
        }
        if (baa2.cit() == bsb.mqq) {
            this.aab(1344, false);
            this.cbc.aps();
            aga aga2 = (aga)this.acx(352);
            aga2.apm();
        }
        if (baa2.cit() == bsb.mqr) {
            this.aab(4102, false);
        }
        if (baa2.cit() == bsb.cnbq) {
            this.aab(14688, this.guq());
        }
    }

    private boolean guq() {
        if (!(this.cau instanceof cux)) {
            return false;
        }
        aiq aiq2 = ((cux)this.cau).bes();
        return aiq2 != null && aiq2.vin() != null && aiq2.vin().wiz();
    }
}

