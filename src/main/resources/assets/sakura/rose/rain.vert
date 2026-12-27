uniform mat4 VP;
uniform vec3 eye;
uniform vec4 fall;
uniform float time;
uniform int mote;
uniform sampler2D grain;
out vec2 coords;
out vec3 position;
out float visibility;
void main(){
    int k=gl_VertexID%6;
    coords=vec2((k==0||k==3||k==5)?-1.:1.,(k==0||k==1||k==3)?0.:1.);
    vec4 r=texelFetch(grain,ivec2(gl_InstanceID%256,gl_InstanceID/256),0);
    if(mote==1){
        vec3 vol=vec3(34.,16.,34.);
        vec3 flow=vec3(sin(time*.4+r.y*28.)*.56+time*.12,time*(.12+r.w*.22),cos(time*.28+r.x*26.)*.48);
        vec3 q=mod(vol*r.xyz+flow-eye+vol*.5,vol)-vol*.5;
        float dist=length(q);
        visibility=(1.-smoothstep(8.,16.,dist))*smoothstep(1.3,4.,dist)*(.5+.5*sin(time*1.6+r.y*81.));
        vec3 across=normalize(cross(q,vec3(0.,1.,0.)));
        coords.y=coords.y*2.-1.;
        q+=(across*coords.x+normalize(cross(across,q))*coords.y)*(.048+.074*r.w);
        position=eye+q;
        gl_Position=VP*vec4(q,1.);
        return;
    }
    float R=fall.x;
    float speed=(14.+r.w*9.)*fall.y;
    vec3 delta=vec3(fall.z*.36,-1.,fall.z*.14);
    vec3 volume=vec3(2.*R,22.,2.*R);
    vec3 p=mod(volume*r.xyz+time*speed*delta-eye+vec3(R,8.,R),volume)-vec3(R,8.,R);
    float dist=length(p);
    visibility=(1.-smoothstep(.6*R,R,dist))*smoothstep(.38,1.9,dist)*(.5+.5*r.w);
    vec3 side=normalize(cross(delta,p));
    p-=delta*coords.y*fall.w*(.53+r.w*.52);
    p+=side*coords.x*(.006+dist*.00105);
    position=eye+p;
    gl_Position=VP*vec4(p,1.);
}
