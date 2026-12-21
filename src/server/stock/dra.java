// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForInventory$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dra
extends frd {
    private boolean Initialized = false;
    private SFGUID Ix = null;

    public dra() {
        super(new ahr(dra.class, hwv.iDE, "ChatProxyForInventory", new ezp[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        if (this.Ix == null) {
            return;
        }
        SFChatProxyForInventory$CommandTypes[] sFChatProxyForInventory$CommandTypesArray = (SFChatProxyForInventory$CommandTypes[])SFChatProxyForInventory$CommandTypes.class.getEnumConstants();
        SFChatProxyForInventory$CommandTypes sFChatProxyForInventory$CommandTypes = sFChatProxyForInventory$CommandTypesArray[n2];
        switch (sFChatProxyForInventory$CommandTypes) {
            case CREATE_CRAFTING_ENCHANTING_INGREDIENTS: {
                this.J(objectArray);
                break;
            }
            case CREATE_CRAFTING_INGREDIENTS: {
                this.K(objectArray);
                break;
            }
            case CREATE_TELEPORT_RUNE_AT_POSITION: {
                this.L(objectArray);
                break;
            }
            case CREATE_TELEPORT_RUNE_FOR_TILE: {
                this.M(objectArray);
                break;
            }
            case CREATE_THAUMATURGY_INGREDIENTS: {
                this.N(objectArray);
                break;
            }
            case EQUIP: {
                this.a(1, false, objectArray);
                break;
            }
            case EQUIP_BANK: {
                this.a(2, false, objectArray);
                break;
            }
            case EQUIP_BANK_CONTAINER: {
                this.a(2, true, objectArray);
                break;
            }
            case EQUIP_CLANVAULT: {
                this.a(3, false, objectArray);
                break;
            }
            case EQUIP_CLANVAULT_CONTAINER: {
                this.a(3, true, objectArray);
                break;
            }
            case EQUIP_CONTAINER: {
                this.a(1, true, objectArray);
                break;
            }
            case EQUIP_REMOTE: {
                this.b(1, false, objectArray);
                break;
            }
            case EQUIP_REMOTE_CONTAINER: {
                this.b(1, true, objectArray);
                break;
            }
            case FEATURE_ADD: {
                this.I(objectArray);
                break;
            }
            case FEATURE_REMOVE: {
                this.O(objectArray);
                break;
            }
            case FEATURE_SET_HAIRCOLOR: {
                this.P(objectArray);
                break;
            }
            case FEATURE_SET_SKINCOLOR: {
                this.S(objectArray);
                break;
            }
            case INVENTORY_BACKPACK_CLEAR: {
                this.asT();
                break;
            }
            case INVENTORY_CLEAR: {
                this.asU();
                break;
            }
            case INVENTORY_DUMP_CLIENT_CONTENT: {
                this.asW();
                break;
            }
            case INVENTORY_DUMP_SERVER_CONTENT: {
                this.asX();
                break;
            }
            case INVENTORY_PRINT_MAX_WEIGHT: {
                this.asY();
                break;
            }
            case INVENTORY_SET_ITEM_DURABILITY: {
                this.R(objectArray);
                break;
            }
            case INVENTORY_SET_MAX_WEIGHT: {
                this.Q(objectArray);
                break;
            }
            case INVENTORY_VALIDATE_CLIENT_ITEMS: {
                this.apo();
                break;
            }
            case PAPERDOLL_CONTAINER_CLEAR: {
                this.asV();
                break;
            }
            default: {
                super.a(n2, objectArray, string);
            }
        }
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_CRAFTING_ENCHANTING_INGREDIENTS, (hbe)new fsj("creates the crafting ingredients for a specified resource using a specified craftingenchanting skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the craftingenchanting skill to use")), new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resource specifying the crafting recipe to use"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_CRAFTING_INGREDIENTS, (hbe)new fsj("creates the crafting ingredients for a specified resource"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resource specifying the crafting recipe to use"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_TELEPORT_RUNE_AT_POSITION, (hbe)new fsj("creates a teleport rune with a specified position"), new aan[]{new aan("position", SFChatCommandParameter$TYPE.STRING, false, new fsj("the position to set in the teleport rune"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_TELEPORT_RUNE_FOR_TILE, (hbe)new fsj("creates a teleport rune with the predefined position for a specified tile"), new aan[]{new aan("tile_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("name of the tile to use to get the position to set in the teleport rune"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_THAUMATURGY_INGREDIENTS, (hbe)new fsj("creates the ingredients needed to test a specified thaumaturgy recipe"), new aan[]{new aan("recipe_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the recipe to test"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForInventory$CommandTypes.EQUIP, (hbe)new fsj("creates a specified set of equipment for a player"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForInventory$CommandTypes.EQUIP_BANK, (hbe)new fsj("creates a specified set of equipment for a bank"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForInventory$CommandTypes.EQUIP_BANK_CONTAINER, (hbe)new fsj("creates a specified set of equipment put in a container for a bank"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_CLANVAULT, (hbe)new fsj("creates a specified set of equipment for a clan"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_CLANVAULT_CONTAINER, (hbe)new fsj("creates a specified set of equipment put in a container for a clan"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForInventory$CommandTypes.EQUIP_CONTAINER, (hbe)new fsj("creates a specified set of equipment put in a container for a player"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_REMOTE, (hbe)new fsj("creates a specified set of equipment for a player where the equipment exists in a remote objectspace"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_REMOTE_CONTAINER, (hbe)new fsj("creates a specified set of equipment put in a container for a player where the equipment exists in a remote objectspace"), new aan[]{new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new fsj("the set of equipment to create"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_ADD, (hbe)new fsj("adds a specified feature to your player"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resourcename of the feature to add"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_REMOVE, (hbe)new fsj("removes a specified feature from your player"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resourcename of the feature to remove"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_SET_HAIRCOLOR, (hbe)new fsj("sets the haircolor of your player"), new aan[]{new aan("hair_color", SFChatCommandParameter$TYPE.STRING, false, new fsj("the haircolor"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_SET_SKINCOLOR, (hbe)new fsj("sets the skincolor of your player"), new aan[]{new aan("skin_color", SFChatCommandParameter$TYPE.STRING, false, new fsj("the skincolor"))});
        this.a(SFPlayerAccessLevelType.LEAD, SFChatProxyForInventory$CommandTypes.INVENTORY_BACKPACK_CLEAR, (hbe)new fsj("removes all the items from the backpack"), new aan[0]);
        this.a(SFPlayerAccessLevelType.LEAD, SFChatProxyForInventory$CommandTypes.INVENTORY_CLEAR, (hbe)new fsj("removes all the items from the inventory"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_DUMP_CLIENT_CONTENT, (hbe)new fsj("prints the content of the client inventory"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_DUMP_SERVER_CONTENT, (hbe)new fsj("prints the content of the server inventory"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_PRINT_MAX_WEIGHT, (hbe)new fsj("prints the max weight of an inventory"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_SET_ITEM_DURABILITY, (hbe)new fsj("sets the durability of all items in the backpack that are descendants of the specified resource"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resource name that specifies the items to select")), new aan("durability", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new durability of the items"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_SET_MAX_WEIGHT, (hbe)new fsj("set the max weight of an inventory"), new aan[]{new aan("max_weight", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the max weight of an inventory"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_VALIDATE_CLIENT_ITEMS, (hbe)new fsj("validates all the items in a client inventory"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.PAPERDOLL_CONTAINER_CLEAR, (hbe)new fsj("detaches all the items in the paperdoll container"), new aan[0]);
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            dkh.c(5, "SFChatProxyForInventory", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.Ix = lzl2.Ix;
    }

    private int gO(String string) {
        try {
            int n2 = Integer.parseInt(string);
            if (n2 < 0) {
                dkh.c(5, "SFChatProxyForInventory", "parseQuantityString() QuantityString '" + string + "' is invalid.");
                return 0;
            }
            return n2;
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFChatProxyForInventory", "parseQuantityString() " + numberFormatException);
            return 0;
        }
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForInventory$CommandTypes sFChatProxyForInventory$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForInventory$CommandTypes.ordinal(), sFChatProxyForInventory$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void I(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForInventory", "addFeature() ResourceName '" + string + "' is invalid.");
            return;
        }
        fnw fnw2 = (fnw)this.MessageDelegator.a(9241, this.GUID, this.Ix.getOSGUID());
        fnw2.bt = lmr.lnP;
        fnw2.SourceObjectGUID = this.Ix;
        fnw2.TargetObjectGUID = this.Ix;
        fnw2.FO = 1;
        fnw2.ResourceType = n2;
        this.a(this.Ix, fnw2);
    }

    private int oA(int n2) {
        fcv fcv2 = this.ResourceTree.pi(n2);
        List list = this.ResourceTree.a(fcv2, false, false);
        int n3 = (int)(lbh.ckg().nextFloat() * (float)list.size());
        return ((fcv)list.get(n3)).getType();
    }

    private void asT() {
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, this.Ix);
        wf2.FO = 1;
        this.a(this.Ix, wf2);
    }

    private void asU() {
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, this.Ix);
        wf2.FO = 2;
        this.a(this.Ix, wf2);
    }

    private void asV() {
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, this.Ix);
        wf2.FO = 3;
        this.a(this.Ix, wf2);
    }

    private void J(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForInventory", "createCraftingEnchantingIngredients() SkillName '" + string + "' is invalid.");
            return;
        }
        if (!this.Xl.isDescendant(n2, arc.aSD)) {
            dkh.c(5, "SFChatProxyForInventory", "createCraftingEnchantingIngredients() Skill '" + string + "' is not a crafting skill.");
            return;
        }
        String string2 = (String)objectArray[1];
        int n3 = this.ResourceTree.getType(string2);
        if (n3 <= 0) {
            dkh.c(5, "SFChatProxyForInventory", "createCraftingEnchantingIngredients() ResourceName '" + string2 + "' is invalid.");
            return;
        }
        lpq lpq2 = (lpq)this.MessageDelegator.a(16658, this.GUID, this.Ix);
        lpq2.lqz = 1;
        lpq2.SkillType = n2;
        lpq2.ResourceType = n3;
        this.MessageDelegator.w(lpq2);
    }

    private void K(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForInventory", "createCraftingIngredients() ResourceName '" + string + "' is invalid.");
            return;
        }
        aax aax2 = euj.aN(arc.aTY, n2);
        if (aax2 == null) {
            dkh.c(5, "SFChatProxyForInventory", "createCraftingIngredients() Could not find crafting recipe for '" + string + "'");
            return;
        }
        hou[] houArray = aax2.Ingredients;
        ft[] ftArray = new ft[houArray.length];
        int n3 = houArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            ftArray[i2] = new ft();
            ftArray[i2].ResourceType = houArray[i2].ResourceType;
            ftArray[i2].jW = houArray[i2].jW;
        }
        bid bid2 = (bid)this.MessageDelegator.a(16644, this.GUID, this.Ix);
        bid2.ConfigType = 1;
        bid2.ctM = ftArray;
        bid2.ctN = false;
        bid2.ctO = false;
        this.MessageDelegator.w(bid2);
    }

    private void a(int n2, boolean bl2, Object[] objectArray) {
        List list = this.jv((String)objectArray[0]);
        if (list.isEmpty()) {
            return;
        }
        ft[] ftArray = new ft[list.size()];
        list.toArray(ftArray);
        bid bid2 = (bid)this.MessageDelegator.a(16644, this.GUID, this.Ix);
        bid2.ConfigType = n2;
        bid2.ctM = ftArray;
        bid2.ctN = bl2;
        bid2.ctO = false;
        this.MessageDelegator.w(bid2);
    }

    private void b(int n2, boolean bl2, Object[] objectArray) {
        List list = this.jv((String)objectArray[0]);
        if (list.isEmpty()) {
            return;
        }
        ft[] ftArray = new ft[list.size()];
        list.toArray(ftArray);
        bid bid2 = (bid)this.MessageDelegator.a(16644, this.GUID, this.Ix);
        bid2.ConfigType = n2;
        bid2.ctM = ftArray;
        bid2.ctN = bl2;
        bid2.ctO = true;
        this.MessageDelegator.w(bid2);
    }

    private void L(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = SFVector3.fromString(string);
        if (sFVector3 == null) {
            dkh.c(5, "SFChatProxyForInventory", "createTeleportRuneAtPosition() Invalid position provided: '" + string + "'");
            return;
        }
        avv avv2 = new avv();
        avv2.setType(9648);
        avv2.M(sFVector3);
        ft ft2 = new ft();
        ft2.ResourceType = lft.leV;
        ft2.jW = 1;
        ft2.jZ = new dsy[]{avv2};
        bid bid2 = (bid)this.MessageDelegator.a(16644, this.GUID, this.Ix);
        bid2.ConfigType = 1;
        bid2.ctM = new ft[]{ft2};
        bid2.ctN = false;
        bid2.ctO = false;
        this.MessageDelegator.w(bid2);
    }

    private void M(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = hip.lI(string);
        if (sFVector3 == null) {
            dkh.c(5, "SFChatProxyForInventory", "createTeleportRuneForTile() Invalid tilename provided: '" + string + "'");
            return;
        }
        sFVector3.x += 480.0f;
        sFVector3.y += 500.0f;
        sFVector3.z += 480.0f;
        avv avv2 = new avv();
        avv2.setType(9648);
        avv2.M(sFVector3);
        ft ft2 = new ft();
        ft2.ResourceType = lft.leV;
        ft2.jW = 1;
        ft2.jZ = new dsy[]{avv2};
        bid bid2 = (bid)this.MessageDelegator.a(16644, this.GUID, this.Ix);
        bid2.ConfigType = 1;
        bid2.ctM = new ft[]{ft2};
        bid2.ctN = false;
        bid2.ctO = false;
        this.MessageDelegator.w(bid2);
    }

    private void N(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFChatProxyForInventory", "createThaumaturgyIngredients() RecipeName is null.");
            return;
        }
        lpq lpq2 = (lpq)this.MessageDelegator.a(16658, this.GUID, this.Ix);
        lpq2.lqz = 2;
        lpq2.lqA = string;
        this.MessageDelegator.w(lpq2);
    }

    private void asW() {
        SFGUID sFGUID = bvd.i(this.Ix, this.GUID.getNodeID());
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, sFGUID);
        wf2.FO = 4;
        this.MessageDelegator.w(wf2);
    }

    private void asX() {
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, this.Ix);
        wf2.FO = 5;
        this.a(this.Ix, wf2);
    }

    private void asY() {
        lns lns2 = new lns("InventoryMaxWeight=" + gsr.hEo);
        this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, lns2);
    }

    private void O(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForInventory", "removeFeature() ResourceName '" + string + "' is invalid.");
            return;
        }
        fnw fnw2 = (fnw)this.MessageDelegator.a(9241, this.GUID, this.Ix.getOSGUID());
        fnw2.bt = lmr.lnP;
        fnw2.SourceObjectGUID = this.Ix;
        fnw2.TargetObjectGUID = this.Ix;
        fnw2.FO = 2;
        fnw2.ResourceType = n2;
        this.a(this.Ix, fnw2);
    }

    private void P(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFColorRGBA sFColorRGBA = null;
        try {
            sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(string);
            if (sFColorRGBA == null) {
                dkh.c(5, "SFChatProxyForInventory", "setHairColor() '" + string + "' is invalid color.");
                return;
            }
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.getColor());
        }
        catch (Exception exception) {
            dkh.c(5, "SFChatProxyForInventory", "setHairColor() Invalid colorstring provided: '" + string + "'");
            return;
        }
        fnw fnw2 = (fnw)this.MessageDelegator.a(9241, this.GUID, this.Ix.getOSGUID());
        fnw2.bt = lmr.lnP;
        fnw2.SourceObjectGUID = this.Ix;
        fnw2.TargetObjectGUID = this.Ix;
        fnw2.FO = 3;
        fnw2.Color = sFColorRGBA;
        this.a(this.Ix, fnw2);
    }

    private void Q(Object[] objectArray) {
        float f2;
        gsr.hEo = f2 = ((koz)objectArray[0]).floatValue();
        fmn fmn2 = (fmn)this.MessageDelegator.a(16650, this.GUID, this.Ix);
        fmn2.efk = 2;
        fmn2.efl = f2;
        this.MessageDelegator.w(fmn2);
    }

    private void R(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForInventory", "setItemDurability() ResourceName '" + string + "' is invalid.");
            return;
        }
        float f2 = ((koz)objectArray[1]).floatValue();
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, this.Ix);
        wf2.FO = 6;
        wf2.ResourceType = n2;
        wf2.Vg = f2;
        this.a(this.Ix, wf2);
    }

    private void S(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFColorRGBA sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(string);
        if (sFColorRGBA == null) {
            dkh.c(5, "SFChatProxyForInventory", "setSkinColor() '" + string + "' is invalid color.");
            return;
        }
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.getColor());
        fnw fnw2 = (fnw)this.MessageDelegator.a(9241, this.GUID, this.Ix.getOSGUID());
        fnw2.bt = lmr.lnP;
        fnw2.SourceObjectGUID = this.Ix;
        fnw2.TargetObjectGUID = this.Ix;
        fnw2.FO = 4;
        fnw2.Color = sFColorRGBA;
        this.a(this.Ix, fnw2);
    }

    private void apo() {
        SFGUID sFGUID = bvd.i(this.Ix, this.GUID.getNodeID());
        wf wf2 = (wf)this.MessageDelegator.a(7976, this.GUID, sFGUID);
        wf2.FO = 7;
        this.MessageDelegator.w(wf2);
    }
}

