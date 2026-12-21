// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cbe
extends cbc {
    public List oao = ner.rzj();
    public List fyq = ner.rzj();
    public List oap = ner.rzj();
    public Map oab = ner.rzk();
    public Map oac = ner.rzk();
    public List oaq = ner.rzj();
    public List oar = ner.rzj();
    public List oas = ner.rzj();
    public List oat = ner.rzj();
    public List oau = ner.rzj();
    public Map oav = ner.rzk();
    public int oaw = 0;
    public List oax = ner.rzj();
    public SFGUID oay = null;
    public SFGUID aom = null;
    public String dqz;
    public String dra;
    public String fjk;
    public String drl;
    public int dak;
    public int drm;
    public int drn;
    public SFGUID esz = null;
    public dnh[] oaz = null;
    public cej[] oba = null;
    private boolean obb = false;
    private boolean obc = false;
    private boolean obd = false;
    protected boolean isc = false;
    private int[] obe = null;
    public boolean obf = false;
    public int obg = 0;
    public int[] gcx = null;
    public int[] gcy = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    public void abn(SFGUID sFGUID, SFGUID sFGUID2) {
        this.oay = sFGUID;
        this.aom = sFGUID2;
        this.obd = true;
        this.obc = true;
        if (!this.obb) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
            ery2.avf(true);
            this.MessageDelegator.abd(ery2);
        }
    }

    public void aac(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        this.oay = sFGUID;
        this.aom = sFGUID2;
        this.obe = nArray;
        glp[] glpArray = new glp[nArray2.length];
        for (int i = 0; i < nArray2.length; ++i) {
            glp glp2 = new glp();
            glp2.aigc = (int[])list.get(i);
            glpArray[i] = glp2;
        }
        if (!this.obb) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
            ery2.avf(true);
            this.MessageDelegator.abd(ery2);
        }
        if (nArray2.length > 0) {
            if (!this.obd) {
                gmm gmm2 = (gmm)this.MessageDelegator.aap(10242, this.getGUID(), this.oay);
                gmm2.avf(true);
                gmm2.aigc = nArray2;
                this.MessageDelegator.abd(gmm2);
            }
        } else {
            this.obd = true;
        }
        if (nArray != null && nArray.length > 0) {
            if (!this.obc) {
                gqw gqw2 = (gqw)this.MessageDelegator.aap(4615, this.getGUID(), this.aom);
                gqw2.avf(true);
                gqw2.aft = 2;
                gqw2.xqc = this.obe;
                this.MessageDelegator.abd(gqw2);
            }
        } else {
            this.obc = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 10241: {
                this.aaa((gmn)sFMessageBase);
                break;
            }
            case 12813: {
                this.aad((erz)sFMessageBase);
                break;
            }
            case 4616: {
                this.aaa((gqx)sFMessageBase);
                break;
            }
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                nhv.aav(5, "SFQuestVerifyDataHarvest", "receiveMessage() FAILED in some of the dataharvest. MessageType: " + gxy2.lpb() + " ErrorType: " + gxy2.lpa());
                this.isc = true;
                break;
            }
            default: {
                nhv.aav(5, "SFQuestVerifyDataHarvest", "receiveMessage() Unknown message received: " + sFMessageBase.kor() + " SuperType:" + sFMessageBase.kov());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gmn gmn2) {
        this.oac.clear();
        this.oab.clear();
        this.fyq.clear();
        this.oap.clear();
        this.oax.clear();
        this.oav.clear();
        this.oaw = gmn2.ajlc;
        int[] nArray = gmn2.aigc;
        int[] nArray2 = gmn2.ajla;
        int[] nArray3 = gmn2.ajkz;
        long[] lArray = gmn2.ajlb;
        if (nArray == null) {
            this.obd = true;
            return;
        }
        assert (nArray2 != null);
        assert (nArray3 != null);
        block14: for (int i = 0; i < nArray3.length; ++i) {
            int n = nArray3[i];
            switch (n) {
                case 3: {
                    this.fyq.add(nArray[i]);
                    continue block14;
                }
                case 4: {
                    this.oap.add(nArray[i]);
                    continue block14;
                }
                case 0: {
                    this.oab.put(nArray[i], nArray2[i]);
                    continue block14;
                }
                case 1: {
                    this.oac.put(nArray[i], nArray2[i]);
                    continue block14;
                }
                case 5: {
                    this.oax.add(nArray[i]);
                    continue block14;
                }
                case 2: {
                    this.oaq.add(nArray[i]);
                    continue block14;
                }
                case 6: {
                    this.oao.add(nArray[i]);
                    continue block14;
                }
                case 7: {
                    this.oar.add(nArray[i]);
                    continue block14;
                }
                case 8: {
                    this.oas.add(nArray[i]);
                    continue block14;
                }
                case 9: {
                    this.oat.add(nArray[i]);
                    continue block14;
                }
                case 10: {
                    this.oau.add(nArray[i]);
                    continue block14;
                }
                case 11: {
                    this.oav.put(nArray[i], lArray[i]);
                }
            }
        }
        this.obd = true;
    }

    private void aaa(gqx gqx2) {
        this.oaz = gqx2.ajri;
        this.obc = true;
    }

    private void aad(erz erz2) {
        this.dqz = erz2.avw();
        this.dra = erz2.avy();
        this.fjk = erz2.awc();
        this.drl = erz2.aws();
        this.dak = erz2.aqf();
        this.drm = erz2.axh();
        this.drn = erz2.axu();
        this.esz = erz2.auz();
        this.obb = true;
    }

    @Override
    public boolean fil() {
        return this.isc;
    }

    @Override
    public boolean fim() {
        return this.obb && this.obc && this.obd;
    }

    @Override
    public int fin() {
        return 0;
    }
}

