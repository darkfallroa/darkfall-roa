package dfhost.services;

import spenefett.util.SFVector3;


final class FlightSegment {
    private static final int SAMPLES=64;
    private final SFVector3 start,end,entry,exit,side;
    private final double[] lengths=new double[SAMPLES+1];
    final double length;
    FlightSegment(SFVector3 start,SFVector3 end,SFVector3 entry,SFVector3 exit){
        if(!AirService.finite(start)||!AirService.finite(end)||!AirService.finite(entry)||!AirService.finite(exit))
            throw new IllegalArgumentException("Invalid flight segment");
        this.start=new SFVector3(start);this.end=new SFVector3(end);
        SFVector3 chord=new SFVector3(end.x-start.x,end.y-start.y,end.z-start.z);
        double distance=size(chord);SFVector3 forward=unit(chord,new SFVector3(0,0,-1));
        SFVector3 a=unit(entry,forward),b=unit(exit,forward);
        double tangent=Math.min(distance*.75,80);
        this.entry=scale(a,tangent);this.exit=scale(b,tangent);


        SFVector3 perpendicular=unit(new SFVector3(-forward.z,0,forward.x),new SFVector3(1,0,0));
        side=scale(perpendicular,(dot(a,forward)<-.75||dot(b,forward)<-.75)?Math.min(distance*.3,40):0);
        SFVector3 prior=position(0);
        for(int i=1;i<=SAMPLES;i++){
            SFVector3 next=position((double)i/SAMPLES);
            lengths[i]=lengths[i-1]+distance(prior,next);prior=next;
        }
        length=lengths[SAMPLES];
    }
    static double size(SFVector3 v){return Math.sqrt((double)v.x*v.x+(double)v.y*v.y+(double)v.z*v.z);}
    static double dot(SFVector3 a,SFVector3 b){return (double)a.x*b.x+(double)a.y*b.y+(double)a.z*b.z;}
    private static double distance(SFVector3 a,SFVector3 b){return size(new SFVector3(a.x-b.x,a.y-b.y,a.z-b.z));}
    private static SFVector3 scale(SFVector3 v,double n){return new SFVector3((float)(v.x*n),(float)(v.y*n),(float)(v.z*n));}
    static SFVector3 unit(SFVector3 v,SFVector3 fallback){double n=size(v);return n>1e-8?scale(v,1/n):new SFVector3(fallback);}
    private double parameter(double travelled){
        if(length<1e-8||travelled>=length)return 1;
        if(travelled<=0)return 0;
        int lo=0,hi=SAMPLES;
        while(hi-lo>1){int mid=(lo+hi)/2;if(lengths[mid]<travelled)lo=mid;else hi=mid;}
        double span=lengths[hi]-lengths[lo];
        return (lo+(span>1e-9?(travelled-lengths[lo])/span:0))/SAMPLES;
    }
    SFVector3 at(double travelled){return position(parameter(travelled));}
    static double angle(SFVector3 a,SFVector3 b){return Math.acos(Math.max(-1,Math.min(1,dot(a,b))));}
    double limitedStep(double from,double step,double turnBudget){
        step=Math.min(step,Math.max(0,length-from));
        double used=0,priorAt=from;SFVector3 prior=direction(from);
        for(int i=1;i<=8;i++){
            double nextAt=from+step*i/8;SFVector3 next=direction(nextAt);double turn=angle(prior,next);
            if(used+turn>turnBudget){
                double lo=priorAt,hi=nextAt;
                for(int n=0;n<16;n++){
                    double mid=(lo+hi)/2;
                    if(used+angle(prior,direction(mid))<=turnBudget)lo=mid;else hi=mid;
                }
                return Math.max(0,lo-from);
            }
            used+=turn;prior=next;priorAt=nextAt;
        }
        return step;
    }
    SFVector3 direction(double travelled){
        double t=parameter(travelled),t2=t*t;
        double a=6*t2-6*t,b=3*t2-4*t+1,c=-a,d=3*t2-2*t;
        double bump=32*t*(1-t)*(1-2*t);
        return unit(combine(a,b,c,d,bump),unit(new SFVector3(end.x-start.x,end.y-start.y,end.z-start.z),new SFVector3(0,0,-1)));
    }
    private SFVector3 position(double t){
        double t2=t*t,t3=t2*t;
        return combine(2*t3-3*t2+1,t3-2*t2+t,-2*t3+3*t2,t3-t2,16*t2*(1-t)*(1-t));
    }
    private SFVector3 combine(double a,double b,double c,double d,double bump){
        return new SFVector3((float)(a*start.x+b*entry.x+c*end.x+d*exit.x+bump*side.x),
            (float)(a*start.y+b*entry.y+c*end.y+d*exit.y+bump*side.y),
            (float)(a*start.z+b*entry.z+c*end.z+d*exit.z+bump*side.z));
    }
}
