// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.clientcontrol.persist.workers.managing.SFPersistenceWorkerExportAllCharacters;
import spenefett.util.SFGameTime;

public class aog
extends amn
implements cgj {
    private double fqg = 0.0;
    private boolean fqh = true;
    private boolean fqi = true;
    private boolean fqj = true;
    private boolean fqk = true;
    private boolean fql = true;
    private boolean fqm = true;
    private boolean fqn = true;
    private boolean fqo = true;
    private TreeMap fqp = ner.rzt();
    private aoi fqq;

    public aog() {
        super(SFPersistenceWorkerType.GAMELOGIC_DISTRIBUTOR_SCHEDULED_JOBS);
    }

    @Override
    public void initialize() {
        super.initialize();
        if (nju.cjmg) {
            nhv.aav(3, "SFPersistenceWorkerGLDScheduledJobs", "initialize() instance node: not registering the live-cluster scheduled jobs (character expire/restore/export/import, meditation, microtransaction and announcement scans).");
            return;
        }
        long l = (long)((this.MessageDelegator.fcs().TotalTime + 20.0) * 1000.0);
        this.fqp.put(l++, new aoi(this.aaj(new aoc()), 60.0));
        this.fqp.put(l++, new aoi(this.aaj(new apc()), 60.0));
        this.fqp.put(l++, new aoi(this.aaj(new SFPersistenceWorkerExportAllCharacters()), 60.0));
        this.fqp.put(l++, new aoi(this.aaj(new aop()), 60.0));
        this.fqp.put(l++, new aoi(this.aaj(new apn()), 180.0));
        this.fqp.put(l++, new aoi(this.aaj(new apo()), 30.0));
        this.fqp.put(l++, new aoi(this.aaj(new apm()), 180.0));
    }

    @Override
    public void cleanUp() {
        for (aoi aoi2 : this.fqp.values()) {
            this.aai(aoi2.fqw);
        }
        this.fqp.clear();
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.fqg >= 1.0) {
            this.fqg = sFGameTime.TotalTime;
            if (!this.fqh) {
                return;
            }
            if (this.fqp.isEmpty()) {
                return;
            }
            if (this.fqq != null) {
                return;
            }
            long l = (long)(sFGameTime.TotalTime * 1000.0);
            if ((Long)this.fqp.firstKey() > l) {
                return;
            }
            if (((amo)this.bmh()).bln()) {
                return;
            }
            aoi aoi2 = (aoi)this.fqp.remove(this.fqp.firstKey());
            this.aaa(aoi2);
        }
    }

    private final void aaa(aoi aoi2) {
        this.fqq = aoi2;
        boolean bl = false;
        switch (aoi2.fqw.ffx) {
            case EXPIRE_ALL_CHARACTERS: {
                bl = this.fqk;
                break;
            }
            case EXPORT_ALL_CHARACTERS: {
                bl = this.fqi;
                break;
            }
            case RESTORE_ALL_CHARACTERS: {
                bl = this.fql;
                break;
            }
            case IMPORT_ALL_CHARACTERS: {
                bl = this.fqj;
                break;
            }
            case MEDITATION_SCAN: {
                bl = this.fqm;
                break;
            }
            case MICROTRANSACION_SCAN: {
                bl = this.fqn;
                break;
            }
            case ANNOUNCEMENT_SCAN: {
                bl = this.fqo;
                break;
            }
            default: {
                nhv.aav(5, "SFPersistenceWorkerGLDScheduledJobs", "startScheduledJob(): Unhandled worker type " + String.valueOf((Object)aoi2.fqw.ffx));
                bl = false;
                assert (false);
                break;
            }
        }
        if (bl) {
            this.fqq.fqt = this.MessageDelegator.fcs().TotalTime;
            this.aaa(this.fqq.fqw);
        } else {
            long l = (long)((this.MessageDelegator.fcs().TotalTime + this.fqq.fqv) * 1000.0);
            while (this.fqp.containsKey(l)) {
                ++l;
            }
            this.fqp.put(l, this.fqq);
            this.fqq = null;
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (this.fqq == null) {
            nhv.aav(5, "SFPersistenceWorkerGLDScheduledJobs", "childWorkerCompleted(): No CurrentJob when " + String.valueOf(amt2) + " completed");
            assert (false);
            return;
        }
        if (this.fqq.fqw != amt2) {
            nhv.aav(5, "SFPersistenceWorkerGLDScheduledJobs", "childWorkerCompleted(): CurrentJob.Worker " + String.valueOf(this.fqq.fqw) + " Child " + String.valueOf(amt2));
            assert (false);
            return;
        }
        this.fqq.fqu = this.MessageDelegator.fcs().TotalTime;
        long l = (long)((this.fqq.fqu + this.fqq.fqv) * 1000.0);
        while (this.fqp.containsKey(l)) {
            ++l;
        }
        this.fqp.put(l, this.fqq);
        this.fqq = null;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
    }

    private long aaa(SFPersistenceWorkerType sFPersistenceWorkerType) {
        for (Long l : this.fqp.keySet()) {
            if (((aoi)this.fqp.get((Object)l)).fqw.ffx != sFPersistenceWorkerType) continue;
            return l;
        }
        if (this.fqq != null && this.fqq.fqw.ffx == sFPersistenceWorkerType) {
            return 0L;
        }
        return 0L;
    }

    private aoi aab(SFPersistenceWorkerType sFPersistenceWorkerType) {
        for (aoi aoi2 : this.fqp.values()) {
            if (aoi2.fqw.ffx != sFPersistenceWorkerType) continue;
            return aoi2;
        }
        if (this.fqq != null && this.fqq.fqw.ffx == sFPersistenceWorkerType) {
            return this.fqq;
        }
        return null;
    }

    private double aac(SFPersistenceWorkerType sFPersistenceWorkerType) {
        aoi aoi2 = this.aab(sFPersistenceWorkerType);
        if (aoi2 != null) {
            return aoi2.fqv;
        }
        return 0.0;
    }

    private void aaa(SFPersistenceWorkerType sFPersistenceWorkerType, double d) {
        aoi aoi2 = this.aab(sFPersistenceWorkerType);
        if (aoi2 == null) {
            return;
        }
        d = Math.max(d, 1.0);
        long l = this.aaa(sFPersistenceWorkerType);
        if (l > 0L) {
            this.fqp.remove(l);
            l = l - (long)(aoi2.fqv * 1000.0) + (long)(d * 1000.0);
            while (this.fqp.containsKey(l)) {
                ++l;
            }
            this.fqp.put(l, aoi2);
        }
        aoi2.fqv = d;
    }

    public boolean bqr() {
        return this.fqh;
    }

    public void aeh(boolean bl) {
        this.fqh = bl;
    }

    public boolean bqs() {
        return this.fqi;
    }

    public void aei(boolean bl) {
        this.fqi = bl;
    }

    public double bqt() {
        return this.aac(SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS);
    }

    public void aaq(double d) {
        this.aaa(SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS, d);
    }

    public boolean bqu() {
        return this.fqj;
    }

    public void aej(boolean bl) {
        this.fqj = bl;
    }

    public double bqv() {
        return this.aac(SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS);
    }

    public void aar(double d) {
        this.aaa(SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS, d);
    }

    public boolean bqw() {
        return this.fqk;
    }

    public void aek(boolean bl) {
        this.fqk = bl;
    }

    public double bqx() {
        return this.aac(SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS);
    }

    public void aas(double d) {
        this.aaa(SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS, d);
    }

    public boolean bqy() {
        return this.fql;
    }

    public void ael(boolean bl) {
        this.fql = bl;
    }

    public double bqz() {
        return this.aac(SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS);
    }

    public void aat(double d) {
        this.aaa(SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS, d);
    }

    public boolean bra() {
        return this.fqm;
    }

    public double brb() {
        return this.aac(SFPersistenceWorkerType.MEDITATION_SCAN);
    }

    public void aau(double d) {
        this.aaa(SFPersistenceWorkerType.MEDITATION_SCAN, d);
    }

    public double brc() {
        return this.aac(SFPersistenceWorkerType.MICROTRANSACION_SCAN);
    }

    public void aav(double d) {
        this.aaa(SFPersistenceWorkerType.MICROTRANSACION_SCAN, d);
    }
}

