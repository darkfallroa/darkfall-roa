// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.spawnpoint.ChampionSpawn;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class rfd
extends SFAISpawnpoint {
    private static final String cmit = "SFAIPolymorphSpawnpoint";
    private static final SFGUID cmiu = new SFGUID(1L);
    public static final String cmiv = "r_polymorph rabbit";
    private static final double cmiw = 2.0;
    private final SFAIMonster cmix;
    private final SFVector3 cmiy;
    private bfo cmiz;
    private double StartTime = 0.0;
    private double chuj = 0.0;
    private boolean chui = false;
    private boolean acni = false;

    public rfd(SFAIMonster sFAIMonster, SFVector3 sFVector3) {
        this.cmix = sFAIMonster;
        this.cmiy = sFVector3.createCopy();
        this.ahi("polymorph_" + String.valueOf(sFAIMonster.getGUID()));
        this.acf(this.cmiy.createCopy());
        this.aev(60.0f);
        this.cdgw = 2015168;
        this.arx(1);
        this.aaa(new ChampionSpawn(this));
    }

    public SFAIMonster woo() {
        return this.cmix;
    }

    public SFAIMonster wop() {
        return this.cmiz == null ? null : this.cmiz.dkb();
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            return;
        }
        this.Initialized = true;
        this.ivy = ner.dwc(1);
        this.djt();
    }

    public void viq() {
        this.chui = true;
    }

    @Override
    public SFVector3 dht() {
        return this.cmiy.createCopy();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ihy = sFGameTime;
        if (this.acni) {
            return;
        }
        if (this.StartTime <= 0.0) {
            this.StartTime = sFGameTime.TotalTime;
        }
        if (this.cmix.cro()) {
            this.cit("the original is gone");
            return;
        }
        if (sFGameTime.TotalTime - this.StartTime >= 10.0) {
            this.cit("time ran out");
            return;
        }
        if (!this.dje()) {
            this.djt();
            return;
        }
        if (this.chuj <= 0.0) {
            this.chuj = sFGameTime.TotalTime;
        }
        if (this.cmiz == null) {
            if (!this.chui && sFGameTime.TotalTime - this.chuj < 2.0) {
                return;
            }
            this.woq();
            return;
        }
        SFAIMonster sFAIMonster = this.wop();
        if (sFAIMonster == null || sFAIMonster.cro()) {
            this.cit("the rabbit is gone");
            return;
        }
        sFAIMonster.aav(sFGameTime);
    }

    private void woq() {
        int n = SFGamelogicInfo.sby().arm(cmiv);
        if (n <= 0) {
            nhv.aav(5, cmit, "spawnRabbit() no resource [r_polymorph rabbit] - turning the monster back.");
            this.cit("no rabbit resource");
            return;
        }
        try {
            if (SFGamelogicInfo.scz().get(n) == null) {
                lxn.bjw(cmiv);
            }
            bfo bfo2 = new bfo(0);
            bfo2.ace(0.0);
            this.ivy.put(cmiu, bfo2);
            this.cmiz = bfo2;
            bfo2.aaa(new SFAIMonster(false, cmiv, this));
        }
        catch (Exception exception) {
            nhv.aav(5, cmit, "spawnRabbit() failed: " + String.valueOf(exception) + " - turning the monster back.");
            this.cit("the rabbit could not be spawned");
            return;
        }
        SFAISpawnpointLimiter.aaa(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.COUNT_UP);
        nhv.aav(3, cmit, "spawnRabbit() " + this.getName() + " rabbit spawned at " + String.valueOf(this.cmiy));
    }

    public void cit(String string) {
        if (this.acni) {
            return;
        }
        this.acni = true;
        SFVector3 sFVector3 = this.cmiy;
        SFAIMonster sFAIMonster = this.wop();
        if (sFAIMonster != null) {
            if (!sFAIMonster.cro() && sFAIMonster.getPosition() != null) {
                sFVector3 = sFAIMonster.getPosition().createCopy();
            }
            sFAIMonster.ahf("Polymorph ended");
            this.cmiz.aaa(null);
        }
        this.cmiz = null;
        nhv.aav(3, cmit, "revert() " + this.getName() + " (" + string + ") - the monster returns at " + String.valueOf(sFVector3));
        try {
            if (!this.cmix.cro()) {
                this.cmix.amq(sFVector3);
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, cmit, "revert() bringing the monster back failed: " + String.valueOf(runtimeException));
        }
        this.uni();
        this.selfDestruct();
        this.MessageDelegator.bel(this.GUID);
    }

    public static SFGUID wor() {
        return net.boxm;
    }
}

