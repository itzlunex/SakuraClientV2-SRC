#version 150 core
uniform sampler2D uSceneTex,uBlurTex;
uniform vec4 uRect,uTint;
uniform vec2 uResolution,uLightDir;
uniform float uRadius,uBevel,uThickness,uRefraction,uBlur,uDispersion,uReflection,
              uTintStrength,uHueProtection,uDesaturate,uShadow,light,opacity;
uniform vec3 shade;
in vec2 uv;
out vec4 color;
float sdf(vec2 p){
    vec2 q=abs(p)-uRect.zw*.5+uRadius;
    return length(max(q,0.))+min(max(q.x,q.y),0.)-uRadius;
}
vec3 sampleScene(vec2 p,float amount){
    return mix(texture(uSceneTex,p).rgb,texture(uBlurTex,p).rgb,amount);
}
void main(){
    vec2 p=gl_FragCoord.xy-uRect.xy-uRect.zw*.5;
    float d=sdf(p),aa=max(.65,fwidth(d)*.65);
    float mask=1.-smoothstep(-aa,aa,d);
    float s=max(0.,sdf(p+vec2(0.,uBevel*.4)))/uBevel;
    float shadow=uShadow*exp(-s*s*.65);
    vec2 g=vec2(dFdx(d),dFdy(d));
    if(mask==0.){color=vec4(shade,opacity*shadow*.62);return;}
    // Gradient of a quadratic cap, flat beyond the bevel.
    vec3 n=normalize(vec3(g*2.7*clamp(1.+d/uBevel,0.,1.),1.));
    vec2 offset=n.xy*uThickness*uRefraction/uResolution;
    // The bevel resolves a sharper, shifted image than the frosted center.
    float slope=1.-n.z;
    float softness=uBlur*(1.-.91*slope);
    vec3 bg=vec3(sampleScene(uv-offset,softness).r,
                 sampleScene(uv-offset*(1.+uDispersion),softness).g,
                 sampleScene(uv-offset*(1.+2.*uDispersion),softness).b);
    float lum=dot(texture(uBlurTex,uv).rgb,vec3(.213,.715,.072));
    // Preserve the background in the clear preset. Colored glass selectively
    // absorbs the scene and gains density where the foreground needs contrast.
    vec3 luma=vec3(.213,.715,.072);
    bg=mix(bg,vec3(dot(bg,luma)),uDesaturate);
    float amount=clamp(uTintStrength+.18*uTint.a*abs(light-lum),0.,.86);
    vec3 darkDye=max(vec3(0.),uTint.rgb*1.27-vec3(.17));
    vec3 dye=mix(darkDye*.49,uTint.rgb,light);
    vec3 neutral=mix(vec3(.04),vec3(.78),light);
    vec3 tint=mix(neutral,dye,uTint.a);
    // Replace opposing warm chroma with a transmission color derived from
    // the dye. Keep local brightness variation and the refracted edge detail.
    float warmth=smoothstep(.04,.48,bg.r-bg.b);
    float protect=uHueProtection*warmth*smoothstep(.05,.4,uTintStrength);
    vec3 transmission=mix(vec3(.4),uTint.rgb,.88);
    vec3 filtered=transmission*(.14+.92*dot(bg,luma));
    bg=mix(bg,filtered,protect);
    bg=mix(bg,tint,amount*(1.-.67*slope));
    bg*=1.-.38*slope;
    vec3 L=normalize(vec3(uLightDir,.65));
    float spec=pow(max(0.,dot(n,normalize(L+vec3(0,0,1)))),21.);
    float edge=exp(-abs(d+.65)*1.25)*(.13+.65*max(dot(n.xy,L.xy),0.));
    bg+=uReflection*(.29*slope*slope+.38*spec+edge);
    color=vec4(mix(shade,bg,mask),opacity*(mask+(1.-mask)*shadow*.62));
}
