#version 330
uniform sampler2D SpriteSampler;
in vec2 texCoord;
in vec4 vertexColor;
out vec4 fragColor;
void main(){
    vec2 dims = vec2(textureSize(SpriteSampler,0));
    vec2 dx = dFdx(texCoord), dy = dFdy(texCoord);
    vec2 footprint = vec2(length(dx*dims), length(dy*dims));
    float span = max(footprint.x,footprint.y);
    // Average each axis independently, including highly foreshortened lettering.
    ivec2 steps = ivec2(clamp(ceil(footprint*0.8),vec2(1.0),vec2(8.0)));
    vec3 rgb=vec3(0.0);
    float sum=0.0;
    for(int y=0;y<steps.y;++y) for(int x=0;x<steps.x;++x){
        vec2 o=(vec2(x,y)+0.5)/vec2(steps)-0.5;
        vec4 s=textureLod(SpriteSampler,texCoord+dx*o.x+dy*o.y,0.0);
        rgb+=s.rgb*s.a;
        sum+=s.a;
    }
    float a=sum/float(steps.x*steps.y);
    a+=0.42*smoothstep(7.0,22.0,span)*a*(1.0-a);
    fragColor=vec4(rgb/max(0.00001,sum),a)*vertexColor;
    if(fragColor.a<0.003)discard;
}
