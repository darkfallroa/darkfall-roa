// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cre
extends cqy {
    private rqz cnuw = null;
    private static final Map cnux = new ConcurrentHashMap();

    public static cre bvy(SFGUID sFGUID) {
        return sFGUID == null ? null : (cre)cnux.get(sFGUID);
    }

    public boolean wzd() {
        afp afp2 = this.gvy();
        if (afp2 == null) {
            return false;
        }
        afm afm2 = afp2.acx(1328);
        return afm2 instanceof agi && SFDarkfallConfig.cbl(((agi)afm2).aqc());
    }

    public cre() {
        super(false);
        this.ObjectType = 101;
    }

    @Override
    public void gwm() {
        if (this.cnuw == null) {
            this.cnuw = new rqz(this);
        }
        this.cnuw.xpe();
        if (this.getGUID() != null) {
            cnux.put(this.getGUID(), this);
        }
    }

    @Override
    public void gwn() {
        if (this.cnuw != null) {
            this.cnuw.xch();
        }
        if (this.getGUID() != null) {
            cnux.remove(this.getGUID(), this);
        }
        super.gwn();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cnuw != null) {
            this.cnuw.doTick(sFGameTime);
        }
    }

    @Override
    public void cleanUp() {
        if (this.cnuw != null) {
            this.cnuw.xch();
            this.cnuw = null;
        }
        if (this.getGUID() != null) {
            cnux.remove(this.getGUID(), this);
        }
        super.cleanUp();
    }
}

