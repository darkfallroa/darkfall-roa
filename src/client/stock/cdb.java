// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Constructor;
import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.inventory.SFItemBaseManager;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public abstract class cdb
extends cgf {
    public static final int oic = 1;
    protected cds oid = null;
    private int ConfigType = 0;
    private SFInventoryConstants$InventoryType grv = null;
    private float grw = 0.0f;
    public final SFItemBaseManager oie;
    protected cfd oif;
    protected cdk oig = null;
    protected cea oih = null;
    protected final boolean oii;
    private List oij = null;
    private cdr oik = null;
    protected static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public cdb(int n) {
        assert (n >= 0);
        this.ConfigType = n;
        this.grw = SFInventoryConstants.omf;
        this.oii = SFInventoryConstants.bbt(this.ConfigType);
        boolean bl = SFInventoryConstants.bbv(this.ConfigType);
        boolean bl2 = SFInventoryConstants.bbq(this.ConfigType);
        this.oie = new SFItemBaseManager(this, bl, bl2);
        this.oif = this.fmo() ? new cff(this) : new cfe(this);
    }

    public final cds fmd() {
        return this.oid;
    }

    public final void aaa(cds cds2) {
        this.oid = cds2;
        if (this.Initialized && this.oid != null) {
            this.fmp();
        }
    }

    public final cfd fme() {
        return this.oif;
    }

    public final int fmf() {
        return this.ConfigType;
    }

    public final SFInventoryConstants$InventoryType fmg() {
        return this.grv;
    }

    public final void aac(SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType) {
        this.grv = sFInventoryConstants$InventoryType;
    }

    public final float fmh() {
        return this.grw;
    }

    public final void ahi(float f) {
        if (this.grw == f) {
            return;
        }
        this.grw = f;
        if (this.oii && this.Initialized) {
            this.fmr();
        }
    }

    public final SFItemBaseManager fmi() {
        return this.oie;
    }

    public final cdk fmj() {
        return this.oig;
    }

    public final cea fmk() {
        return this.oih;
    }

    public final void aaa(cdr cdr2) {
        if (this.oik != null && cdr2 != null) {
            nhv.aav(5, "SFInventoryBase", "setNotificationReceiver() Overwriting notificationreceiver.");
            assert (false);
        }
        this.oik = cdr2;
    }

    @Override
    public final void cleanUp() {
        if (!this.oii) {
            return;
        }
        for (cfh cfh2 : this.oie.fqt().values()) {
            if (cfh2.getGUID().getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
                this.MessageDelegator.aoi(cfh2.getGUID());
                continue;
            }
            this.asc(cfh2.getGUID());
        }
        this.oie.fqu();
    }

    public final cdb fml() {
        cdb cdb2;
        block3: {
            cdb2 = null;
            try {
                Class<?> clazz = this.getClass();
                Constructor<?>[] constructorArray = clazz.getConstructors();
                for (int i = 0; i < constructorArray.length; ++i) {
                    if (constructorArray[i].getParameterTypes().length != 0) continue;
                    cdb2 = (cdb)clazz.newInstance();
                    this.aaa(cdb2);
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFInventoryBase", "createCopy() Unable to create copy of inventory.");
                nhv.aav(5, "SFInventoryBase", "createCopy() Exception: " + String.valueOf(exception));
                nhv.aad("SFInventoryBase", exception);
                if (oil) break block3;
                throw new AssertionError();
            }
        }
        return cdb2;
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (this.oid != null) {
            this.fmp();
        }
    }

    public final boolean fmm() {
        return this.oie.fqr().isEmpty();
    }

    public final boolean fmn() {
        float f = this.fmh();
        float f2 = this.oie.fro();
        return f2 > f;
    }

    public final boolean fmo() {
        return SFInventoryConstants.bbt(this.ConfigType);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 7936: {
                this.aaa((fwj)sFMessageBase);
                break;
            }
            case 12288: {
                this.aaa((geq)sFMessageBase);
                break;
            }
            case 8192: {
                this.aaa((hfu)sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 11033: {
                        gze gze2 = (gze)sFMessageBase;
                        this.aac(gze2.ajzz);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void akt(boolean bl) {
        if (bl) {
            this.ConfigType |= 2;
        } else if ((this.ConfigType & 2) != 0) {
            this.ConfigType ^= 2;
        }
    }

    public final void aku(boolean bl) {
        if (bl) {
            this.ConfigType |= 4;
        } else if ((this.ConfigType & 4) != 0) {
            this.ConfigType ^= 4;
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.fmq();
    }

    public final void akv(boolean bl) {
        if (bl) {
            this.ConfigType |= 0x10;
        } else if ((this.ConfigType & 0x10) != 0) {
            this.ConfigType ^= 0x10;
        }
    }

    public final void akw(boolean bl) {
        if (bl) {
            this.ConfigType |= 0x40;
        } else if ((this.ConfigType & 0x40) != 0) {
            this.ConfigType ^= 0x40;
        }
    }

    protected void aaa(cdb cdb2) {
        cdb2.aac(this.grv);
        this.oie.aaa(cdb2.fmi());
    }

    protected void fmp() {
        Object object;
        Object object2;
        Object object3;
        assert (this.Initialized);
        if (!this.fmo() && this.oid instanceof css && ((SFPhysicalObject)(object3 = (css)this.oid)).gvy() != null && (object2 = ((SFPhysicalObject)object3).gvy().adl(4096)) != null) {
            object = new BigDecimal(((agi)object2).aqc());
            this.oif.aae((BigDecimal)object);
        }
        this.oie.fri().frw().ath(this.GUID);
        if (this.oii) {
            this.oig = new cdk(this);
            object3 = this.oie.frc();
            if (object3 != null) {
                assert (((ceh)object3).getGUID() == null);
                ((ceh)object3).ath(this.MessageDelegator.kbu());
            }
            if ((object2 = this.oie.fre()) != null) {
                ((ceh)object2).ath(this.MessageDelegator.kbu());
            }
            if ((object = this.oie.frg()) != null) {
                assert (((ceh)object).getGUID() == null);
                ((ceh)object).ath(this.MessageDelegator.kbu());
            }
        }
        this.oih = new cea(this);
    }

    protected final void aan(Map map2) {
        assert (!this.Initialized);
        assert (map2.isEmpty());
        ccx ccx2 = new ccx(1);
        azp azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.ITEM);
        ccx2.ohu[0] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[0]);
        ccx2 = new ccx(4);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT);
        ccx2.ohu[0] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[0]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_1);
        ccx2.ohu[1] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[1]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_2);
        ccx2.ohu[2] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[2]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_3);
        ccx2.ohu[3] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[3]);
        ccx2 = new ccx(4);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT);
        ccx2.ohu[0] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[0]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_1);
        ccx2.ohu[1] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[1]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_2);
        ccx2.ohu[2] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[2]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_INGREDIENT_3);
        ccx2.ohu[3] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[3]);
        ccx2 = new ccx(4);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT);
        ccx2.ohu[0] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[0]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_1);
        ccx2.ohu[1] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[1]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_2);
        ccx2.ohu[2] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[2]);
        azp2 = SFEnchantmentConstants.aaa(SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_INGREDIENT_3);
        ccx2.ohu[3] = new ccw(azp2, ccx2);
        map2.put(azp2.hha, ccx2.ohu[3]);
    }

    private void fmq() {
        Iterator iterator = this.oie.fqr().values().iterator();
        while (iterator.hasNext()) {
            cdi cdi2;
            ceh ceh2 = ((cem)iterator.next()).frw();
            if (!(ceh2 instanceof cdi) || (cdi2 = (cdi)ceh2).fno() == null) continue;
            this.abq(cdi2.getGUID(), cdi2.fno());
            this.MessageDelegator.bel(cdi2.fno());
            cdi2.asn(null);
        }
    }

    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 7944: {
                this.aab((fvm)fwj2);
                break;
            }
            case 7949: {
                this.aaa((fvu)fwj2);
                break;
            }
            case 7952: {
                this.aaa((fvt)fwj2);
                break;
            }
            case 7957: {
                this.aaa((fvr)fwj2);
                break;
            }
            case 7971: {
                this.aaa((fwm)fwj2);
                break;
            }
            case 7976: {
                this.aaa((fwo)fwj2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleInventoryMessage() Unhandled InventoryMessage received: " + fwj2.getClass().getName());
                super.receiveMessage(fwj2);
            }
        }
    }

    private void aab(fvm fvm2) {
        assert (this.Initialized);
        fvn fvn2 = (fvn)this.MessageDelegator.aap(7945, this.GUID, fvm2.aej());
        this.MessageDelegator.aab(fvm2, fvn2);
        fvn2.aihl = this.oie.fqt();
        this.MessageDelegator.abd(fvn2);
    }

    private void aaa(fvu fvu2) {
        assert (this.Initialized);
        assert (this.oii);
        SFGUID[] sFGUIDArray = fvu2.aihv;
        if (sFGUIDArray == null) {
            nhv.aav(5, "SFInventoryBase", "handleItemLockRequest() ItemGUIDs array is null.");
            return;
        }
        boolean bl = false;
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            ceh ceh2 = this.ary(sFGUIDArray[i]);
            if (ceh2 == null) {
                nhv.aav(5, "SFInventoryBase", "handleItemLockRequest() Item " + String.valueOf(sFGUIDArray[i]) + " was not found.");
                bl = true;
            } else if (!this.oig.aso(sFGUIDArray[i])) {
                bl = true;
            }
            if (bl) break;
        }
        if (bl) {
            this.aaa(fvu2, sFGUIDArray, null);
            return;
        }
        ngg[] nggArray = new ngg[sFGUIDArray.length];
        int n2 = sFGUIDArray.length;
        for (n = 0; n < n2; ++n) {
            nggArray[n] = this.oig.ass(sFGUIDArray[n]);
            if (nggArray[n] != null) continue;
            nhv.aav(5, "SFInventoryBase", "handleItemLockRequest() Locking of item " + String.valueOf(sFGUIDArray[n]) + " failed but shouldn't.");
            assert (false);
            this.aaa(fvu2, sFGUIDArray, null);
            return;
        }
        this.aaa(fvu2, sFGUIDArray, nggArray);
    }

    private void aaa(fvt fvt2) {
        assert (this.Initialized);
        assert (this.oii);
        SFGUID[] sFGUIDArray = fvt2.aihv;
        ngg[] nggArray = fvt2.osj;
        if (sFGUIDArray == null) {
            nhv.aav(5, "SFInventoryBase", "handleItemLockReleaseMessage() ItemGUIDs array is null.");
            return;
        }
        if (nggArray == null) {
            nhv.aav(5, "SFInventoryBase", "handleItemLockReleaseMessage() ItemLockIDs array is null.");
            return;
        }
        if (sFGUIDArray.length != nggArray.length) {
            nhv.aav(5, "SFInventoryBase", "handleItemLockReleaseMessage() ItemGUIDs.length=" + sFGUIDArray.length + " != ItemLockIDs.length=" + nggArray.length);
            return;
        }
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            this.oig.aaa(sFGUIDArray[i], nggArray[i]);
        }
    }

    private void aaa(fvr fvr2) {
        assert (this.Initialized);
        cej[] cejArray = null;
        switch (fvr2.aft) {
            case 1: {
                cejArray = this.oie.fqw();
                break;
            }
            case 2: {
                if (fvr2.aihu == null) {
                    nhv.aav(5, "SFInventoryBase", "handleItemInfoRequest() RequestedItemGUIDs array is null.");
                    return;
                }
                cejArray = this.oie.aai(fvr2.aihu);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleItemInfoRequest() Invalid RequestType provided: " + fvr2.aft);
                return;
            }
        }
        fvs fvs2 = (fvs)this.MessageDelegator.aap(7958, this.GUID, fvr2.aej());
        this.MessageDelegator.aab(fvr2, fvs2);
        fvs2.oba = cejArray;
        this.MessageDelegator.abd(fvs2);
    }

    private void aaa(fwm fwm2) {
        fwn fwn2 = (fwn)this.MessageDelegator.aap(7972, this.GUID, fwm2.aej());
        this.MessageDelegator.aab(fwm2, fwn2);
        if (this.oid != null) {
            fwn2.aijt = this.oid.getGUID();
            fwn2.ahvi = this.oid.getResourceType();
        } else {
            nhv.aav(5, "SFInventoryBase", "handleInventoryOwnerInfoRequest() InventoryOwner is null for inventory " + String.valueOf(this.GUID));
        }
        this.MessageDelegator.abd(fwn2);
    }

    private void aaa(fwo fwo2) {
        if (fwo2.rjq <= 0) {
            nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() OperationType is invalid.");
            return;
        }
        switch (fwo2.rjq) {
            case 1: {
                if (this instanceof cec) {
                    ceo[] ceoArray = ((cec)this).alk(true);
                    break;
                }
                nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'CLEAR_BACKPACK' is not supported by: " + this.getClass().getSimpleName());
                break;
            }
            case 2: {
                if (this instanceof cec) {
                    ceo[] ceoArray = ((cec)this).aai(true, false);
                    break;
                }
                nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'CLEAR_INVENTORY' is not supported by: " + this.getClass().getSimpleName());
                break;
            }
            case 3: {
                if (this instanceof cec) {
                    ((cec)this).fql();
                    break;
                }
                nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'CLEAR_BACKPACK' is not supported by: " + this.getClass().getSimpleName());
                break;
            }
            case 4: {
                if (this.oii) {
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'DUMP_CLIENT_INVENTORY_CONTENT' is not supported.");
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Inventory " + String.valueOf(this.GUID) + " is a serverobject.");
                    return;
                }
                this.oie.apu();
                break;
            }
            case 5: {
                if (!this.oii) {
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'DUMP_SERVER_INVENTORY_CONTENT' is not supported.");
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Inventory " + String.valueOf(this.GUID) + " is not a serverobject.");
                    return;
                }
                this.oie.apu();
                break;
            }
            case 6: {
                if (fwo2.ResourceType <= 0) {
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() ResourceType is invalid.");
                    return;
                }
                if (fwo2.hik <= 0.0f) {
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Durability is invalid.");
                    return;
                }
                if (this instanceof cdx) {
                    ((cdx)this).aao(fwo2.ResourceType, fwo2.hik);
                    break;
                }
                nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'SET_ITEM_DURABILITY' is not supported by: " + this.getClass().getSimpleName());
                break;
            }
            case 7: {
                if (this.oii) {
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Operation 'VALIDATE_CLIENT_ITEMS' is not supported.");
                    nhv.aav(5, "SFInventoryBase", "handleInventoryPerformOperationMessage() Inventory " + String.valueOf(this.GUID) + " is a serverobject.");
                    return;
                }
                this.oie.frp();
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleObserverMessage() Invalid operationtype provided: " + fwo2.rjq);
                return;
            }
        }
    }

    private void aaa(geq geq2) {
        switch (geq2.kor()) {
            case 12289: {
                this.aac((geo)geq2);
                break;
            }
            case 12290: {
                this.aab((geu)geq2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleObserverMessage() Unhandled observermessage received: " + geq2.getClass().getName());
                super.receiveMessage(geq2);
            }
        }
    }

    private void aac(geo geo2) {
        if (geo2.pnz <= 0) {
            nhv.aav(5, "SFInventoryBase", "handleAddObserverMessage() Unable to add observer. EventID is invalid.");
            return;
        }
        if (geo2.aiph <= 0) {
            nhv.aav(5, "SFInventoryBase", "handleAddObserverMessage() Unable to add observer. AspectID is invalid.");
            return;
        }
        switch (geo2.aiph) {
            case 1: {
                if (this.oij == null) {
                    this.oij = ner.rzo();
                }
                nhe nhe2 = new nhe();
                nhe2.ahsc = geo2.aej();
                nhe2.pnz = geo2.pnz;
                this.oij.add(nhe2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleAddObserverMessage() Invalid AspectID provided: " + geo2.aiph);
                return;
            }
        }
    }

    private void aab(geu geu2) {
        if (geu2.aiph <= 0) {
            nhv.aav(5, "SFInventoryBase", "handleRemoveObserverMessage() Unable to remove observer. AspectID is invalid.");
            return;
        }
        switch (geu2.aiph) {
            case 1: {
                if (this.oij == null) {
                    nhv.aav(5, "SFInventoryBase", "handleRemoveObserverMessage() Unable to remove the InventoryMap observer. Eventsink is null.");
                    return;
                }
                Iterator iterator = this.oij.iterator();
                while (iterator.hasNext()) {
                    nhe nhe2 = (nhe)iterator.next();
                    if (!nhe2.ahsc.equals(geu2.aej())) continue;
                    iterator.remove();
                    break;
                }
                if (!this.oij.isEmpty()) break;
                this.oij = null;
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleRemoveObserverMessage() Invalid AspectID provided: " + geu2.aiph);
                return;
            }
        }
    }

    private void aaa(hfu hfu2) {
        switch (hfu2.kor()) {
            case 8195: {
                this.aab((hfq)hfu2);
                break;
            }
            case 8196: {
                this.aab((hfr)hfu2);
                break;
            }
            case 8197: {
                this.aaa((hfw)hfu2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleWiretapDataMessage() Invalid wiretapdatamessage received: " + hfu2.getClass().getName());
                super.receiveMessage(hfu2);
            }
        }
    }

    private void aab(hfq hfq2) {
        if (hfq2.goz <= 0) {
            nhv.aav(5, "SFInventoryBase", "handleAttributeChangedMessage() EventType is invalid.");
            return;
        }
        if (hfq2.gqd == null) {
            nhv.aav(5, "SFInventoryBase", "handleAttributeChangedMessage() Attribute is null.");
            return;
        }
        this.aaa(hfq2.aej(), hfq2.goz, hfq2.gqd);
    }

    private void aab(hfr hfr2) {
        if (hfr2.caq == null) {
            nhv.aav(5, "SFInventoryBase", "handleAttributeValueMessage() Attributes array is null.");
            return;
        }
        afm[] afmArray = hfr2.caq;
        int n = afmArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(hfr2.aej(), 1, afmArray[i]);
        }
    }

    private void aaa(hfw hfw2) {
        if (hfw2.AttributeType <= 0) {
            nhv.aav(5, "SFInventoryBase", "handleWiretapStatusMessage() AttributeType is invalid.");
            return;
        }
        if (hfw2.nla == null) {
            nhv.aav(5, "SFInventoryBase", "handleWiretapStatusMessage() PhysicalObjectGUID is null.");
            return;
        }
        cdi cdi2 = (cdi)this.ary(hfw2.nla);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryBase", "handleWiretapStatusMessage() Could not find item " + String.valueOf(hfw2.nla));
            return;
        }
        switch (hfw2.akmy) {
            case 1: {
                break;
            }
            case 2: {
                cdi2.acy(hfw2.AttributeType);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handleWiretapStatusMessage() Invalid statustype provided: " + hfw2.akmy);
                return;
            }
        }
    }

    public final boolean aaa(ceh ceh2) {
        assert (!this.Initialized);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryBase", "addItemForVerification() ItemBase is null.");
            return false;
        }
        if (this.oie.atl(ceh2.getGUID())) {
            nhv.aav(5, "SFInventoryBase", "addItemForVerification() Item " + String.valueOf(ceh2.getGUID()) + " already exists.");
            return false;
        }
        return this.aaa(ceh2, this.oie.fri());
    }

    public boolean aaa(ceh ceh2, cem cem2) {
        assert (!this.Initialized);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryBase", "addItemForVerification() ItemBase is null.");
            return false;
        }
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryBase", "addItemForVerification() ParentNode is null.");
            return false;
        }
        if (this.oie.atl(ceh2.getGUID())) {
            nhv.aav(5, "SFInventoryBase", "addItemForVerification Item " + String.valueOf(ceh2.getGUID()) + " already exists.");
            return false;
        }
        nhv.aav(5, "SFInventoryBase", "addItemForVerification() ItemBase has unknown type: " + ceh2.getClass().getName());
        return false;
    }

    public final boolean aab(ceh ceh2, cem cem2) {
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryBase", "addItemBase() ItemBase is null.");
            return false;
        }
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryBase", "addItemBase() ContainerNode is null.");
            return false;
        }
        if (this.arx(ceh2.getGUID())) {
            nhv.aav(5, "SFInventoryBase", "addItemBase() Item " + String.valueOf(ceh2.getGUID()) + " already exists.");
            return false;
        }
        cem cem3 = new cem();
        cem3.aab(ceh2);
        ceh2.aab(cem3);
        return this.oie.aab(cem3, cem2);
    }

    public final boolean arx(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryBase", "containsItemBase() ItemGUID is null.");
            return false;
        }
        return this.oie.atl(sFGUID);
    }

    public final ceh ary(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryBase", "getItemBase() ItemGUID is null.");
            return null;
        }
        return this.oie.atm(sFGUID);
    }

    public final boolean abp(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryBase", "isChild() ItemAGUID is null.");
            return false;
        }
        if (sFGUID2 == null) {
            nhv.aav(5, "SFInventoryBase", "isChild() ItemBGUID is null.");
            return false;
        }
        cem cem2 = this.oie.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFInventoryBase", "isChild() ItemA " + String.valueOf(sFGUID) + " was not found.");
            return false;
        }
        cem cem3 = this.oie.atn(sFGUID2);
        if (cem3 == null) {
            nhv.aav(5, "SFInventoryBase", "isChild() ItemB " + String.valueOf(sFGUID2) + " was not found.");
            return false;
        }
        while (cem2 != null) {
            if (cem2.frw().getGUID().equals(sFGUID2)) {
                return true;
            }
            cem2 = cem2.fru();
        }
        return false;
    }

    public final boolean arz(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryBase", "removeItemBase() ItemGUID is null.");
            return false;
        }
        return this.oie.ato(sFGUID);
    }

    public final float bbo(int n) {
        return this.oie.bcr(n);
    }

    protected final cdi asa(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (cem cem2 : this.oie.fqr().values()) {
            cdi cdi2;
            if (!(cem2.frw() instanceof cdi) || (cdi2 = (cdi)cem2.frw()).fno() == null || !cdi2.fno().equals(sFGUID)) continue;
            return cdi2;
        }
        return null;
    }

    protected void aaa(SFGUID sFGUID, int n, afm afm2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (afm2 != null);
        nhv.aav(5, "SFInventoryBase", "handleItemAttribute() Nothing done in superclass.");
    }

    protected void aab(asq[] asqArray) {
        assert (asqArray != null);
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] == null) {
                nhv.aav(5, "SFInventoryBase", "checkPropertyUpdates() PropertyUpdate " + i + " is null.");
                assert (false);
                continue;
            }
            this.aaa(asqArray[i]);
        }
    }

    protected final SFGUID asb(SFGUID sFGUID) {
        return net.acu(sFGUID, this.GUID.getNodeID());
    }

    protected void aaa(asq asq2) {
        assert (asq2 != null);
        switch (asq2.dhv) {
            case 1: {
                int n = ((asn)asq2).Value;
                this.grv = SFInventoryConstants$InventoryType.getInventoryType(n);
                if (this.grv != null) break;
                nhv.aav(5, "SFInventoryBase", "handlePropertyUpdate() InventoryType is null.");
                assert (false);
                return;
            }
            case 2: {
                this.grw = ((ask)asq2).cxp;
                if (!this.oii && this instanceof cdc) {
                    ((cdc)this).aaa(1, this.oie.fri().frw());
                }
                if (!(this.oid instanceof css)) break;
                float f = this.oie.fro();
                ((css)this.oid).ajk(f);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "handlePropertyUpdate() Unhandled PropertyUpdate received: " + asq2.getClass().getName());
                nhv.aav(5, "SFInventoryBase", "handlePropertyUpdate() PropertyID=" + asq2.dhv + " PropertyUpdateType=" + asq2.glt);
                assert (false);
                return;
            }
        }
    }

    private void aac(asq[] asqArray) {
        if (asqArray == null) {
            nhv.aav(5, "SFInventoryBase", "handleSubscriptionEvent() PropertyUpdates array is null.");
            return;
        }
        if (!this.Initialized) {
            this.oie.fri().frw().ath(this.GUID);
        }
        this.aab(asqArray);
    }

    protected final void bbp(int n) {
        switch (n) {
            case 1: {
                boolean bl = false;
                if (this.oij == null) {
                    bl = true;
                } else {
                    for (nhe nhe2 : this.oij) {
                        if (nhe2.bthu >= this.MessageDelegator.fcs().TickCount) continue;
                        this.abh(nhe2.ahsc, nhe2.pnz);
                        nhe2.bthu = this.MessageDelegator.fcs().TickCount;
                        bl = true;
                    }
                }
                if (!bl || this.oik == null) break;
                this.oik.fpc();
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryBase", "notifyObservers() AspectID is invalid: " + n);
                assert (false);
                break;
            }
        }
    }

    protected final void asc(SFGUID sFGUID) {
        assert (sFGUID != null);
        gdg gdg2 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
        gdg2.aiuz = gdg.aiuy;
        this.MessageDelegator.abd(gdg2);
    }

    protected final void aaa(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, boolean bl, boolean bl2) {
        dun dun2 = new dun();
        dun2.setGUID(sFGUID2);
        dun2.bdd(this.GUID);
        dun2.abi(nArray);
        dun2.asr(bl);
        dun2.ass(bl2);
        dun2.ast(!this.oii);
        hfo hfo2 = (hfo)this.MessageDelegator.aap(8193, this.GUID, sFGUID);
        hfo2.akmv = dun2;
        this.MessageDelegator.abd(hfo2);
    }

    protected final void abq(SFGUID sFGUID, SFGUID sFGUID2) {
        hfs hfs2 = (hfs)this.MessageDelegator.aap(8194, this.GUID, sFGUID);
        hfs2.jih = sFGUID2;
        this.MessageDelegator.abd(hfs2);
    }

    private void aaa(fvu fvu2, SFGUID[] sFGUIDArray, ngg[] nggArray) {
        fvv fvv2 = (fvv)this.MessageDelegator.aap(7951, this.GUID, fvu2.aej());
        fvv2.nhn = fvu2.nhn;
        fvv2.aihv = sFGUIDArray;
        fvv2.osj = nggArray;
        this.MessageDelegator.abd(fvv2);
    }

    protected final void aaa(SFGUID sFGUID, int n, boolean bl, int n2) {
        fwl fwl2 = (fwl)this.MessageDelegator.aap(7946, this.GUID, sFGUID);
        fwl2.nhn = n2;
        fwl2.rjq = n;
        fwl2.agf = bl;
        this.MessageDelegator.abd(fwl2);
    }

    private void abh(SFGUID sFGUID, int n) {
        ges ges2 = (ges)this.MessageDelegator.aap(12291, this.GUID, sFGUID);
        ges2.pnz = n;
        this.MessageDelegator.abd(ges2);
    }

    private void fmr() {
        hea hea2 = (hea)this.MessageDelegator.aap(12053, this.GUID, net.boyy);
        hea2.afnn = 1;
        hea2.grw = this.grw;
        this.MessageDelegator.abd(hea2);
    }
}

