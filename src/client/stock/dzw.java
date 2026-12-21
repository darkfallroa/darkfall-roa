// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public abstract class dzw
extends cgf
implements dzz {
    protected static final int aats = -1;
    protected static final int aatt = 0;
    private Set dhm = ner.rzl();
    private String aatu = null;
    private dzw aatv = null;
    private Enum[] aatw = null;
    private int aatx = -1;

    public String khg() {
        return this.aatu;
    }

    protected void atd(String string) {
        this.aatu = string;
    }

    protected void aaa(Enum[] enumArray) {
        this.aatw = enumArray;
    }

    protected Enum khh() {
        return this.aatw == null || this.aatw.length == 0 || this.aatx < 0 || this.aatx >= this.aatw.length ? null : this.aatw[this.aatx];
    }

    public void aaa(dzz dzz2) {
        if (!this.dhm.contains(dzz2)) {
            this.dhm.add(dzz2);
        }
    }

    public void aab(dzz dzz2) {
        this.dhm.remove(dzz2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMiddlewareMessage() : Error Delivering Message!!!... Message = " + ((lzy)sFMiddlewareMessage).biuk + "... Original To-GUID = " + String.valueOf(((lzy)sFMiddlewareMessage).acon));
                assert (false);
                this.khl();
            }
        }
    }

    protected void aae(String string, int n, String string2) {
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "sendMiddlewareSQLMessage() : SQL query string is null!!!");
            assert (false);
            this.khl();
            return;
        }
        if (string2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "sendMiddlewareSQLMessage() : Database connection name string is null!!!");
            assert (false);
            this.khl();
            return;
        }
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blh(string);
        mam2.dmf(n);
        mam2.blg(string2);
        this.MessageDelegator.aab(mam2);
        this.aatu = string;
    }

    private void aah(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleMiddlewareSQLResultMessage() : Result is null!!!... Context = " + man2.qqw());
            assert (false);
            this.khl();
            return;
        }
        if (noo2.lrj() != 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleMiddlewareSQLResultMessage() : Query " + man2.qqw() + " failed!!!... Error Code = " + noo2.lrj());
            assert (false);
            this.khl();
            return;
        }
        if (man2.qqw() == -1) {
            this.khk();
            return;
        }
        noh[] nohArray = noo2.sqk();
        if (nohArray == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSQLResultForConquestHistory() : SQL query returned no, or not enough, valid columns!!!... SQL = '" + this.aatu + "'");
            assert (false);
            this.khl();
            return;
        }
        this.aaa(noo2, man2.qqw());
    }

    protected void aaa(noo noo2, int n) {
        this.khk();
    }

    protected boolean khi() {
        if (this.aatw == null || this.aatw.length == 0 || this.aatx >= 0) {
            return false;
        }
        this.aatx = 0;
        return this.aaa(this.aatw[this.aatx]);
    }

    protected void khj() {
        if (this.aatw == null || this.aatw.length == 0 || this.aatx < 0) {
            this.khl();
            return;
        }
        if (this.aatx < this.aatw.length - 1) {
            ++this.aatx;
            if (!this.aaa(this.aatw[this.aatx])) {
                this.khl();
                return;
            }
        } else {
            this.khk();
        }
    }

    protected boolean aaa(Enum enum_) {
        return false;
    }

    protected void khk() {
        this.khn();
        if (!this.dhm.isEmpty()) {
            for (dzz dzz2 : this.dhm) {
                dzz2.aac(this);
            }
        }
        this.dhm.clear();
    }

    protected void khl() {
        nhv.aav(5, this.getClass().getSimpleName(), "workFailed() : Work failed to be completed!... SQL = " + this.aatu);
        assert (false);
        this.khn();
        if (!this.dhm.isEmpty()) {
            for (dzz dzz2 : this.dhm) {
                dzz2.aab(this);
            }
        }
        this.dhm.clear();
    }

    protected void aad(dzw dzw2) {
        if (this.aatv != null) {
            this.khn();
        }
        this.aatv = dzw2;
        if (this.aatv != null) {
            this.aatv.aaa(this);
            this.aatv.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aatv);
        }
    }

    protected boolean khm() {
        if (this.aatv == null) {
            return false;
        }
        if (!this.aatv.kgs()) {
            nhv.aav(5, this.getClass().getSimpleName(), "startWork() : Sub-Worker failed to start work!... Sub-Worker = " + String.valueOf(this.aatv));
            assert (false);
            this.khn();
            return false;
        }
        return true;
    }

    @Override
    public void aac(dzw dzw2) {
        nhv.aav(5, this.getClass().getSimpleName(), "workComplete() : Sub-worker reports that work is complete, but no sub-class specific handling exists!");
        assert (false);
        this.khl();
    }

    @Override
    public void aab(dzw dzw2) {
        nhv.aav(5, this.getClass().getSimpleName(), "workFailed() : Database sub-worker failed!... Sub-Worker = " + String.valueOf(this.aatv));
        assert (false);
        this.khl();
    }

    protected void khn() {
        if (this.aatv != null) {
            this.MessageDelegator.aoi(this.aatv.getGUID());
            this.aatv = null;
        }
    }

    public abstract boolean kgs();

    @Override
    public abstract String toString();
}

