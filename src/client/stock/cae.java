// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGUID;

public class cae {
    private SFGUID nwn = null;
    private List nwo = ner.rzj();
    private int nwp = 0;
    private SFGUID nwq = null;
    private SFGUID nwr = null;
    private SFGUID nws = null;
    private String khc = null;
    private int nwt = 0;
    private int nwu = 0;
    private boolean nwv = false;
    private boolean RestartIfFailed = false;
    private boolean nww = false;
    private boolean OneTimeOnly = false;
    private boolean nwx = false;
    private boolean nwy = false;

    public int fgv() {
        return this.nwo.size();
    }

    public SFGUID fgw() {
        return this.nwn;
    }

    public void aqm(SFGUID sFGUID) {
        this.nwn = sFGUID;
    }

    public List fgx() {
        return this.nwo;
    }

    public void acb(List list) {
        this.nwo = list;
    }

    public int fgy() {
        return this.nwp;
    }

    public void azt(int n) {
        this.nwp = n;
    }

    public SFGUID fgz() {
        return this.nwr;
    }

    public void aqn(SFGUID sFGUID) {
        this.nwr = sFGUID;
    }

    public SFGUID fha() {
        return this.nwq;
    }

    public void aqo(SFGUID sFGUID) {
        this.nwq = sFGUID;
    }

    public caj azu(int n) {
        if (this.nwo.size() <= n) {
            return null;
        }
        return (caj)this.nwo.get(n);
    }

    public SFGUID fhb() {
        return this.nws;
    }

    public void aqp(SFGUID sFGUID) {
        this.nws = sFGUID;
    }

    public String fhc() {
        return this.khc;
    }

    public void alh(String string) {
        this.khc = string;
    }

    public int fhd() {
        return this.nwt;
    }

    public void azv(int n) {
        this.nwt = n;
    }

    public int fhe() {
        return this.nwu;
    }

    public void azw(int n) {
        this.nwu = n;
    }

    public boolean fhf() {
        return this.nwv;
    }

    public void aju(boolean bl) {
        this.nwv = bl;
    }

    public boolean fhg() {
        return this.nwx;
    }

    public void aaa(boolean bl, List list) {
        if (list.size() > 1) {
            this.nwx = false;
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(0);
        if (sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
            this.nwx = false;
            return;
        }
        if (sFSimpleQuestDefinitionNew.getTimeLimit() == null || sFSimpleQuestDefinitionNew.getTimeLimit().trim().equals("")) {
            this.nwx = false;
            return;
        }
        this.nwx = bl;
    }

    public boolean fhh() {
        return this.nww;
    }

    public void ajv(boolean bl) {
        this.nww = bl;
    }

    public boolean bws() {
        return this.RestartIfFailed;
    }

    public void ajw(boolean bl) {
        this.RestartIfFailed = bl;
    }

    public boolean fhi() {
        return this.nwy;
    }

    public void ajx(boolean bl) {
        this.nwy = bl;
    }

    public boolean fhj() {
        return this.OneTimeOnly;
    }

    public void ajy(boolean bl) {
        this.OneTimeOnly = bl;
    }
}

