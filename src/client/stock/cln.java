// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cln
extends cgf
implements dfk {
    public static final String qaa = "SFNpcCityAreaSensorManager";
    private static final float qab = 0.1f;
    private static double lmm = 5.0;
    private double evv = 0.0;
    private dfl qac;
    private float Radius;
    private SFVector3 Position;
    private String gql;
    private Set qad = ner.rzl();

    public cln(clm clm2) {
        this.gql = clm2.getName();
        this.Radius = clm2.getRadius();
        this.Position = clm2.getPosition();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qac = new dfl(0.1f, this.Radius, this.Position, this);
        this.qac.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qac);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qac != null && this.qac.getGUID() != null) {
            this.MessageDelegator.aoi(this.qac.getGUID());
        }
        this.qac = null;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.evv -= sFGameTime.FrameTime;
        if (this.evv > 0.0) {
            return;
        }
        this.evv = lmm;
        this.bka();
    }

    private void bka() {
        this.evv = lmm;
        for (SFGUID sFGUID : this.qad) {
            this.avn(sFGUID);
        }
    }

    private void alo(SFGUID sFGUID) {
        nmc nmc2 = new nmc(this.gql);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_NPC_CITY_CLIENT_ENTERED);
        euj2.agbe = new nlg[]{nmc2};
        this.MessageDelegator.abd(euj2);
        gpe gpe2 = (gpe)this.MessageDelegator.aap(527, this.GUID, sFGUID);
        gpe2.agbd = 1;
        this.MessageDelegator.abd(gpe2);
    }

    private void avn(SFGUID sFGUID) {
        gpe gpe2 = (gpe)this.MessageDelegator.aap(527, this.GUID, sFGUID);
        gpe2.agbd = 1;
        this.MessageDelegator.abd(gpe2);
    }

    private void alp(SFGUID sFGUID) {
        nmc nmc2 = new nmc(this.gql);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_NPC_CITY_CLIENT_LEFT);
        euj2.agbe = new nlg[]{nmc2};
        this.MessageDelegator.abd(euj2);
        gpe gpe2 = (gpe)this.MessageDelegator.aap(527, this.GUID, sFGUID);
        gpe2.agbd = 0;
        this.MessageDelegator.abd(gpe2);
    }

    @Override
    public void avo(SFGUID sFGUID) {
        nhv.acv(qaa, "onPlayerEntered() " + String.valueOf(sFGUID));
        if (this.qad.contains(sFGUID)) {
            nhv.acv(qaa, "onPlayerEntered() " + String.valueOf(sFGUID) + " was already registered, ignoring.");
            return;
        }
        this.qad.add(sFGUID);
        this.alo(sFGUID);
    }

    @Override
    public void avp(SFGUID sFGUID) {
        nhv.acv(qaa, "onPlayerLeft() " + String.valueOf(sFGUID));
        if (!this.qad.contains(sFGUID)) {
            nhv.acv(qaa, "onPlayerLeft() " + String.valueOf(sFGUID) + " was not registered, ignoring.");
            return;
        }
        this.qad.remove(sFGUID);
        this.alp(sFGUID);
    }

    @Override
    public void aas(Collection collection) {
        nhv.acv(qaa, "onSensorDestroyed()");
        if (collection == null) {
            return;
        }
        nhv.acv(qaa, "onSensorDestroyed() Players inside sensor that will be removed: " + collection.size());
        for (SFGUID sFGUID : collection) {
            this.avp(sFGUID);
        }
    }
}

