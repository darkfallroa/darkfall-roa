// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class vk
extends enm {
    public SFColorRGBA TY = null;

    public vk() {
        super(11);
    }

    @Override
    public Object dK() {
        return this.TY;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        vk vk2 = (vk)enm2;
        vk2.TY = new SFColorRGBA(this.TY);
    }
}

