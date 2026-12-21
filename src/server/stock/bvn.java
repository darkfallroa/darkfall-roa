// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.object.interaction.quest.server.SFQuestTextVariables;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class bvn {
    private Random cmN = new Random();
    private static final String cZP = "#";
    private static final Pattern cZQ = Pattern.compile("\\#([a-zA-z]++)\\#");
    private Matcher cZR = null;
    private static final Map cZS = hsj.bwJ();

    public String a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, eew eew2) {
        String string = sFComplexQuestDefinitionNew.QuestStartText;
        return this.a(string, eew2);
    }

    public String a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, aja aja2) {
        String string = sFComplexQuestDefinitionNew.QuestEndText;
        return this.a(string, (eew)aja2);
    }

    public String a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, aja aja2, int n2) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        String string = sFSimpleQuestDefinitionNew.QuestStartText;
        return this.a(string, (eew)aja2);
    }

    public String b(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, aja aja2, int n2) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        String string = sFSimpleQuestDefinitionNew.QuestFinishedText;
        return this.a(string, (eew)aja2);
    }

    public String c(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, aja aja2, int n2) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        String string = sFSimpleQuestDefinitionNew.QuestEndText;
        return this.a(string, (eew)aja2);
    }

    private String a(String string, eew eew2) {
        List list = this.eu(string);
        if (list.isEmpty()) {
            return string;
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String string2 = (String)list.get(i2);
            string = this.a(string2, string, eew2);
        }
        string = string.replaceAll(cZP, "");
        return string;
    }

    private String a(String string, String string2, eew eew2) {
        String string3 = igs.Cq(eew2.kX);
        SFQuestTextVariables sFQuestTextVariables = SFQuestTextVariables.getValueByString(string);
        assert (sFQuestTextVariables != null);
        int n2 = eew2.kS;
        int n3 = eew2.kX;
        switch (sFQuestTextVariables) {
            case PLAYER_NAME: {
                String string4 = eew2.kV + " " + eew2.kW;
                string2 = string2.replaceAll(string, string4);
                break;
            }
            case CHARACTER_RACE: {
                string2 = string2.replaceAll(string, string3);
                break;
            }
            case CLAN_NAME: {
                String string5 = eew2.K;
                string2 = string2.replaceAll(string, string5);
                break;
            }
            case PLAYER_FIRST_NAME: {
                String string6 = eew2.kV;
                string2 = string2.replaceAll(string, string6);
                break;
            }
            case PLAYER_LAST_NAME: {
                String string7 = eew2.kW;
                string2 = string2.replaceAll(string, string7);
                break;
            }
            case MAIN_TITLE: {
                String string8 = eew2.ank;
                string2 = string2.replaceAll(string, string8);
                break;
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
                string2 = string2.replace(string, this.a(string, n3, sFQuestTextVariables));
                break;
            }
            case ALIGNMENT_EVIL_NEGATIVE: 
            case ALIGNMENT_EVIL_POSITIVE: 
            case ALIGNMENT_GOOD_NEGATIVE: 
            case ALIGNMENT_GOOD_POSITIVE: {
                string2 = string2.replace(string, this.b(string, n2, sFQuestTextVariables));
                break;
            }
            case COMPLEX_QUEST_START_TEXT: {
                string2 = string2.replace(string, this.a(string, sFQuestTextVariables));
                break;
            }
            default: {
                string2 = string2.replace(string, "");
            }
        }
        return string2;
    }

    private String a(String string, int n2, SFQuestTextVariables sFQuestTextVariables) {
        int n3 = sFQuestTextVariables.getRaceType();
        assert (n3 != -1);
        if (n3 != n2) {
            return "";
        }
        List list = (List)cZS.get(sFQuestTextVariables.getName());
        if (list == null || list.isEmpty()) {
            return "";
        }
        int n4 = this.cmN.nextInt(list.size() - 1);
        return (String)list.get(n4);
    }

    private String b(String string, int n2, SFQuestTextVariables sFQuestTextVariables) {
        int n3 = sFQuestTextVariables.getAlignmentType();
        assert (n3 != Integer.MAX_VALUE);
        if (n3 >= 0 && n2 < 0) {
            return "";
        }
        if (n3 < 0 && n2 >= 0) {
            return "";
        }
        List list = (List)cZS.get(sFQuestTextVariables.getName());
        if (list == null || list.isEmpty()) {
            return "";
        }
        int n4 = this.cmN.nextInt(list.size() - 1);
        return (String)list.get(n4);
    }

    private String a(String string, SFQuestTextVariables sFQuestTextVariables) {
        List list = (List)cZS.get(sFQuestTextVariables.getName());
        if (list == null || list.isEmpty()) {
            return "";
        }
        int n2 = this.cmN.nextInt(list.size() - 1);
        return (String)list.get(n2);
    }

    private List eu(String string) {
        ArrayList arrayList = kvs.cgy();
        this.cZR = cZQ.matcher(string);
        while (this.cZR.find()) {
            int n2 = this.cZR.groupCount();
            for (int i2 = 1; i2 <= n2; ++i2) {
                arrayList.add(this.cZR.group(i2));
            }
        }
        return arrayList;
    }
}

