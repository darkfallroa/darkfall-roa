// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;

public abstract class hrv {
    protected static final hhq aobp = hhq.akxy;
    protected final SFStore aobq;
    public final SFGUID aobr;
    public final SFGuiItemClass aobs;
    private final nfo aobt = new nfo();
    private final nfo aobu = new nfo();
    private boolean amkw;
    private cfh aobv;
    protected float gpi;
    protected boolean aobw;
    public int aobx;
    private boolean aoby;
    private boolean aobz;
    private boolean aoca = false;
    private Map aocb = ner.rzk();

    public hrv(SFStore sFStore, SFGUID sFGUID, SFGuiItemClass sFGuiItemClass) {
        assert (sFGuiItemClass != null);
        assert (sFGUID != null);
        this.aobq = sFStore;
        this.aobr = sFGUID;
        this.aobs = sFGuiItemClass;
        this.amkw = true;
        this.aoby = sFGuiItemClass instanceof hsa;
        this.aobz = sFGuiItemClass instanceof hry;
        this.bat(true);
    }

    public final void mhs() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final boolean mht() {
        return this.amkw;
    }

    public final boolean aaa(cfh cfh2) {
        assert (this.amkw);
        boolean bl = this.aab(cfh2);
        if (bl) {
            this.mhu();
        }
        if (this.aoby && !this.aoca) {
            this.mhy();
        }
        return bl;
    }

    protected final void mhu() {
        assert (this.amkw);
        this.aobu.say();
    }

    public boolean mhv() {
        return this.aoby;
    }

    public boolean mhw() {
        return this.aobz;
    }

    public boolean mhx() {
        if (!this.aoby) {
            return false;
        }
        double d = SFGuiManagerDarkfall.aoff.bcal.ryj();
        double d2 = ((hsf)this).mks();
        double d3 = ((hsf)this).mkt();
        return d >= d2 && d <= d3;
    }

    private void mhy() {
        dhf dhf2 = ((hsf)this).mkl();
        if (dhf2 == null || !(dhf2 instanceof SFActiveSkill)) {
            return;
        }
        axn[] axnArray = ((SFActiveSkill)dhf2).ilz();
        if (axnArray != null) {
            for (axn axn2 : axnArray) {
                aym aym2;
                int n;
                if (!(axn2 instanceof aym) || (n = (aym2 = (aym)axn2).cgd()) == SFResourceConstants.ujp || n == SFResourceConstants.uge) continue;
                int n2 = aym2.cgd();
                int n3 = aym2.cgh();
                this.aocb.put(n2, n3);
            }
        }
        this.aoca = true;
    }

    public boolean aaa(hzk hzk2) {
        if (this.aobz) {
            return true;
        }
        if (hzk2 == null) {
            aobp.bro("Manager is NULL!!!");
            return false;
        }
        for (Map.Entry entry : this.aocb.entrySet()) {
            int n = (Integer)entry.getKey();
            int n2 = (Integer)entry.getValue();
            if (n == SFResourceConstants.ujp || n == SFResourceConstants.uge || hzk2.cye(n) >= n2) continue;
            return false;
        }
        return true;
    }

    public boolean mhz() {
        if (!this.aoby) {
            return false;
        }
        dhf dhf2 = ((hsf)this).mkl();
        if (dhf2 != null && dhf2 instanceof SFActiveSkill) {
            SFActiveSkill$SkillStates sFActiveSkill$SkillStates = ((SFActiveSkill)dhf2).ilr();
            return sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT || sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.POST_ATTACK;
        }
        return false;
    }

    public final nlg mia() {
        assert (this.amkw);
        return this.mil();
    }

    public final huf mib() {
        assert (this.amkw);
        return this.mim();
    }

    public final boolean mic() {
        assert (this.amkw);
        return this.aobw;
    }

    public final float mid() {
        assert (this.amkw);
        return this.gpi;
    }

    public final hub[] mie() {
        assert (this.amkw);
        ArrayList arrayList = new ArrayList();
        this.adj(arrayList);
        return arrayList.toArray(new hub[arrayList.size()]);
    }

    public final cfh mif() {
        assert (this.amkw);
        return this.aobv;
    }

    public final ndi mig() {
        return this.aobt;
    }

    public final ndi mih() {
        return this.aobu;
    }

    public final boolean aab(hrv hrv2) {
        if (!this.aobs.aac(hrv2.aobs)) {
            return false;
        }
        return nle.aaj(this.aobr, hrv2.aobr);
    }

    public abstract List fof();

    public abstract nlg mii();

    public abstract nlg mij();

    public abstract nlg mik();

    public boolean equals(Object object) {
        if (object instanceof hrv) {
            return this.aab((hrv)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.aobr.hashCode();
    }

    public String toString() {
        return null;
    }

    protected void lxh() {
        assert (this.amkw);
        this.aobt.say();
        this.bat(false);
        this.amkw = false;
    }

    protected abstract nlg mil();

    protected abstract huf mim();

    protected boolean aab(cfh cfh2) {
        float f;
        boolean bl;
        assert (cfh2.getGUID().equals(this.aobr));
        assert (cfh2.fso().getType() == this.aobs.Type);
        boolean bl2 = false;
        if (!nle.aaj(cfh2, this.aobv)) {
            this.aobv = cfh2;
            bl2 = true;
        }
        if ((bl = cfh2.fsn()) != this.aobw) {
            this.aobw = bl;
            bl2 = true;
        }
        if (!nfu.abs(this.gpi, f = cfh2.cbu())) {
            this.gpi = f;
            bl2 = true;
        }
        return bl2;
    }

    protected abstract void adj(List var1);

    private void bat(boolean bl) {
        if (this.aobq != null) {
            this.aobq.aaa(bl, this);
        }
    }
}

