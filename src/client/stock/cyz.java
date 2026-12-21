// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class cyz
extends SFPhysicalObject
implements cgj {
    private int hat = 0;
    protected bzr nuz = null;

    public cyz(boolean bl) {
        super(bl);
        this.setObjectType(96);
    }

    public final int hve() {
        return this.hat;
    }

    public final void bme(int n) {
        this.hat = n;
    }

    public final bzr hvf() {
        return this.nuz;
    }

    public final void aac(bzr bzr2) {
        this.nuz = bzr2;
    }

    @Override
    public final void addRelation(dyr dyr2) {
        switch (dyr2.getRelationType()) {
            case 1033: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject == null) {
                    return;
                }
                if (!(sFObject instanceof bzr)) {
                    return;
                }
                if (this.nuz == null) {
                    this.nuz = (bzr)sFObject;
                    break;
                }
                if (this.nuz.getGUID().equals(sFObject.getGUID())) break;
                this.nuz = (bzr)sFObject;
                break;
            }
            default: {
                super.addRelation(dyr2);
            }
        }
    }

    @Override
    public final void removeRelation(dyr dyr2) {
        switch (dyr2.getRelationType()) {
            case 1033: {
                if (this.nuz == null) {
                    return;
                }
                if (!this.nuz.getGUID().equals(dyr2.ccc())) {
                    return;
                }
                this.nuz = null;
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }
}

