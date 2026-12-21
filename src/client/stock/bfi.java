// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;

public class bfi
implements rff {
    final /* synthetic */ SFAISpawnpoint cmje;

    public bfi(SFAISpawnpoint sFAISpawnpoint) {
        this.cmje = sFAISpawnpoint;
    }

    public boolean aad(bfo bfo2) {
        return bfo2.dkb() == null;
    }

    public void aae(bfo bfo2) {
        this.cmje.aab(bfo2);
    }

    public boolean aaf(bfo bfo2) {
        this.cmje.aaa(bfo2);
        return bfo2.dkb() != null;
    }

    public boolean aag(bfo bfo2) {
        return bfo2.dkb().cro();
    }

    public boolean aah(bfo bfo2) {
        return this.cmje.aac(bfo2);
    }

    public void aai(bfo bfo2) {
        bfo2.dkb().aav(this.cmje.ihy);
        this.cmje.iux.ixc = false;
    }

    @Override
    public void wos() {
        this.cmje.djz();
    }

    public double aaj(bfo bfo2) {
        return bfo2.dkc();
    }

    @Override
    public /* synthetic */ double aey(Object object) {
        return this.aaj((bfo)object);
    }

    @Override
    public /* synthetic */ void aex(Object object) {
        this.aai((bfo)object);
    }

    @Override
    public /* synthetic */ boolean aew(Object object) {
        return this.aah((bfo)object);
    }

    @Override
    public /* synthetic */ boolean aev(Object object) {
        return this.aag((bfo)object);
    }

    @Override
    public /* synthetic */ boolean aeu(Object object) {
        return this.aaf((bfo)object);
    }

    @Override
    public /* synthetic */ void aet(Object object) {
        this.aae((bfo)object);
    }

    @Override
    public /* synthetic */ boolean aes(Object object) {
        return this.aad((bfo)object);
    }
}

