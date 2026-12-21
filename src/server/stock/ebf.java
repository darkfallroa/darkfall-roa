// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;
import spenefett.util.SFGUID;

public abstract class ebf {
    protected static final int fcE = 1;
    protected static final int fcF = SFClanForumType.values().length;
    public SFGUID fcG;
    private int Type;
    protected fdn fcH;
    private int fcI = -1;
    private int fcJ = -1;
    private int fcK = 0;
    public static final int fcL = 1;
    public static final int fcM = 2;
    public static final int fcN = 3;
    public static final int fcO = 4;
    public static final int fcP = 5;
    public static final int fcQ = 6;
    public static final int fcR = 7;
    private ArrayList fcS = new ArrayList();

    protected ebf(fdn fdn2, int n2) {
        this.Type = n2;
        this.fcH = fdn2;
    }

    int getType() {
        return this.Type;
    }

    protected void a(ebt ebt2) {
        assert (ebt2.aeO != null);
        this.fcS.add(ebt2);
        if (this.fcJ == -1) {
            this.azB();
        }
    }

    private void azB() {
        assert (this.fcJ == -1);
        assert (this.fcK < this.fcS.size());
        this.fcJ = this.fcK;
        ebt ebt2 = (ebt)this.fcS.get(this.fcJ);
        this.fcI = this.fcH.a(this, "Boards", ebt2.aeO);
    }

    protected void pO(int n2) {
        if (n2 == 0) {
            this.fcH.b(this);
        } else {
            this.fcH.a(this);
        }
    }

    protected abstract void start();

    protected abstract void ni();

    protected abstract void a(ebt var1, int var2);

    void a(int n2, hsy hsy2) {
        if (n2 == this.fcI) {
            assert (this.fcJ != -1);
            assert (this.fcJ < this.fcS.size());
            ebt ebt2 = (ebt)this.fcS.get(this.fcJ);
            int n3 = ebt2.a(hsy2);
            if (n3 != 0) {
                this.fcS.clear();
                this.fcJ = -1;
                this.fcK = 0;
                this.a(ebt2, n3);
            } else {
                this.fcJ = -1;
                ++this.fcK;
                if (this.fcK >= this.fcS.size()) {
                    this.ni();
                } else {
                    this.azB();
                }
            }
        }
    }
}

