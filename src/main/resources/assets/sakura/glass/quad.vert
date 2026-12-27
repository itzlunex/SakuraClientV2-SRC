#version 150 core
uniform vec4 bounds;
out vec2 uv;
void main(){
    vec2 p=vec2(gl_VertexID & 1,gl_VertexID >> 1);
    uv=bounds.xy+p*bounds.zw;
    gl_Position=vec4(uv*2.-1.,0.,1.);
}
