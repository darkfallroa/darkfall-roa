// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGamelogicInfo;

public class aob
extends amn {
    private static Set foz = ner.rzl();
    private aqe fme;
    private aqq fpa;
    private mcc fpb;
    private int dfe;

    public aob() {
        super(SFPersistenceWorkerType.STORE_REIMBURSED_ITEM);
    }

    public void aaa(mcc mcc2, int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerStoreReimbursedItem", "setItemAndCharacter: Can't set item and character while working");
            assert (false);
            return;
        }
        this.fpb = mcc2;
        this.dfe = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fme = (aqe)this.aaj(new aqe());
        this.fpa = (aqq)this.aaj(new aqq());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fme);
        this.aai(this.fpa);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            foz.remove(this.dfe);
            return;
        }
        if (amt2 == this.fme) {
            mch mch2 = (mch)this.fme.bsz();
            if (mch2 == null) {
                mch2 = new mch();
            }
            if (mch2.fun == null) {
                mch2.fun = new mcc[]{this.fpb};
            } else {
                njb njb2;
                boolean bl2 = false;
                ngx ngx2 = SFGamelogicInfo.sby().brf(this.fpb.bjcx);
                if (ngx2 != null && ngx2 instanceof njb && (njb2 = (njb)ngx2).fnz()) {
                    for (mcc mcc2 : mch2.fun) {
                        String string = mcc2.bjcx;
                        if (!this.fpb.bjcx.equals(string)) continue;
                        mcc2.gjm += this.fpb.gjm;
                        bl2 = true;
                        break;
                    }
                }
                if (!bl2) {
                    mch2.fun = Arrays.copyOf(mch2.fun, mch2.fun.length + 1);
                    mch2.fun[mch2.fun.length - 1] = this.fpb;
                }
            }
            this.fpa.aac(mch2, this.fme.bol());
            this.aaa(this.fpa);
        } else {
            this.adx(null);
            foz.remove(this.dfe);
        }
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("CharacterID not set");
            return;
        }
        if (this.fpb == null) {
            this.adx("Item not set");
            return;
        }
        if (foz.contains(this.dfe)) {
            this.bmg();
            return;
        }
        foz.add(this.dfe);
        this.fme.aaa(mch.class, SFPersistenceStorableCategory.REIMBURSED.getPersistenceGUID(this.dfe));
        this.fme.aem(true);
        this.aaa(this.fme);
    }
}

