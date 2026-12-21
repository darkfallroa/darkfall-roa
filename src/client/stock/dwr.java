// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dwr
extends duw {
    private List ito = ner.rzj();
    private Map aaaw = ner.rzk();
    private String DisplayName;
    private boolean ouo;
    private String oup;
    private List aaax = ner.rzj();

    public dwr() {
        this.ObjectType = 121;
    }

    @Override
    public void initialize() {
        super.initialize();
        for (dwz dwz2 : this.ito) {
            dwz2.setGUID(this.MessageDelegator.kbu());
            dwz2.setWorldbuilderSaveable(false);
            this.MessageDelegator.aaa(dwz2);
            this.aaaw.put(dwz2.getGUID(), dwz2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.aaax.isEmpty()) {
            while (!this.aaax.isEmpty()) {
                dwz dwz2 = (dwz)this.aaax.remove(0);
                this.MessageDelegator.aaa(dwz2);
                this.ito.add(dwz2);
                this.aaaw.put(dwz2.getGUID(), dwz2);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1035: {
                this.aaa((gdk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdk gdk2) {
        if ((gdk2.lhy() & 4) != 0) {
            this.bdx(gdk2.aej());
        }
        if ((gdk2.lhy() & 1) != 0) {
            this.aaj(gdk2.aej(), gdk2.getPosition());
        }
        if ((gdk2.lhy() & 2) != 0) {
            this.aab(gdk2.aej(), gdk2.getRotation());
        }
    }

    private void aaj(SFGUID sFGUID, SFVector3 sFVector3) {
        dwz dwz2;
        if (SFDarkfallConfig.bpli && (dwz2 = (dwz)this.aaaw.get(sFGUID)) == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + String.valueOf(sFGUID) + " is null!");
            assert (false);
            return;
        }
    }

    private void aab(SFGUID sFGUID, nir nir2) {
        dwz dwz2;
        if (SFDarkfallConfig.bpli && (dwz2 = (dwz)this.aaaw.get(sFGUID)) == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "modifyElevatorPointPosition() : Point " + String.valueOf(sFGUID) + " is null!");
            assert (false);
            return;
        }
    }

    private void bdx(SFGUID sFGUID) {
        Object v = this.aaaw.remove(sFGUID);
        if (v == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "removeElevatorPoint() : Point Not found!!");
            assert (false);
            return;
        }
        this.ito.remove(v);
    }

    public void agp(SFVector3 sFVector3) {
        if (this.MessageDelegator == null) assert (false);
        dwz dwz2 = new dwz();
        dwz2.bec(this.getGUID());
        dwz2.setGUID(this.MessageDelegator.kbu());
        dwz2.setObjectDescriptionFilename("gizmos\\gizmo_spawnpoint_01.xml");
        dwz2.setPosition(sFVector3);
        dwz2.setRotation(new nir());
        dwz2.setWorldbuilderSaveable(false);
        if (SFDarkfallConfig.bpli) {
            this.aaax.add(dwz2);
        }
    }

    public List dgj() {
        return this.ito;
    }

    public void add(List list) {
        this.ito = list;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public boolean hlp() {
        return this.ouo;
    }

    public void aph(boolean bl) {
        this.ouo = bl;
    }

    public String jyn() {
        return this.oup;
    }

    public void asj(String string) {
        this.oup = string;
    }
}

