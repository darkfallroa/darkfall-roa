// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cbd
extends cbc {
    private SFGUID oak = null;
    private String oal = null;
    private boolean isc = false;
    private boolean oam = true;
    protected boolean oan = false;

    public void aaa(String string, boolean bl, boolean bl2) {
        if (bl || bl2) {
            this.oan = true;
            return;
        }
        ftm ftm2 = (ftm)this.MessageDelegator.aap(11790, this.getGUID(), net.bpgl);
        ftm2.avk(string);
        ftm2.avf(true);
        this.MessageDelegator.abd(ftm2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11791: {
                ftn ftn2 = (ftn)sFMessageBase;
                if (ftn2.lei().getGUID() != net.boys.getGUID() && ftn2.fip().getGUID() != net.boys.getGUID()) {
                    this.arq(ftn2.fip());
                    this.oak = ftn2.lei();
                    this.oan = true;
                    return;
                }
                this.isc = true;
                this.oam = false;
                this.oal = ftn2.leh();
                break;
            }
            case 11034: {
                this.isc = true;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public int fin() {
        return 2;
    }

    @Override
    public boolean fil() {
        return this.isc;
    }

    @Override
    public boolean fim() {
        return this.oan;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public String fiq() {
        return this.oal;
    }

    public void alk(String string) {
        this.oal = string;
    }

    public SFGUID fir() {
        return this.oak;
    }

    public void arr(SFGUID sFGUID) {
        this.oak = sFGUID;
    }

    public boolean fis() {
        return this.oam;
    }
}

