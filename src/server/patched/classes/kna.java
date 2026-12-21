// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class kna
extends esw {
    public static final int kBe = 1;
    protected czu fGQ = null;
    private int ConfigType = 0;
    private SFInventoryConstants.InventoryType gWe = null;
    private float jaW = 0.0f;
    protected final dei kBf;
    protected har kBg = null;
    protected fec kBh = null;
    protected final boolean ServerObject;
    private List kBi = null;
    private gvk kBj = null;
    protected static dux ResourceTree = hsj.bvJ();

    public kna(int n) {
        assert (n >= 0);
        this.ConfigType = n;
        this.jaW = gsr.hEo;
        this.ServerObject = gsr.xm(this.ConfigType);
        boolean bl = gsr.xo(this.ConfigType);
        boolean bl2 = gsr.xj(this.ConfigType);
        this.kBf = new dei(this, bl, bl2);
    }

    public final czu aKg() {
        return this.fGQ;
    }

    public final void a(czu czu2) {
        this.fGQ = czu2;
        if (this.Initialized && this.fGQ != null) {
            this.hE();
        }
    }

    public final int rY() {
        return this.ConfigType;
    }

    public final SFInventoryConstants.InventoryType ccU() {
        return this.gWe;
    }

    public final void d(SFInventoryConstants.InventoryType inventoryType) {
        this.gWe = inventoryType;
    }

    public final float ccV() {
        return this.jaW;
    }

    public final void in(float f) {
        if (this.jaW == (f = DfGridInventory.weight(this, f))) {
            return;
        }
        this.jaW = f;
        if (this.ServerObject && this.Initialized) {
            this.cdc();
        }
    }

    public final dei ccW() {
        return this.kBf;
    }

    public final har ccX() {
        return this.kBg;
    }

    public final fec ccY() {
        return this.kBh;
    }

    public final void a(gvk gvk2) {
        if (this.kBj != null && gvk2 != null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"setNotificationReceiver() Overwriting notificationreceiver.");
            assert (false);
        }
        this.kBj = gvk2;
    }

    public final void cleanUp() {
        if (!this.ServerObject) {
            return;
        }
        for (fbg fbg2 : this.kBf.aoZ().values()) {
            if (fbg2.getGUID().getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
                this.MessageDelegator.bv(fbg2.getGUID());
                continue;
            }
            this.dv(fbg2.getGUID());
        }
        this.kBf.reset();
    }

    public final kna ccZ() {
        kna kna2;
        block3: {
            kna2 = null;
            try {
                Class<?> clazz = ((Object)((Object)this)).getClass();
                Constructor<?>[] constructorArray = clazz.getConstructors();
                for (int i = 0; i < constructorArray.length; ++i) {
                    if (constructorArray[i].getParameterTypes().length != 0) continue;
                    kna2 = (kna)((Object)clazz.newInstance());
                    this.c(kna2);
                }
            }
            catch (Exception exception) {
                dkh.c((int)5, (String)"SFInventoryBase", (String)"createCopy() Unable to create copy of inventory.");
                dkh.c((int)5, (String)"SFInventoryBase", (String)("createCopy() Exception: " + exception));
                dkh.log((String)"SFInventoryBase", (Throwable)exception);
                if (s) break block3;
                throw new AssertionError();
            }
        }
        return kna2;
    }

    public final void initialize() {
        super.initialize();
        if (this.fGQ != null) {
            this.hE();
        }
    }

    public final boolean isEmpty() {
        return this.kBf.aoX().isEmpty();
    }

    public final boolean cda() {
        float f = this.ccV();
        float f2 = this.kBf.apn();
        return f2 > f;
    }

    public final boolean isServerObject() {
        return gsr.xm(this.ConfigType);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 7936: {
                this.a((jnu)sFMessageBase);
                break;
            }
            case 12288: {
                this.a((cwg)sFMessageBase);
                break;
            }
            case 8192: {
                this.a((iwc)sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 11033: {
                        brv brv2 = (brv)sFMessageBase;
                        this.a(brv2.Li);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void nU(boolean bl) {
        if (bl) {
            this.ConfigType |= 2;
        } else if ((this.ConfigType & 2) != 0) {
            this.ConfigType ^= 2;
        }
    }

    public final void nV(boolean bl) {
        if (bl) {
            this.ConfigType |= 4;
        } else if ((this.ConfigType & 4) != 0) {
            this.ConfigType ^= 4;
        }
    }

    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.cdb();
    }

    public final void nW(boolean bl) {
        if (bl) {
            this.ConfigType |= 0x10;
        } else if ((this.ConfigType & 0x10) != 0) {
            this.ConfigType ^= 0x10;
        }
    }

    public final void nX(boolean bl) {
        if (bl) {
            this.ConfigType |= 0x40;
        } else if ((this.ConfigType & 0x40) != 0) {
            this.ConfigType ^= 0x40;
        }
    }

    protected void c(kna kna2) {
        kna2.d(this.gWe);
        this.kBf.a(kna2.ccW());
    }

    protected void hE() {
        assert (this.Initialized);
        this.kBf.api().xA().setGUID(this.GUID);
        if (this.ServerObject) {
            ewq ewq2;
            this.kBg = new har(this);
            lnh lnh2 = this.kBf.ape();
            if (lnh2 != null) {
                assert (lnh2.getGUID() == null);
                lnh2.setGUID(this.MessageDelegator.DT());
            }
            if ((ewq2 = this.kBf.apg()) != null) {
                assert (ewq2.getGUID() == null);
                ewq2.setGUID(this.MessageDelegator.DT());
            }
        }
        this.kBh = new fec(this);
    }

    protected final void y(Map map2) {
        assert (!this.Initialized);
        assert (map2.isEmpty());
        cxx cxx2 = new cxx(1);
        ln ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.ITEM);
        cxx2.egt[0] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[0]);
        cxx2 = new cxx(4);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT);
        cxx2.egt[0] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[0]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_1);
        cxx2.egt[1] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[1]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_2);
        cxx2.egt[2] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[2]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.TRANSMUTATION_INGREDIENT_3);
        cxx2.egt[3] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[3]);
        cxx2 = new cxx(4);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT);
        cxx2.egt[0] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[0]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.PREFIX_INGREDIENT_1);
        cxx2.egt[1] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[1]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.PREFIX_INGREDIENT_2);
        cxx2.egt[2] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[2]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.PREFIX_INGREDIENT_3);
        cxx2.egt[3] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[3]);
        cxx2 = new cxx(4);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT);
        cxx2.egt[0] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[0]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.POSTFIX_INGREDIENT_1);
        cxx2.egt[1] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[1]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.POSTFIX_INGREDIENT_2);
        cxx2.egt[2] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[2]);
        ln2 = hwh.d((SFEnchantmentConstants.EnchantmentSlotTypes)SFEnchantmentConstants.EnchantmentSlotTypes.POSTFIX_INGREDIENT_3);
        cxx2.egt[3] = new dix(ln2, cxx2);
        map2.put(ln2.sa, cxx2.egt[3]);
    }

    private void cdb() {
        Iterator iterator = this.kBf.aoX().values().iterator();
        while (iterator.hasNext()) {
            buk buk2;
            jyq jyq2 = ((aji)iterator.next()).xA();
            if (!(jyq2 instanceof buk) || (buk2 = (buk)jyq2).WT() == null) continue;
            this.X(buk2.getGUID(), buk2.WT());
            this.MessageDelegator.gA(buk2.WT());
            buk2.dL(null);
        }
    }

    protected void a(jnu jnu2) {
        switch (jnu2.caC()) {
            case 7944: {
                this.a((cnm)jnu2);
                break;
            }
            case 7949: {
                this.a((vm)jnu2);
                break;
            }
            case 7952: {
                this.a((fnm)jnu2);
                break;
            }
            case 7957: {
                this.a((kei)jnu2);
                break;
            }
            case 7971: {
                this.a((ixp)jnu2);
                break;
            }
            case 7976: {
                this.a((wf)jnu2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryMessage() Unhandled InventoryMessage received: " + jnu2.getClass().getName()));
                super.receiveMessage((SFMessageBase)jnu2);
            }
        }
    }

    private void a(cnm cnm2) {
        assert (this.Initialized);
        ivz ivz2 = (ivz)this.MessageDelegator.a(7945, this.GUID, cnm2.cC());
        this.MessageDelegator.a((SFMessageBase)cnm2, (SFMessageBase)ivz2);
        ivz2.jjO = this.kBf.aoZ();
        this.MessageDelegator.w((SFMessageBase)ivz2);
    }

    private void a(vm vm2) {
        assert (this.Initialized);
        assert (this.ServerObject);
        SFGUID[] sFGUIDArray = vm2.ie;
        if (sFGUIDArray == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleItemLockRequest() ItemGUIDs array is null.");
            return;
        }
        boolean bl = false;
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            jyq jyq2 = this.fo(sFGUIDArray[i]);
            if (jyq2 == null) {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleItemLockRequest() Item " + sFGUIDArray[i] + " was not found."));
                bl = true;
            } else if (!this.kBg.ix(sFGUIDArray[i])) {
                bl = true;
            }
            if (bl) break;
        }
        if (bl) {
            this.a(vm2, sFGUIDArray, null);
            return;
        }
        ajo[] ajoArray = new ajo[sFGUIDArray.length];
        int n2 = sFGUIDArray.length;
        for (n = 0; n < n2; ++n) {
            ajoArray[n] = this.kBg.iA(sFGUIDArray[n]);
            if (ajoArray[n] != null) continue;
            dkh.c((int)5, (String)"SFInventoryBase", (String)("handleItemLockRequest() Locking of item " + sFGUIDArray[n] + " failed but shouldn't."));
            assert (false);
            this.a(vm2, sFGUIDArray, null);
            return;
        }
        this.a(vm2, sFGUIDArray, ajoArray);
    }

    private void a(fnm fnm2) {
        assert (this.Initialized);
        assert (this.ServerObject);
        SFGUID[] sFGUIDArray = fnm2.ie;
        ajo[] ajoArray = fnm2.eJx;
        if (sFGUIDArray == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleItemLockReleaseMessage() ItemGUIDs array is null.");
            return;
        }
        if (ajoArray == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleItemLockReleaseMessage() ItemLockIDs array is null.");
            return;
        }
        if (sFGUIDArray.length != ajoArray.length) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("handleItemLockReleaseMessage() ItemGUIDs.length=" + sFGUIDArray.length + " != ItemLockIDs.length=" + ajoArray.length));
            return;
        }
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            this.kBg.a(sFGUIDArray[i], ajoArray[i]);
        }
    }

    private void a(kei kei2) {
        assert (this.Initialized);
        gkw[] gkwArray = null;
        switch (kei2.ia) {
            case 1: {
                gkwArray = this.kBf.apb();
                break;
            }
            case 2: {
                if (kei2.kna == null) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleItemInfoRequest() RequestedItemGUIDs array is null.");
                    return;
                }
                gkwArray = this.kBf.g(kei2.kna);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleItemInfoRequest() Invalid RequestType provided: " + kei2.ia));
                return;
            }
        }
        gu gu2 = (gu)this.MessageDelegator.a(7958, this.GUID, kei2.cC());
        this.MessageDelegator.a((SFMessageBase)kei2, (SFMessageBase)gu2);
        gu2.lv = gkwArray;
        this.MessageDelegator.w((SFMessageBase)gu2);
    }

    private void a(ixp ixp2) {
        gou gou2 = (gou)this.MessageDelegator.a(7972, this.GUID, ixp2.cC());
        this.MessageDelegator.a((SFMessageBase)ixp2, (SFMessageBase)gou2);
        if (this.fGQ != null) {
            gou2.hxc = this.fGQ.getGUID();
            gou2.eIf = this.fGQ.br();
        } else {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryOwnerInfoRequest() InventoryOwner is null for inventory " + this.GUID));
        }
        this.MessageDelegator.w((SFMessageBase)gou2);
    }

    private void a(wf wf2) {
        if (wf2.FO <= 0) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleInventoryPerformOperationMessage() OperationType is invalid.");
            return;
        }
        switch (wf2.FO) {
            case 1: {
                if (this instanceof gxu) {
                    ng[] ngArray = ((gxu)this).kU(true);
                    break;
                }
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Operation 'CLEAR_BACKPACK' is not supported by: " + ((Object)((Object)this)).getClass().getSimpleName()));
                break;
            }
            case 2: {
                if (this instanceof gxu) {
                    ng[] ngArray = ((gxu)this).kV(true);
                    break;
                }
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Operation 'CLEAR_INVENTORY' is not supported by: " + ((Object)((Object)this)).getClass().getSimpleName()));
                break;
            }
            case 3: {
                if (this instanceof gxu) {
                    ((gxu)this).asV();
                    break;
                }
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Operation 'CLEAR_BACKPACK' is not supported by: " + ((Object)((Object)this)).getClass().getSimpleName()));
                break;
            }
            case 4: {
                if (this.ServerObject) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleInventoryPerformOperationMessage() Operation 'DUMP_CLIENT_INVENTORY_CONTENT' is not supported.");
                    dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Inventory " + this.GUID + " is a serverobject."));
                    return;
                }
                this.kBf.BL();
                break;
            }
            case 5: {
                if (!this.ServerObject) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleInventoryPerformOperationMessage() Operation 'DUMP_SERVER_INVENTORY_CONTENT' is not supported.");
                    dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Inventory " + this.GUID + " is not a serverobject."));
                    return;
                }
                this.kBf.BL();
                break;
            }
            case 6: {
                if (wf2.ResourceType <= 0) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleInventoryPerformOperationMessage() ResourceType is invalid.");
                    return;
                }
                if (wf2.Vg <= 0.0f) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleInventoryPerformOperationMessage() Durability is invalid.");
                    return;
                }
                if (this instanceof jua) {
                    ((jua)this).w(wf2.ResourceType, wf2.Vg);
                    break;
                }
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Operation 'SET_ITEM_DURABILITY' is not supported by: " + ((Object)((Object)this)).getClass().getSimpleName()));
                break;
            }
            case 7: {
                if (this.ServerObject) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleInventoryPerformOperationMessage() Operation 'VALIDATE_CLIENT_ITEMS' is not supported.");
                    dkh.c((int)5, (String)"SFInventoryBase", (String)("handleInventoryPerformOperationMessage() Inventory " + this.GUID + " is a serverobject."));
                    return;
                }
                this.kBf.apo();
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleObserverMessage() Invalid operationtype provided: " + wf2.FO));
                return;
            }
        }
    }

    private void a(cwg cwg2) {
        switch (cwg2.caC()) {
            case 12289: {
                this.a((baj)cwg2);
                break;
            }
            case 12290: {
                this.a((csd)cwg2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleObserverMessage() Unhandled observermessage received: " + cwg2.getClass().getName()));
                super.receiveMessage((SFMessageBase)cwg2);
            }
        }
    }

    private void a(baj baj2) {
        if (baj2.iW <= 0) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleAddObserverMessage() Unable to add observer. EventID is invalid.");
            return;
        }
        if (baj2.bsq <= 0) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleAddObserverMessage() Unable to add observer. AspectID is invalid.");
            return;
        }
        switch (baj2.bsq) {
            case 1: {
                if (this.kBi == null) {
                    this.kBi = kvs.cgD();
                }
                dsi dsi2 = new dsi();
                dsi2.NP = baj2.cC();
                dsi2.iW = baj2.iW;
                this.kBi.add(dsi2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleAddObserverMessage() Invalid AspectID provided: " + baj2.bsq));
                return;
            }
        }
    }

    private void a(csd csd2) {
        if (csd2.bsq <= 0) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleRemoveObserverMessage() Unable to remove observer. AspectID is invalid.");
            return;
        }
        switch (csd2.bsq) {
            case 1: {
                if (this.kBi == null) {
                    dkh.c((int)5, (String)"SFInventoryBase", (String)"handleRemoveObserverMessage() Unable to remove the InventoryMap observer. Eventsink is null.");
                    return;
                }
                Iterator iterator = this.kBi.iterator();
                while (iterator.hasNext()) {
                    dsi dsi2 = (dsi)iterator.next();
                    if (!dsi2.NP.equals((Object)csd2.cC())) continue;
                    iterator.remove();
                    break;
                }
                if (!this.kBi.isEmpty()) break;
                this.kBi = null;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleRemoveObserverMessage() Invalid AspectID provided: " + csd2.bsq));
                return;
            }
        }
    }

    private void a(iwc iwc2) {
        switch (iwc2.caC()) {
            case 8195: {
                this.a((cqa)iwc2);
                break;
            }
            case 8196: {
                this.a((bii)iwc2);
                break;
            }
            case 8197: {
                this.a((jbs)iwc2);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleWiretapDataMessage() Invalid wiretapdatamessage received: " + iwc2.getClass().getName()));
                super.receiveMessage((SFMessageBase)iwc2);
            }
        }
    }

    private void a(cqa cqa2) {
        if (cqa2.aGI <= 0) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleAttributeChangedMessage() EventType is invalid.");
            return;
        }
        if (cqa2.dF == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleAttributeChangedMessage() Attribute is null.");
            return;
        }
        this.a(cqa2.cC(), cqa2.aGI, cqa2.dF);
    }

    private void a(bii bii2) {
        if (bii2.jZ == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleAttributeValueMessage() Attributes array is null.");
            return;
        }
        dsy[] dsyArray = bii2.jZ;
        int n = dsyArray.length;
        for (int i = 0; i < n; ++i) {
            this.a(bii2.cC(), 1, dsyArray[i]);
        }
    }

    private void a(jbs jbs2) {
        if (jbs2.AttributeType <= 0) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleWiretapStatusMessage() AttributeType is invalid.");
            return;
        }
        if (jbs2.aau == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleWiretapStatusMessage() PhysicalObjectGUID is null.");
            return;
        }
        buk buk2 = (buk)this.fo(jbs2.aau);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("handleWiretapStatusMessage() Could not find item " + jbs2.aau));
            return;
        }
        switch (jbs2.juD) {
            case 1: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleWiretapStatusMessage() Attribute not found in " + buk2));
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleWiretapStatusMessage() AttributeType='" + nc.bg(jbs2.AttributeType) + "'"));
                break;
            }
            case 2: {
                buk2.removeAttribute(jbs2.AttributeType);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handleWiretapStatusMessage() Invalid statustype provided: " + jbs2.juD));
                return;
            }
        }
    }

    public final boolean b(jyq jyq2) {
        assert (!this.Initialized);
        if (jyq2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"addItemForVerification() ItemBase is null.");
            return false;
        }
        if (this.kBf.fn(jyq2.getGUID())) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("addItemForVerification() Item " + jyq2.getGUID() + " already exists."));
            return false;
        }
        return this.a(jyq2, this.kBf.api());
    }

    public boolean a(jyq jyq2, aji aji2) {
        assert (!this.Initialized);
        if (jyq2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"addItemForVerification() ItemBase is null.");
            return false;
        }
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"addItemForVerification() ParentNode is null.");
            return false;
        }
        if (this.kBf.fn(jyq2.getGUID())) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("addItemForVerification Item " + jyq2.getGUID() + " already exists."));
            return false;
        }
        dkh.c((int)5, (String)"SFInventoryBase", (String)("addItemForVerification() ItemBase has unknown type: " + jyq2.getClass().getName()));
        return false;
    }

    public final boolean b(jyq jyq2, aji aji2) {
        if (!DfGridInventory.add(this, jyq2, aji2)) {
            return false;
        }
        if (jyq2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"addItemBase() ItemBase is null.");
            return false;
        }
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"addItemBase() ContainerNode is null.");
            return false;
        }
        if (this.lZ(jyq2.getGUID())) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("addItemBase() Item " + jyq2.getGUID() + " already exists."));
            return false;
        }
        aji aji3 = new aji();
        aji3.a(jyq2);
        jyq2.l(aji3);
        return this.kBf.b(aji3, aji2);
    }

    public final boolean lZ(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"containsItemBase() ItemGUID is null.");
            return false;
        }
        return this.kBf.fn(sFGUID);
    }

    public final jyq fo(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"getItemBase() ItemGUID is null.");
            return null;
        }
        return this.kBf.fo(sFGUID);
    }

    public final boolean W(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"isChild() ItemAGUID is null.");
            return false;
        }
        if (sFGUID2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"isChild() ItemBGUID is null.");
            return false;
        }
        aji aji2 = this.kBf.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("isChild() ItemA " + sFGUID + " was not found."));
            return false;
        }
        aji aji3 = this.kBf.fp(sFGUID2);
        if (aji3 == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)("isChild() ItemB " + sFGUID2 + " was not found."));
            return false;
        }
        while (aji2 != null) {
            if (aji2.xA().getGUID().equals((Object)sFGUID2)) {
                return true;
            }
            aji2 = aji2.xy();
        }
        return false;
    }

    public final boolean ma(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"removeItemBase() ItemGUID is null.");
            return false;
        }
        return this.kBf.fq(sFGUID);
    }

    public final float nD(int n) {
        return this.kBf.nD(n);
    }

    protected final buk mb(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (aji aji2 : this.kBf.aoX().values()) {
            buk buk2;
            if (!(aji2.xA() instanceof buk) || (buk2 = (buk)aji2.xA()).WT() == null || !buk2.WT().equals((Object)sFGUID)) continue;
            return buk2;
        }
        return null;
    }

    protected void a(SFGUID sFGUID, int n, dsy dsy2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (dsy2 != null);
        dkh.c((int)5, (String)"SFInventoryBase", (String)"handleItemAttribute() Nothing done in superclass.");
    }

    protected void c(enm[] enmArray) {
        assert (enmArray != null);
        int n = enmArray.length;
        for (int i = 0; i < n; ++i) {
            if (enmArray[i] == null) {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("checkPropertyUpdates() PropertyUpdate " + i + " is null."));
                assert (false);
                continue;
            }
            this.b(enmArray[i]);
        }
    }

    protected final SFGUID eI(SFGUID sFGUID) {
        return bvd.i((SFGUID)sFGUID, (int)this.GUID.getNodeID());
    }

    protected void b(enm enm2) {
        assert (enm2 != null);
        switch (enm2.tj) {
            case 1: {
                int n = ((kyx)enm2).Value;
                this.gWe = SFInventoryConstants.InventoryType.getInventoryType((int)n);
                if (this.gWe != null) break;
                dkh.c((int)5, (String)"SFInventoryBase", (String)"handlePropertyUpdate() InventoryType is null.");
                assert (false);
                return;
            }
            case 2: {
                this.jaW = ((fmq)enm2).ake;
                if (!this.ServerObject && this instanceof fxn) {
                    ((fxn)this).a(1, this.kBf.api().xA());
                }
                if (!(this.fGQ instanceof drx)) break;
                float f = this.kBf.apn();
                ((drx)this.fGQ).fc(f);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handlePropertyUpdate() Unhandled PropertyUpdate received: " + enm2.getClass().getName()));
                dkh.c((int)5, (String)"SFInventoryBase", (String)("handlePropertyUpdate() PropertyID=" + enm2.tj + " PropertyUpdateType=" + enm2.ftF));
                assert (false);
                return;
            }
        }
    }

    private void a(enm[] enmArray) {
        if (enmArray == null) {
            dkh.c((int)5, (String)"SFInventoryBase", (String)"handleSubscriptionEvent() PropertyUpdates array is null.");
            return;
        }
        if (!this.Initialized) {
            this.kBf.api().xA().setGUID(this.GUID);
        }
        this.c(enmArray);
    }

    protected final void cS(int n) {
        switch (n) {
            case 1: {
                boolean bl = false;
                if (this.kBi == null) {
                    bl = true;
                } else {
                    for (dsi dsi2 : this.kBi) {
                        if (dsi2.eCG >= this.MessageDelegator.yx().TickCount) continue;
                        this.e(dsi2.NP, dsi2.iW);
                        dsi2.eCG = this.MessageDelegator.yx().TickCount;
                        bl = true;
                    }
                }
                if (!bl || this.kBj == null) break;
                this.kBj.aEj();
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFInventoryBase", (String)("notifyObservers() AspectID is invalid: " + n));
                assert (false);
                break;
            }
        }
    }

    protected final void dv(SFGUID sFGUID) {
        assert (sFGUID != null);
        aon aon2 = (aon)this.MessageDelegator.a(1027, this.GUID, sFGUID);
        aon2.aMl = aon.aMk;
        this.MessageDelegator.w((SFMessageBase)aon2);
    }

    protected final void a(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, boolean bl, boolean bl2) {
        fdm fdm2 = new fdm();
        fdm2.setGUID(sFGUID2);
        fdm2.gI(this.GUID);
        fdm2.x(nArray);
        fdm2.iB(bl);
        fdm2.iC(bl2);
        fdm2.iD(!this.ServerObject);
        ebv ebv2 = (ebv)this.MessageDelegator.a(8193, this.GUID, sFGUID);
        ebv2.fdJ = fdm2;
        this.MessageDelegator.w((SFMessageBase)ebv2);
    }

    protected final void X(SFGUID sFGUID, SFGUID sFGUID2) {
        cik cik2 = (cik)this.MessageDelegator.a(8194, this.GUID, sFGUID);
        cik2.bcr = sFGUID2;
        this.MessageDelegator.w((SFMessageBase)cik2);
    }

    private void a(vm vm2, SFGUID[] sFGUIDArray, ajo[] ajoArray) {
        dxj dxj2 = (dxj)this.MessageDelegator.a(7951, this.GUID, vm2.cC());
        dxj2.bu = vm2.bu;
        dxj2.ie = sFGUIDArray;
        dxj2.eJx = ajoArray;
        this.MessageDelegator.w((SFMessageBase)dxj2);
    }

    protected final void b(SFGUID sFGUID, int n, boolean bl, int n2) {
        kvq kvq2 = (kvq)this.MessageDelegator.a(7946, this.GUID, sFGUID);
        kvq2.bu = n2;
        kvq2.FO = n;
        kvq2.fm = bl;
        this.MessageDelegator.w((SFMessageBase)kvq2);
    }

    private void e(SFGUID sFGUID, int n) {
        ghz ghz2 = (ghz)this.MessageDelegator.a(12291, this.GUID, sFGUID);
        ghz2.iW = n;
        this.MessageDelegator.w((SFMessageBase)ghz2);
    }

    private void cdc() {
        khz khz2 = (khz)this.MessageDelegator.a(12053, this.GUID, bvd.cVY);
        khz2.RV = 1;
        khz2.jaW = this.jaW;
        this.MessageDelegator.w((SFMessageBase)khz2);
    }
}

