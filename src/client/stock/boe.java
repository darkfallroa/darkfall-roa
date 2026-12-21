// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGameTime;

public class boe {
    private String lmq;
    private SFClanAccessLevelType fyi;
    private String fjk;
    private SFChatConstants$ChatNotificationType jtg;
    private double lmr;

    public boe(String string, SFClanAccessLevelType sFClanAccessLevelType, String string2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, double d) {
        this.lmq = string;
        this.fyi = sFClanAccessLevelType;
        this.fjk = string2;
        this.jtg = sFChatConstants$ChatNotificationType;
        this.lmr = d;
    }

    public boolean aba(SFGameTime sFGameTime) {
        return sFGameTime.TotalTime >= this.lmr;
    }

    public String egt() {
        return this.lmq;
    }

    public void ajq(String string) {
        this.lmq = string;
    }

    public SFClanAccessLevelType ayj() {
        return this.fyi;
    }

    public void aaa(SFClanAccessLevelType sFClanAccessLevelType) {
        this.fyi = sFClanAccessLevelType;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public SFChatConstants$ChatNotificationType ehp() {
        return this.jtg;
    }

    public void aaf(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        this.jtg = sFChatConstants$ChatNotificationType;
    }

    public double ehq() {
        return this.lmr;
    }

    public void ada(double d) {
        this.lmr = d;
    }
}

