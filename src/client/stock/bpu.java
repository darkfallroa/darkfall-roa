// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFVector3;

public class bpu
extends SFObject
implements bbj {
    private Map mdh = ner.rzk();
    protected SFVector3 Position = null;
    protected nir Rotation = null;
    protected float Scale = 1.0f;
    protected int mdi = 0;
    protected ngl mdj = null;
    protected float mdk = 0.0f;
    protected boolean mdl = false;

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    @Override
    public SFVector3 cob() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.shq();
    }

    @Override
    public void aab(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new nir(sFVector3);
        } else {
            this.Rotation.akb(sFVector3);
        }
    }

    @Override
    public nir getRotation() {
        return this.Rotation;
    }

    @Override
    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public void aak(Object object) {
        if (object != null) {
            if (object instanceof cgf) {
                cgf cgf2 = (cgf)object;
                this.mdh.put(cgf2.getGUID(), object);
            } else if (object instanceof dyr) {
                dyr dyr2 = (dyr)object;
                this.mdh.put(dyr2.getGUID(), object);
            }
        } else {
            return;
        }
    }

    public Map esv() {
        return this.mdh;
    }

    public int esw() {
        return this.mdi;
    }

    public void axb(int n) {
        this.mdi = n;
    }

    public ngl esx() {
        return this.mdj;
    }

    public void aac(ngl ngl2) {
        this.mdj = ngl2;
    }

    public boolean esy() {
        return this.mdl;
    }

    public void ajc(boolean bl) {
        this.mdl = bl;
    }

    public float esz() {
        return this.mdk;
    }

    public void aga(float f) {
        this.mdk = f;
    }
}

