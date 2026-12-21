// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;

public class fkx {
    private SFGUID ggj = null;
    private List pn = kvs.cgy();
    private int ggk = 0;
    private SFGUID ggl = null;
    private SFGUID ggm = null;
    private SFGUID ggn = null;
    private String aAN = null;
    private int ggo = 0;
    private int ggp = 0;
    private boolean ggq = false;
    private boolean RestartIfFailed = false;
    private boolean ggr = false;
    private boolean OneTimeOnly = false;
    private boolean ggs = false;
    private boolean ggt = false;

    public int aQz() {
        return this.pn.size();
    }

    public SFGUID aQA() {
        return this.ggj;
    }

    public void gX(SFGUID sFGUID) {
        this.ggj = sFGUID;
    }

    public List aQB() {
        return this.pn;
    }

    public void ar(List list) {
        this.pn = list;
    }

    public int aQC() {
        return this.ggk;
    }

    public void tF(int n2) {
        this.ggk = n2;
    }

    public SFGUID aQD() {
        return this.ggm;
    }

    public void gY(SFGUID sFGUID) {
        this.ggm = sFGUID;
    }

    public SFGUID aQE() {
        return this.ggl;
    }

    public void gZ(SFGUID sFGUID) {
        this.ggl = sFGUID;
    }

    public kss tG(int n2) {
        if (this.pn.size() <= n2) {
            return null;
        }
        return (kss)this.pn.get(n2);
    }

    public SFGUID aQF() {
        return this.ggn;
    }

    public void ha(SFGUID sFGUID) {
        this.ggn = sFGUID;
    }

    public String aQG() {
        return this.aAN;
    }

    public void fm(String string) {
        this.aAN = string;
    }

    public int aQH() {
        return this.ggo;
    }

    public void tH(int n2) {
        this.ggo = n2;
    }

    public int aQI() {
        return this.ggp;
    }

    public void tI(int n2) {
        this.ggp = n2;
    }

    public boolean aQJ() {
        return this.ggq;
    }

    public void iM(boolean bl2) {
        this.ggq = bl2;
    }

    public boolean aQK() {
        return this.ggs;
    }

    public void a(boolean bl2, List list) {
        if (list.size() > 1) {
            this.ggs = false;
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(0);
        if (sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
            this.ggs = false;
            return;
        }
        if (sFSimpleQuestDefinitionNew.getTimeLimit() == null || sFSimpleQuestDefinitionNew.getTimeLimit().trim().equals("")) {
            this.ggs = false;
            return;
        }
        this.ggs = bl2;
    }

    public boolean aQL() {
        return this.ggr;
    }

    public void iN(boolean bl2) {
        this.ggr = bl2;
    }

    public boolean FB() {
        return this.RestartIfFailed;
    }

    public void iO(boolean bl2) {
        this.RestartIfFailed = bl2;
    }

    public boolean aQM() {
        return this.ggt;
    }

    public void iP(boolean bl2) {
        this.ggt = bl2;
    }

    public boolean aQN() {
        return this.OneTimeOnly;
    }

    public void iQ(boolean bl2) {
        this.OneTimeOnly = bl2;
    }
}

