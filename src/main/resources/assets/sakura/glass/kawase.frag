#version 150 core
uniform sampler2D source;
uniform bool up;
in vec2 uv;
out vec4 color;
void main(){
    vec2 d=(up ? .65 : 1.)/vec2(textureSize(source,0));
    vec4 corners=texture(source,uv+d)+texture(source,uv-d)
        +texture(source,uv+vec2(d.x,-d.y))+texture(source,uv+vec2(-d.x,d.y));
    if(up){
        vec2 x=vec2(d.x*2.,0.),y=vec2(0.,d.y*2.);
        color=(2.*corners+texture(source,uv+x)+texture(source,uv-x)
              +texture(source,uv+y)+texture(source,uv-y))/12.;
    }else color=(4.*texture(source,uv)+corners)/8.;
}
