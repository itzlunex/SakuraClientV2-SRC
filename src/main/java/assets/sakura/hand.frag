#version 150 core
uniform sampler2D handDepth;
uniform vec3 low, high, glow;
out vec4 fragColor;
void main(){
 ivec2 size=textureSize(handDepth,0),p=ivec2(gl_FragCoord.xy);
 if(texelFetch(handDepth,p,0).r<.999999)discard;
 float sum=0.;
 vec2 dir=vec2(1.,0.);
 for(int i=0;i<24;i++){
   float t=(float(i)+.5)/24.;
   ivec2 q=clamp(p+ivec2(round(dir*t*glow.x)),ivec2(0),size-1);
   sum+=(1.-step(.999999,texelFetch(handDepth,q,0).r))*(1.-smoothstep(1.-glow.z,1.,t));
   dir=mat2(-.73737,.67549,-.67549,-.73737)*dir;
 }
 fragColor=vec4(mix(low,high,gl_FragCoord.y/float(size.y)),min(1.,glow.y*sum/12.));
}
