// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForAlignment$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class kq
extends hwv {
    private boolean Initialized = false;
    private SFGUID my = null;

    public kq() {
        super(new ahr(kq.class, hwv.iDE, "ChatProxyForAlignment", new ezp[0], null));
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
        if (this.my == null) {
            return;
        }
        SFChatProxyForAlignment$CommandTypes sFChatProxyForAlignment$CommandTypes = SFChatProxyForAlignment$CommandTypes.values()[n2];
        switch (sFChatProxyForAlignment$CommandTypes) {
            case ALIGNMENT_PRINT: {
                this.d(objectArray);
                break;
            }
            case ALIGNMENT_SET: {
                this.a(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_PRINT: {
                this.bF(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_SET: {
                this.b(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_PERMANENT_PRINT: {
                this.bG(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_PERMANENT_SET: {
                this.bQ(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_PRINT: {
                this.bH(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_SET: {
                this.bR(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_PRINT: {
                this.bI(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_SET: {
                this.c(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_PRINT: {
                this.bJ(objectArray);
                break;
            }
            case ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_SET: {
                this.bS(objectArray);
                break;
            }
            case ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_PRINT: {
                this.bK(objectArray);
                break;
            }
            case ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_SET: {
                this.e(objectArray);
                break;
            }
            case ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_PRINT: {
                this.bL(objectArray);
                break;
            }
            case ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_SET: {
                this.bT(objectArray);
                break;
            }
            case ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_PRINT: {
                this.bM(objectArray);
                break;
            }
            case ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_SET: {
                this.bU(objectArray);
                break;
            }
            case ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_PRINT: {
                this.bN(objectArray);
                break;
            }
            case ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_SET: {
                this.bV(objectArray);
                break;
            }
            case ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_PRINT: {
                this.bO(objectArray);
                break;
            }
            case ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_SET: {
                this.bW(objectArray);
                break;
            }
            case ALIGNMENT_LAWLESS_TILE_STATE_PRINT: {
                this.bP(objectArray);
                break;
            }
            case ALIGNMENT_LAWLESS_TILE_STATE_SET: {
                this.bX(objectArray);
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
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_PRINT, (hbe)new fsj("prints the value of a player's alignment"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to print the alignment value of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SET, (hbe)new fsj("sets the value of a player's alignment"), new aan[]{new aan("alignment_value", SFChatCommandParameter$TYPE.INTEGER, false, new fsj("the new value of the player's alignment")), new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to set the alignment value of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_PRINT, (hbe)new fsj("prints a player's alignment_suspicious status"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to print the alignment_suspicious status of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_SET, (hbe)new fsj("sets a player's alignment_suspicious status"), new aan[]{new aan("alignment_suspicious_status", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the player's alignment_suspicious status")), new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to set the alignment_suspicious status of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_PERMANENT_PRINT, (hbe)new fsj("prints a player's alignment_suspicious_permanent status"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to set the alignment_suspicious_permanent status of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_PERMANENT_SET, (hbe)new fsj("sets a player's alignment_suspicious_permanent status"), new aan[]{new aan("alignment_suspicious_permanent_status", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the player's alignment_suspicious_permanent status")), new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to set the alignment_suspicious_permanent status of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_PRINT, (hbe)new fsj("prints the server-global value alignment_suspicious_initial_timer_length"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_SET, (hbe)new fsj("sets the server-global value alignment_suspicious_initial_timer_length"), new aan[]{new aan("alignment_suspicious_initial_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for alignment_suspicious_initial_timer_length"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_PRINT, (hbe)new fsj("prints the server-global value alignment_suspicious_timer_length"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_SET, (hbe)new fsj("sets the server-global value alignment_suspicious_timer_length"), new aan[]{new aan("alignment_suspicious_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for alignment_suspicious_timer_length"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_PRINT, (hbe)new fsj("prints the server-global value alignment_suspicious_out_of_area_timer_length"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_SET, (hbe)new fsj("sets the server-global value alignment_suspicious_out_of_area_timer_length"), new aan[]{new aan("alignment_suspicious_out_of_area_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for alignment_suspicious_out_of_area_timer_length"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_PRINT, (hbe)new fsj("prints the server-global value damage_info_expiration_timer_length"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_SET, (hbe)new fsj("sets the server-global value damage_info_expiration_timer_length"), new aan[]{new aan("damage_info_expiration_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for damage_info_expiration_timer_length"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_PRINT, (hbe)new fsj("prints the server-global value in_area_grace_period_timer_length"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_SET, (hbe)new fsj("sets the server-global value in_area_grace_period_timer_length"), new aan[]{new aan("in_area_grace_period_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for in_area_grace_period_timer_length"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_PRINT, (hbe)new fsj("prints the server-global value action_to_response_delay_timer_length"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_SET, (hbe)new fsj("sets the server-global value action_to_response_delay_timer_length"), new aan[]{new aan("action_to_response_delay_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for action_to_response_delay_timer_length"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_PRINT, (hbe)new fsj("prints the server-global value maximum_damage_before_rogue_threshold"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_SET, (hbe)new fsj("sets the server-global value maximum_damage_before_rogue_threshold"), new aan[]{new aan("maximum_damage_before_rogue_threshold", SFChatCommandParameter$TYPE.DOUBLE, false, new fsj("the new server-global value for maximum_damage_before_rogue_threshold"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_PRINT, (hbe)new fsj("prints the server-global value game_master_rogue_exemption"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_SET, (hbe)new fsj("sets the server-global value game_master_rogue_exemption"), new aan[]{new aan("game_master_rogue_exemption_status", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new server-global value for game_master_rogue_exemption"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_LAWLESS_TILE_STATE_PRINT, (hbe)new fsj("prints the lawless state of a set of tiles"), new aan[]{new aan("tiles", SFChatCommandParameter$TYPE.STRING, false, new fsj("the names of the tiles to print the lawless state of"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_LAWLESS_TILE_STATE_SET, (hbe)new fsj("setst the lawless state of a set of tiles"), new aan[]{new aan("tiles", SFChatCommandParameter$TYPE.STRING, false, new fsj("the names of the tiles to set the lawless state of")), new aan("lawless_state", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the lawless state to set for the tiles"))});
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForAlignment$CommandTypes sFChatProxyForAlignment$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForAlignment$CommandTypes.ordinal(), sFChatProxyForAlignment$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void a(lzl lzl2) {
        if (lzl2.my == null) {
            return;
        }
        this.my = lzl2.my;
    }

    private void d(Object[] objectArray) {
        String string = null;
        if (objectArray.length > 0) {
            string = (String)objectArray[0];
        }
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 1;
        dkv2.cV = string;
        this.a(this.my, dkv2);
    }

    private void bF(Object[] objectArray) {
        String string = null;
        if (objectArray.length > 0) {
            string = (String)objectArray[0];
        }
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 2;
        dkv2.cV = string;
        this.a(this.my, dkv2);
    }

    private void bG(Object[] objectArray) {
        String string = null;
        if (objectArray.length > 0) {
            string = (String)objectArray[0];
        }
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 3;
        dkv2.cV = string;
        this.a(this.my, dkv2);
    }

    private void bH(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 4;
        this.a(this.my, dkv2);
    }

    private void bI(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 5;
        this.a(this.my, dkv2);
    }

    private void bJ(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 6;
        this.a(this.my, dkv2);
    }

    private void bK(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 7;
        this.a(this.my, dkv2);
    }

    private void bL(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 8;
        this.a(this.my, dkv2);
    }

    private void bM(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 9;
        this.a(this.my, dkv2);
    }

    private void bN(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 10;
        this.a(this.my, dkv2);
    }

    private void bO(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 11;
        this.a(this.my, dkv2);
    }

    private void bP(Object[] objectArray) {
        dkv dkv2 = (dkv)this.MessageDelegator.a(23301, this.GUID, this.my);
        dkv2.efk = 12;
        dkv2.cV = (String)objectArray[0];
        this.a(this.my, dkv2);
    }

    private void a(Object[] objectArray) {
        int n2 = ((lth)objectArray[0]).intValue();
        String string = null;
        if (objectArray.length > 1) {
            string = (String)objectArray[1];
        }
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 1;
        huo2.lJT = n2;
        huo2.cV = string;
        this.a(this.my, huo2);
    }

    private void b(Object[] objectArray) {
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        String string = null;
        if (objectArray.length > 1) {
            string = (String)objectArray[1];
        }
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 2;
        huo2.lKA = bl2;
        huo2.cV = string;
        this.a(this.my, huo2);
    }

    private void bQ(Object[] objectArray) {
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        String string = null;
        if (objectArray.length > 1) {
            string = (String)objectArray[1];
        }
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 3;
        huo2.lKA = bl2;
        huo2.cV = string;
        this.a(this.my, huo2);
    }

    private void bR(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 4;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void c(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 5;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void bS(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 6;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void e(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 7;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void bT(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 8;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void bU(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 9;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void bV(Object[] objectArray) {
        double d2 = ((hkv)objectArray[0]).doubleValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 10;
        huo2.hrF = d2;
        this.a(this.my, huo2);
    }

    private void bW(Object[] objectArray) {
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 11;
        huo2.lKA = bl2;
        this.a(this.my, huo2);
    }

    private void bX(Object[] objectArray) {
        huo huo2 = (huo)this.MessageDelegator.a(23302, this.GUID, this.my);
        huo2.efk = 12;
        huo2.cV = (String)objectArray[0];
        huo2.lKA = ((hnz)objectArray[1]).booleanValue();
        this.a(this.my, huo2);
    }
}

