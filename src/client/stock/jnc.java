// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gui.darkfall.ActionObservers;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jnc {
    public static final nhw auzf = hhq.akxy;
    public static final String auzg = jnc.class.getSimpleName();
    final Map auzh = ner.rzk();
    final SFGuiManagerDarkfall auzi;
    final njj auzj;
    bqz auzk;
    private final SFManagerForCharacter auzl;
    brc auzm = null;
    boolean auzn = false;
    SFGUID blni;
    final sfs cvjt = new sfs();
    final nfr auzo = new nfr();
    final nfo auzp = new nfo();
    final nfo auzq = new nfo();
    private final nfr auzr = new nfr();
    private final nfr auzs = new nfr();
    private final nfr auzt = new nfr();
    private final nfr auzu = new nfr();
    private final nfr auzv = new nfr();
    private final nfr auzw = new nfr();
    private final nfr auzx = new nfr();
    private final ndf auzy = new jnd(this);
    private final ndf auzz = new jne(this);
    private final ndf avaa = new jnf(this);
    private final ndf avab = new jng(this);
    private final ndf avac = new jnh(this);
    private final ActionObservers avad = new jni(this);
    private final ActionObservers avae = new jnj(this);
    private final int cvju;

    private SFGUID ylk() {
        return net.dwn(this.cvju);
    }

    public jnc(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, SFManagerForCharacter sFManagerForCharacter, int n) {
        this.auzi = sFGuiManagerDarkfall;
        this.auzj = njj2;
        this.auzl = sFManagerForCharacter;
        this.cvju = n;
        this.auzh.put(3, SFSpecialEffectConstants.yht);
        this.auzh.put(2, SFSpecialEffectConstants.yhu);
        this.auzh.put(1, SFSpecialEffectConstants.yhv);
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    void aav(Collection collection) {
        for (brc brc2 : collection) {
            if (brc2.cau() == this.auzl.aumn.getObjectSpaceGUID()) {
                this.aac(brc2);
            }
            this.auzr.abt(brc2);
        }
    }

    void aaw(Collection collection) {
        for (brc brc2 : collection) {
            if (brc2.cau() == this.auzl.aumn.getObjectSpaceGUID()) {
                this.aac(brc2);
            }
            this.auzs.abt(brc2);
        }
    }

    void aax(Collection collection) {
        for (Integer n : collection) {
            this.auzt.abt(n);
        }
    }

    private void aac(brc brc2) {
        if (this.auzm != null && (brc2.cav() != this.auzm.cav() || brc2.euz() == SFDuelMemberStatus.NOT_READY && this.auzm.euz() != SFDuelMemberStatus.NOT_READY)) {
            this.cvjt.clear();
        }
        this.auzm = brc2;
        this.auzx.abt(brc2);
        this.aad(brc2);
    }

    void aad(brc brc2) {
        fkt fkt2 = (fkt)new ekn().chs(33301);
        fkt2.bfa(this.auzl.aumn);
        fkt2.ahop = brc2;
        fkt2.ahoo = this.blni;
        this.auzj.btqb.aah(fkt2);
    }

    public nfr oic() {
        return this.auzo;
    }

    public nfo oid() {
        return this.auzp;
    }

    public nfo oie() {
        return this.auzq;
    }

    public nfr oif() {
        return this.auzr;
    }

    public nfr oig() {
        return this.auzs;
    }

    public nfr oih() {
        return this.auzt;
    }

    private void bal(boolean bl) {
        this.auzj.btpz.aab(bl, fke.class, this.auzy);
        this.auzj.btpz.aab(bl, fkk.class, this.auzz);
        this.auzj.btpz.aab(bl, fkq.class, this.avaa);
        this.auzj.btpz.aab(bl, fky.class, this.avab);
        this.auzj.btpz.aab(bl, fkw.class, this.avac);
        ActionObservers$EVENT.CROUCH.registerObserver(bl, this.avad);
        ActionObservers$EVENT.CROUCH_STOP.registerObserver(bl, this.avae);
    }

    public bqz oii() {
        return this.auzk;
    }

    public brc oij() {
        return this.auzm;
    }

    public void oik() {
        if (this.auzm == null) {
            return;
        }
        if (this.auzm.euz() == SFDuelMemberStatus.READY || this.cvjt.yks()) {
            this.oim();
        } else {
            this.oil();
        }
    }

    public void oil() {
        this.cvjt.ykt();
        this.auzj.btqb.aah(this.ato(4));
    }

    public void oim() {
        this.cvjt.clear();
        this.auzj.btqb.aah(this.ato(5));
    }

    public void oin() {
        this.auzj.btqb.aah(this.ato(6));
    }

    public void dcj(int n) {
        fkb fkb2 = this.ato(3);
        fkb2.gof = n;
        this.auzj.btqb.aah(fkb2);
    }

    public void oio() {
        this.auzj.btqb.aah(this.ato(0));
    }

    public void oip() {
        this.auzj.btqb.aah(this.ato(1));
    }

    fkb ato(int n) {
        fkb fkb2 = (fkb)this.auzj.btqa.atl(33282);
        fkb2.aal(this.auzi.bcan);
        fkb2.bfa(this.ylk());
        fkb2.abac = n;
        return fkb2;
    }

    public boolean oiq() {
        return this.auzn;
    }

    void aay(Collection collection) {
        for (brf brf2 : collection) {
            this.auzu.abt(brf2);
        }
    }

    void aaz(Collection collection) {
        for (brf brf2 : collection) {
            this.auzv.abt(brf2);
        }
    }

    void aba(Collection collection) {
        for (Integer n : collection) {
            this.auzw.abt(n);
        }
    }

    public nfr oir() {
        return this.auzu;
    }

    public nfr ois() {
        return this.auzv;
    }

    public nfr oit() {
        return this.auzw;
    }

    public nfr oiu() {
        return this.auzx;
    }
}

