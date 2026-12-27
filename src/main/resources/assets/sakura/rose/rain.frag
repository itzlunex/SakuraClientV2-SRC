in vec2 coords;
in vec3 position;
in float visibility;
uniform vec3 dropColor;
uniform float alpha;
uniform sampler2D shelter;
uniform vec2 gridBase;
uniform int mote;
void main(){
    if(mote==1){
        float d=length(coords);
        float a=exp(-d*d*135.)+exp(-d*4.6)*.49;
        a+=.36*exp(-min(abs(coords.x),abs(coords.y))*32.-d*3.);
        fragColor=vec4(1.,.32+.54*a,.48+.4*a,visibility*min(a,1.));
        return;
    }
    if(visibility<=.001)discard;
    if(position.y < textureLod(shelter,(position.xz-gridBase)/100.,0.).r)discard;
    float taper=(1.-smoothstep(.04,1.,abs(coords.x)))*(1.-smoothstep(.04,1.,coords.y));
    vec3 light=mix(dropColor,vec3(1.,.84,.93),sky.x>0.?.56:.13);
    fragColor=vec4(light,alpha*visibility*taper*.85);
}
