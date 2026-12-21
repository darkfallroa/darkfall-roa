// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGUID;

public abstract class cxc
extends SFPhysicalObject
implements cds,
cgj {
    public cxc(boolean bl) {
        super(bl);
        this.setObjectType(40);
    }

    public abstract cdl hag();

    public abstract void aab(cdl var1);

    @Override
    public final void addRelation(dyr dyr2) {
        switch (dyr2.getRelationType()) {
            case 1032: {
                SFObject sFObject = this.MessageDelegator.aad(dyr2.ccc());
                if (sFObject == null) {
                    return;
                }
                if (!(sFObject instanceof cdl)) {
                    return;
                }
                if (this.hag() == null) {
                    this.aab((cdl)sFObject);
                    this.hag().aab(this);
                    break;
                }
                if (this.hag().getGUID().equals(sFObject.getGUID())) break;
                this.aab((cdl)sFObject);
                this.hag().aab(this);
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
            case 1032: {
                if (this.hag() == null) {
                    return;
                }
                if (!this.hag().getGUID().equals(dyr2.ccc())) {
                    return;
                }
                this.hag().aab((cds)null);
                this.aab((cdl)null);
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    protected final SFGUID aaf(SFGUID sFGUID, int n, int n2) {
        if (n2 != 0) {
            return net.aal(sFGUID, n, n2);
        }
        return net.acu(sFGUID, n);
    }
}

