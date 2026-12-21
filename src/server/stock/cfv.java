// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatCommand$SFChatCommandParameterType;
import spenefett.gamelogic.framework.object.chat.SFChatCommandManager$ParserState;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class cfv
extends esw {
    private Map dCA = kvs.cgJ();

    private final List fh(String string) {
        if (string == null) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        if (string.isEmpty()) {
            return arrayList;
        }
        SFChatCommandManager$ParserState sFChatCommandManager$ParserState = SFChatCommandManager$ParserState.psWhitespace;
        String string2 = "";
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = string.charAt(i2);
            SFChatCommandManager$ParserState sFChatCommandManager$ParserState2 = SFChatCommandManager$ParserState.indicatedStateForCharacter(c2);
            SFChatCommandManager$ParserState sFChatCommandManager$ParserState3 = SFChatCommandManager$ParserState.effectiveNewParserState(sFChatCommandManager$ParserState, sFChatCommandManager$ParserState2);
            if (sFChatCommandManager$ParserState3 != sFChatCommandManager$ParserState) {
                if (!string2.isEmpty() || SFChatCommandManager$ParserState.includeEmptyTokens(sFChatCommandManager$ParserState)) {
                    arrayList.add(string2);
                }
                string2 = "";
                sFChatCommandManager$ParserState = sFChatCommandManager$ParserState3;
                continue;
            }
            if (!SFChatCommandManager$ParserState.includeCharacter(sFChatCommandManager$ParserState, sFChatCommandManager$ParserState2)) continue;
            string2 = string2 + c2;
        }
        if (!string2.isEmpty() || SFChatCommandManager$ParserState.includeEmptyTokens(sFChatCommandManager$ParserState)) {
            arrayList.add(string2);
        }
        return arrayList;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2338: {
                this.a((gvl)sFMessageBase);
                break;
            }
            case 2341: {
                this.a((gpc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final SFPlayerAccessLevelType adn() {
        if (hip.bqA()) {
            return SFPlayerAccessLevelType.ADMIN;
        }
        return hip.acL;
    }

    private void a(gvl gvl2) {
        jpc jpc2 = gvl2.hJY;
        if (jpc2.acL.ordinal() > this.adn().ordinal()) {
            return;
        }
        if (this.dCA.containsKey(jpc2.bmM)) {
            dkh.c(5, "SFChatCommandManager", "handleChatCommandRegisterMessage(): Duplicate registration of " + jpc2);
            assert (false);
            return;
        }
        this.dCA.put(jpc2.bmM, jpc2);
    }

    private void a(gpc gpc2) {
        String string = gpc2.hxp.trim();
        List list = this.fh(string);
        if (list.isEmpty()) {
            dkh.c(5, "SFChatCommandManager", "handleChatInterpretRequestMessage(): Empty line");
            return;
        }
        String string2 = ((String)list.remove(0)).toLowerCase();
        jpc jpc2 = (jpc)this.dCA.get(string2);
        if (jpc2 == null) {
            this.b(gpc2.bmb, eab.eWl.a(new lns(string2)));
            return;
        }
        ArrayList arrayList = kvs.cgy();
        for (ikv ikv2 : jpc2.jNf) {
            Object object;
            if (list.isEmpty()) {
                if (ikv2.ace) continue;
                this.b(gpc2.bmb, eab.eWy.a(new lns(ikv2.Name)));
                return;
            }
            String string3 = null;
            if (ikv2.iVl == SFChatCommand$SFChatCommandParameterType.SINGLE_STRING) {
                string3 = "";
                while (!list.isEmpty()) {
                    string3 = string3 + (String)list.remove(0);
                }
            } else {
                string3 = (String)list.remove(0);
            }
            if ((object = this.a(string3, ikv2.iVl)) != null) continue;
            this.b(gpc2.bmb, eab.eWx.a(new lns(string3), new lns(ikv2.Name), cfv.a(ikv2.iVl), new lns(jpc2.bmM)));
            return;
        }
        if (!list.isEmpty()) {
            this.b(gpc2.bmb, eab.eWw.a(new lns((String)list.get(0))));
            return;
        }
        evi evi2 = (evi)this.MessageDelegator.a(2309, this.getGUID(), jpc2.jNe);
        evi2.fDp = jpc2.ID;
        evi2.bmb = gpc2.bmb;
        evi2.fDq = arrayList.toArray();
        this.MessageDelegator.w(evi2);
    }

    private Object a(String string, SFChatCommand$SFChatCommandParameterType sFChatCommand$SFChatCommandParameterType) {
        try {
            switch (sFChatCommand$SFChatCommandParameterType) {
                case STRING: 
                case SINGLE_STRING: {
                    return string;
                }
                case BOOLEAN: {
                    Boolean bl2 = Boolean.parseBoolean(string);
                    return bl2;
                }
                case DOUBLE: {
                    Double d2 = Double.parseDouble(string);
                    return d2;
                }
                case FLOAT: {
                    Float f2 = Float.valueOf(Float.parseFloat(string));
                    return f2;
                }
                case INTEGER: {
                    Integer n2 = Integer.parseInt(string);
                    return n2;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private void a(String string, hbe hbe2) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{hbe2};
        heu2.bmb = string;
        this.MessageDelegator.w(heu2);
    }

    private void b(String string, hbe hbe2) {
        this.a(string, eab.eWe.a(hbe2));
    }

    public static hbe a(SFChatCommand$SFChatCommandParameterType sFChatCommand$SFChatCommandParameterType) {
        switch (sFChatCommand$SFChatCommandParameterType) {
            case BOOLEAN: {
                return eab.eWH;
            }
            case DOUBLE: {
                return eab.eWI;
            }
            case FLOAT: {
                return eab.eWJ;
            }
            case INTEGER: {
                return eab.eWK;
            }
            case STRING: {
                return eab.eWL;
            }
            case SINGLE_STRING: {
                return eab.eWL;
            }
        }
        assert (false);
        return null;
    }
}

