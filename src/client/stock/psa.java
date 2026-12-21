// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFVector3;

public class psa {
    public static final String cbfk = "localhost:3306";
    public static final String cbfl = "QuestTest";
    public static final String cbfm = "dev";
    public static final String cbfn = "dfpass";
    public static final String cbfo = "com.mysql.jdbc.Driver";
    private static boolean dls = false;
    private static Connection beks;
    private static Statement bnvp;

    public boolean ruf() {
        return this.acm(cbfm, cbfn);
    }

    private boolean acm(String string, String string2) {
        try {
            if (dls) {
                return true;
            }
            Class.forName(cbfo);
            Properties properties = new Properties();
            properties.put("user", string);
            properties.put("password", string2);
            String string3 = System.getProperty("dev.jdbc.url", "jdbc:mysql://localhost/game");
            beks = DriverManager.getConnection(string3, properties);
            bnvp = beks.createStatement();
            dls = true;
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
        catch (SQLException sQLException) {
            return false;
        }
    }

    public List qnr() {
        ArrayList arrayList = ner.rzj();
        if (!dls) {
            return arrayList;
        }
        arrayList.addAll(this.ucv());
        arrayList.addAll(this.ucw());
        return arrayList;
    }

    public List ucv() {
        ArrayList arrayList = ner.rzj();
        if (!dls) {
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select * from Quests, ComplexQuests where Quests.ID=ComplexQuests.QuestID");
        try {
            ResultSet resultSet = bnvp.executeQuery(stringBuilder.toString());
            SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
            while (resultSet.next()) {
                int n;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = new SFComplexQuestDefinitionNew();
                sFComplexQuestDefinitionNew.Name = resultSet.getString("Name");
                sFComplexQuestDefinitionNew.Type = sFQuestDefinition$QuestTypesArray[resultSet.getInt("Type")];
                sFComplexQuestDefinitionNew.FactionAvatar = resultSet.getString("FactionAvatar");
                sFComplexQuestDefinitionNew.QuestEndClientSpecialEffect = resultSet.getString("QuestEndClientSpecialEffect");
                sFComplexQuestDefinitionNew.QuestEndSourceSpecialEffect = resultSet.getString("QuestEndSourceSpecialEffect");
                sFComplexQuestDefinitionNew.QuestEndTargetSpecialEffect = resultSet.getString("QuestEndTargetSpecialEffect");
                sFComplexQuestDefinitionNew.QuestEndText = resultSet.getString("QuestEndText");
                sFComplexQuestDefinitionNew.QuestStartClientSpecialEffect = resultSet.getString("QuestStartClientSpecialEffect");
                sFComplexQuestDefinitionNew.QuestStartSourceSpecialEffect = resultSet.getString("QuestStartSourceSpecialEffect");
                sFComplexQuestDefinitionNew.QuestStartTargetSpecialEffect = resultSet.getString("QuestStartTargetSpecialEffect");
                sFComplexQuestDefinitionNew.QuestStartText = resultSet.getString("QuestStartText");
                sFComplexQuestDefinitionNew.GloryPointsReward = resultSet.getInt("GloryPointsReward");
                sFComplexQuestDefinitionNew.HighScoreRecording = resultSet.getBoolean("HighScoreRecording");
                sFComplexQuestDefinitionNew.ID = resultSet.getInt("ID");
                sFComplexQuestDefinitionNew.MaxAlignmentRequirement = resultSet.getFloat("MaxAlignmentRequirement");
                sFComplexQuestDefinitionNew.MinAlignmentRequirement = resultSet.getFloat("MinAlignmentRequirement");
                sFComplexQuestDefinitionNew.MinGloryRequirement = resultSet.getFloat("MinGloryRequirement");
                sFComplexQuestDefinitionNew.OneTimeOnly = resultSet.getBoolean("OneTimeOnly");
                sFComplexQuestDefinitionNew.AvailabilityTimeWindow = resultSet.getLong("AvailabilityTimeWindow");
                sFComplexQuestDefinitionNew.RestartIfCancelled = resultSet.getBoolean("RestartIfCancelled");
                sFComplexQuestDefinitionNew.RestartIfFailed = resultSet.getBoolean("RestartIfFailed");
                sFComplexQuestDefinitionNew.RumourLevelReward = resultSet.getInt("RumourLevelReward");
                sFComplexQuestDefinitionNew.ShortDescription = resultSet.getString("ShortDescription");
                sFComplexQuestDefinitionNew.TileLocation = resultSet.getString("TileLocation");
                sFComplexQuestDefinitionNew.Filename = resultSet.getString("Filename");
                sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective = resultSet.getBoolean("SolvedQuestsRequirementSelective");
                sFComplexQuestDefinitionNew.StoryLineName = resultSet.getString("StoryLineQuestName");
                sFComplexQuestDefinitionNew.StoryLineIndex = resultSet.getInt("StoryLineIndex");
                sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber = resultSet.getInt("RequiredSolvedQuestsNumber");
                String string = resultSet.getString("SolvedQuestsRequirement");
                String string2 = resultSet.getString("SkillRequirement");
                String string3 = resultSet.getString("RaceRequirement");
                String string4 = resultSet.getString("SubQuestIDs");
                String string5 = resultSet.getString("RequiredSolvedFactionsQuest");
                sFComplexQuestDefinitionNew.TrainingQuest = resultSet.getBoolean("TrainingQuest");
                StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
                int[] nArray = new int[stringTokenizer.countTokens()];
                int n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    nArray[n2] = n = Integer.parseInt(stringTokenizer.nextToken());
                    ++n2;
                }
                sFComplexQuestDefinitionNew.SolvedQuestsRequirement = nArray;
                stringTokenizer = new StringTokenizer(string4, ",");
                nArray = new int[stringTokenizer.countTokens()];
                n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    nArray[n2] = n = Integer.parseInt(stringTokenizer.nextToken());
                    ++n2;
                }
                sFComplexQuestDefinitionNew.SubQuestIDs = nArray;
                stringTokenizer = new StringTokenizer(string5, ",");
                String[] stringArray = new String[stringTokenizer.countTokens()];
                n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    stringArray[n2] = stringTokenizer.nextToken();
                    ++n2;
                }
                sFComplexQuestDefinitionNew.FactionsRequired = stringArray;
                stringTokenizer = new StringTokenizer(string3, ",");
                stringArray = new String[stringTokenizer.countTokens()];
                n2 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    stringArray[n2] = stringTokenizer.nextToken();
                    ++n2;
                }
                sFComplexQuestDefinitionNew.RaceRequirement = stringArray;
                ArrayList arrayList2 = ner.rzj();
                stringTokenizer = new StringTokenizer(string2, ",");
                while (stringTokenizer.hasMoreTokens()) {
                    String string6 = stringTokenizer.nextToken();
                    StringTokenizer stringTokenizer2 = new StringTokenizer(string6, ":");
                    while (stringTokenizer2.hasMoreTokens()) {
                        String string7 = stringTokenizer2.nextToken();
                        float f = Float.parseFloat(stringTokenizer2.nextToken());
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = sFComplexQuestDefinitionNew;
                        Objects.requireNonNull(sFComplexQuestDefinitionNew2);
                        SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = new SFComplexQuestDefinitionNew$SFSkillRequirement(sFComplexQuestDefinitionNew2);
                        sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName = string7;
                        sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel = f;
                        arrayList2.add(sFComplexQuestDefinitionNew$SFSkillRequirement);
                    }
                }
                sFComplexQuestDefinitionNew.SkillRequirement = arrayList2.toArray(new SFComplexQuestDefinitionNew$SFSkillRequirement[arrayList2.size()]);
                arrayList.add(sFComplexQuestDefinitionNew);
            }
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        return arrayList;
    }

    public List ucw() {
        ArrayList arrayList = ner.rzj();
        if (!dls) {
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select * from Quests, SimpleQuests where Quests.ID=SimpleQuests.QuestID");
        try {
            ResultSet resultSet = bnvp.executeQuery(stringBuilder.toString());
            SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
            while (resultSet.next()) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = new SFSimpleQuestDefinitionNew();
                sFSimpleQuestDefinitionNew.ID = resultSet.getInt("ID");
                sFSimpleQuestDefinitionNew.Filename = resultSet.getString("Filename");
                sFSimpleQuestDefinitionNew.Name = resultSet.getString("Name");
                sFSimpleQuestDefinitionNew.Type = sFQuestDefinition$QuestTypesArray[resultSet.getInt("Type")];
                sFSimpleQuestDefinitionNew.QuestStartText = resultSet.getString("QuestStartText");
                sFSimpleQuestDefinitionNew.QuestEndClientSpecialEffect = resultSet.getString("QuestEndClientSpecialEffect");
                sFSimpleQuestDefinitionNew.QuestEndSourceSpecialEffect = resultSet.getString("QuestEndSourceSpecialEffect");
                sFSimpleQuestDefinitionNew.QuestEndTargetSpecialEffect = resultSet.getString("QuestEndTargetSpecialEffect");
                sFSimpleQuestDefinitionNew.QuestEndText = resultSet.getString("QuestEndText");
                sFSimpleQuestDefinitionNew.QuestStartClientSpecialEffect = resultSet.getString("QuestStartClientSpecialEffect");
                sFSimpleQuestDefinitionNew.QuestStartSourceSpecialEffect = resultSet.getString("QuestStartSourceSpecialEffect");
                sFSimpleQuestDefinitionNew.QuestStartTargetSpecialEffect = resultSet.getString("QuestStartTargetSpecialEffect");
                sFSimpleQuestDefinitionNew.ShortDescription = resultSet.getString("ShortDescription");
                sFSimpleQuestDefinitionNew.TileLocation = resultSet.getString("TileLocation");
                sFSimpleQuestDefinitionNew.SurvivalMode = resultSet.getBoolean("SurvivalMode");
                sFSimpleQuestDefinitionNew.QuestFinishedText = resultSet.getString("QuestFinishedText");
                sFSimpleQuestDefinitionNew.UseSkillMessage = resultSet.getString("UseSkillMessage");
                sFSimpleQuestDefinitionNew.QuestEndNpcName = resultSet.getString("QuestEndNpcName");
                sFSimpleQuestDefinitionNew.ShowMarkerOnTarget = resultSet.getBoolean("ShowMarkerOnTarget");
                sFSimpleQuestDefinitionNew.NonAliveTarget = resultSet.getBoolean("NonAliveTarget");
                sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption = resultSet.getString("QuestEndTargetMarkerCaption");
                sFSimpleQuestDefinitionNew.SkillName = resultSet.getString("SkillName");
                sFSimpleQuestDefinitionNew.QuestDiaryText = resultSet.getString("QuestDiaryText");
                sFSimpleQuestDefinitionNew.LinkedSpawnpoints = resultSet.getBoolean("LinkedSpawnpoints");
                sFSimpleQuestDefinitionNew.OverrideTextProgression = resultSet.getBoolean("OverrideTextProgression");
                sFSimpleQuestDefinitionNew.setChainQuest(resultSet.getBoolean("ChainQuest"));
                sFSimpleQuestDefinitionNew.setTimeLimit(resultSet.getString("TimeLimit"));
                String string = resultSet.getString("Rewards");
                List list = this.aaa(string, sFSimpleQuestDefinitionNew);
                sFSimpleQuestDefinitionNew.Rewards = list.toArray(new SFQuestDefinition$SFRewards[list.size()]);
                String string2 = resultSet.getString("TargetedResources");
                List list2 = this.aab(string2, sFSimpleQuestDefinitionNew);
                sFSimpleQuestDefinitionNew.TargetedResources = list2.toArray(new SFQuestDefinition$SFResourceAndQuantity[list2.size()]);
                String string3 = resultSet.getString("Markers");
                if (string3 != null) {
                    ArrayList arrayList2 = ner.rzj();
                    StringTokenizer stringTokenizer = new StringTokenizer(string3, "|");
                    if (stringTokenizer != null) {
                        while (stringTokenizer.hasMoreTokens()) {
                            String[] stringArray;
                            String string4 = stringTokenizer.nextToken();
                            if (string4 == null || (stringArray = string4.split(":")) == null || stringArray.length < 5) continue;
                            SFQuestMarkerUtil sFQuestMarkerUtil = new SFQuestMarkerUtil();
                            sFQuestMarkerUtil.Caption = stringArray[0];
                            sFQuestMarkerUtil.setFileName(stringArray[1]);
                            sFQuestMarkerUtil.MarkerIconType = stringArray[2];
                            sFQuestMarkerUtil.setMarkerTargetType(stringArray[3]);
                            if (SFVector3.isValid(stringArray[4])) {
                                sFQuestMarkerUtil.setPosition(SFVector3.parseVector3(stringArray[4]));
                            }
                            if (stringArray.length == 6) {
                                try {
                                    sFQuestMarkerUtil.setVisible(Integer.parseInt(stringArray[5]) == 1);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    sFQuestMarkerUtil.setVisible(true);
                                }
                            } else {
                                sFQuestMarkerUtil.setVisible(true);
                            }
                            arrayList2.add(sFQuestMarkerUtil);
                        }
                        sFSimpleQuestDefinitionNew.Markers = arrayList2.toArray(new SFQuestMarkerUtil[arrayList2.size()]);
                    }
                }
                arrayList.add(sFSimpleQuestDefinitionNew);
            }
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        return arrayList;
    }

    private List aaa(String string, SFQuestDefinition sFQuestDefinition) {
        ArrayList arrayList = ner.rzj();
        if (string == null) {
            return arrayList;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        while (stringTokenizer.hasMoreTokens()) {
            String string2 = stringTokenizer.nextToken();
            StringTokenizer stringTokenizer2 = new StringTokenizer(string2, ":");
            while (stringTokenizer2.hasMoreTokens()) {
                String string3 = stringTokenizer2.nextToken();
                String string4 = stringTokenizer2.nextToken();
                if (string4.contains(".")) {
                    string4 = string4.substring(0, string4.indexOf("."));
                }
                int n = Integer.parseInt(string4);
                SFQuestDefinition sFQuestDefinition2 = sFQuestDefinition;
                Objects.requireNonNull(sFQuestDefinition2);
                SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = new SFQuestDefinition$SFRewards(sFQuestDefinition2);
                sFQuestDefinition$SFRewards.ResourceName = string3;
                sFQuestDefinition$SFRewards.Amount = n;
                try {
                    float f;
                    sFQuestDefinition$SFRewards.Probability = f = Float.parseFloat(stringTokenizer2.nextToken());
                }
                catch (NoSuchElementException noSuchElementException) {
                    sFQuestDefinition$SFRewards.Probability = 1.0f;
                }
                arrayList.add(sFQuestDefinition$SFRewards);
            }
        }
        return arrayList;
    }

    private List aab(String string, SFQuestDefinition sFQuestDefinition) {
        ArrayList arrayList = ner.rzj();
        if (string == null) {
            return arrayList;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(string, ",");
        while (stringTokenizer.hasMoreTokens()) {
            String string2 = stringTokenizer.nextToken();
            StringTokenizer stringTokenizer2 = new StringTokenizer(string2, ":");
            while (stringTokenizer2.hasMoreTokens()) {
                String string3 = stringTokenizer2.nextToken();
                String string4 = stringTokenizer2.nextToken();
                if (string4.contains(".")) {
                    string4 = string4.substring(0, string4.indexOf("."));
                }
                int n = Integer.parseInt(string4);
                SFQuestDefinition sFQuestDefinition2 = sFQuestDefinition;
                Objects.requireNonNull(sFQuestDefinition2);
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = new SFQuestDefinition$SFResourceAndQuantity(sFQuestDefinition2);
                sFQuestDefinition$SFResourceAndQuantity.ResourceName = string3;
                sFQuestDefinition$SFResourceAndQuantity.Amount = n;
                try {
                    int n2;
                    sFQuestDefinition$SFResourceAndQuantity.LeastTargets = n2 = Integer.parseInt(stringTokenizer2.nextToken());
                }
                catch (NoSuchElementException noSuchElementException) {
                    sFQuestDefinition$SFResourceAndQuantity.LeastTargets = -1;
                }
                arrayList.add(sFQuestDefinition$SFResourceAndQuantity);
            }
        }
        return arrayList;
    }

    public void aab(SFQuestDefinition sFQuestDefinition) {
        boolean bl = true;
        if (sFQuestDefinition.ID == 0) {
            bl = false;
        }
        if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            this.aaa((SFComplexQuestDefinitionNew)sFQuestDefinition, bl);
        } else {
            this.aaa((SFSimpleQuestDefinitionNew)sFQuestDefinition, bl);
        }
    }

    private void aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, boolean bl) {
        CharSequence charSequence;
        int n;
        int n2;
        int n3;
        this.aaa((SFQuestDefinition)sFComplexQuestDefinitionNew, bl);
        if (!bl) {
            sFComplexQuestDefinitionNew.ID = this.aac(sFComplexQuestDefinitionNew);
        }
        assert (sFComplexQuestDefinitionNew.ID > 0);
        Object object = "";
        Object object2 = "";
        Object object3 = "";
        Object object4 = "";
        Object object5 = "";
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i = 0; i < nArray.length; ++i) {
            if (((String)object3).length() != 0) {
                object3 = (String)object3 + ",";
            }
            n3 = nArray[i];
            object3 = (String)object3 + Integer.toString(n3);
        }
        int[] nArray2 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
        for (n3 = 0; n3 < nArray2.length; ++n3) {
            if (((String)object).length() != 0) {
                object = (String)object + ",";
            }
            n2 = nArray2[n3];
            object = (String)object + Integer.toString(n2);
        }
        String[] stringArray = sFComplexQuestDefinitionNew.RaceRequirement;
        for (n2 = 0; n2 < stringArray.length; ++n2) {
            if (((String)object4).length() != 0) {
                object4 = (String)object4 + ",";
            }
            String string = stringArray[n2];
            object4 = (String)object4 + string;
        }
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        for (int i = 0; i < sFComplexQuestDefinitionNew$SFSkillRequirementArray.length; ++i) {
            if (((String)object5).length() != 0) {
                object5 = (String)object5 + ",";
            }
            SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew$SFSkillRequirementArray[i];
            object5 = (String)object5 + sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName + ":" + Float.toString(sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel);
        }
        String[] stringArray2 = sFComplexQuestDefinitionNew.FactionsRequired;
        for (n = 0; n < stringArray2.length; ++n) {
            if (((String)object2).length() != 0) {
                object2 = (String)object2 + ",";
            }
            charSequence = stringArray2[n];
            object2 = (String)object2 + (String)charSequence;
        }
        n = sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber;
        if (bl) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("DELETE from ComplexQuests where QuestID = " + sFComplexQuestDefinitionNew.ID);
            bnvp.executeUpdate(((StringBuilder)charSequence).toString());
        }
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("INSERT into ComplexQuests (QuestID,RumourLevelReward,GloryPointsReward,FactionAvatar,OneTimeOnly,AvailabilityTimeWindow,RestartIfFailed,RestartIfCancelled,HighScoreRecording,MinGloryRequirement,MinAlignmentRequirement,MaxAlignmentRequirement,SolvedQuestsRequirement,SolvedQuestsRequirementSelective,RaceRequirement,SkillRequirement,SubQuestIDs,RequiredSolvedFactionsQuest,RequiredSolvedQuestsNumber,StoryLineQuestName,StoryLineIndex,TrainingQuest");
        ((StringBuilder)charSequence).append(") VALUES (");
        ((StringBuilder)charSequence).append("\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.ID);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.RumourLevelReward);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.GloryPointsReward);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.FactionAvatar);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.OneTimeOnly);
        ((StringBuilder)charSequence).append(",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.AvailabilityTimeWindow);
        ((StringBuilder)charSequence).append(",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.RestartIfFailed);
        ((StringBuilder)charSequence).append(",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.RestartIfCancelled);
        ((StringBuilder)charSequence).append(",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.HighScoreRecording);
        ((StringBuilder)charSequence).append(",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.MinGloryRequirement);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.MinAlignmentRequirement);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.MaxAlignmentRequirement);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective);
        ((StringBuilder)charSequence).append(",\"");
        ((StringBuilder)charSequence).append((String)object4);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append((String)object5);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append((String)object3);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(n);
        ((StringBuilder)charSequence).append(",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.StoryLineName);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.StoryLineIndex);
        ((StringBuilder)charSequence).append(",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.TrainingQuest);
        ((StringBuilder)charSequence).append(");");
        int n4 = bnvp.executeUpdate(((StringBuilder)charSequence).toString());
    }

    private void aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, boolean bl) {
        Object object;
        this.aaa((SFQuestDefinition)sFSimpleQuestDefinitionNew, bl);
        if (!bl) {
            sFSimpleQuestDefinitionNew.ID = this.aac(sFSimpleQuestDefinitionNew);
        }
        assert (sFSimpleQuestDefinitionNew.ID > 0);
        Object object2 = "";
        Object object3 = "";
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        for (int i = 0; i < sFQuestDefinition$SFRewardsArray.length; ++i) {
            if (((String)object2).length() != 0) {
                object2 = (String)object2 + ",";
            }
            SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i];
            object2 = (String)object2 + sFQuestDefinition$SFRewards.ResourceName + ":" + Integer.toString(sFQuestDefinition$SFRewards.Amount) + ":" + Float.toString(sFQuestDefinition$SFRewards.Probability);
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            if (((String)object3).length() != 0) {
                object3 = (String)object3 + ",";
            }
            object = sFQuestDefinition$SFResourceAndQuantityArray[i];
            object3 = (String)object3 + object.ResourceName + ":" + Integer.toString(object.Amount) + ":" + Integer.toString(object.LeastTargets);
        }
        Object object4 = "";
        object = sFSimpleQuestDefinitionNew.Markers;
        if (object != null) {
            for (int i = 0; i < ((SFQuestMarkerUtil[])object).length; ++i) {
                SFQuestMarkerUtil sFQuestMarkerUtil = object[i];
                object4 = (String)object4 + sFQuestMarkerUtil.Caption + ":" + sFQuestMarkerUtil.getFileName() + ":" + sFQuestMarkerUtil.MarkerIconType + ":" + sFQuestMarkerUtil.getMarkerTargetType() + ":" + String.valueOf(sFQuestMarkerUtil.getPosition()) + ":" + (sFQuestMarkerUtil.isVisible() ? 1 : 0) + "|";
            }
        }
        if (((String)object4).endsWith("|")) {
            object4 = ((String)object4).substring(0, ((String)object4).length() - 1);
        }
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from SimpleQuests where QuestID = " + sFSimpleQuestDefinitionNew.ID);
            bnvp.executeUpdate(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INSERT SimpleQuests (QuestID,TargetedResources,SkillName,TimeLimit,QuestEndNpcName,QuestEndTargetMarkerCaption,ShowMarkerOnTarget,NonAliveTarget,Rewards,QuestDiaryText,QuestFinishedText,UseSkillMessage,OverrideTextProgression,ChainQuest,SurvivalMode,Markers,LinkedSpawnpoints");
        stringBuilder.append(") VALUES (");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.ID);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append((String)object3);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.SkillName);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.getTimeLimit());
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.QuestEndNpcName);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.QuestEndTargetMarkerCaption);
        stringBuilder.append("\",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.ShowMarkerOnTarget);
        stringBuilder.append(",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.NonAliveTarget);
        stringBuilder.append(",");
        stringBuilder.append("\"");
        stringBuilder.append((String)object2);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.QuestDiaryText);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.QuestFinishedText);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.UseSkillMessage);
        stringBuilder.append("\",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.OverrideTextProgression);
        stringBuilder.append(",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.isChainQuest());
        stringBuilder.append(",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.SurvivalMode);
        stringBuilder.append(",");
        stringBuilder.append("\"");
        stringBuilder.append((String)object4);
        stringBuilder.append("\",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.LinkedSpawnpoints);
        stringBuilder.append(");");
        int n = bnvp.executeUpdate(stringBuilder.toString());
    }

    private int aac(SFQuestDefinition sFQuestDefinition) {
        int n = -1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select ID from QuestTest.Quests where Name=\"");
        stringBuilder.append(sFQuestDefinition.Name);
        stringBuilder.append("\";");
        try {
            ResultSet resultSet = bnvp.executeQuery(stringBuilder.toString());
            while (resultSet.next()) {
                n = resultSet.getInt("ID");
            }
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        return n;
    }

    private void aaa(SFQuestDefinition sFQuestDefinition, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        if (bl) {
            stringBuilder.append("REPLACE ");
        } else {
            stringBuilder.append("INSERT ");
        }
        stringBuilder.append("into Quests (Name,Type,QuestStartText,QuestStartSourceSpecialEffect,QuestStartTargetSpecialEffect,QuestStartClientSpecialEffect,QuestEndText,QuestEndSourceSpecialEffect,QuestEndTargetSpecialEffect,QuestEndClientSpecialEffect,Comment,ShortDescription,TileLocation,Filename");
        if (bl) {
            stringBuilder.append(",ID");
        }
        stringBuilder.append(") VALUES (");
        stringBuilder.append("\"");
        stringBuilder.append(sFQuestDefinition.Name);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.Type.ordinal());
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestStartText);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestStartSourceSpecialEffect);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestStartTargetSpecialEffect);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestStartClientSpecialEffect);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestEndText);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestEndSourceSpecialEffect);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestEndTargetSpecialEffect);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.QuestEndClientSpecialEffect);
        stringBuilder.append("\",\"");
        stringBuilder.append("no comment");
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.ShortDescription);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.TileLocation);
        stringBuilder.append("\",\"");
        stringBuilder.append(sFQuestDefinition.Filename);
        if (bl) {
            stringBuilder.append("\",\"");
            stringBuilder.append(sFQuestDefinition.ID);
        }
        stringBuilder.append("\");");
        int n = bnvp.executeUpdate(stringBuilder.toString());
    }

    public int edy(int n) {
        StringBuilder stringBuilder;
        int n2 = 0;
        if (!dls) {
            return -1;
        }
        try {
            stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from Quests WHERE ID=" + Integer.toString(n));
            n2 += bnvp.executeUpdate(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from ComplexQuests WHERE QuestID=" + Integer.toString(n));
            n2 += bnvp.executeUpdate(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from SimpleQuests WHERE QuestID=" + Integer.toString(n));
        }
        catch (SQLException sQLException) {
            sQLException.printStackTrace();
            return -1;
        }
        return n2 += bnvp.executeUpdate(stringBuilder.toString());
    }
}

