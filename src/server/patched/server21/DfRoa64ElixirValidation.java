import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;


public final class DfRoa64ElixirValidation {
    static void verify(gcu item){
        float cap=((efr)item.aup().js(2748)).OX();
        run(item,cap-1,true);
        run(item,cap,false);
        run(item,Float.NaN,false);
        if(cap>=120)run(item,109,false);
    }
    static void run(final gcu item,float base,boolean expected){
        final List<SFMessageBase> sent=new ArrayList<SFMessageBase>();
        final int[] identities={100},released={0};
        final SFGUID source=new SFGUID(300,999999,1),target=new SFGUID(300,999999,2);
        exv objects=(exv)Proxy.newProxyInstance(exv.class.getClassLoader(),new Class<?>[]{exv.class},(proxy,method,args)->{
            if(method.getName().equals("br")){if(!target.equals(args[0]))throw new AssertionError("Audit looked up an actual world object");return item;}
            if(method.getName().equals("DT"))return new SFGUID(300,999999,++identities[0]);
            if(method.getName().equals("a")&&args!=null&&args.length==3){
                int type=((Integer)args[0]).intValue();
                SFMessageBase result=type==5377?new knr():type==9219?new aw():null;
                if(result==null)throw new AssertionError("Unexpected consumption output: "+type);
                result.l((SFGUID)args[1]);result.hD((SFGUID)args[2]);return result;
            }
            if(method.getName().equals("w")){sent.add((SFMessageBase)args[0]);return null;}
            throw new AssertionError("Unexpected audit delegator operation: "+method);
        });
        ixt function=new ixt();function.setGUID(new SFGUID(300,999999,3));function.setMessageDelegator(objects);
        function.a(new bgm(){@Override public void a(epa value){released[0]++;}});
        jya request=new jya();request.aYS=8;request.bt=1;request.hQ=1;
        request.SourceObjectGUID=source;request.TargetObjectGUID=target;request.IW=source;request.NG=100007;request.IY=11;
        request.l(new SFGUID(300,999999,4));request.jUl=new efr[6];int index=0;
        for(int type:new int[]{160,176,192,208,224,240}){efr value=new efr();value.setType(type);value.cL(base);request.jUl[index++]=value;}

        function.a(0,request);
        int replies=0,bonuses=0;
        for(SFMessageBase output:sent){
            if(output instanceof aw){replies++;if(((aw)output).bs!=expected)throw new IllegalStateException("Wrong consumable completion result");}
            else if(output instanceof knr){
                knr modifiers=(knr)output;
                if(!expected||!modifiers.hXf||modifiers.kCX.length!=1||!(modifiers.kCX[0] instanceof dsr))throw new IllegalStateException("Invalid stat modification on refused use");
                dsr bonus=(dsr)modifiers.kCX[0];efr nativeStat=(efr)item.aup().js(bonus.DY());
                if(nativeStat==null||bonus.bDA()!=-3||bonus.aue()!=nativeStat.OX()||bonus.aug()!=nativeStat.OX())throw new IllegalStateException("Native permanent-stat magnitude changed");
                bonuses++;
            }else throw new IllegalStateException("Unexpected consumable message");
        }
        int nativeStats=0;for(int type:new int[]{160,176,192,208,224,240})if(item.aup().js(type)!=null)nativeStats++;
        if(replies!=1||released[0]!=1||bonuses!=(expected?nativeStats:0))throw new IllegalStateException("Incomplete/duplicate consume transaction outputs");
    }
    private DfRoa64ElixirValidation(){}
}
