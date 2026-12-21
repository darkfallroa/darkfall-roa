// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.message.stats.StatsQuestMessageTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class hhp
extends esw {
    private static final int hYs = hip.bba;
    private static final int hYt = hip.bbb;
    private static final int hYu = 0;
    public static final int hYv = 0;
    public static final int hYw = 1;
    public static final int hYx = 2;
    public static final int hYy = 3;
    public static final int hYz = 4;
    private Map hYA = kvs.cgz();
    private int dG = 0;
    private Map hYB = kvs.cgz();
    private int hYC = 0;

    public void a(bcg bcg2) {
        int n2 = bcg2.getMessageType();
        StatsQuestMessageTypes statsQuestMessageTypes = StatsQuestMessageTypes.values()[n2];
        switch (statsQuestMessageTypes) {
            case StoreActiveQuest: {
                this.b(bcg2);
                break;
            }
            case SetActiveCurrentSubQuest: {
                this.c(bcg2);
                break;
            }
            case UpdateQuestState: {
                this.d(bcg2);
                break;
            }
        }
    }

    private void b(bcg bcg2) {
        int n2 = bcg2.IB();
        int n3 = bcg2.Fy();
        String string = "'" + eml.ic(bcg2.IH()) + "'";
        String string2 = "'" + bcg2.II() + "'";
        String string3 = "Insert Into player_active_quests Values(" + hYs + "," + hYt + "," + n2 + "," + n3 + "," + 0 + "," + string + "," + string2 + "," + 0 + ") " + "On Duplicate Key Update ScheduledForRemoval=0";
        this.a(string3, bcg2);
    }

    private void c(bcg bcg2) {
        String string = "Update player_active_quests Set   CurrentSubQuest=" + bcg2.ID() + " Where GameID=" + hYs + " And   WorldID=" + hYt + " And   CharacterID=" + bcg2.IB() + " And   QuestID=" + bcg2.Fy();
        this.a(string, bcg2);
    }

    private void d(bcg bcg2) {
        switch (bcg2.IC()) {
            case 0: {
                int n2 = bcg2.IB();
                int n3 = bcg2.Fy();
                String string = "'" + eml.ic(bcg2.IH()) + "'";
                String string2 = "'" + bcg2.II() + "'";
                int n4 = bcg2.ID();
                String string3 = "Insert Into player_active_quests Values(" + hYs + "," + hYt + "," + n2 + "," + n3 + "," + n4 + "," + string + "," + string2 + "," + 0 + ")";
                this.a(string3, bcg2);
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                String string = "Update player_active_quests Set   ScheduledForRemoval=1 Where GameID=" + hYs + " And   WorldID=" + hYt + " And   CharacterID=" + bcg2.IB() + " And   QuestID=" + bcg2.Fy();
                this.a(string, bcg2);
                if (bcg2.getScore() != -1) {
                    string = "Select BestScore,TotalScore,Counter From player_highscore_quest_results Where GameID=" + hYs + " And   WorldID=" + hYt + " And   CharacterID=" + bcg2.IB() + " And   QuestID=" + bcg2.Fy();
                    this.b(string, bcg2);
                    break;
                }
                String string4 = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
                string = "Insert Into player_quest_results (GameID,WorldID,CharacterID,QuestID,LastSolvedSubQuest,QuestEndState,Timestamp)  Values(" + hYs + "," + hYt + "," + bcg2.IB() + "," + bcg2.Fy() + "," + bcg2.IE() + "," + bcg2.IC() + "," + string4 + ")" + " On Duplicate Key Update QuestEndState=" + bcg2.IC() + ",Timestamp=" + string4;
                this.a(string, bcg2);
                break;
            }
            case 4: {
                String string = "Delete from player_active_quests Where GameID=" + hYs + " And WorldID=" + hYt + " And CharacterID=" + bcg2.IB() + " And QuestID=" + bcg2.Fy();
                this.a(string, bcg2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(String string, bcg bcg2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        bck2.setContext(this.dG);
        this.MessageDelegator.b(bck2);
        this.hYA.put(new Integer(this.dG), bcg2);
        ++this.dG;
    }

    private void b(String string, bcg bcg2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        bck2.setContext(this.hYC);
        this.MessageDelegator.b(bck2);
        this.hYB.put(new Integer(this.hYC), bcg2);
        ++this.hYC;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.f(sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void f(SFMiddlewareMessage sFMiddlewareMessage) {
        ekn ekn2 = (ekn)sFMiddlewareMessage;
        int n2 = ekn2.aDP().getErrorCode();
        int n3 = ekn2.getContext();
        boolean bl2 = this.hYA.containsKey(new Integer(n3));
        boolean bl3 = this.hYB.containsKey(new Integer(n3));
        if (!bl2 && !bl3) {
            return;
        }
        if (this.hYA.containsKey(new Integer(n3))) {
            bcg bcg2 = (bcg)this.hYA.remove(new Integer(n3));
            int n4 = bcg2.getMessageType();
            StatsQuestMessageTypes statsQuestMessageTypes = StatsQuestMessageTypes.values()[n4];
            switch (statsQuestMessageTypes) {
                case UpdateQuestState: {
                    if (n2 != 0) {
                        this.a(bcg2, false);
                        break;
                    }
                    this.a(bcg2, true);
                    break;
                }
            }
            return;
        }
        bcg bcg3 = (bcg)this.hYB.remove(new Integer(n3));
        if (n2 != 0) {
            return;
        }
        String string = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
        if (ekn2.aDP().bxb().length == 0) {
            String string2 = "Insert Into player_highscore_quest_results (GameID,WorldID,CharacterID,QuestID,QuestEndState,BestScore,TotalScore,Counter,Timestamp)  Values(" + hYs + "," + hYt + "," + bcg3.IB() + "," + bcg3.Fy() + "," + bcg3.IC() + "," + bcg3.getScore() + "," + bcg3.getScore() + "," + 1 + "," + string + ")";
            this.a(string2, bcg3);
        } else {
            int n5 = bcg3.getScore();
            hiu[] hiuArray = ekn2.aDP().bxb();
            czn[] cznArray = hiuArray[0].bqM();
            int n6 = Integer.parseInt(cznArray[0].toString());
            int n7 = Integer.parseInt(cznArray[1].toString());
            int n8 = Integer.parseInt(cznArray[2].toString());
            if (n5 < n6) {
                n5 = n6;
            }
            String string3 = "Update player_highscore_quest_results Set BestScore=" + n5 + ",TotalScore=" + (n7 + n5) + ",TimeStamp=" + string + ",Counter=" + ++n8 + " Where GameID=" + hYs + " And   WorldID=" + hYt + " And   CharacterID=" + bcg3.IB() + " And   QuestID=" + bcg3.Fy();
            this.a(string3, bcg3);
        }
    }

    private void a(bcg bcg2, boolean bl2) {
        if (bcg2.IG()) {
            fsf fsf2 = (fsf)this.MessageDelegator.a(3594, this.getGUID(), bcg2.cC());
            fsf2.jc(bl2);
            this.MessageDelegator.w(fsf2);
        }
    }
}

