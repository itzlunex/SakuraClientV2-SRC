uniform vec3 zenith,horizon,shine; uniform bool classicRose;
uniform sampler2D scene,depthMap,grain;
uniform mat4 VP,invVP;
uniform vec3 eye;
uniform vec2 res,dust;
uniform vec4 sky,wet;
uniform float time;
uniform int steps;
out vec4 fragColor;
float sat(float v){return clamp(v,0.,1.);}
vec4 rng(vec2 p){return textureLod(grain,(p+.5)/256.,0.);}
float field(vec2 p){
    vec2 i=floor(p),f=fract(p);
    return rng(i+f*f*(3.-2.*f)).r;
}
mat2 twist=mat2(.8,.6,-.6,.8);
float fb(vec2 p){
    float a=field(p)*.54;
    p=twist*p*2.08+7.;a+=field(p)*.26;
    p=twist*p*2.07+11.;a+=field(p)*.13;
    return a+field(twist*p*2.15)*.07;
}
vec3 skyColor(vec3 ray){
    vec3 night=vec3(.047,.036,.083);
    float up=sat(ray.y);
    float haze=exp(-abs(ray.y)*5.);
    if(sky.x<=0.)return mix(vec3(.64,.69,.78),vec3(.24,.35,.55),sqrt(up))*(1.-wet.x*.27);
    vec3 low=night+haze*vec3(.116,.032,.066);
    if(!classicRose) low=mix(zenith,horizon,haze*.52);
    if(ray.y<.03)return low;
    // A warped cloud sheet projected into the sky dome. Two velocities give
    // the lit filaments parallax against the larger, darker cloud bodies.
    float t=time*sky.y*.018;
    vec2 p=ray.xz*1.65/(up+.22)+vec2(.17*t,-t);
    vec2 warp=vec2(fb(p*.91+t*.28),fb(twist*p*.78+7.-t*.21));
    vec2 q=p+1.86*(warp-.5);
    float body=fb(q+vec2(-.35,.27)*t);
    float veil=fb(q*2.4+body*2.25+t*.45);
    float f=body*.74+veil*.26;
    float fold=abs(veil-.49+.27*(body-.5));
    float edge=exp(-fold*34.)+.36*exp(-abs(f-.49)*54.);
    float rise=smoothstep(.04,.40,up+.34*(body-.52));
    float depth=smoothstep(.23,.71,f);
    vec3 cloud=mix(vec3(.083,.027,.075),vec3(.53,.069,.156),depth);
    cloud=mix(cloud,vec3(1.,.51,.59),smoothstep(.42,.76,f));
    cloud+=vec3(.66,.38,.38)*edge*smoothstep(.28,.65,body);
    cloud+=vec3(1.,.57,.55)*pow(sat((f-.52)*3.1),2.);
    cloud+=vec3(.29,.09,.13)*exp(-9.*abs(veil-.5));
    if(!classicRose){
        cloud=mix(zenith,horizon,depth);
        cloud=mix(cloud,shine,smoothstep(.42,.76,f));
        cloud+=shine*(.68*edge*smoothstep(.28,.65,body)+pow(sat((f-.52)*3.1),2.));
        cloud+=.42*horizon*exp(-9.*abs(veil-.5));
    }
    cloud*=vec3(.88,.9,.91)*sky.x;
    vec3 excess=max(cloud-.72,0.);
    cloud=min(cloud,vec3(.72))+.28*(1.-exp(-excess*3.57));
    return mix(low,cloud,rise);
}
vec2 project(vec3 p){
    vec4 clip=VP*vec4(p,1.);
    return clip.xy/max(clip.w,.0001)*.5+.5;
}
vec3 unproject(vec2 uv,float z){
    vec4 p=invVP*vec4(uv*2.-1.,z*2.-1.,1.);
    return p.xyz/p.w;
}
