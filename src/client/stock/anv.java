// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anv
extends amn {
    private int fmy = -1;
    private aqe fme;
    private LinkedList fmz = ner.rzo();
    private mco fna;
    private boolean fkj;
    private int fnb;

    public anv() {
        super(SFPersistenceWorkerType.LOAD_SPAWNABLE_COLLECTION);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fme = (aqe)this.aaj(new aqe());
        for (int i = 0; i < 5; ++i) {
            this.fmz.add((apr)this.aaj(new apr()));
        }
    }

    @Override
    public void cleanUp() {
        this.aai(this.fme);
        for (apr apr2 : this.fmz) {
            this.aai(apr2);
        }
        this.fmz.clear();
        super.cleanUp();
    }

    public void aiz(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadSpawnableCollection", "setSpawnableTypeIdentifier(): Can't set Identifier while working");
            assert (false);
            return;
        }
        this.fmy = n;
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (amt2 == this.fme) {
            if (bl) {
                this.adx("Child Error");
                return;
            }
            this.fna = (mco)this.fme.bsz();
            this.boq();
        } else {
            if (bl) {
                this.fkj = true;
            }
            this.fmz.add((apr)amt2);
            this.boq();
        }
    }

    @Override
    protected void bmk() {
        this.fna = null;
        this.fkj = false;
        this.fnb = 0;
    }

    @Override
    protected void bmj() {
        switch (this.fmy) {
            case 1: {
                for (apr apr2 : this.fmz) {
                    apr2.ahl(net.bozz);
                }
                break;
            }
            case 2: {
                for (apr apr3 : this.fmz) {
                    apr3.ahl(net.bozu);
                }
                break;
            }
            case 3: {
                for (apr apr4 : this.fmz) {
                    apr4.ahl(net.bozy);
                }
                break;
            }
            default: {
                this.adx("Invalid Type Identifier");
                return;
            }
        }
        this.fme.aaa(mco.class, SFPersistenceStorableCategory.SPAWNABLE.getPersistenceGUID(this.getGUID().getNodeID(), this.fmy));
        this.fme.aem(true);
        this.aaa(this.fme);
    }

    private void boq() {
        while (true) {
            if (this.fkj) {
                if (this.fmz.size() == 5) {
                    this.adx("Child Error");
                }
                return;
            }
            if (this.fna == null || this.fna.bjdi == null || this.fnb == this.fna.bjdi.length) break;
            if (this.fmz.isEmpty()) {
                return;
            }
            mcm mcm2 = this.fna.bjdi[this.fnb];
            ++this.fnb;
            apr apr2 = (apr)this.fmz.pollFirst();
            apr2.aac(mcm2, SFGUID.RESERVED_GUID);
            this.aaa(apr2);
        }
        if ((this.fna == null || this.fna.bjdi == null || this.fnb == this.fna.bjdi.length) && this.fmz.size() == 5) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }
}

