// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel$GMRace;

public enum SFChatConstants$GMRaceChannel {
    HUMAN(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_HUMAN, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Human", "race_human", "say_race_human", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.HUMAN}),
    DWARF(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_DWARF, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Dwarf", "race_dwarf", "say_race_dwarf", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.DWARF}),
    MIRDAIN(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_MIRDAIN, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Mirdain", "race_mirdain", "say_race_mirdain", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.MIRDAIN}),
    ORK(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ORK, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Ork", "race_ork", "say_race_ork", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.ORK}),
    MAHIRIM(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_MAHIRIM, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Mahirim", "race_mahirim", "say_race_mahirim", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.MAHIRIM}),
    ALFAR(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALFAR, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Alfar", "race_alfar", "say_race_alfar", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.ALFAR}),
    MDH(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE_MDH, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE, "Trinity", "race_alliance_mdh", "say_ra_trinity", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.MIRDAIN, SFChatConstants$GMRaceChannel$GMRace.DWARF, SFChatConstants$GMRaceChannel$GMRace.HUMAN}),
    MO(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE_MO, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE, "Savages", "race_alliance_mo", "say_ra_savages", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.MAHIRIM, SFChatConstants$GMRaceChannel$GMRace.ORK}),
    ARA(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE_ARA, SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, "Nagast", "race_alliance_ara", "say_ra_nagast", new SFChatConstants$GMRaceChannel$GMRace[]{SFChatConstants$GMRaceChannel$GMRace.ALFAR});

    public final SFChatConstants$ChatMessageTarget Target;
    public final SFChatConstants$ChatMessageTarget DeliverAs;
    public final String Label;
    public final String CategoryKey;
    public final String Command;
    public final SFChatConstants$GMRaceChannel$GMRace[] Races;
    private final boolean Alliance;
    private static final SFChatConstants$GMRaceChannel[] VALUES;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatConstants$GMRaceChannel(String string, String string2, String string3, SFChatConstants$GMRaceChannel$GMRace ... sFChatConstants$GMRaceChannel$GMRaceArray) {
        void var8_6;
        void var7_5;
        this.Target = string;
        this.DeliverAs = string2;
        this.Label = string3;
        this.CategoryKey = sFChatConstants$GMRaceChannel$GMRaceArray;
        this.Command = var7_5;
        this.Races = var8_6;
        this.Alliance = this.name().equals("MDH") || this.name().equals("MO") || this.name().equals("ARA");
    }

    public boolean isAlliance() {
        return this.Alliance;
    }

    public boolean isAvailable() {
        return this.Alliance || SFChatConstants.RaceChatEnabled;
    }

    public SFChatConstants$ChatMessageTarget deliverTarget() {
        if (!SFChatConstants.RaceChatEnabled && this.DeliverAs == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE && this.Alliance) {
            return SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE;
        }
        return this.DeliverAs;
    }

    public String displayTarget() {
        return (this.isAlliance() ? "Race Alliance " : "Race ") + this.Label;
    }

    public static SFChatConstants$GMRaceChannel forRace(int n) {
        for (SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel : VALUES) {
            if (sFChatConstants$GMRaceChannel.isAlliance() || sFChatConstants$GMRaceChannel.Races[0].resourceType() != n) continue;
            return sFChatConstants$GMRaceChannel;
        }
        return null;
    }

    public static SFChatConstants$GMRaceChannel forAlliance(int n) {
        for (SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel : VALUES) {
            if (!sFChatConstants$GMRaceChannel.isAlliance()) continue;
            for (SFChatConstants$GMRaceChannel$GMRace sFChatConstants$GMRaceChannel$GMRace : sFChatConstants$GMRaceChannel.Races) {
                if (sFChatConstants$GMRaceChannel$GMRace.resourceType() != n) continue;
                return sFChatConstants$GMRaceChannel;
            }
        }
        return null;
    }

    public int[] raceResourceTypes() {
        int[] nArray = new int[this.Races.length];
        for (int i = 0; i < this.Races.length; ++i) {
            nArray[i] = this.Races[i].resourceType();
        }
        return nArray;
    }

    public static SFChatConstants$GMRaceChannel forTarget(int n) {
        for (SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel : VALUES) {
            if (sFChatConstants$GMRaceChannel.Target.ordinal() != n) continue;
            return sFChatConstants$GMRaceChannel;
        }
        return null;
    }

    static {
        VALUES = SFChatConstants$GMRaceChannel.values();
    }
}

