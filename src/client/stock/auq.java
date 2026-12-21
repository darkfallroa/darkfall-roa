// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class auq
extends avk {
    private int goc = 0;
    private float god = 0.0f;

    public auq(boolean bl) {
        super(SFStateObjectConstants$EventPropertyTypes.CONTAINER_ITEM);
        if (bl) {
            this.grj = new auy[1];
            this.grj[0] = new auy(this, 256);
        } else {
            this.grj = new auy[3];
            this.grj[0] = new auy(this, 1);
            this.grj[1] = new auy(this, 4);
            this.grj[2] = new auy(this, 256);
        }
    }

    public void alq(int n) {
        this.goc = n;
    }

    public float cat() {
        return this.god;
    }

    public void abp(float f) {
        this.god = f;
    }

    @Override
    public atj alf(int n) {
        atf atf2 = new atf();
        atf2.dhv = this.caz();
        if (this.goc != 4) {
            if (this.alz(1) > n && !this.gri) {
                atf2.goz = 1;
                atf2.goc = this.goc;
                atf2.GUID = this.GUID;
                return atf2;
            }
            if (this.alz(4) > n && this.gri) {
                atf2.goz = 4;
                atf2.goc = this.goc;
                atf2.GUID = this.GUID;
                return atf2;
            }
        }
        if (this.alz(256) > n) {
            atf2.goz |= 0x108;
            atf2.GUID = this.GUID;
            atf2.god = this.god;
        }
        if (atf2.GUID == null) {
            return null;
        }
        return atf2;
    }

    public String toString() {
        return "SFContainerItemEventProperty: ContainerType=" + this.goc + " GUID=" + String.valueOf(this.GUID);
    }
}

