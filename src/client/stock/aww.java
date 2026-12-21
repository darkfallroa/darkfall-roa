// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class aww
extends awr {
    private String FirstName = null;
    private String LastName = null;
    private String fjk = null;
    private String han = null;
    private String hao = null;
    private String hap = null;
    private String haq = null;

    public aww() {
        super(8);
        this.gyt = SFStateObjectConstants$StateObjectTypes.TITLE_COLLECTION;
    }

    public void setFirstName(String string) {
        this.FirstName = string;
    }

    public void setLastName(String string) {
        this.LastName = string;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public void aez(String string) {
        this.han = string;
    }

    public void afa(String string) {
        this.hao = string;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "FirstName";
            }
            case 2: {
                return "LastName";
            }
            case 3: {
                return "ClanName";
            }
            case 4: {
                return "ClanTitle";
            }
            case 5: {
                return "SpecialTitle";
            }
            case 6: {
                return "PrefixTitle";
            }
            case 7: {
                return "SuffixTitle";
            }
        }
        return super.ald(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.FirstName;
                return asu2;
            }
            case 2: {
                asu asu3 = new asu();
                asu3.dhv = n;
                asu3.Value = this.LastName;
                return asu3;
            }
            case 3: {
                asu asu4 = new asu();
                asu4.dhv = n;
                asu4.Value = this.fjk;
                return asu4;
            }
            case 4: {
                asu asu5 = new asu();
                asu5.dhv = n;
                asu5.Value = this.han;
                return asu5;
            }
            case 5: {
                asu asu6 = new asu();
                asu6.dhv = n;
                asu6.Value = this.hao;
                return asu6;
            }
            case 6: {
                asu asu7 = new asu();
                asu7.dhv = n;
                asu7.Value = this.hap;
                return asu7;
            }
            case 7: {
                asu asu8 = new asu();
                asu8.dhv = n;
                asu8.Value = this.haq;
                return asu8;
            }
        }
        return super.abi(n, n2);
    }

    @Override
    public final void aaa(hec hec2, int n) {
        if (hec2.kor() != 12049) {
            return;
        }
        heo heo2 = (heo)hec2;
        boolean bl = false;
        if ((heo2.afnn & 1) > 0) {
            this.FirstName = heo2.FirstName;
            this.abo(1, n);
            bl = true;
        }
        if ((heo2.afnn & 2) > 0) {
            this.LastName = heo2.LastName;
            this.abo(2, n);
            bl = true;
        }
        if ((heo2.afnn & 4) > 0) {
            this.fjk = heo2.fjk;
            this.abo(3, n);
            bl = true;
        }
        if ((heo2.afnn & 8) > 0) {
            this.han = heo2.han;
            this.abo(4, n);
            bl = true;
        }
        if ((heo2.afnn & 0x10) > 0) {
            this.hao = heo2.hao;
            this.abo(5, n);
            bl = true;
        }
        if ((heo2.afnn & 0x20) > 0) {
            this.hap = heo2.hap;
            this.abo(6, n);
            bl = true;
        }
        if ((heo2.afnn & 0x40) > 0) {
            this.haq = heo2.haq;
            this.abo(7, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        }
    }
}

