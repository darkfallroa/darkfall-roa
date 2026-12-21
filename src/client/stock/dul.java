// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class dul
extends duj {
    private Map zhu = ner.rzk();
    private Map zhv = ner.rzk();
    private Map zhw = ner.rzk();
    private int jnd = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20225: {
                this.aaa((hex)sFMessageBase);
                break;
            }
            case 20227: {
                this.aaa((hfd)sFMessageBase);
                break;
            }
            case 11527: {
                this.aab((fyh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hex hex2) {
        String string = "xml-files/server/vendor/vendors/";
        String string2 = string + hex2.lre();
        if (hex2.kqg()) assert (hex2.kqz() != null);
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.getGUID(), net.bowh);
        fxx2.avo(string2);
        fxx2.setPosition(hex2.getPosition());
        fxx2.setRotation(hex2.getRotation().shq());
        fxx2.bhw(this.getGUID());
        fxx2.blt(this.jnd);
        fxx2.axi(hex2.lrf());
        if (hex2.kqg()) {
            fxx2.bhv(this.MessageDelegator.azx(hex2.kqz()));
        } else {
            fxx2.bhv(this.MessageDelegator.kbu());
        }
        this.MessageDelegator.abd(fxx2);
        this.zhw.put(new Integer(this.jnd), hex2);
        ++this.jnd;
    }

    private void aaa(hfd hfd2) {
        assert (hfd2.lrg() != null);
        czb czb2 = null;
        czb2 = hfd2.lri() ? (czb)this.zhv.remove(hfd2.lrg()) : (czb)this.zhu.remove(hfd2.lrg());
        if (czb2 == null) {
            return;
        }
        this.aab(czb2);
    }

    private void aab(fyh fyh2) {
        hex hex2 = (hex)this.zhw.get(fyh2.nhn);
        if (hex2 == null) {
            return;
        }
        if (fyh2.aink == null) {
            this.aaa(hex2, null);
            return;
        }
        assert (fyh2.aink instanceof czb);
        czb czb2 = (czb)fyh2.aink;
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = true;
        gon2.ResourceType = czb2.getResourceType();
        this.MessageDelegator.abd(gon2);
        qtb.aaa(this.MessageDelegator, this.getGUID(), czb2.getGUID(), 6, "Vendor", "", true);
        if (czb2.gdz() != null) {
            qtb.aaa(this.MessageDelegator, czb2.getGUID(), czb2.gdz().gav());
        }
        if (!hex2.kqg()) {
            this.zhu.put(czb2.getGUID(), czb2);
        } else {
            this.zhv.put(czb2.getGUID(), czb2);
            this.aaa(hex2, czb2);
        }
    }

    private void aaa(hex hex2, czb czb2) {
        hey hey2 = (hey)this.MessageDelegator.aap(20226, this.getGUID(), hex2.aej());
        this.MessageDelegator.aab(hex2, hey2);
        if (czb2 != null) {
            hey2.bjl(czb2.getGUID());
            hey2.aac(czb2);
        } else {
            hey2.bjl(null);
            hey2.aac(null);
        }
        this.MessageDelegator.abd(hey2);
    }

    private void aab(czb czb2) {
        assert (czb2 != null);
        if (czb2.getGUID().getNodeID() != this.GUID.getNodeID()) {
            return;
        }
        gon gon2 = (gon)this.MessageDelegator.aap(6159, this.getGUID(), net.bpcm);
        gon2.ajmv = false;
        gon2.ResourceType = czb2.getResourceType();
        this.MessageDelegator.abd(gon2);
        qtb.aaa(this.MessageDelegator, this.getGUID(), czb2.getGUID(), 6, "Vendor", "", false);
        if (czb2.getGUID().getObjectSpaceGUID() == this.GUID.getObjectSpaceGUID()) {
            this.MessageDelegator.aoi(czb2.getGUID());
            return;
        }
        gdg gdg2 = (gdg)this.MessageDelegator.aap(1027, this.GUID, czb2.getGUID());
        this.MessageDelegator.abd(gdg2);
    }
}

