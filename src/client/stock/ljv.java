// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class ljv
extends ljg {
    private Map bcjn = ner.rzk();
    private Set bcjo = ner.rzl();
    private Map bcjp = ner.rzk();
    private static final boolean bcjq = true;

    SFGUID aaa(lju lju2) {
        if (lju2.qct() != null) {
            nhv.aav(5, "SFGUIEngineObjectManager", "registerObject(): Object already registered: " + String.valueOf(lju2));
            assert (false);
            return lju2.GUID;
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        this.bcjn.put(sFGUID, lju2);
        lju2.bcja = false;
        return sFGUID;
    }

    void aab(lju lju2) {
        if (lju2.qct() == null) {
            nhv.aav(5, "SFGUIEngineObjectManager", "unregisterObject(): Object not registered: " + String.valueOf(lju2));
            assert (false);
            return;
        }
        lju lju3 = (lju)this.bcjn.remove(lju2.qct());
        if (lju3 != lju2) {
            nhv.aav(5, "SFGUIEngineObjectManager", "unregisterObject(): Internal error. O: " + String.valueOf(lju3) + " Object: " + String.valueOf(lju2));
            assert (false);
            return;
        }
        this.bcjo.remove(lju3);
        this.aad(lju3);
    }

    final void aac(lju lju2) {
        if (lju2.qct() == null) {
            return;
        }
        this.bcjo.add(lju2);
    }

    public final void qdj() {
        this.qdk();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 256: {
                this.aad((mqs)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private final void aad(mqs mqs2) {
        mlr mlr2 = (mlr)this.bcjp.remove(mqs2.agm);
        if (mlr2 == null) {
            nhv.aav(5, "SFGUIEngineObjectManager", "receive2DResponse(): No pending request for " + String.valueOf(mqs2));
            assert (false);
        } else {
            return;
        }
        if (mqs2.agn != 0) {
            nhv.aav(5, "SFGUIEngineObjectManager", "receive2DResponse(): Error: " + String.valueOf(mqs2));
        }
    }

    private final void aad(lju lju2) {
        if (lju2 instanceof ljw) {
            this.aaa((ljw)lju2);
        } else if (lju2 instanceof ljx) {
            this.aaa((ljx)lju2);
        } else {
            nhv.aav(5, "SFGUIEngineObjectManager", "sendDeleteRequest(): Unhandled class " + String.valueOf(lju2));
        }
        lju2.bcja = false;
    }

    private final void aaa(ljw ljw2) {
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.afs = this.getGUID();
        mlv2.eer = ljw2.qct();
        mlv2.bmeq = 2;
        mlv2.ajnu = true;
        mlv2.acom = true;
        this.bcjp.put(mlv2.getGUID(), mlv2);
        this.MessageDelegator.aaa(mlv2);
    }

    private final void aaa(ljx ljx2) {
        mlw mlw2 = (mlw)this.MessageDelegator.aae(257);
        mlw2.afs = this.getGUID();
        mlw2.eer = ljx2.qct();
        mlw2.vtw = 2048;
        mlw2.ajnu = true;
        mlw2.acom = true;
        this.bcjp.put(mlw2.getGUID(), mlw2);
        this.MessageDelegator.aaa(mlw2);
    }

    private final void qdk() {
        if (this.bcjo.isEmpty()) {
            return;
        }
        Iterator iterator = this.bcjo.iterator();
        while (iterator.hasNext()) {
            lju lju2 = (lju)iterator.next();
            if (!lju2.qdi()) continue;
            this.aae(lju2);
            iterator.remove();
        }
    }

    private final void aae(lju lju2) {
        if (lju2 instanceof ljw) {
            this.aab((ljw)lju2);
        } else if (lju2 instanceof ljx) {
            this.aab((ljx)lju2);
        } else {
            nhv.aav(5, "SFGUIEngineObjectManager", "commitObjectChanges(): Unhandled class " + String.valueOf(lju2));
            assert (false);
        }
    }

    private final void aab(ljw ljw2) {
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.bmeq = 0;
        mlv2.afs = this.getGUID();
        mlv2.eer = ljw2.qct();
        mlv2.ajnu = true;
        mlv2.acom = true;
        ljw2.aaa(mlv2);
        if (!ljw2.bcja) {
            mlv2.bmeq |= 1;
            ljw2.bcja = true;
        }
        ljw2.qcu();
        this.bcjp.put(mlv2.getGUID(), mlv2);
        this.MessageDelegator.aaa(mlv2);
    }

    private final void aab(ljx ljx2) {
        mlw mlw2 = (mlw)this.MessageDelegator.aae(257);
        mlw2.vtw = 0;
        mlw2.afs = this.getGUID();
        mlw2.eer = ljx2.qct();
        mlw2.ajnu = true;
        mlw2.acom = true;
        ljx2.aaa(mlw2);
        if (!ljx2.bcja) {
            mlw2.vtw = 1;
            ljx2.bcja = true;
        }
        ljx2.qcu();
        this.bcjp.put(mlw2.getGUID(), mlw2);
        this.MessageDelegator.aaa(mlw2);
    }
}

