// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.interaction.quest.server.SFQuestTextVariables;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGamelogicInfo;

public class cay {
    private Random cba = new Random();
    private static final Map nzq = SFGamelogicInfo.sej();

    public cbk aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, car car2) {
        String string = sFComplexQuestDefinitionNew.QuestStartText;
        return this.aaa(string, car2);
    }

    public cbk aab(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, car car2) {
        String string = sFComplexQuestDefinitionNew.QuestEndText;
        return this.aaa(string, car2);
    }

    public cbk aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, car car2, int n) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n);
        String string = sFSimpleQuestDefinitionNew.QuestStartText;
        return this.aaa(string, car2);
    }

    public cbk aab(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, car car2, int n) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n);
        String string = sFSimpleQuestDefinitionNew.QuestFinishedText;
        return this.aaa(string, car2);
    }

    public cbk aac(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, car car2, int n) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n);
        String string = sFSimpleQuestDefinitionNew.QuestEndText;
        return this.aaa(string, car2);
    }

    public cbk aaa(String string, car car2) {
        String string2 = new nmc(string).fjh();
        List list = cba.alj(string2);
        String[] stringArray = new String[list.size()];
        nlg[] nlgArray = new nlg[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            stringArray[i] = (String)list.get(i);
            nlgArray[i] = this.aab((String)list.get(i), car2);
        }
        return new cbk(new nmc(string), stringArray, nlgArray);
    }

    private nlg aab(String string, car car2) {
        String string2 = SFDarkfallConstants.aal(car2.drn);
        SFQuestTextVariables sFQuestTextVariables = SFQuestTextVariables.getValueByString(string);
        int n = car2.dak;
        int n2 = car2.drn;
        Object var7_7 = null;
        switch (sFQuestTextVariables) {
            case PLAYER_NAME: {
                return new nly(car2.dqz + " " + car2.dra);
            }
            case CHARACTER_RACE: {
                return new nly(string2);
            }
            case CLAN_NAME: {
                return new nly(car2.fjk);
            }
            case PLAYER_FIRST_NAME: {
                return new nly(car2.dqz);
            }
            case PLAYER_LAST_NAME: {
                return new nly(car2.dra);
            }
            case MAIN_TITLE: {
                return new nly(car2.drl);
            }
            case DWARF_NEGATIVE: 
            case DWARF_POSITIVE: 
            case MAHIRIM_NEGATIVE: 
            case MAHIRIM_POSITIVE: 
            case HUMAN_NEGATIVE: 
            case HUMAN_POSITIVE: 
            case ALFAR_NEGATIVE: 
            case ALFAR_POSITIVE: 
            case ORC_NEGATIVE: 
            case ORC_POSITIVE: 
            case ELF_NEGATIVE: 
            case ELF_POSITIVE: {
                return new nly(this.aaa(string, n2, sFQuestTextVariables));
            }
            case ALIGNMENT_EVIL_NEGATIVE: 
            case ALIGNMENT_EVIL_POSITIVE: 
            case ALIGNMENT_GOOD_NEGATIVE: 
            case ALIGNMENT_GOOD_POSITIVE: {
                return new nly(this.aab(string, n, sFQuestTextVariables));
            }
            case COMPLEX_QUEST_START_TEXT: {
                return new nly(this.aaa(string, sFQuestTextVariables));
            }
        }
        nhv.acz("SFQuestTextConverterServer", String.format("Unknown variable %s", string));
        return new nly("");
    }

    private String aaa(String string, int n, SFQuestTextVariables sFQuestTextVariables) {
        int n2 = sFQuestTextVariables.getRaceType();
        assert (n2 != -1);
        if (n2 != n) {
            return "";
        }
        List list = (List)nzq.get(sFQuestTextVariables.getName());
        if (list == null || list.isEmpty()) {
            return "";
        }
        int n3 = this.cba.nextInt(list.size() - 1);
        return (String)list.get(n3);
    }

    private String aab(String string, int n, SFQuestTextVariables sFQuestTextVariables) {
        int n2 = sFQuestTextVariables.getAlignmentType();
        assert (n2 != Integer.MAX_VALUE);
        if (n2 >= 0 && n < 0) {
            return "";
        }
        if (n2 < 0 && n >= 0) {
            return "";
        }
        List list = (List)nzq.get(sFQuestTextVariables.getName());
        if (list == null || list.isEmpty()) {
            return "";
        }
        int n3 = this.cba.nextInt(list.size() - 1);
        return (String)list.get(n3);
    }

    private String aaa(String string, SFQuestTextVariables sFQuestTextVariables) {
        List list = (List)nzq.get(sFQuestTextVariables.getName());
        if (list == null || list.isEmpty()) {
            return "";
        }
        int n = this.cba.nextInt(list.size() - 1);
        return (String)list.get(n);
    }
}

