// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengeType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cif
extends cgf
implements cgj {
    private static final boolean pgg = false;
    private boolean pgh = false;
    private Set pgi = ner.rzl();
    private cih pgj = null;
    private Set pgk = ner.rzl();
    private List pgl = null;
    private Set pgm = ner.rzl();

    public cif() {
        this.pgl = ner.rzo();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20000: {
                this.aaa((fgd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (SFDarkfallConfig.bpii) {
            Iterator iterator;
            if (!this.pgk.isEmpty()) {
                iterator = this.pgk.iterator();
                while (iterator.hasNext()) {
                    cic cic2 = (cic)iterator.next();
                    cic2.setGUID(this.MessageDelegator.kbu());
                    this.aac(cic2.getGUID(), cic2.getPosition(), cic2.getName(), cic2.getResourceType());
                    iterator.remove();
                }
            }
            if (this.pgh) {
                this.fyl();
            }
            if (!this.pgl.isEmpty()) {
                iterator = this.pgl.iterator();
                while (iterator.hasNext()) {
                    this.MessageDelegator.abd((SFMessageBase)iterator.next());
                }
                this.pgl.clear();
            }
        }
    }

    private void aac(SFGUID sFGUID, SFVector3 sFVector3, String string, int n) {
        if (this.pgm.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        sFGuiMarkerRequestMessage.ahxt = sFVector3;
        sFGuiMarkerRequestMessage.ahxs = new nly(string);
        sFGuiMarkerRequestMessage.ResourceType = n;
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.pgm.add(sFGUID);
    }

    private void ave(SFGUID sFGUID) {
        if (!this.pgm.contains(sFGUID)) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
    }

    private void aaa(fgd fgd2) {
        Object object;
        bon bon2 = fgd2.kyx();
        boolean bl = false;
        Iterator iterator = this.pgi.iterator();
        while (iterator.hasNext()) {
            object = (chy)iterator.next();
            if (!((chy)object).aaa(bon2) || !((chy)object).avd(fgd2.kyz())) continue;
            ((chy)object).aab(bon2);
            for (String[] stringArray : ((chy)object).fxx()) {
                this.ave(stringArray.getGUID());
                this.pgm.remove(stringArray.getGUID());
            }
            if (((chy)object).fxv()) {
                for (String[] stringArray : ((chy)object).fxw()) {
                    if (SFDarkfallConfig.bpii) {
                        stringArray.setGUID(this.MessageDelegator.kbu());
                        this.aac(stringArray.getGUID(), stringArray.getPosition(), stringArray.getName(), stringArray.getResourceType());
                        continue;
                    }
                    if (this.pgk.contains(stringArray)) continue;
                    this.pgk.add(stringArray);
                }
            } else {
                iterator.remove();
            }
            bl = true;
        }
        if (!bl) {
            object = new chy(bon2);
            ((chy)object).aaq(fgd2.kyz(), fgd2.kza());
            if (((chy)object).fxv()) {
                this.pgi.add(object);
                for (String[] stringArray : ((chy)object).fxw()) {
                    if (SFDarkfallConfig.bpii) {
                        stringArray.setGUID(this.MessageDelegator.kbu());
                        this.aac(stringArray.getGUID(), stringArray.getPosition(), stringArray.getName(), stringArray.getResourceType());
                        continue;
                    }
                    if (this.pgk.contains(stringArray)) continue;
                    this.pgk.add(stringArray);
                }
            }
        }
        object = (fge)this.MessageDelegator.aap(20004, this.GUID, net.bpct);
        ((fge)object).lnp = bon2.eld();
        boolean bl2 = ((fge)object).ahhh = bon2.ele() == SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED.ordinal();
        if (!((fge)object).ahhh) {
            ((fge)object).ahhf = bon2.getType() == 0 ? SFManagerForConquest$ChallengeType.Attack : SFManagerForConquest$ChallengeType.Defence;
            ((fge)object).gql = bon2.dxa();
            ((fge)object).kvk = bon2.dxi();
            ((fge)object).ahhi = bon2.elg() - (this.MessageDelegator.fcs().TotalTime - bon2.elh());
            ((fge)object).ahhg = bon2.ele() == SFClanConquestConfig$SFClanConquestChallengePhase.PHASE_ONE.ordinal() ? SFManagerForConquest$ChallengePhase.PhaseOne : SFManagerForConquest$ChallengePhase.PhaseTwo;
            ((fge)object).ahhl = ((fge)object).ahhg == SFManagerForConquest$ChallengePhase.PhaseTwo;
            ((fge)object).ahhm = bon2.eiv() || bon2.els();
            ((fge)object).ahhj = bon2.eit();
            ((fge)object).ahhk = bon2.ell();
            ((fge)object).ahhq = bon2.eln().length;
            ((fge)object).ahhv = bon2.elj();
            ((fge)object).ahhw = bon2.elk();
            if (((fge)object).ahhf == SFManagerForConquest$ChallengeType.Attack) {
                if (bon2.elf()) {
                    ((fge)object).ahhg = SFManagerForConquest$ChallengePhase.SiegeStonePlacement;
                }
                ((fge)object).lsh = bon2.elm();
                ((fge)object).ahhn = bon2.elu() == null ? 0 : bon2.elu().length;
                ((fge)object).ahhp = bon2.elx();
                ((fge)object).ahho = bon2.ely();
                ((fge)object).lov = (int)bon2.elo()[bon2.elw()];
                ((fge)object).ahhr = (int)bon2.elo()[0];
                ((fge)object).ahhs = bon2.eln()[0];
            } else if (((fge)object).ahhf == SFManagerForConquest$ChallengeType.Defence) {
                int n;
                String[] stringArray;
                Object object2 = new int[bon2.eln().length + bon2.elz().length];
                for (int i = 0; i < bon2.elu().length; ++i) {
                    Object object3 = object2;
                    int n2 = bon2.awc(i);
                    object3[n2] = object3[n2] + true;
                }
                stringArray = new String[bon2.eln().length + bon2.elz().length];
                boolean[] blArray = new boolean[stringArray.length];
                for (n = 0; n < bon2.eln().length; ++n) {
                    stringArray[n] = bon2.eln()[n];
                    blArray[n] = true;
                }
                for (n = bon2.eln().length; n < stringArray.length; ++n) {
                    stringArray[n] = bon2.elz()[n - bon2.eln().length];
                    blArray[n] = false;
                }
                ((fge)object).lsi = stringArray;
                ((fge)object).ahht = (int[])object2;
                ((fge)object).ahhu = blArray;
            }
        }
        if (fgd2.kyy()) {
            ((fge)object).pex = true;
            ((fge)object).pey = fgd2.kyz();
            ((fge)object).pez = fgd2.kza();
        }
        if (SFDarkfallConfig.bpii) {
            this.MessageDelegator.abd((SFMessageBase)object);
        } else {
            this.pgl.add(object);
        }
        if (!this.pgi.isEmpty()) {
            if (SFDarkfallConfig.bpii) {
                this.fyl();
            } else {
                this.pgh = true;
            }
        } else {
            if (this.pgj != null) {
                this.pgj.aaa(null, null);
                this.MessageDelegator.aoi(this.pgj.getGUID());
                this.MessageDelegator.bel(this.pgj.getGUID());
                this.pgj = null;
                this.pgh = false;
            }
            this.pgk.clear();
            if (!this.pgm.isEmpty()) {
                for (String[] stringArray : this.pgm) {
                    this.ave((SFGUID)stringArray);
                }
            }
            this.pgm.clear();
        }
    }

    private void fyl() {
        this.fyn();
    }

    private void fym() {
        String[] stringArray2;
        int n = 0;
        int n2 = this.pgi.size();
        for (String[] stringArray2 : this.pgi) {
            if (!(stringArray2.fxu() > 0.0)) continue;
            ++n2;
        }
        Object object = new double[n2];
        stringArray2 = new String[n2];
        double d = this.MessageDelegator.fcs().TotalTime;
        for (chy chy2 : this.pgi) {
            object[n] = chy2.elh() + chy2.elg() - d;
            stringArray2[n] = chy2.fxy();
            ++n;
            if (!(chy2.fxu() > 0.0)) continue;
            object[n] = chy2.fxu();
            stringArray2[n] = chy2.fxz();
            ++n;
        }
        if (this.pgj == null) {
            this.pgj = new cih();
            this.pgj.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.pgj);
        }
        this.pgj.aaa((double[])object, stringArray2);
    }

    private void fyn() {
        Object object2;
        int n = 0;
        for (Object object2 : this.pgi) {
            if (!(((chy)object2).fxu() > 0.0)) continue;
            ++n;
        }
        int n2 = 0;
        object2 = new double[n];
        String[] stringArray = new String[n];
        for (chy chy2 : this.pgi) {
            if (!(chy2.fxu() > 0.0)) continue;
            object2[n2] = chy2.fxu();
            stringArray[n2] = chy2.fxz();
            ++n2;
        }
        if (n > 0 && this.pgj == null) {
            this.pgj = new cih();
            this.pgj.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.pgj);
        } else if (n == 0 && this.pgj != null) {
            this.pgj.aaa(null, null);
            this.MessageDelegator.aoi(this.pgj.getGUID());
            this.MessageDelegator.bel(this.pgj.getGUID());
            this.pgj = null;
            this.pgh = false;
        }
        if (this.pgj != null) {
            this.pgj.aaa((double[])object2, stringArray);
        }
    }
}

