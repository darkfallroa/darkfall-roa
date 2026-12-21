// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager;
import spenefett.gamelogic.framework.object.ai.spawnpoint.ChampionSpawn$RESET;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class ChampionSpawn {
    private SFAISpawnpoint itc;
    private int itd = 0;
    private SFGameTime ihy;
    private boolean Active = false;
    private boolean ite = false;
    private String itf = "";
    private long itg = 14400000L;
    private long ith = 0L;
    private double iti = 0.0;
    private double itj = 0.0;
    private double itk = 1.0;
    private bff itl;
    private bff itm;
    private Map itn = ner.rzk();
    private List ito = ner.rzj();
    private String itp = null;
    boolean itq = false;
    double itr = 0.0;

    public ChampionSpawn(SFAISpawnpoint sFAISpawnpoint) {
        this.itc = sFAISpawnpoint;
    }

    void doTick(SFGameTime sFGameTime) {
        this.ihy = sFGameTime;
        if (this.dgk()) {
            return;
        }
        if (this.ite) {
            this.dgg();
        } else if (this.ihy.TotalTime > this.itj + this.itk) {
            this.itj = this.ihy.TotalTime;
            for (SFAIMonsterTarget sFAIMonsterTarget : this.ito) {
                this.ajo(sFAIMonsterTarget.boo());
            }
        }
    }

    private void dgg() {
        if (this.itl == null) {
            this.itl = (bff)this.itn.get(1);
        }
        if (!this.itl.dhd()) {
            this.itc.abz(5.0);
            this.itl.abv(this.ihy.TotalTime);
        } else {
            if (this.itl.abw(this.ihy.TotalTime)) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_LARGE, this.itf, "Stage " + this.itl.dhe() + " failed!");
                this.aaa(ChampionSpawn$RESET.FAILED_STAGE);
                return;
            }
            if (this.dgi()) {
                this.dgh();
            }
        }
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ito) {
            this.ajo(sFAIMonsterTarget.boo());
        }
    }

    private void dgh() {
        if (this.dgn()) {
            return;
        }
        this.itm = this.itl;
        int n = this.itm.dhe() + 1;
        this.itl = (bff)this.itn.get(n);
        this.itc.aby(this.iti);
    }

    private boolean dgi() {
        return this.itd >= this.itl.dhf();
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String ... stringArray) {
        SFAIChatManager.aaa(sFChatConstants$ChatNotificationType, this.ito, this.itc.getMessageDelegator(), this.itc.getGUID(), -1, stringArray);
    }

    public List dgj() {
        return this.ito;
    }

    public boolean dgk() {
        return System.currentTimeMillis() < this.ith + this.itg;
    }

    public void dgl() {
        this.ith = System.currentTimeMillis();
        this.aaa(ChampionSpawn$RESET.COMPLETED_SPAWN);
        this.ite = false;
        for (SFAIMonsterTarget sFAIMonsterTarget : this.ito) {
            this.ajo(sFAIMonsterTarget.boo());
        }
        this.itl = null;
    }

    public void aaa(ChampionSpawn$RESET championSpawn$RESET) {
        switch (championSpawn$RESET.ordinal()) {
            case 0: {
                this.itr = 60.0;
                break;
            }
            case 1: {
                this.itr = 180.0;
                break;
            }
        }
        this.itq = false;
        this.itc.abx(this.itr);
    }

    public void dgm() {
        for (Object object : this.itn.values()) {
            ((bff)object).reset();
        }
        this.itl = (bff)this.itn.get(1);
        this.ite = false;
        this.itq = false;
        this.itd = 0;
        for (Object object : this.ito) {
            this.ajo(((SFAIMonsterTarget)object).boo());
        }
    }

    public boolean dgn() {
        return this.itl.dhe() == this.itn.size();
    }

    public boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public boolean dgo() {
        return this.ite;
    }

    public void agv(boolean bl) {
        this.ite = bl;
    }

    public void aas(long l) {
        this.itg = l * 60000L;
    }

    public double dgp() {
        return this.iti;
    }

    public void abu(double d) {
        this.iti = 1.0 * d;
    }

    public bff dgq() {
        if (this.itl == null) {
            this.itl = (bff)this.itn.get(1);
        }
        return this.itl;
    }

    public void aaa(int n, int n2, double d, Map map2, String string, int n3, int n4) {
        if (string != null && !string.equals("")) {
            this.itf = string.replace("r_", "");
            this.itp = string;
        }
        bff bff2 = new bff(n, n2, d, map2, string, n3, n4);
        this.itn.put(n, bff2);
    }

    public void aav(SFAIMonsterTarget sFAIMonsterTarget) {
        this.ito.add(sFAIMonsterTarget);
        this.aai(sFAIMonsterTarget.boo(), true);
        SFAIChatManager.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_AI_ONSCREEN_LARGE, sFAIMonsterTarget, this.itc.getMessageDelegator(), this.itc.getGUID(), -1, "You have entered the domain of", this.itf + "!");
    }

    public void aaw(SFAIMonsterTarget sFAIMonsterTarget) {
        this.ito.remove(sFAIMonsterTarget);
        this.aai(sFAIMonsterTarget.boo(), false);
    }

    public boolean dgr() {
        return this.itl.dhd();
    }

    public Map dgs() {
        return this.itl.iuc;
    }

    public int dgt() {
        return this.itl.dgt();
    }

    public Map dgu() {
        return this.itl.iud;
    }

    public int dgv() {
        return this.itl.dgv();
    }

    public void aru(int n) {
        int n2 = 0;
        if (this.itl.arw(n)) {
            n2 = this.itl.arv(n);
        } else if (this.itm != null && this.itm.arw(n)) {
            n2 = this.itm.arv(n);
        } else if (this.itl.dhi().ResourceType == n) {
            n2 = this.itl.dhi().iuf;
        }
        this.itd += n2;
    }

    public int dgw() {
        return this.itd;
    }

    public double dgx() {
        return this.itl.dhg() - this.ihy.TotalTime;
    }

    private void ajo(SFGUID sFGUID) {
        esx esx2 = (esx)this.itc.getMessageDelegator().aap(12836, this.itc.getGUID(), sFGUID);
        esx2.afzi = this.ite;
        esx2.afzk = this.itf;
        esx2.afzj = true;
        esx2.afzm = sFGUID;
        esx2.afzn = this.itg + this.ith;
        if (this.itl != null) {
            esx2.itv = this.itl.dhf();
            esx2.itd = this.itd;
            esx2.afzl = this.itl.dhe() < this.itn.size() ? "Stage " + this.itl.dhe() : "Final Stage";
            esx2.ity = this.itl.dhg();
            esx2.StartTime = this.itl.dhh();
        }
        this.itc.getMessageDelegator().abd(esx2);
    }

    private void aai(SFGUID sFGUID, boolean bl) {
        esx esx2 = (esx)this.itc.getMessageDelegator().aap(12836, this.itc.getGUID(), sFGUID);
        esx2.afzj = bl;
        esx2.afzk = this.itf;
        esx2.afzm = sFGUID;
        esx2.afzi = this.ite;
        esx2.afzn = this.itg + this.ith;
        this.itc.getMessageDelegator().abd(esx2);
    }

    public Map dgy() {
        if (this.itn.isEmpty()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (bff bff2 : this.itn.values()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(bff2.iud.keySet());
            hashMap.put(bff2.dhe(), arrayList);
        }
        return hashMap;
    }

    public deb dgz() {
        return this.itp == null ? null : (deb)SFGamelogicInfo.sdk().get(SFGamelogicInfo.sby().arm(this.itp));
    }

    public String dha() {
        return this.itf;
    }

    public String dhb() {
        return this.itp;
    }
}

