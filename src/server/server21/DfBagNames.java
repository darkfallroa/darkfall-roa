import spenefett.util.SFGUID;


public final class DfBagNames {
    public static final int LABEL=10368;
    static eme empty(){eme value=new eme();value.setType(LABEL);value.ib("");return value;}
    static void seed(buk bag){if(bag.js(LABEL)==null)bag.c(empty());}
    static void label(buk bag,String name){eme value=empty();value.ib(name);bag.c(value);}
    public static void accepted(fba manager,cfg request){
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")) || !(manager.rK() instanceof gxu))return;
        buk bag=((gxu)manager.rK()).e(request.Mb);
        if(bag!=null && bag.zv())label(bag,request.dCj);
    }
    public static void prepare(fba manager,cfg request){
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")) || request.Mb==null || request.dCj==null || request.dCj.length()>100 || !manager.bro || !(manager.rK() instanceof gxu))return;
        SFGUID id=bvd.d(manager.getGUID().getNodeID(),request.Mb);
        buk bag=((gxu)manager.rK()).e(id);
        if(bag==null || !bag.zv())return;
        kof live=manager.getMessageDelegator().br(id);
        if(live instanceof gcu){
            dxl attrs=((gcu)live).aup();if(attrs!=null && !attrs.jr(LABEL))attrs.d(empty());
        }
        seed(bag);
    }
    private DfBagNames(){}
}
