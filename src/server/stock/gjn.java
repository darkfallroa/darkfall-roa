// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gjn
extends izh {
    private List hpX = kvs.cgy();
    private Map hpY = kvs.cgz();
    private String DisplayName;
    private boolean db;
    private String dc;
    private List hpZ = kvs.cgy();

    public gjn() {
        this.ObjectType = 121;
    }

    @Override
    public void initialize() {
        super.initialize();
        for (dzc dzc2 : this.hpX) {
            dzc2.setGUID(this.MessageDelegator.DT());
            dzc2.setWorldbuilderSaveable(false);
            this.MessageDelegator.a(dzc2);
            this.hpY.put(dzc2.getGUID(), dzc2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.hpZ.isEmpty()) {
            while (!this.hpZ.isEmpty()) {
                dzc dzc2 = (dzc)this.hpZ.remove(0);
                this.MessageDelegator.a(dzc2);
                this.hpX.add(dzc2);
                this.hpY.put(dzc2.getGUID(), dzc2);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1035: {
                this.a((adv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(adv adv2) {
        if ((adv2.uj() & 4) != 0) {
            this.hR(adv2.cC());
        }
        if ((adv2.uj() & 1) != 0) {
            this.e(adv2.cC(), adv2.getPosition());
        }
        if ((adv2.uj() & 2) != 0) {
            this.b(adv2.cC(), adv2.getRotation());
        }
    }

    private void e(SFGUID sFGUID, SFVector3 sFVector3) {
        dzc dzc2;
        if (hip.iep && (dzc2 = (dzc)this.hpY.get(sFGUID)) == null) {
            dkh.c(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + sFGUID + " is null!");
            assert (false);
            return;
        }
    }

    private void b(SFGUID sFGUID, jei jei2) {
        dzc dzc2;
        if (hip.iep && (dzc2 = (dzc)this.hpY.get(sFGUID)) == null) {
            dkh.c(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + sFGUID + " is null!");
            assert (false);
            return;
        }
    }

    private void hR(SFGUID sFGUID) {
        Object v2 = this.hpY.remove(sFGUID);
        if (v2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "removeElevatorPoint() : Point Not found!!");
            assert (false);
            return;
        }
        this.hpX.remove(v2);
    }

    public void bK(SFVector3 sFVector3) {
        if (this.MessageDelegator == null) assert (false);
        dzc dzc2 = new dzc();
        dzc2.fK(this.getGUID());
        dzc2.setGUID(this.MessageDelegator.DT());
        dzc2.setObjectDescriptionFilename("gizmos\\gizmo_spawnpoint_01.xml");
        dzc2.setPosition(sFVector3);
        dzc2.setRotation(new jei());
        dzc2.setWorldbuilderSaveable(false);
        if (hip.iep) {
            this.hpZ.add(dzc2);
        }
    }

    public List beT() {
        return this.hpX;
    }

    public void aG(List list) {
        this.hpX = list;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public boolean asO() {
        return this.db;
    }

    public void fz(boolean bl2) {
        this.db = bl2;
    }

    public String beU() {
        return this.dc;
    }

    public void kA(String string) {
        this.dc = string;
    }
}

