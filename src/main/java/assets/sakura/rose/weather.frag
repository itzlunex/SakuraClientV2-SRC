uniform bool indoors;
uniform sampler2D shelter;
uniform vec2 gridBase;
bool exposed(vec3 world){
    vec2 grid=(world.xz-gridBase)/100.;
    return world.y+.025>=textureLod(shelter,grid,0.).r;
}
uniform vec4 effects;
float stars(vec3 dir,float density,float size,float drift){
    vec2 p=vec2(atan(dir.z,dir.x),asin(clamp(dir.y,-1.,1.)))*density;
    p.y-=drift*.5*time;p.x+=drift*.15*time;
    vec4 v=rng(floor(p));
    vec2 delta=(fract(p)-.14-.72*v.xy);
    delta.x*=max(.25,length(dir.xz));
    vec2 d=abs(delta)*res.y/(density*size*max(.15,v.z));
    float twinkle=.82+dust.y*.18*sin(time*2.4+v.x*96.);
    float halo=exp(-length(d)*.48);
    float spike=exp(-min(d.x,d.y)*3.-max(d.x,d.y)*.52);
    return twinkle*(1.4*exp(-dot(d,d)*1.6)+.25*halo+spike*.85)*step(v.w,min(.97,sky.z*.23));
}
vec3 reflectedScene(vec3 p,vec3 r){
    vec3 env=skyColor(r);
    float distanceFromEye=length(p);
    float stride=.09+distanceFromEye*.022;
    float travel=.05;
    vec4 origin=VP*vec4(p,1.);
    vec4 direction=VP*vec4(r,0.);
    for(int i=0;i<36;i++){
        if(i>=steps)break;
        travel+=stride;stride*=1.155;
        vec3 test=p+travel*r;
        vec4 clip=origin+travel*direction;
        vec2 st=clip.xy/max(clip.w,.0001)*.5+.5;
        if(any(lessThan(st,vec2(.001)))||any(greaterThan(st,vec2(.999))))break;
        float z=textureLod(depthMap,st,0.).x;
        if(z>=.9999999)continue;
        float delta=length(test)-length(unproject(st,z));
        if(delta>0. && delta<stride*2.3+.08){
            // Refine the first visible crossing to keep thin lights sharp.
            float lo=travel-stride,hi=travel;
            for(int j=0;j<4;j++){
                float mid=(lo+hi)*.5;
                vec3 pt=p+r*mid;
                vec4 mc=origin+mid*direction;
                vec2 m=mc.xy/max(mc.w,.0001)*.5+.5;
                if(length(pt)>length(unproject(m,textureLod(depthMap,m,0.).r)))hi=mid;else lo=mid;
            }
            st=project(p+r*hi);
            vec2 b=min(st,1.-st);
            float fade=smoothstep(.002,.08,min(b.x,b.y));
            vec3 c=textureLod(scene,st,0.).rgb;
            return mix(env,c*(1.+.32*smoothstep(.68,1.,max(c.r,c.g))),fade);
        }
    }
    return env;
}

void main(){
    vec2 uv=gl_FragCoord.xy/res;
    float z=textureLod(depthMap,uv,0.).r;
    vec3 p=unproject(uv,z),d=normalize(p);
    vec3 c=textureLod(scene,uv,0.).rgb;
    if(z>=.9999999 && indoors){
        // Use the nearest visible interior surface along the screen radius.
        vec2 lo=vec2(.5),hi=uv;
        for(int i=0;i<8;i++){
            vec2 mid=(lo+hi)*.5;
            if(texelFetch(depthMap,ivec2(mid*res),0).x>=.9999999)hi=mid;
            else lo=mid;
        }
        ivec2 at=ivec2(lo*res);
        ivec2 inner=ivec2(mix(lo,vec2(.5),3./max(length((lo-.5)*res),3.))*res);
        if(texelFetch(depthMap,inner,0).x<.9999999)at=inner;
        c=texelFetch(scene,at,0).rgb;
        z=texelFetch(depthMap,at,0).x;
        p=unproject((vec2(at)+.5)/res,z);
    }
    if(z>=.9999999 && !indoors){
        if(sky.x>0.){
            float a=effects.y;
            d.xz=mat2(cos(a),sin(a),-sin(a),cos(a))*d.xz;
            c=effects.z>.5?skyColor(d):mix(horizon,zenith,sat(d.y));
            if(effects.x>.5){
               float radius=length(d-normalize(vec3(.25,.5,-.83)));
               c+=shine*(.14*exp(-radius*9.)+.8*(1.-smoothstep(.046,.049,radius)));
            }
            float pin=stars(d,68.,sky.w,0.);
            float sparkle=stars(d,15.,sky.w*2.9,.15)*dust.x;
            pin*=1.+effects.w*exp(-18.*abs(d.y+.45*d.x-.24));
            c+=(classicRose?vec3(1.,.15,.33):shine)*(pin+sparkle)*(.95-.46*sat(d.y));
        }
        fragColor=vec4(c*(1.-wet.x*.19),1.);return;
    }
    float range=length(p);
    vec3 w=eye+p;
    vec3 normal=cross(dFdx(p),dFdy(p));
    float facing=normal.y/max(length(normal),.0000001);
    if(sky.x>0.){
        float lum=dot(c,vec3(.22,.7,.08));
        vec3 grade=c*vec3(1.09,.79,.87)+vec3(.041,.009,.038);
        grade+=vec3(.24,.044,.08)*lum*sat(facing);
        if(!classicRose)grade=c*(.83+.24*shine)+.075*horizon+.21*shine*lum*sat(facing);
        c=mix(c,grade,.85);
        c=mix(c,classicRose?vec3(.32,.107,.18):horizon,.48*smoothstep(24.,185.,range));
    }
    if(wet.x>0.){
        c*=vec3(.77,.8,.89);
        if(!indoors&&wet.y>0.&&facing>.91&&range<46.&&exposed(w)){
            float patches=fb(w.xz*.58+12.);
            float pool=smoothstep(.54-wet.z*.32,.8-wet.z*.32,patches);
            vec2 cell=w.xz*1.6;
            vec4 r=rng(floor(cell));
            vec2 offset=fract(cell)-.25-.5*r.xy;
            float age=fract(time*1.52+r.w),len=length(offset);
            float ring=(len-.32*age)*95.;
            float pulse=sin(ring)*exp(-abs(ring)*.4)*(1.-age)*wet.w;
            vec2 slope=.003*(rng(w.xz*14.+time*.8).xy-.5)+offset*pulse*.12;
            vec3 n=normalize(vec3(slope.x,1.,slope.y));
            vec3 ray=reflect(d,n);
            float grazing=pow(1.-sat(-dot(n,d)),3.);
            vec3 mirror=reflectedScene(p+vec3(0,.026,0),ray);
            float amount=wet.y*(.46+.47*pool+.22*grazing)*(1.-smoothstep(31.,46.,range));
            c=mix(c*.79,mirror,sat(amount))+.14*abs(pulse);
        }
        c=mix(c,sky.x>0.?vec3(.34,.18,.27):vec3(.46,.51,.6),.42*smoothstep(14.,106.,range));
    }
    fragColor=vec4(c,1.);
}
