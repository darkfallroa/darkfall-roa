// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.clan.SFClanForumType;
import spenefett.util.SFGUID;

public abstract class bhr {
    protected static final int jnw = 1;
    protected static final int jnx = SFClanForumType.values().length;
    public SFGUID jny;
    private int Type;
    protected bho jnz;
    private int joa = -1;
    private int job = -1;
    private int joc = 0;
    public static final int jod = 1;
    public static final int joe = 2;
    public static final int jof = 3;
    public static final int jog = 4;
    public static final int joh = 5;
    public static final int joi = 6;
    public static final int joj = 7;
    private ArrayList jok = new ArrayList();

    protected bhr(bho bho2, int n) {
        this.Type = n;
        this.jnz = bho2;
    }

    int getType() {
        return this.Type;
    }

    protected void aaa(bhs bhs2) {
        assert (bhs2.fws != null);
        this.jok.add(bhs2);
        if (this.job == -1) {
            this.dry();
        }
    }

    private void dry() {
        assert (this.job == -1);
        assert (this.joc < this.jok.size());
        this.job = this.joc;
        bhs bhs2 = (bhs)this.jok.get(this.job);
        this.joa = this.jnz.aaa(this, "Boards", bhs2.fws);
    }

    protected void ate(int n) {
        if (n == 0) {
            this.jnz.aab(this);
        } else {
            this.jnz.aaa(this);
        }
    }

    protected abstract void bmb();

    protected abstract void drz();

    protected abstract void aaa(bhs var1, int var2);

    void aaa(int n, noo noo2) {
        if (n == this.joa) {
            assert (this.job != -1);
            assert (this.job < this.jok.size());
            bhs bhs2 = (bhs)this.jok.get(this.job);
            int n2 = bhs2.aah(noo2);
            if (n2 != 0) {
                this.jok.clear();
                this.job = -1;
                this.joc = 0;
                this.aaa(bhs2, n2);
            } else {
                this.job = -1;
                ++this.joc;
                if (this.joc >= this.jok.size()) {
                    this.drz();
                } else {
                    this.dry();
                }
            }
        }
    }
}

