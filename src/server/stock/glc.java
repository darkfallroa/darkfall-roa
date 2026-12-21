// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class glc
extends jsx
implements jdv {
    private cnt ld = null;
    private int lf = 0;
    private boolean hsc = false;
    private boolean fDB = false;
    private SFGUID hsd = null;
    private SFGUID hse = null;

    public glc() {
        super(false);
    }

    @Override
    public final exn eR() {
        return this.ld;
    }

    @Override
    public final void a(exn exn2) {
        this.ld = (cnt)exn2;
    }

    public boolean aOg() {
        return this.hsc;
    }

    public boolean bfz() {
        return this.fDB;
    }

    public void hT(SFGUID sFGUID) {
        this.hse = sFGUID;
        assert (this.hse != null);
        if (this.ld == null) {
            return;
        }
        this.ld.eG(true);
    }

    public abk hU(SFGUID sFGUID) {
        this.hse = sFGUID;
        assert (this.hse != null);
        SFGUID sFGUID2 = this.ld.eG(false);
        return ((fxn)this.ld.rK()).hA(sFGUID2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hsc) {
            return;
        }
        if (this.ld != null && this.ld.rK() != null) {
            this.hsc = true;
            this.ld.rK().nV(true);
        }
    }

    @Override
    public final SFGUID atH() {
        return this.hsd;
    }

    @Override
    public void initialize() {
        assert (this.ld == null);
        super.initialize();
        this.hsc = false;
        if (this.ObjectType == 116) {
            jst jst2 = (jst)this.MessageDelegator.a(13852, this.GUID, this.hsd);
            this.MessageDelegator.w(jst2);
        }
    }

    @Override
    public final void atG() {
        this.bfB();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 7936: {
                if (this.ld == null) {
                    return;
                }
                this.ld.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 9986: {
                        this.a((hoj)sFMessageBase);
                        break block0;
                    }
                    case 4878: {
                        this.c((ixw)sFMessageBase);
                        break block0;
                    }
                    case 13853: {
                        this.a((ayy)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void bfA() {
        assert (this.fDB);
        this.hsc = false;
        this.fDB = false;
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                this.lf = ((kyx)enm2).Value;
                this.hsd = bvd.j(this.GUID, this.lf);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    private void a(ayy ayy2) {
        if (this.ld == null) {
            return;
        }
        this.ld.hM(ayy2.bro);
    }

    private void c(ixw ixw2) {
        if (!ixw2.cC().equals(this.hse)) {
            return;
        }
        if (this.ld == null) {
            return;
        }
        if (this.ld != null) {
            this.ld.aic();
        }
        this.fDB = true;
    }

    private void a(hoj hoj2) {
        if (!hoj2.cC().equals(this.hsd)) {
            return;
        }
        if (this.ld != null) {
            this.ld.aic();
        }
        this.fDB = true;
    }

    private void bfB() {
        assert (this.ld.rK() != null);
        assert (this.hse != null);
        ady ady2 = (ady)this.MessageDelegator.a(4879, this.GUID, this.hse);
        this.MessageDelegator.w(ady2);
    }
}

