// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class awv
extends avo {
    private nip[] hah = new nip[3];
    private int hai = 0;
    private nip haj = null;
    private SFGUID lyy = null;
    public int hak = -1;
    private int hal = 0;

    public awv() {
        super(6);
        this.gyt = SFStateObjectConstants$StateObjectTypes.STREAMING_MESH;
        this.gzb = 5;
    }

    public awv(int n) {
        super(n);
        this.gyt = SFStateObjectConstants$StateObjectTypes.STREAMING_MESH;
        this.gzb = 5;
    }

    public nip[] cdc() {
        return this.hah;
    }

    public int cdd() {
        return this.hai;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 5: {
                return "PositionalData";
            }
        }
        return super.ald(n);
    }

    public final asq cde() {
        if (this.haj == null) {
            return this.abi(5, -1);
        }
        asp asp2 = new asp();
        asp2.dhv = 5;
        asp2.gls = this.haj;
        return asp2;
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2.kor() != 12041) {
            nhv.aav(5, "SFStreamingMeshStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        heb heb2 = (heb)hec2;
        boolean bl = false;
        if ((heb2.afnn & 4) > 0) {
            assert (heb2.pql != null);
            nip nip2 = heb2.pql;
            boolean bl2 = false;
            if ((heb2.afnn & 8) > 0 && this.amw(8)) {
                boolean bl3 = this.lyy == null ? heb2.chzf != null : !this.lyy.equals(heb2.chzf);
                this.lyy = heb2.chzf;
                if (bl3) {
                    this.abo(8, n);
                }
                if (heb2.chzg != null) {
                    nip nip3 = heb2.chzg;
                    nip3.cjwu = true;
                    nip3.gli = n;
                    this.hal = nip3.btmc;
                    this.hah[this.hai++] = nip3;
                    if (this.hai == 3) {
                        this.hai = 0;
                    }
                    this.abo(5, n);
                    nip2.gli = n;
                    this.haj = nip2;
                    bl = true;
                } else {
                    bl2 = true;
                }
            } else {
                bl2 = true;
            }
            if (bl2) {
                nip2.gli = n;
                if (nip2.btmc <= this.hal) {
                    nhv.aav(5, "SFStreamingMeshStateObject", "handleUpdateMessage(): LastPhysicsStep=" + this.hal + " Update PS=" + nip2.btmc);
                }
                this.hal = nip2.btmc;
                this.hah[this.hai++] = nip2;
                if (this.hai == 3) {
                    this.hai = 0;
                }
                this.abo(5, n);
                this.haj = nip2;
                bl = true;
            }
        }
        if ((heb2.afnn & 1) > 0) {
            nhv.aav(5, "SFStreamingMeshStateObject", "handleUpdateMessage() Should not update position or rotation properties.");
            nhv.aav(5, "SFStreamingMeshStateObject", "handleUpdateMessage() FileName='" + this.FileName + "'");
            super.aaa(hec2, n);
        }
        if ((heb2.afnn & 2) > 0) {
            super.aaa(hec2, n);
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    protected SFVector3 cbw() {
        if (this.haj == null) {
            return super.cbw();
        }
        return this.haj.shh();
    }

    @Override
    protected nir cbx() {
        if (this.haj == null) {
            return super.cbx();
        }
        return this.haj.shj();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 5: {
                asp asp2 = new asp();
                asp2.dhv = n;
                if (this.haj != null) {
                    if (this.haj.gli <= n2) {
                        return null;
                    }
                    asp2.gls = this.haj;
                }
                return asp2;
            }
            case 8: {
                asm asm2 = new asm();
                asm2.dhv = n;
                asm2.cxr = this.lyy;
                return asm2;
            }
        }
        return super.abi(n, n2);
    }
}

