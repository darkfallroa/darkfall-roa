import java.util.ArrayList;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public class ici extends cgf {
    private boolean roaContainer;
    private static int roaTraces;

    public ici(int session) { super(session,true); }

    public boolean ai(SFVector3 position) {
        if(this.akl==DfPortableWorkbench.TABLE)return !DfPortableWorkbench.active(this.akn,position);
        if(!this.akj)return false;
        assert this.ako!=null;
        assert position!=null;
        return Math.abs(this.ako.distanceLength(position))>6.5f;
    }

    public void receiveMessage(SFMessageBase message) {
        switch(message.caC()) {
            case 4867: this.a((adp)message);break;
            case 4879: this.a((ady)message);break;
            default: super.receiveMessage(message);
        }
    }

    public void nA() {
        assert this.dwf==SFSessionHandler$States.SESSION_STARTED;
        this.bBl();
    }

    private jua roaInventory() {
        return (jua)this.aaZ().vK().eR().rK();
    }

    private void bBl() {
        this.dwf=SFSessionHandler$States.SESSION_STOPPED;
        if(this.roaContainer) {

            this.roaInventory().lt(this.GUID);
            this.roaContainer=false;
            if(roaTraces++<32)dkh.c(3,"Roa64Crafting","Closed selector for session "+this.hQ);
        }
        this.aef();
        this.akj=false;this.akk=null;this.akl=0;this.akm=null;this.akn=null;this.ako=null;
        this.abc();
    }

    private void a(adp message) {
        assert this.dwf==SFSessionHandler$States.NO_SESSION;
        if(!DfPortableWorkbench.prepareSession((beo)this.aaZ().vK(),message)){
            this.abc();return;
        }
        if(message.akk==null) {
            dkh.c(5,"SFCraftingSessionHandlerServer","CraftingSkillTypes array is null.");return;
        }
        if(message.akl<=0) {
            dkh.c(5,"SFCraftingSessionHandlerServer","WorkStationResourceType is invalid.");return;
        }
        if(message.akj && (message.akm==null||message.ako==null)) {
            dkh.c(5,"SFCraftingSessionHandlerServer","Static workstation mesh/position is missing.");return;
        }
        this.dwf=SFSessionHandler$States.SESSION_STARTED;
        this.akj=message.akj;this.akk=message.akk;this.akl=message.akl;
        ArrayList known=new ArrayList(this.akk.length);
        kcf skills=this.aaZ().vK().aty();
        for(int skill:this.akk)if(skills.oG(skill))known.add(Integer.valueOf(skill));
        if(known.isEmpty()) {
            SFGUID target=bvd.i(bvd.cXO,this.uD());
            this.d(target,SFChatConstants$ChatNotificationType.NOTIFICATION_CRAFTING_SKILLS_NOT_FOUND);
            this.abc();return;
        }
        if(this.akj||this.akl==DfPortableWorkbench.TABLE){this.akm=message.akm;this.akn=message.akn;this.ako=message.ako;}
        if("roa64".equals(System.getProperty("dfhost.clientProfile"))) {


            this.roaInventory().ls(this.GUID);
            this.roaContainer=true;
            if(roaTraces++<32)dkh.c(3,"Roa64Crafting","Opened inventory-backed selector "+this.GUID+" static="+this.akj+" skills="+this.akk.length);
        }
        message.l(this.GUID);message.hD(this.BN());message.hQ=this.hQ;
        this.MessageDelegator.w(message);
    }

    private void a(ady message) {
        if(message.cC().equalsObjectSpace(this.aba()) && this.dwf!=SFSessionHandler$States.SESSION_STOPPED)this.bBl();
    }

    private void aef() {
        assert this.dwf!=SFSessionHandler$States.NO_SESSION;
        ixw message=(ixw)this.MessageDelegator.a(4878,this.GUID,this.aba());
        this.MessageDelegator.w(message);
    }
}
