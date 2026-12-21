// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatCommand;
import spenefett.gamelogic.framework.object.chat.SFChatCommand$SFChatCommandParameterType;
import spenefett.gamelogic.framework.object.chat.SFChatCommandManager$ParserState;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class SFChatCommandManager
extends cgf {
    private Map jqu = ner.rzt();

    private final List ahr(String string) {
        if (string == null) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        if (string.isEmpty()) {
            return arrayList;
        }
        SFChatCommandManager$ParserState sFChatCommandManager$ParserState = SFChatCommandManager$ParserState.psWhitespace;
        Object object = "";
        int n = string.length();
        for (int i = 0; i < n; ++i) {
            char c = string.charAt(i);
            SFChatCommandManager$ParserState sFChatCommandManager$ParserState2 = SFChatCommandManager$ParserState.indicatedStateForCharacter(c);
            SFChatCommandManager$ParserState sFChatCommandManager$ParserState3 = SFChatCommandManager$ParserState.effectiveNewParserState(sFChatCommandManager$ParserState, sFChatCommandManager$ParserState2);
            if (sFChatCommandManager$ParserState3 != sFChatCommandManager$ParserState) {
                if (!((String)object).isEmpty() || SFChatCommandManager$ParserState.includeEmptyTokens(sFChatCommandManager$ParserState)) {
                    arrayList.add(object);
                }
                object = "";
                sFChatCommandManager$ParserState = sFChatCommandManager$ParserState3;
                continue;
            }
            if (!SFChatCommandManager$ParserState.includeCharacter(sFChatCommandManager$ParserState, sFChatCommandManager$ParserState2)) continue;
            object = (String)object + c;
        }
        if (!((String)object).isEmpty() || SFChatCommandManager$ParserState.includeEmptyTokens(sFChatCommandManager$ParserState)) {
            arrayList.add(object);
        }
        return arrayList;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2338: {
                this.aaa((eut)sFMessageBase);
                break;
            }
            case 2341: {
                this.aaa((eur)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final SFPlayerAccessLevelType dso() {
        if (SFDarkfallConfig.cipu) {
            return SFPlayerAccessLevelType.PLAYER;
        }
        if (SFDarkfallConfig.sah()) {
            return SFPlayerAccessLevelType.ADMIN;
        }
        return SFDarkfallConfig.dep;
    }

    private void aaa(eut eut2) {
        SFChatCommand sFChatCommand = eut2.agby;
        if (sFChatCommand.jqi.ordinal() > this.dso().ordinal()) {
            return;
        }
        if (this.jqu.containsKey(sFChatCommand.jqk)) {
            nhv.aav(5, "SFChatCommandManager", "handleChatCommandRegisterMessage(): Duplicate registration of " + String.valueOf(sFChatCommand));
            assert (false);
            return;
        }
        this.jqu.put(sFChatCommand.jqk, sFChatCommand);
    }

    private void aaa(eur eur2) {
        String string = eur2.agbw.trim();
        List list = this.ahr(string);
        if (list.isEmpty()) {
            nhv.aav(5, "SFChatCommandManager", "handleChatInterpretRequestMessage(): Empty line");
            return;
        }
        String string2 = ((String)list.remove(0)).toLowerCase();
        SFChatCommand sFChatCommand = (SFChatCommand)this.jqu.get(string2);
        if (sFChatCommand != null && sFChatCommand.jqi.ordinal() > this.dso().ordinal()) {
            sFChatCommand = null;
        }
        if (sFChatCommand == null) {
            this.aab(eur2.jtj, nfb.bqzq.aad(new nly(string2)));
            return;
        }
        ArrayList arrayList = ner.rzj();
        for (bii bii2 : sFChatCommand.jqn) {
            Object object;
            if (list.isEmpty()) {
                if (bii2.jqs) continue;
                this.aab(eur2.jtj, nfb.brad.aad(new nly(bii2.jqq)));
                return;
            }
            Object object2 = null;
            if (bii2.jqp == SFChatCommand$SFChatCommandParameterType.SINGLE_STRING) {
                object2 = "";
                while (!list.isEmpty()) {
                    object2 = (String)object2 + (String)list.remove(0);
                }
            } else {
                object2 = (String)list.remove(0);
            }
            if ((object = this.aaa((String)object2, bii2.jqp)) != null) continue;
            this.aab(eur2.jtj, nfb.brac.aad(new nly((String)object2), new nly(bii2.jqq), SFChatCommandManager.aaa(bii2.jqp), new nly(sFChatCommand.jqk)));
            return;
        }
        if (!list.isEmpty()) {
            this.aab(eur2.jtj, nfb.brab.aad(new nly((String)list.get(0))));
            return;
        }
        eub eub2 = (eub)this.MessageDelegator.aap(2309, this.getGUID(), sFChatCommand.jqm);
        eub2.agat = sFChatCommand.jqj;
        eub2.jtj = eur2.jtj;
        eub2.jry = arrayList.toArray();
        this.MessageDelegator.abd(eub2);
    }

    private Object aaa(String string, SFChatCommand$SFChatCommandParameterType sFChatCommand$SFChatCommandParameterType) {
        try {
            switch (sFChatCommand$SFChatCommandParameterType) {
                case STRING: 
                case SINGLE_STRING: {
                    return string;
                }
                case BOOLEAN: {
                    Boolean bl = Boolean.parseBoolean(string);
                    return bl;
                }
                case DOUBLE: {
                    Double d = Double.parseDouble(string);
                    return d;
                }
                case FLOAT: {
                    Float f = Float.valueOf(Float.parseFloat(string));
                    return f;
                }
                case INTEGER: {
                    Integer n = Integer.parseInt(string);
                    return n;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private void aaa(String string, nlg nlg2) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nlg2};
        euj2.jtj = string;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(String string, nlg nlg2) {
        this.aaa(string, nfb.bqzd.aad(nlg2));
    }

    public static nlg aaa(SFChatCommand$SFChatCommandParameterType sFChatCommand$SFChatCommandParameterType) {
        switch (sFChatCommand$SFChatCommandParameterType) {
            case BOOLEAN: {
                return nfb.bram;
            }
            case DOUBLE: {
                return nfb.bran;
            }
            case FLOAT: {
                return nfb.brao;
            }
            case INTEGER: {
                return nfb.brap;
            }
            case STRING: {
                return nfb.braq;
            }
            case SINGLE_STRING: {
                return nfb.braq;
            }
        }
        assert (false);
        return null;
    }
}

