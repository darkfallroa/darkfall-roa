// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForAlignment$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class SFChatProxyForAlignment
extends bja {
    private boolean Initialized = false;
    private SFGUID dgh = null;

    public SFChatProxyForAlignment() {
        super(new bbf(SFChatProxyForAlignment.class, bja.jtu, "ChatProxyForAlignment", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        if (this.dgh == null) {
            return;
        }
        SFChatProxyForAlignment$CommandTypes sFChatProxyForAlignment$CommandTypes = SFChatProxyForAlignment$CommandTypes.values()[n];
        switch (sFChatProxyForAlignment$CommandTypes.ordinal()) {
            case 0: {
                this.aak(objectArray);
                break;
            }
            case 1: {
                this.aaw(objectArray);
                break;
            }
            case 2: {
                this.aal(objectArray);
                break;
            }
            case 3: {
                this.aax(objectArray);
                break;
            }
            case 4: {
                this.aam(objectArray);
                break;
            }
            case 5: {
                this.aay(objectArray);
                break;
            }
            case 6: {
                this.aan(objectArray);
                break;
            }
            case 7: {
                this.aaz(objectArray);
                break;
            }
            case 8: {
                this.aao(objectArray);
                break;
            }
            case 9: {
                this.aba(objectArray);
                break;
            }
            case 10: {
                this.aap(objectArray);
                break;
            }
            case 11: {
                this.abb(objectArray);
                break;
            }
            case 12: {
                this.aaq(objectArray);
                break;
            }
            case 13: {
                this.abc(objectArray);
                break;
            }
            case 14: {
                this.aar(objectArray);
                break;
            }
            case 15: {
                this.abd(objectArray);
                break;
            }
            case 16: {
                this.aas(objectArray);
                break;
            }
            case 17: {
                this.abe(objectArray);
                break;
            }
            case 18: {
                this.aat(objectArray);
                break;
            }
            case 19: {
                this.abf(objectArray);
                break;
            }
            case 20: {
                this.aau(objectArray);
                break;
            }
            case 21: {
                this.abg(objectArray);
                break;
            }
            case 22: {
                this.aav(objectArray);
                break;
            }
            case 23: {
                this.abh(objectArray);
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_01, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_PRINT, new nmc("prints the value of a player's alignment"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to print the alignment value of"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SET, new nmc("sets the value of a player's alignment"), new SFChatCommandParameter[]{new SFChatCommandParameter("alignment_value", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the new value of the player's alignment")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to set the alignment value of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_PRINT, new nmc("prints a player's alignment_suspicious status"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to print the alignment_suspicious status of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_SET, new nmc("sets a player's alignment_suspicious status"), new SFChatCommandParameter[]{new SFChatCommandParameter("alignment_suspicious_status", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the player's alignment_suspicious status")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to set the alignment_suspicious status of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_PERMANENT_PRINT, new nmc("prints a player's alignment_suspicious_permanent status"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to set the alignment_suspicious_permanent status of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_PERMANENT_SET, new nmc("sets a player's alignment_suspicious_permanent status"), new SFChatCommandParameter[]{new SFChatCommandParameter("alignment_suspicious_permanent_status", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the player's alignment_suspicious_permanent status")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to set the alignment_suspicious_permanent status of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_PRINT, new nmc("prints the server-global value alignment_suspicious_initial_timer_length"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_SET, new nmc("sets the server-global value alignment_suspicious_initial_timer_length"), new SFChatCommandParameter[]{new SFChatCommandParameter("alignment_suspicious_initial_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for alignment_suspicious_initial_timer_length"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_PRINT, new nmc("prints the server-global value alignment_suspicious_timer_length"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_SET, new nmc("sets the server-global value alignment_suspicious_timer_length"), new SFChatCommandParameter[]{new SFChatCommandParameter("alignment_suspicious_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for alignment_suspicious_timer_length"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_PRINT, new nmc("prints the server-global value alignment_suspicious_out_of_area_timer_length"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_SET, new nmc("sets the server-global value alignment_suspicious_out_of_area_timer_length"), new SFChatCommandParameter[]{new SFChatCommandParameter("alignment_suspicious_out_of_area_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for alignment_suspicious_out_of_area_timer_length"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_PRINT, new nmc("prints the server-global value damage_info_expiration_timer_length"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_SET, new nmc("sets the server-global value damage_info_expiration_timer_length"), new SFChatCommandParameter[]{new SFChatCommandParameter("damage_info_expiration_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for damage_info_expiration_timer_length"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_PRINT, new nmc("prints the server-global value in_area_grace_period_timer_length"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_SET, new nmc("sets the server-global value in_area_grace_period_timer_length"), new SFChatCommandParameter[]{new SFChatCommandParameter("in_area_grace_period_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for in_area_grace_period_timer_length"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_PRINT, new nmc("prints the server-global value action_to_response_delay_timer_length"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_SET, new nmc("sets the server-global value action_to_response_delay_timer_length"), new SFChatCommandParameter[]{new SFChatCommandParameter("action_to_response_delay_timer_length", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for action_to_response_delay_timer_length"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_PRINT, new nmc("prints the server-global value maximum_damage_before_rogue_threshold"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_SET, new nmc("sets the server-global value maximum_damage_before_rogue_threshold"), new SFChatCommandParameter[]{new SFChatCommandParameter("maximum_damage_before_rogue_threshold", SFChatCommandParameter$TYPE.DOUBLE, false, new nmc("the new server-global value for maximum_damage_before_rogue_threshold"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_PRINT, new nmc("prints the server-global value game_master_rogue_exemption"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_SET, new nmc("sets the server-global value game_master_rogue_exemption"), new SFChatCommandParameter[]{new SFChatCommandParameter("game_master_rogue_exemption_status", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new server-global value for game_master_rogue_exemption"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_LAWLESS_TILE_STATE_PRINT, new nmc("prints the lawless state of a set of tiles"), new SFChatCommandParameter[]{new SFChatCommandParameter("tiles", SFChatCommandParameter$TYPE.STRING, false, new nmc("the names of the tiles to print the lawless state of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAlignment$CommandTypes.ALIGNMENT_LAWLESS_TILE_STATE_SET, new nmc("setst the lawless state of a set of tiles"), new SFChatCommandParameter[]{new SFChatCommandParameter("tiles", SFChatCommandParameter$TYPE.STRING, false, new nmc("the names of the tiles to set the lawless state of")), new SFChatCommandParameter("lawless_state", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the lawless state to set for the tiles"))});
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForAlignment$CommandTypes sFChatProxyForAlignment$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForAlignment$CommandTypes.ordinal(), sFChatProxyForAlignment$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void aaa(ett ett2) {
        if (ett2.dgh == null) {
            return;
        }
        this.dgh = ett2.dgh;
    }

    private void aak(Object[] objectArray) {
        String string = null;
        if (objectArray.length > 0) {
            string = (String)objectArray[0];
        }
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 1;
        emn2.dqb = string;
        this.aad(this.dgh, emn2);
    }

    private void aal(Object[] objectArray) {
        String string = null;
        if (objectArray.length > 0) {
            string = (String)objectArray[0];
        }
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 2;
        emn2.dqb = string;
        this.aad(this.dgh, emn2);
    }

    private void aam(Object[] objectArray) {
        String string = null;
        if (objectArray.length > 0) {
            string = (String)objectArray[0];
        }
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 3;
        emn2.dqb = string;
        this.aad(this.dgh, emn2);
    }

    private void aan(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 4;
        this.aad(this.dgh, emn2);
    }

    private void aao(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 5;
        this.aad(this.dgh, emn2);
    }

    private void aap(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 6;
        this.aad(this.dgh, emn2);
    }

    private void aaq(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 7;
        this.aad(this.dgh, emn2);
    }

    private void aar(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 8;
        this.aad(this.dgh, emn2);
    }

    private void aas(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 9;
        this.aad(this.dgh, emn2);
    }

    private void aat(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 10;
        this.aad(this.dgh, emn2);
    }

    private void aau(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 11;
        this.aad(this.dgh, emn2);
    }

    private void aav(Object[] objectArray) {
        emn emn2 = (emn)this.MessageDelegator.aap(23301, this.GUID, this.dgh);
        emn2.pti = 12;
        emn2.dqb = (String)objectArray[0];
        this.aad(this.dgh, emn2);
    }

    private void aaw(Object[] objectArray) {
        int n = ((ngj)objectArray[0]).sfm();
        String string = null;
        if (objectArray.length > 1) {
            string = (String)objectArray[1];
        }
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 1;
        emo2.afpb = n;
        emo2.dqb = string;
        this.aad(this.dgh, emo2);
    }

    private void aax(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        String string = null;
        if (objectArray.length > 1) {
            string = (String)objectArray[1];
        }
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 2;
        emo2.afpc = bl;
        emo2.dqb = string;
        this.aad(this.dgh, emo2);
    }

    private void aay(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        String string = null;
        if (objectArray.length > 1) {
            string = (String)objectArray[1];
        }
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 3;
        emo2.afpc = bl;
        emo2.dqb = string;
        this.aad(this.dgh, emo2);
    }

    private void aaz(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 4;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void aba(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 5;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void abb(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 6;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void abc(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 7;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void abd(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 8;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void abe(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 9;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void abf(Object[] objectArray) {
        double d = ((nfi)objectArray[0]).sas();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 10;
        emo2.afpd = d;
        this.aad(this.dgh, emo2);
    }

    private void abg(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 11;
        emo2.afpc = bl;
        this.aad(this.dgh, emo2);
    }

    private void abh(Object[] objectArray) {
        emo emo2 = (emo)this.MessageDelegator.aap(23302, this.GUID, this.dgh);
        emo2.pti = 12;
        emo2.dqb = (String)objectArray[0];
        emo2.afpc = ((nek)objectArray[1]).rzh();
        this.aad(this.dgh, emo2);
    }
}

