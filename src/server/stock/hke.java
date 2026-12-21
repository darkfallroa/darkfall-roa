// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGameTime;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class hke
extends liu
implements lct {
    private double ins = 0.0;
    private boolean btD = true;
    private boolean int = true;
    private boolean inu = true;
    private boolean inv = true;
    private boolean inw = true;
    private boolean lJM = true;
    private TreeMap inx = kvs.cgJ();
    private ivv iny;

    public hke() {
        super(SFPersistenceWorkerType.GAMELOGIC_DISTRIBUTOR_SCHEDULED_JOBS);
    }

    @Override
    public void initialize() {
        super.initialize();
        long l2 = (long)((this.MessageDelegator.yx().TotalTime + 20.0) * 1000.0);
        this.inx.put(l2++, new ivv(this.c(new iuf()), 60.0));
        this.inx.put(l2++, new ivv(this.c(new itt()), 60.0));
        this.inx.put(l2++, new ivv(this.c(new can()), 60.0));
        this.inx.put(l2++, new ivv(this.c(new kyv()), 60.0));
        this.inx.put(l2++, new ivv(this.c(new mbw()), 180.0));
    }

    @Override
    public void cleanUp() {
        for (ivv ivv2 : this.inx.values()) {
            this.b(ivv2.jjx);
        }
        this.inx.clear();
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.ins >= 1.0) {
            this.ins = sFGameTime.TotalTime;
            if (!this.btD) {
                return;
            }
            if (this.inx.isEmpty()) {
                return;
            }
            if (this.iny != null) {
                return;
            }
            long l2 = (long)(sFGameTime.TotalTime * 1000.0);
            if ((Long)this.inx.firstKey() > l2) {
                return;
            }
            if (((jao)this.bTF()).bFX()) {
                return;
            }
            ivv ivv2 = (ivv)this.inx.remove(this.inx.firstKey());
            this.a(ivv2);
        }
    }

    private final void a(ivv ivv2) {
        this.iny = ivv2;
        boolean bl2 = false;
        switch (ivv2.jjx.jOd) {
            case EXPIRE_ALL_CHARACTERS: {
                bl2 = this.inv;
                break;
            }
            case EXPORT_ALL_CHARACTERS: {
                bl2 = this.int;
                break;
            }
            case RESTORE_ALL_CHARACTERS: {
                bl2 = this.inw;
                break;
            }
            case IMPORT_ALL_CHARACTERS: {
                bl2 = this.inu;
                break;
            }
            case MEDITATION_SCAN: {
                bl2 = this.lJM;
                break;
            }
            default: {
                dkh.c(5, "SFPersistenceWorkerGLDScheduledJobs", "startScheduledJob(): Unhandled worker type " + (Object)((Object)ivv2.jjx.jOd));
                bl2 = false;
                assert (false);
                break;
            }
        }
        if (bl2) {
            this.iny.jju = this.MessageDelegator.yx().TotalTime;
            this.d(this.iny.jjx);
        } else {
            long l2 = (long)((this.MessageDelegator.yx().TotalTime + this.iny.jjw) * 1000.0);
            while (this.inx.containsKey(l2)) {
                ++l2;
            }
            this.inx.put(l2, this.iny);
            this.iny = null;
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (this.iny == null) {
            dkh.c(5, "SFPersistenceWorkerGLDScheduledJobs", "childWorkerCompleted(): No CurrentJob when " + jqk2 + " completed");
            assert (false);
            return;
        }
        if (this.iny.jjx != jqk2) {
            dkh.c(5, "SFPersistenceWorkerGLDScheduledJobs", "childWorkerCompleted(): CurrentJob.Worker " + this.iny.jjx + " Child " + jqk2);
            assert (false);
            return;
        }
        this.iny.jjv = this.MessageDelegator.yx().TotalTime;
        long l2 = (long)((this.iny.jjv + this.iny.jjw) * 1000.0);
        while (this.inx.containsKey(l2)) {
            ++l2;
        }
        this.inx.put(l2, this.iny);
        this.iny = null;
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
    }

    private long a(SFPersistenceWorkerType sFPersistenceWorkerType) {
        for (Long l2 : this.inx.keySet()) {
            if (((ivv)this.inx.get((Object)l2)).jjx.jOd != sFPersistenceWorkerType) continue;
            return l2;
        }
        if (this.iny != null && this.iny.jjx.jOd == sFPersistenceWorkerType) {
            return 0L;
        }
        return 0L;
    }

    private ivv b(SFPersistenceWorkerType sFPersistenceWorkerType) {
        for (ivv ivv2 : this.inx.values()) {
            if (ivv2.jjx.jOd != sFPersistenceWorkerType) continue;
            return ivv2;
        }
        if (this.iny != null && this.iny.jjx.jOd == sFPersistenceWorkerType) {
            return this.iny;
        }
        return null;
    }

    private double c(SFPersistenceWorkerType sFPersistenceWorkerType) {
        ivv ivv2 = this.b(sFPersistenceWorkerType);
        if (ivv2 != null) {
            return ivv2.jjw;
        }
        return 0.0;
    }

    private void a(SFPersistenceWorkerType sFPersistenceWorkerType, double d2) {
        ivv ivv2 = this.b(sFPersistenceWorkerType);
        if (ivv2 == null) {
            return;
        }
        d2 = Math.max(d2, 1.0);
        long l2 = this.a(sFPersistenceWorkerType);
        if (l2 > 0L) {
            this.inx.remove(l2);
            l2 = l2 - (long)(ivv2.jjw * 1000.0) + (long)(d2 * 1000.0);
            while (this.inx.containsKey(l2)) {
                ++l2;
            }
            this.inx.put(l2, ivv2);
        }
        ivv2.jjw = d2;
    }

    public boolean brH() {
        return this.btD;
    }

    public void lk(boolean bl2) {
        this.btD = bl2;
    }

    public boolean brI() {
        return this.int;
    }

    public void ll(boolean bl2) {
        this.int = bl2;
    }

    public double brJ() {
        return this.c(SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS);
    }

    public void aR(double d2) {
        this.a(SFPersistenceWorkerType.EXPORT_ALL_CHARACTERS, d2);
    }

    public boolean brK() {
        return this.inu;
    }

    public void lm(boolean bl2) {
        this.inu = bl2;
    }

    public double brL() {
        return this.c(SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS);
    }

    public void aS(double d2) {
        this.a(SFPersistenceWorkerType.IMPORT_ALL_CHARACTERS, d2);
    }

    public boolean brM() {
        return this.inv;
    }

    public void ln(boolean bl2) {
        this.inv = bl2;
    }

    public double brN() {
        return this.c(SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS);
    }

    public void aT(double d2) {
        this.a(SFPersistenceWorkerType.EXPIRE_ALL_CHARACTERS, d2);
    }

    public boolean brO() {
        return this.inw;
    }

    public void lo(boolean bl2) {
        this.inw = bl2;
    }

    public double brP() {
        return this.c(SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS);
    }

    public void aU(double d2) {
        this.a(SFPersistenceWorkerType.RESTORE_ALL_CHARACTERS, d2);
    }

    public boolean cwm() {
        return this.lJM;
    }

    public double cwn() {
        return this.c(SFPersistenceWorkerType.MEDITATION_SCAN);
    }

    public void cp(double d2) {
        this.a(SFPersistenceWorkerType.MEDITATION_SCAN, d2);
    }
}

