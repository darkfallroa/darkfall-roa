// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public enum SFChatConstants$GMRaceChannel$GMRace {
    HUMAN,
    DWARF,
    MIRDAIN,
    ORK,
    MAHIRIM,
    ALFAR;


    public int resourceType() {
        switch (this.ordinal()) {
            case 0: {
                return SFResourceConstants.uen;
            }
            case 1: {
                return SFResourceConstants.uem;
            }
            case 2: {
                return SFResourceConstants.uep;
            }
            case 3: {
                return SFResourceConstants.ueq;
            }
            case 4: {
                return SFResourceConstants.ueo;
            }
            case 5: {
                return SFResourceConstants.uel;
            }
        }
        return -1;
    }
}

