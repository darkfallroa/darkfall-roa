// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.spawnpoint.ChampionSpawn;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class qbo
extends SFAISpawnpoint {
    private static final String cdfy = "SFAIPetSpawnpoint";
    private static final SFGUID cdfz = new SFGUID(1L);
    private final SFGUID aial;
    private final String cdga;
    private final String cdwt;
    private final SFVector3 cdgb = new SFVector3();
    private final qbp cdgc;
    private final float cdgd;
    private final int cdge;
    private final boolean cdgf;
    private bfo cdgg;
    private boolean cdgh = false;
    private double cdgi = 0.0;
    private boolean cdgj = false;
    private double cdgk = 0.0;
    private int cdgl = 0;
    private boolean cdgm = false;
    private boolean cdgn = false;
    private boolean cdgo = false;
    private boolean cdgp = false;
    private double cdgq = 0.0;
    private int cdgr = 0;
    private double cdgs = 0.0;
    private boolean cdgt = false;
    private double cdgu = 0.0;
    private double chug = 0.0;
    private double chuh = 0.0;
    private boolean chui = false;
    private double chuj = 0.0;
    private boolean chuk = false;
    private boolean cdgv = false;
    private boolean cdwu = false;
    private static final double chul = 5.0;

    public qbo(String string, SFGUID sFGUID, SFVector3 sFVector3, qbp qbp2) {
        this(string, sFGUID, sFVector3, null, qbp2);
    }

    public qbo(String string, SFGUID sFGUID, SFVector3 sFVector3, String string2, qbp qbp2) {
        this.cdga = string;
        this.aial = sFGUID;
        this.cdwt = string2 == null || string2.trim().length() == 0 ? null : string2.trim();
        this.cdgc = qbp2;
        this.ahi("petspawn_" + String.valueOf(sFGUID));
        this.acf(sFVector3.createCopy());
        this.aev(60.0f);
        this.cdge = SFGamelogicInfo.sby().arm(string);
        this.cdgf = SFResourceConstants.egi(this.cdge);
        this.cdgd = this.cdgf ? 6.0f : 15.0f;
        this.cdgw = 2080704;
        this.arx(1);
        this.aaa(new ChampionSpawn(this));
    }

    public SFGUID unc() {
        return this.aial;
    }

    public String und() {
        return this.cdga;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            return;
        }
        this.Initialized = true;
        this.ivy = ner.dwc(1);
        nhv.aav(3, cdfy, "initialize() " + this.getName() + " GUID=" + String.valueOf(this.GUID) + " registering AOI/sensor with " + String.valueOf(net.bowe) + " (radius " + this.dij() + ").");
        this.djt();
    }

    public void viq() {
        if (this.chui) {
            return;
        }
        this.chui = true;
        nhv.aav(3, cdfy, "notifyAOIReady() " + this.getName() + " AOI registered - safe to spawn.");
    }

    private void add(SFGameTime sFGameTime) {
        double d;
        double d2 = sFGameTime.TotalTime;
        if (this.chug > 0.0 && ((d = d2 - this.chug) > 1.0 || d < 0.0)) {
            if (this.cdgi > 0.0) {
                this.cdgi += d;
            }
            if (this.cdgk > 0.0) {
                this.cdgk += d;
            }
            if (this.cdgq > 0.0) {
                this.cdgq += d;
            }
            if (this.cdgs > 0.0) {
                this.cdgs += d;
            }
            if (this.cdgu > 0.0) {
                this.cdgu += d;
            }
            nhv.aav(3, cdfy, "doTick() " + this.getName() + " game clock jumped " + (long)(d * 1000.0) + "ms - deadlines shifted, not expired.");
        }
        this.chug = d2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFAIMonster sFAIMonster;
        SFAIMonsterTarget sFAIMonsterTarget;
        this.ihy = sFGameTime;
        if (this.cdgj) {
            return;
        }
        this.add(sFGameTime);
        if (!this.dje()) {
            this.djt();
            if (!this.cdgn) {
                this.cdgn = true;
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " ticking, waiting for sphere-sensor registration.");
            }
            return;
        }
        if (!this.cdgm) {
            this.cdgm = true;
            this.chuj = sFGameTime.TotalTime;
            nhv.aav(3, cdfy, "doTick() " + this.getName() + " sensor REGISTERED; looking for owner " + String.valueOf(this.aial) + ".");
        }
        if (this.cdgi <= 0.0) {
            this.cdgi = sFGameTime.TotalTime;
        }
        if ((sFAIMonsterTarget = this.une()) != null) {
            if (!this.cdgo) {
                this.cdgo = true;
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " first owner sighting: target PSO " + String.valueOf(sFAIMonsterTarget.boo()) + " at " + String.valueOf(sFAIMonsterTarget.getPosition()) + ".");
            }
            this.cdgi = sFGameTime.TotalTime;
            this.chuk = true;
            this.aaa(sFAIMonsterTarget, sFGameTime);
            this.abd(sFAIMonsterTarget);
            if (this.cdgg == null) {
                if (!this.chui && sFGameTime.TotalTime - this.chuj < 5.0) {
                    return;
                }
                this.unh();
                return;
            }
        } else {
            double d;
            if (!this.cdgp) {
                this.cdgp = true;
                StringBuilder stringBuilder = new StringBuilder();
                int n = 0;
                for (SFAIMonsterTarget sFAIMonsterTarget2 : this.dhu()) {
                    if (!sFAIMonsterTarget2.dph() || ++n > 5) continue;
                    stringBuilder.append(' ').append(sFAIMonsterTarget2.boo());
                }
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " owner " + String.valueOf(this.aial) + " not among the " + n + " player target(s) the sensor reports:" + (n == 0 ? " <none>" : stringBuilder.toString()));
            }
            if (this.cdgo && sFGameTime.TotalTime - this.cdgi > 2.0 && sFGameTime.TotalTime - this.cdgq > 10.0) {
                this.cdgq = sFGameTime.TotalTime;
                ++this.cdgr;
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " owner lost while followed; recycling sensor+AOI at " + String.valueOf(this.getPosition()) + " (recycle " + this.cdgr + ").");
                this.djx();
                return;
            }
            if (sFGameTime.TotalTime - this.chuh > 5.0) {
                this.chuh = sFGameTime.TotalTime;
                int n = 0;
                for (Object object : this.dhu()) {
                    if (!((SFAIMonsterTarget)object).dph()) continue;
                    ++n;
                }
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " still looking for owner " + String.valueOf(this.aial) + " after " + (long)(sFGameTime.TotalTime - this.cdgi) + "s; sensor reports " + n + " player target(s) of " + this.dhu().size() + " total.");
            }
            double d2 = d = this.chuk ? 15.0 : 60.0;
            if (sFGameTime.TotalTime - this.cdgi > d) {
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " owner not seen for 15.0s; self-destructing.");
                this.etb(3);
                return;
            }
        }
        if ((sFAIMonster = this.unf()) == null) {
            return;
        }
        if (sFAIMonster.cro()) {
            if (sFAIMonsterTarget != null && this.cdgl < 3) {
                if (sFGameTime.TotalTime - this.cdgk > 60.0) {
                    this.cdgk = sFGameTime.TotalTime;
                    this.cdgl = 0;
                }
                ++this.cdgl;
                nhv.aav(3, cdfy, "doTick() " + this.getName() + " pet was lost while the owner is still present (probably culled); respawning at heel (" + this.cdgl + "/3 this minute).");
                this.ivy.remove(cdfz);
                this.cdgg = null;
                this.cdwu = false;
                this.unh();
                return;
            }
            if (sFAIMonsterTarget == null && sFGameTime.TotalTime - this.cdgi <= 15.0) {
                return;
            }
            nhv.aav(3, cdfy, "doTick() " + this.getName() + " pet terminated and cannot be respawned (owner present: " + (sFAIMonsterTarget != null) + ", respawns this minute: " + this.cdgl + "); tearing down.");
            this.etb(2);
            return;
        }
        this.wgn();
        sFAIMonster.aav(sFGameTime);
    }

    private void eta(int n) {
        if (rdi.etc(n) == null && !rdi.etd(n)) {
            return;
        }
        if (this.aial == null || this.MessageDelegator == null) {
            return;
        }
        rdj rdj2 = (rdj)this.MessageDelegator.aap(13339, this.GUID, this.aial);
        rdj2.aial = this.aial;
        rdj2.gqi = n;
        rdj2.cdwt = this.cdwt == null ? "" : this.cdwt;
        this.MessageDelegator.abd(rdj2);
    }

    private void wgn() {
        if (this.cdwt == null || this.cdwu) {
            return;
        }
        SFAIMonster sFAIMonster = this.unf();
        if (sFAIMonster == null || sFAIMonster.cro() || sFAIMonster.ctq() == null) {
            return;
        }
        this.cdwu = true;
        sFAIMonster.aac(1328, this.cdwt);
        nhv.aav(3, cdfy, "applyNicknameWhenReady() " + this.getName() + " pet is now called '" + this.cdwt + "'.");
    }

    public SFAIMonsterTarget une() {
        if (this.aial == null) {
            return null;
        }
        for (SFAIMonsterTarget sFAIMonsterTarget : this.dhu()) {
            if (!sFAIMonsterTarget.dph() || !this.aial.equals(sFAIMonsterTarget.boo())) continue;
            return sFAIMonsterTarget;
        }
        return null;
    }

    public SFAIMonster unf() {
        return this.cdgg == null ? null : this.cdgg.dkb();
    }

    public void ung() {
        this.etb(1);
    }

    public void etb(int n) {
        if (!this.cdgj) {
            this.eta(n);
        }
        if (this.cdgj) {
            return;
        }
        this.cdgj = true;
        nhv.aav(3, cdfy, "removePetAndSelfDestruct() " + this.getName() + " tearing down (had pet: " + (this.unf() != null) + ").");
        SFAIMonster sFAIMonster = this.unf();
        if (sFAIMonster != null) {
            sFAIMonster.ahf("Pet spawnpoint is going away");
            this.cdgg.aaa(null);
        }
        this.cdgg = null;
        this.uni();
        if (this.cdgc != null) {
            this.cdgc.acz(this.aial, this.GUID);
        }
        this.selfDestruct();
        this.MessageDelegator.bel(this.GUID);
    }

    @Override
    public SFVector3 dht() {
        SFVector3 sFVector3;
        SFAIMonsterTarget sFAIMonsterTarget = this.une();
        if (sFAIMonsterTarget != null && sFAIMonsterTarget.getPosition() != null && (sFVector3 = qbt.aat(sFAIMonsterTarget.getPosition(), sFAIMonsterTarget.cta())) != null) {
            if (this.cdgf) {
                sFVector3.y += qbt.egf(this.cdge);
            }
            return sFVector3;
        }
        return this.getPosition().createCopy();
    }

    @Override
    public void dju() {
    }

    private void abd(SFAIMonsterTarget sFAIMonsterTarget) {
        boolean bl;
        SFVector3 sFVector3 = sFAIMonsterTarget.getPosition();
        if (sFVector3 == null) {
            return;
        }
        double d = this.ihy == null ? 0.0 : this.ihy.TotalTime;
        boolean bl2 = bl = this.cdgh && d - this.cdgu > 5.0;
        if (!bl && this.cdgh && SFVector3.distance(sFVector3, this.cdgb) <= this.cdgd) {
            return;
        }
        this.acf(sFVector3.createCopy());
        this.ahd(false);
        this.cdgb.copyFrom(sFVector3);
        this.cdgu = d;
        this.cdgh = true;
    }

    private void aaa(SFAIMonsterTarget sFAIMonsterTarget, SFGameTime sFGameTime) {
        SFGUID sFGUID = sFAIMonsterTarget.boo();
        if (sFGUID == null) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (this.cdgt) {
            if (d - this.cdgs < 5.0) {
                return;
            }
            if (!this.cdgv) {
                this.cdgv = true;
                nhv.aav(3, cdfy, "pollOwnerPosition() " + this.getName() + " owner position request to PSO " + String.valueOf(sFGUID) + " went unanswered for 5.0s; re-arming (owner target wiretap ready: " + sFAIMonsterTarget.cqx() + ").");
            }
        }
        if (d - this.cdgs < 1.5) {
            return;
        }
        this.cdgs = d;
        this.cdgt = true;
        gvs gvs2 = (gvs)this.MessageDelegator.aap(11076, this.GUID, sFGUID);
        gvs2.acom = true;
        this.MessageDelegator.abd(gvs2);
    }

    private void aab(gvt gvt2) {
        this.cdgt = false;
        if (this.cdgj) {
            return;
        }
        SFVector3 sFVector3 = gvt2.Position;
        if (sFVector3 == null) {
            return;
        }
        SFAIMonsterTarget sFAIMonsterTarget = this.une();
        if (sFAIMonsterTarget == null) {
            return;
        }
        sFAIMonsterTarget.acd(sFVector3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 11077) {
            this.aab((gvt)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void unh() {
        try {
            int n = this.cdge;
            if (n <= 0) {
                nhv.aav(5, cdfy, "spawnPet() Unknown pet resource [" + this.cdga + "]; dropping pet spawnpoint.");
                this.ung();
                return;
            }
            String string = SFDarkfallConfig.bpks;
            if (string != null && !qzg.aaa(string, this.GUID.getNodeID(), this.getPosition(), ahe.dhd)) {
                nhv.aav(3, cdfy, "spawnPet() " + this.getName() + " DECLINING on AI node " + this.GUID.getNodeID() + ": active zone [" + string + "] does not cover the owner position " + String.valueOf(this.getPosition()) + " or this node is not the tile's canonical owner (canonical: " + qzg.aab(this.getPosition(), ahe.dhd) + "); the canonical owner hosts it (if none is up, no pet: see SFPetMessenger relay).");
                this.ung();
                return;
            }
            if (SFGamelogicInfo.scz().get(n) == null) {
                lxn.bjw(this.cdga);
            }
            bfo bfo2 = new bfo(0);
            bfo2.ace(0.0);
            this.ivy.put(cdfz, bfo2);
            this.cdgg = bfo2;
            bfo2.aaa(new SFAIMonster(false, this.cdga, this));
            SFAISpawnpointLimiter.aaa(SFAISpawnpointLimiter$SFAISpawnpointLimiterCounter.COUNT_UP);
            String string2 = SFGamelogicInfo.sby().dww(n);
            nhv.aav(3, cdfy, "spawnPet() " + this.getName() + " spawned [" + string2 + "]" + (String)(string2.equals(this.cdga) ? "" : " (REQUESTED AS [" + this.cdga + "] - casing drift, fix the toy->pet map)") + " type " + n + " at " + String.valueOf(this.getPosition()) + ".");
            this.eta(0);
        }
        catch (Exception exception) {
            nhv.aav(5, cdfy, "spawnPet() Could not spawn pet [" + this.cdga + "]: " + String.valueOf(exception));
            this.ung();
        }
    }
}

