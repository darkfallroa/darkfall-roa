// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.interaction.SFOwnedVendorError;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bzx
extends bzn
implements cgj {
    private int def = 1;
    private boolean nvs;
    private boolean nvt;
    private boolean nvu;
    private Map nvv = ner.rzk();
    private Set ddi = ner.rzu();
    private SFGUID nvq;
    private SFGUID nvw;
    private boolean Initialized = false;

    public bzx() {
        super(false);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.Active = true;
    }

    private int fgl() {
        return this.def++;
    }

    private void aaa(SFMessageBase sFMessageBase, SFMessageBase sFMessageBase2) {
        if (!(sFMessageBase instanceof ekp)) {
            return;
        }
        if (!(sFMessageBase2 instanceof ekp)) {
            return;
        }
        bzy bzy2 = new bzy();
        bzy2.nvz = sFMessageBase.aej();
        bzy2.nvy = ((ekp)((Object)sFMessageBase)).hqo();
        bzy2.nwa = sFMessageBase;
        int n = this.fgl();
        ((ekp)((Object)sFMessageBase2)).blt(n);
        this.nvv.put(n, bzy2);
    }

    private bzy aap(SFMessageBase sFMessageBase) {
        if (!(sFMessageBase instanceof ekp)) {
            return null;
        }
        int n = ((ekp)((Object)sFMessageBase)).hqo();
        bzy bzy2 = (bzy)this.nvv.remove(n);
        return bzy2;
    }

    private void aaa(fud fud2) {
        if (this.nvw == null) {
            fue fue2 = (fue)this.MessageDelegator.aap(11793, this.getGUID(), fud2.aej());
            fue2.aaa(fud2);
            fue2.aaa(SFOwnedVendorError.NotEnoughInformation);
            this.MessageDelegator.abd(fue2);
        } else {
            this.aaa(fud2, fud2);
            fud2.aal(this.getGUID());
            fud2.bfa(this.nvq);
            this.MessageDelegator.abc(fud2);
        }
    }

    private void aaa(fue fue2) {
        bzy bzy2 = this.aap(fue2);
        if (bzy2 != null) {
            fue2.blt(bzy2.nvy);
            fue2.bfa(bzy2.nvz);
            fue2.aal(this.getGUID());
            if (fue2.ili != null) {
                fue2.ili = new SFGUID(this.getGUID().getNodeID(), fue2.ili.getObjectSpaceGUID(), fue2.ili.getObjectGUID());
            }
            this.MessageDelegator.abd(fue2);
        }
    }

    private void aaa(fuc fuc2) {
        if (fuc2.ili != null) {
            fuc2.ili = new SFGUID(this.getGUID().getNodeID(), fuc2.ili.getObjectSpaceGUID(), fuc2.ili.getObjectGUID());
        }
        for (SFGUID sFGUID : this.ddi) {
            fuc fuc3 = (fuc)this.MessageDelegator.aap(11794, this.getGUID(), sFGUID);
            fuc3.aaa(fuc2);
            fuc2.nhn = -1;
            this.MessageDelegator.abd(fuc3);
        }
    }

    private void aaa(fty fty2) {
        this.aaa(fty2, fty2);
        fty2.aal(this.getGUID());
        fty2.bfa(this.nvq);
        this.MessageDelegator.abc(fty2);
    }

    private void aaa(ftz ftz2) {
        bzy bzy2 = this.aap(ftz2);
        if (bzy2 != null) {
            ftz2.blt(bzy2.nvy);
            ftz2.bfa(bzy2.nvz);
            ftz2.aal(this.getGUID());
            ftz2.nvw = this.nvw;
            this.MessageDelegator.abd(ftz2);
        }
    }

    private void aaa(fua fua2) {
        if (fua2.ahhx) {
            this.ddi.add(fua2.aej());
        } else {
            this.ddi.remove(fua2.aej());
        }
    }

    private void aaa(ftt ftt2) {
        this.aaa(ftt2, ftt2);
        ftt2.aal(this.getGUID());
        ftt2.bfa(this.nvq);
        this.MessageDelegator.abc(ftt2);
    }

    private void aaa(ftu ftu2) {
        bzy bzy2 = this.aap(ftu2);
        if (bzy2 != null) {
            ftu2.blt(bzy2.nvy);
            ftu2.bfa(bzy2.nvz);
            ftu2.aal(this.getGUID());
            this.MessageDelegator.abd(ftu2);
        } else assert (false);
    }

    private void aaa(fuf fuf2) {
        this.aaa(fuf2, fuf2);
        fuf2.aal(this.getGUID());
        fuf2.bfa(this.nvq);
        this.MessageDelegator.abc(fuf2);
    }

    private void aaa(fug fug2) {
        bzy bzy2 = this.aap(fug2);
        if (bzy2 != null) {
            fug2.blt(bzy2.nvy);
            fug2.bfa(bzy2.nvz);
            fug2.aal(this.getGUID());
            this.MessageDelegator.abd(fug2);
        } else assert (false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11792: {
                this.aaa((fud)sFMessageBase);
                break;
            }
            case 11793: {
                this.aaa((fue)sFMessageBase);
                break;
            }
            case 11794: {
                this.aaa((fuc)sFMessageBase);
                break;
            }
            case 11799: {
                this.aaa((ftt)sFMessageBase);
                break;
            }
            case 11800: {
                this.aaa((ftu)sFMessageBase);
                break;
            }
            case 11801: {
                this.aaa((fuf)sFMessageBase);
                break;
            }
            case 11802: {
                this.aaa((fug)sFMessageBase);
                break;
            }
            case 11796: {
                this.aaa((fty)sFMessageBase);
                break;
            }
            case 11797: {
                this.aaa((ftz)sFMessageBase);
                break;
            }
            case 11798: {
                this.aaa((fua)sFMessageBase);
                break;
            }
            case 11012: {
                this.nvw = ((gwh)sFMessageBase).jto.aaea;
                break;
            }
            case 11804: {
                this.aaa((ftw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.Initialized) {
            return;
        }
        if (this.nuz == null) {
            return;
        }
        this.nvq = ((cad)this.nuz).aql(this.getGUID());
        this.Initialized = true;
        SFMessageBase sFMessageBase = (fua)this.MessageDelegator.aap(11798, this.getGUID(), this.nvq);
        sFMessageBase.ahhx = true;
        this.MessageDelegator.abd(sFMessageBase);
        sFMessageBase = (gwg)this.MessageDelegator.aap(11011, this.getGUID(), net.bowd);
        this.MessageDelegator.abd(sFMessageBase);
    }

    private void aaa(ftw ftw2) {
        this.nvs = ftw2.nvs;
        this.nvt = ftw2.nvt;
        this.nvu = true;
    }

    @Override
    public boolean ffv() {
        return super.ffv() && this.nvu;
    }

    private void aaa(gwh gwh2) {
        this.nvw = gwh2.jto.aaea;
    }

    public boolean fgm() {
        return this.nvs;
    }

    public boolean fgn() {
        return this.nvt;
    }
}

