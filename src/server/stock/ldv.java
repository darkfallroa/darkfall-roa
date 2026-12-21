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

public class ldv {
    public static final String kTj = "styx.office.aventurine.gr";
    public static final String kTk = "QuestTest";
    public static final String kTl = "questadmin";
    public static final String kTm = "worldbuilder";
    public static final String kTn = "com.mysql.jdbc.Driver";
    private static boolean inP = false;
    private static Connection kTo;
    private static Statement kTp;

    public boolean cjN() {
        return this.af(kTl, kTm);
    }

    private boolean af(String string, String string2) {
        try {
            if (inP) {
                return true;
            }
            Class.forName(kTn);
            Properties properties = new Properties();
            properties.put("user", string);
            properties.put("password", string2);
            String string3 = System.getProperty("dev.jdbc.url", "jdbc:mysql://localhost/game");
            kTo = DriverManager.getConnection(string3, properties);
            kTp = kTo.createStatement();
            inP = true;
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
        catch (SQLException sQLException) {
            return false;
        }
    }

    public List MT() {
        ArrayList arrayList = kvs.cgy();
        if (!inP) {
            return arrayList;
        }
        arrayList.addAll(this.ckB());
        arrayList.addAll(this.ckC());
        return arrayList;
    }

    public List ckB() {
        ArrayList arrayList = kvs.cgy();
        if (!inP) {
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select * from Quests, ComplexQuests where ID=QuestID");
        try {
            ResultSet resultSet = kTp.executeQuery(stringBuilder.toString());
            SFQuestDefinition$QuestTypes[] sFQuestDefinition$QuestTypesArray = SFQuestDefinition$QuestTypes.values();
            while (resultSet.next()) {
                int n2;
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
                int n3 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    nArray[n3] = n2 = Integer.parseInt(stringTokenizer.nextToken());
                    ++n3;
                }
                sFComplexQuestDefinitionNew.SolvedQuestsRequirement = nArray;
                stringTokenizer = new StringTokenizer(string4, ",");
                nArray = new int[stringTokenizer.countTokens()];
                n3 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    nArray[n3] = n2 = Integer.parseInt(stringTokenizer.nextToken());
                    ++n3;
                }
                sFComplexQuestDefinitionNew.SubQuestIDs = nArray;
                stringTokenizer = new StringTokenizer(string5, ",");
                String[] stringArray = new String[stringTokenizer.countTokens()];
                n3 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    stringArray[n3] = stringTokenizer.nextToken();
                    ++n3;
                }
                sFComplexQuestDefinitionNew.FactionsRequired = stringArray;
                stringTokenizer = new StringTokenizer(string3, ",");
                stringArray = new String[stringTokenizer.countTokens()];
                n3 = 0;
                while (stringTokenizer.hasMoreTokens()) {
                    stringArray[n3] = stringTokenizer.nextToken();
                    ++n3;
                }
                sFComplexQuestDefinitionNew.RaceRequirement = stringArray;
                ArrayList arrayList2 = kvs.cgy();
                stringTokenizer = new StringTokenizer(string2, ",");
                while (stringTokenizer.hasMoreTokens()) {
                    String string6 = stringTokenizer.nextToken();
                    StringTokenizer stringTokenizer2 = new StringTokenizer(string6, ":");
                    while (stringTokenizer2.hasMoreTokens()) {
                        String string7 = stringTokenizer2.nextToken();
                        float f2 = Float.parseFloat(stringTokenizer2.nextToken());
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = sFComplexQuestDefinitionNew;
                        sFComplexQuestDefinitionNew2.getClass();
                        SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = new SFComplexQuestDefinitionNew$SFSkillRequirement(sFComplexQuestDefinitionNew2);
                        sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName = string7;
                        sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel = f2;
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

    public List ckC() {
        ArrayList arrayList = kvs.cgy();
        if (!inP) {
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select * from Quests, SimpleQuests where ID=QuestID");
        try {
            ResultSet resultSet = kTp.executeQuery(stringBuilder.toString());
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
                List list = this.a(string, sFSimpleQuestDefinitionNew);
                sFSimpleQuestDefinitionNew.Rewards = list.toArray(new SFQuestDefinition$SFRewards[list.size()]);
                String string2 = resultSet.getString("TargetedResources");
                List list2 = this.b(string2, sFSimpleQuestDefinitionNew);
                sFSimpleQuestDefinitionNew.TargetedResources = list2.toArray(new SFQuestDefinition$SFResourceAndQuantity[list2.size()]);
                String string3 = resultSet.getString("Markers");
                if (string3 != null) {
                    ArrayList arrayList2 = kvs.cgy();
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

    private List a(String string, SFQuestDefinition sFQuestDefinition) {
        ArrayList arrayList = kvs.cgy();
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
                int n2 = Integer.parseInt(string4);
                SFQuestDefinition sFQuestDefinition2 = sFQuestDefinition;
                sFQuestDefinition2.getClass();
                SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = new SFQuestDefinition$SFRewards(sFQuestDefinition2);
                sFQuestDefinition$SFRewards.ResourceName = string3;
                sFQuestDefinition$SFRewards.Amount = n2;
                try {
                    float f2;
                    sFQuestDefinition$SFRewards.Probability = f2 = Float.parseFloat(stringTokenizer2.nextToken());
                }
                catch (NoSuchElementException noSuchElementException) {
                    sFQuestDefinition$SFRewards.Probability = 1.0f;
                }
                arrayList.add(sFQuestDefinition$SFRewards);
            }
        }
        return arrayList;
    }

    private List b(String string, SFQuestDefinition sFQuestDefinition) {
        ArrayList arrayList = kvs.cgy();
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
                int n2 = Integer.parseInt(string4);
                SFQuestDefinition sFQuestDefinition2 = sFQuestDefinition;
                sFQuestDefinition2.getClass();
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = new SFQuestDefinition$SFResourceAndQuantity(sFQuestDefinition2);
                sFQuestDefinition$SFResourceAndQuantity.ResourceName = string3;
                sFQuestDefinition$SFResourceAndQuantity.Amount = n2;
                try {
                    int n3;
                    sFQuestDefinition$SFResourceAndQuantity.LeastTargets = n3 = Integer.parseInt(stringTokenizer2.nextToken());
                }
                catch (NoSuchElementException noSuchElementException) {
                    sFQuestDefinition$SFResourceAndQuantity.LeastTargets = -1;
                }
                arrayList.add(sFQuestDefinition$SFResourceAndQuantity);
            }
        }
        return arrayList;
    }

    public void d(SFQuestDefinition sFQuestDefinition) {
        boolean bl2 = true;
        if (sFQuestDefinition.ID == 0) {
            bl2 = false;
        }
        if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            this.a((SFComplexQuestDefinitionNew)sFQuestDefinition, bl2);
        } else {
            this.a((SFSimpleQuestDefinitionNew)sFQuestDefinition, bl2);
        }
    }

    private void a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, boolean bl2) {
        CharSequence charSequence;
        int n2;
        int n3;
        int n4;
        this.a((SFQuestDefinition)sFComplexQuestDefinitionNew, bl2);
        if (!bl2) {
            sFComplexQuestDefinitionNew.ID = this.e(sFComplexQuestDefinitionNew);
        }
        assert (sFComplexQuestDefinitionNew.ID > 0);
        String string = "";
        String string2 = "";
        String string3 = "";
        String string4 = "";
        String string5 = "";
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (string3.length() != 0) {
                string3 = string3 + ",";
            }
            n4 = nArray[i2];
            string3 = string3 + Integer.toString(n4);
        }
        int[] nArray2 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
        for (n4 = 0; n4 < nArray2.length; ++n4) {
            if (string.length() != 0) {
                string = string + ",";
            }
            n3 = nArray2[n4];
            string = string + Integer.toString(n3);
        }
        String[] stringArray = sFComplexQuestDefinitionNew.RaceRequirement;
        for (n3 = 0; n3 < stringArray.length; ++n3) {
            if (string4.length() != 0) {
                string4 = string4 + ",";
            }
            String string6 = stringArray[n3];
            string4 = string4 + string6;
        }
        SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
        for (int i3 = 0; i3 < sFComplexQuestDefinitionNew$SFSkillRequirementArray.length; ++i3) {
            if (string5.length() != 0) {
                string5 = string5 + ",";
            }
            SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew$SFSkillRequirementArray[i3];
            string5 = string5 + sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName + ":" + Float.toString(sFComplexQuestDefinitionNew$SFSkillRequirement.MinLevel);
        }
        String[] stringArray2 = sFComplexQuestDefinitionNew.FactionsRequired;
        for (n2 = 0; n2 < stringArray2.length; ++n2) {
            if (string2.length() != 0) {
                string2 = string2 + ",";
            }
            charSequence = stringArray2[n2];
            string2 = string2 + (String)charSequence;
        }
        n2 = sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber;
        charSequence = new StringBuilder();
        if (bl2) {
            ((StringBuilder)charSequence).append("REPLACE ");
        } else {
            ((StringBuilder)charSequence).append("INSERT ");
        }
        ((StringBuilder)charSequence).append("into ComplexQuests (QuestID,RumourLevelReward,GloryPointsReward,FactionAvatar,OneTimeOnly,AvailabilityTimeWindow,RestartIfFailed,RestartIfCancelled,HighScoreRecording,MinGloryRequirement,MinAlignmentRequirement,MaxAlignmentRequirement,SolvedQuestsRequirement,SolvedQuestsRequirementSelective,RaceRequirement,SkillRequirement,SubQuestIDs,RequiredSolvedFactionsQuest,RequiredSolvedQuestsNumber,StoryLineQuestName,StoryLineIndex,TrainingQuest");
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
        ((StringBuilder)charSequence).append(string);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective);
        ((StringBuilder)charSequence).append(",\"");
        ((StringBuilder)charSequence).append(string4);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(string5);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append("\",\"");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(n2);
        ((StringBuilder)charSequence).append(",\"");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.StoryLineName);
        ((StringBuilder)charSequence).append("\",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.StoryLineIndex);
        ((StringBuilder)charSequence).append(",");
        ((StringBuilder)charSequence).append(sFComplexQuestDefinitionNew.TrainingQuest);
        ((StringBuilder)charSequence).append(");");
        int n5 = kTp.executeUpdate(((StringBuilder)charSequence).toString());
    }

    private void a(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, boolean bl2) {
        Object object;
        this.a((SFQuestDefinition)sFSimpleQuestDefinitionNew, bl2);
        if (!bl2) {
            sFSimpleQuestDefinitionNew.ID = this.e(sFSimpleQuestDefinitionNew);
        }
        assert (sFSimpleQuestDefinitionNew.ID > 0);
        String string = "";
        String string2 = "";
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        for (int i2 = 0; i2 < sFQuestDefinition$SFRewardsArray.length; ++i2) {
            if (string.length() != 0) {
                string = string + ",";
            }
            SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i2];
            string = string + sFQuestDefinition$SFRewards.ResourceName + ":" + Integer.toString(sFQuestDefinition$SFRewards.Amount) + ":" + Float.toString(sFQuestDefinition$SFRewards.Probability);
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i3 = 0; i3 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i3) {
            if (string2.length() != 0) {
                string2 = string2 + ",";
            }
            object = sFQuestDefinition$SFResourceAndQuantityArray[i3];
            string2 = string2 + object.ResourceName + ":" + Integer.toString(object.Amount) + ":" + Integer.toString(object.LeastTargets);
        }
        String string3 = "";
        object = sFSimpleQuestDefinitionNew.Markers;
        if (object != null) {
            for (int i4 = 0; i4 < ((SFQuestMarkerUtil[])object).length; ++i4) {
                SFQuestMarkerUtil sFQuestMarkerUtil = object[i4];
                string3 = string3 + sFQuestMarkerUtil.Caption + ":" + sFQuestMarkerUtil.getFileName() + ":" + sFQuestMarkerUtil.MarkerIconType + ":" + sFQuestMarkerUtil.getMarkerTargetType() + ":" + sFQuestMarkerUtil.getPosition() + ":" + (sFQuestMarkerUtil.isVisible() ? 1 : 0) + "|";
            }
        }
        if (string3.endsWith("|")) {
            string3 = string3.substring(0, string3.length() - 1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (bl2) {
            stringBuilder.append("REPLACE ");
        } else {
            stringBuilder.append("INSERT ");
        }
        stringBuilder.append("into SimpleQuests (QuestID,TargetedResources,SkillName,TimeLimit,QuestEndNpcName,QuestEndTargetMarkerCaption,ShowMarkerOnTarget,NonAliveTarget,Rewards,QuestDiaryText,QuestFinishedText,UseSkillMessage,OverrideTextProgression,ChainQuest,SurvivalMode,Markers,LinkedSpawnpoints");
        stringBuilder.append(") VALUES (");
        stringBuilder.append("\"");
        stringBuilder.append(sFSimpleQuestDefinitionNew.ID);
        stringBuilder.append("\",");
        stringBuilder.append("\"");
        stringBuilder.append(string2);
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
        stringBuilder.append(string);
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
        stringBuilder.append(string3);
        stringBuilder.append("\",");
        stringBuilder.append(sFSimpleQuestDefinitionNew.LinkedSpawnpoints);
        stringBuilder.append(");");
        int n2 = kTp.executeUpdate(stringBuilder.toString());
    }

    private int e(SFQuestDefinition sFQuestDefinition) {
        int n2 = -1;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select ID from QuestTest.Quests where Name=\"");
        stringBuilder.append(sFQuestDefinition.Name);
        stringBuilder.append("\";");
        try {
            ResultSet resultSet = kTp.executeQuery(stringBuilder.toString());
            while (resultSet.next()) {
                n2 = resultSet.getInt("ID");
            }
        }
        catch (SQLException sQLException) {
            // empty catch block
        }
        return n2;
    }

    private void a(SFQuestDefinition sFQuestDefinition, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        if (bl2) {
            stringBuilder.append("REPLACE ");
        } else {
            stringBuilder.append("INSERT ");
        }
        stringBuilder.append("into Quests (Name,Type,QuestStartText,QuestStartSourceSpecialEffect,QuestStartTargetSpecialEffect,QuestStartClientSpecialEffect,QuestEndText,QuestEndSourceSpecialEffect,QuestEndTargetSpecialEffect,QuestEndClientSpecialEffect,Comment,ShortDescription,TileLocation,Filename");
        if (bl2) {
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
        if (bl2) {
            stringBuilder.append("\",\"");
            stringBuilder.append(sFQuestDefinition.ID);
        }
        stringBuilder.append("\");");
        int n2 = kTp.executeUpdate(stringBuilder.toString());
    }

    public int IU(int n2) {
        StringBuilder stringBuilder;
        int n3 = 0;
        if (!inP) {
            return -1;
        }
        try {
            stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from Quests WHERE ID=" + Integer.toString(n2));
            n3 += kTp.executeUpdate(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from ComplexQuests WHERE QuestID=" + Integer.toString(n2));
            n3 += kTp.executeUpdate(stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("DELETE from SimpleQuests WHERE QuestID=" + Integer.toString(n2));
        }
        catch (SQLException sQLException) {
            sQLException.printStackTrace();
            return -1;
        }
        return n3 += kTp.executeUpdate(stringBuilder.toString());
    }
}

