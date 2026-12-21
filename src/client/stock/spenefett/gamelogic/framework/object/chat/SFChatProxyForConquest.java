// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.object.chat.SFChatProxyForConquest$Commands;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class SFChatProxyForConquest
extends bkm {
    private boolean kac = false;
    private SFGUID jva = null;

    public SFChatProxyForConquest() {
        super(new bbf(SFChatProxyForConquest.class, bja.jtu, "ChatProxyForConquest", new dao[0], null));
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
    public void cnd() {
        assert (!this.kac);
        super.cnd();
        this.kac = true;
        for (SFChatProxyForConquest$Commands sFChatProxyForConquest$Commands : SFChatProxyForConquest$Commands.values()) {
            if (sFChatProxyForConquest$Commands.isDebugOnly()) continue;
            this.aaa(sFChatProxyForConquest$Commands);
        }
    }

    @Override
    public final void cne() {
        assert (this.kac);
        this.dta();
        super.cne();
        this.kac = false;
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        SFChatProxyForConquest$Commands sFChatProxyForConquest$Commands = SFChatProxyForConquest$Commands.getValueByOrdinal(n);
        switch (sFChatProxyForConquest$Commands.ordinal()) {
            case 0: {
                this.abx(objectArray);
                break;
            }
            case 1: {
                this.aby(objectArray);
                break;
            }
            case 2: {
                this.abz(objectArray);
                break;
            }
            case 3: {
                this.aca(objectArray);
                break;
            }
            case 4: {
                this.acb(objectArray);
                break;
            }
            case 5: {
                this.acc(objectArray);
                break;
            }
            case 6: {
                this.acd(objectArray);
                break;
            }
            case 7: {
                this.ace(objectArray);
                break;
            }
            case 8: {
                this.acf(objectArray);
                break;
            }
            case 9: {
                this.acg(objectArray);
                break;
            }
            case 10: {
                this.ach(objectArray);
                break;
            }
            case 11: {
                this.aci(objectArray);
                break;
            }
            case 12: {
                this.dth();
                break;
            }
            case 13: {
                this.unm();
                break;
            }
            case 14: {
                this.ahx(objectArray);
                break;
            }
            case 15: {
                this.aig(objectArray);
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    private void aaa(SFChatProxyForConquest$Commands sFChatProxyForConquest$Commands) {
        this.aaa(sFChatProxyForConquest$Commands.getMinimumAccessLevel(), sFChatProxyForConquest$Commands.ordinal(), sFChatProxyForConquest$Commands.name().toLowerCase(), sFChatProxyForConquest$Commands.getDescription(), sFChatProxyForConquest$Commands.getParameters());
    }

    private boolean aia(String string) {
        if (string == null) {
            return false;
        }
        return string.toLowerCase().compareTo("true") == 0 || string.toLowerCase().compareTo("false") == 0;
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            return;
        }
        this.jva = ett2.jva;
    }

    private void abx(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).toLowerCase().trim();
        double d = 0.0;
        boolean bl = true;
        if (string2.startsWith("-")) {
            bl = false;
            string2 = string2.replace("-", " ").trim();
        } else if (string2.startsWith("+")) {
            bl = true;
            string2 = string2.replace("+", " ").trim();
        }
        if (string2.contains(":")) {
            int n;
            int n2;
            String[] stringArray = string2.split(":");
            int n3 = n2 = stringArray.length == 3 ? 0 : -1;
            int n4 = stringArray.length == 3 ? 1 : (n = stringArray.length == 2 ? 0 : -1);
            int n5 = stringArray.length == 3 ? 2 : (stringArray.length == 2 ? 1 : 0);
            try {
                int n6 = n2 >= 0 ? Integer.parseInt(stringArray[n2].trim()) : 0;
                int n7 = n >= 0 ? Integer.parseInt(stringArray[n].trim()) : 0;
                int n8 = Integer.parseInt(stringArray[n5].trim());
                d = (double)n6 * 86400.0 + (double)n7 * 3600.0 + (double)n8 * 60.0;
                d *= (double)(bl ? 1 : -1);
            }
            catch (NumberFormatException numberFormatException) {
                this.aac(new nmc("Time Parameter, '" + (String)objectArray[1] + "', Cannot Be Parsed to a Valid Time!"));
                this.aab(new nmc("Time parameter should be in the form [+|-][dd:][hh:]mm or [+|-]x[d|h|m] (default: minutes)!"));
                this.aab(new nmc("E.g. -1:30 or +20m or 1:2:30 or -1d or 45"));
                return;
            }
        }
        double d2 = 60.0;
        if (string2.endsWith("d")) {
            d2 = 86400.0;
            string2 = string2.replace("d", " ").trim();
        } else if (string2.endsWith("h")) {
            d2 = 3600.0;
            string2 = string2.replace("h", " ").trim();
        } else if (string2.endsWith("m")) {
            d2 = 60.0;
            string2 = string2.replace("m", " ").trim();
        }
        try {
            int n = Integer.parseInt(string2);
            d = (double)n * d2;
            d *= (double)(bl ? 1 : -1);
        }
        catch (NumberFormatException numberFormatException) {
            this.aac(new nmc("Time Parameter, '" + (String)objectArray[1] + "', Cannot Be Parsed to a Valid Time!"));
            this.aab(new nmc("Time parameter should be in the form [+|-][dd:][hh:]mm or [+|-]x[d|h|m]!"));
            this.aab(new nmc("E.g. -1:30 or +20m or 1:2:30 or -1d or 45"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(0);
        fdx2.aev(string);
        fdx2.agg(d);
        this.aad(this.jva, fdx2);
    }

    private void aby(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).toLowerCase().trim();
        double d = 0.0;
        if (string2.contains(":")) {
            int n;
            int n2;
            String[] stringArray = string2.split(":");
            int n3 = n2 = stringArray.length == 3 ? 0 : -1;
            int n4 = stringArray.length == 3 ? 1 : (n = stringArray.length == 2 ? 0 : -1);
            int n5 = stringArray.length == 3 ? 2 : (stringArray.length == 2 ? 1 : 0);
            try {
                int n6 = n2 >= 0 ? Integer.parseInt(stringArray[n2].trim()) : 0;
                int n7 = n >= 0 ? Integer.parseInt(stringArray[n].trim()) : 0;
                int n8 = Integer.parseInt(stringArray[n5].trim());
                d = (double)n6 * 86400.0 + (double)n7 * 3600.0 + (double)n8 * 60.0;
            }
            catch (NumberFormatException numberFormatException) {
                this.aac(new nmc("Time Parameter, '" + (String)objectArray[1] + "', Cannot Be Parsed to a Valid Time!"));
                this.aab(new nmc("Time parameter should be in the form [dd:][hh:]mm or x[d|h|m] (default: minutes)!"));
                this.aab(new nmc("E.g. 1:30 or 20m or 1:2:30 or 1d or 45"));
                return;
            }
        }
        double d2 = 60.0;
        if (string2.endsWith("d")) {
            d2 = 86400.0;
            string2 = string2.replace("d", " ").trim();
        } else if (string2.endsWith("h")) {
            d2 = 3600.0;
            string2 = string2.replace("h", " ").trim();
        } else if (string2.endsWith("m")) {
            d2 = 60.0;
            string2 = string2.replace("m", " ").trim();
        }
        try {
            d = (double)Integer.parseInt(string2) * d2;
        }
        catch (NumberFormatException numberFormatException) {
            this.aac(new nmc("Time Parameter, '" + (String)objectArray[1] + "', Cannot Be Parsed to a Valid Time!"));
            this.aab(new nmc("Time parameter should be in the form [dd:][hh:]mm or x[d|h|m] (default: minutes)!"));
            this.aab(new nmc("E.g. 1:30 or 20m or 1:2:30 or 1d or 45"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(1);
        fdx2.aev(string);
        fdx2.agg(d);
        this.aad(this.jva, fdx2);
    }

    private void abz(Object[] objectArray) {
        String string = ((String)objectArray[0]).toLowerCase().trim();
        String string2 = ((String)objectArray[1]).trim();
        SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
        if (sFClanConquestConfig$SettingID == null) {
            this.aac(new nmc("No setting, '" + string + "', Could Be Found!... Setting name parameter must match exactly an ID from the conquest_config.xml file!"));
            return;
        }
        try {
            fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
            fdx2.cma(2);
            fdx2.auy(string);
            switch (sFClanConquestConfig$SettingID.getDataType()) {
                case TIMER: {
                    fdx2.agg(Double.parseDouble(string2));
                    break;
                }
                case INTEGER: {
                    fdx2.cmb(Integer.parseInt(string2));
                    break;
                }
                case FLOAT: {
                    fdx2.aak(Float.parseFloat(string2));
                    break;
                }
                case BOOLEAN: {
                    if (!this.aia(string2)) {
                        this.aac(new nmc("Option value, '" + string2 + "', Cannot Be Parsed to a Valid Boolean!"));
                        return;
                    }
                    fdx2.acc(Boolean.parseBoolean(string2));
                    break;
                }
                case STRING: 
                case INTEGER_ARRAY: 
                case ENUMERATION: {
                    fdx2.ach(string2);
                }
            }
            this.aad(this.jva, fdx2);
        }
        catch (NumberFormatException numberFormatException) {
            this.aac(new nmc("Option value, '" + string2 + "', Cannot Be Parsed to a Valid " + String.valueOf((Object)sFClanConquestConfig$SettingID.getDataType()) + "!"));
            return;
        }
    }

    private void aca(Object[] objectArray) {
        String string = ((String)objectArray[0]).toLowerCase().trim();
        SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(string);
        if (sFClanConquestConfig$SettingID == null) {
            this.aac(new nmc("No option, '" + string + "', Could Be Found!... Option name parameter must match exactly an ID from the conquest_config.xml file!"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(3);
        fdx2.auy(string);
        this.aad(this.jva, fdx2);
    }

    private void ahx(Object[] objectArray) {
        String string;
        String string2 = objectArray.length > 0 && objectArray[0] != null ? ((String)objectArray[0]).trim() : "";
        String string3 = string = objectArray.length > 1 && objectArray[1] != null ? ((String)objectArray[1]).trim() : "";
        if (!string2.isEmpty() && string2.compareToIgnoreCase("status") != 0 && string2.compareToIgnoreCase("me") != 0) {
            string = string2;
            string2 = "status";
        }
        boolean bl = string2.compareToIgnoreCase("me") == 0;
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(bl ? 14 : 13);
        fdx2.ach(bl ? "me" : "status");
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void aig(Object[] objectArray) {
        rrg rrg2 = rrg.cno(objectArray.length > 0 && objectArray[0] != null ? (String)objectArray[0] : null);
        if (!rrg2.isValid()) {
            this.aac(new nmc("Usage: gm_runeconquest <glyph name or tile>  |  gm_runeconquest abort <glyph name or tile>"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(13);
        fdx2.ach("runeconquest");
        fdx2.aev(rrg2.xps());
        this.aad(this.jva, fdx2);
    }

    private void acb(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid clan name!"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(4);
        fdx2.acy(string);
        this.aad(this.jva, fdx2);
    }

    private void acc(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid city name!"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(5);
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void acd(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid clan name!"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(6);
        fdx2.acy(string);
        this.aad(this.jva, fdx2);
    }

    private void ace(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid city name!"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(7);
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void acf(Object[] objectArray) {
        String string;
        String string2 = ((String)objectArray[0]).trim();
        String string3 = string = objectArray.length > 1 ? ((String)objectArray[1]).trim() : null;
        if (string2.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid clan name!"));
            return;
        }
        if (string != null && string.isEmpty()) {
            string = null;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(8);
        fdx2.acy(string2);
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void acg(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid city name!"));
            return;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(9);
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void ach(Object[] objectArray) {
        String string;
        String string2 = ((String)objectArray[0]).trim();
        String string3 = string = objectArray.length > 1 ? ((String)objectArray[1]).trim() : null;
        if (string2.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid clan name!"));
            return;
        }
        if (string != null && string.isEmpty()) {
            string = null;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(10);
        fdx2.acy(string2);
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void aci(Object[] objectArray) {
        String string;
        String string2 = ((String)objectArray[0]).trim();
        String string3 = string = objectArray.length > 1 ? ((String)objectArray[1]).trim() : null;
        if (string2.isEmpty()) {
            this.aac(new nmc("Parameter, '" + (String)objectArray[0] + "', is not a valid clan name!"));
            return;
        }
        if (string != null && string.isEmpty()) {
            string = null;
        }
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(11);
        fdx2.acy(string2);
        fdx2.aev(string);
        this.aad(this.jva, fdx2);
    }

    private void dth() {
        fdx fdx2 = (fdx)this.MessageDelegator.aap(16661, this.GUID, this.jva);
        fdx2.cma(12);
        this.aad(this.jva, fdx2);
    }

    private void unm() {
        cgk cgk2 = (cgk)this.MessageDelegator.kbw().kbs().aad(net.bpbq);
        if (cgk2 == null) {
            this.aac(new nmc("SFBindStoneManagement is not available."));
            return;
        }
        cgk2.unw();
    }
}

