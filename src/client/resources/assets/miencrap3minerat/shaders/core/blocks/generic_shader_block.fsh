#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <minecraft:dynamictransforms.glsl>

uniform sampler2D Sampler0;
uniform vec3 Light0_Direction;
uniform vec3 Light1_Direction;

in float sphericalVertexDistance;
in float cylindricalVertexDistance;
in vec4 vertexColor;
in vec4 texProj0;
in vec2 texCoord;
in vec2 texCoord2;
in vec4 lightColor;

flat in int m3mType;
in vec3 Pos;
in vec3 Norm;

out vec4 fragColor;

//
vec3 skyColorA = vec3(0.522,0.779,0.912);
vec3 skyColorB = vec3(0.311,0.544,1.000);

vec4 color_choice(bool b, vec4 col0, vec4 col1) {
    if (b) {
        return col1;
    } else {
        return col0;
    }
}
vec4 blackwhite(bool b) {
    if (b) {
        return vec4(1.0, 1.0, 1.0, 1.0);
    }
    return vec4(0.0, 0.0, 0.0, 1.0);
}


vec2 randompos(vec2 p) {
    p = vec2(dot(p, vec2(427.1, 211.7)),dot(p, vec2(239.5, 993.3)));
    return -1.0 + 2.0 * fract(sin(p) * 437538.54534123);
}
vec2 qunticcurve(vec2 t) {
    return t * t * t * (t * (t * 6 - 15) + 10);
}
float perlin(vec2 pos) {
    vec2 flr = floor(pos); //floor
    vec2 f = fract(pos);

    vec2 u = qunticcurve(f);

    float a = dot(randompos(flr), f);
    float b = dot(randompos(flr + vec2(1.0, 0.0)), f - vec2(1.0, 0.0));
    float c = dot(randompos(flr + vec2(0.0, 1.0)), f - vec2(0.0, 1.0));
    float d = dot(randompos(flr + vec2(1.0, 1.0)), f - vec2(1.0, 1.0));

    return mix(  mix(a, b, u.x), mix(c, d, u.x), u.y  );
}


void main() {

    // float GameTime = vertexColor.r;
    // float seed = GameTime + sphericalVertexDistance;


    vec4 color = vec4(0);

    if (m3mType == 0) { //XP glass
        float pos2 = mod((Pos.x+Pos.z+Pos.y)*0.5, 7);
        if ( pos2 > 4 ) {
            color = vec4(vec3(1.0), (1-abs(pos2-5))*1.5);
        }
        else {
            color = vec4(0,0,0,0);
            discard;
        }
    }
    else if (m3mType == 1) { //MATRIX glass
        color = vec4(mod(Pos.x, 1.0),mod(Pos.y, 1.0),mod(Pos.z, 1.0), 0.5);
    }
    else if (m3mType == 2) { //WATER waves
        color = vec4(
            vec3(0.2,0.2,0.9) + vec3( abs( sin(Pos.x + Pos.z + Pos.y + vertexColor.r * 3.145*2 - 0.2) ) * 0.5 - 0.5 ),
            0.5
        );
    }
    else if (m3mType == 3) { //LIQUID matrix
        color = vec4(
            vec3(1.0-mod(Pos.y, 1.0),1.0-mod(Pos.x, 1.0),1.0-mod(Pos.z, 1.0)),
            1.0
        );
    }
    else if (m3mType == 4) { //LAVA waves
        color = vec4(
            vec3(0.9,0.5,0.2) + vec3( abs( sin(Pos.x + Pos.z + Pos.y + vertexColor.r * 3.145*2 - 0.2) ) * 0.5 - 0.5 ),
            0.85
        );
    }
    else if (m3mType == 5) { //BACKROOMS portal
        float dist = sqrt(Pos.x*Pos.x + Pos.y*Pos.y + Pos.z*Pos.z);

        vec3 Pos2 = Pos / dist * 15;
        float t0 = (vertexColor.r*6*3.145*2 + Pos2.x+Pos2.z);
        float t1 = (vertexColor.r*6*3.145*2 + Pos2.y+Pos2.z);
        float t2 = (vertexColor.r*6*3.145*2 + Pos2.x+Pos2.y);
        float r = sin(t0) + cos((t0)*6);
        float g = sin(t1) + cos((t1)*3);
        float b = sin(t2*3) + cos((t2)*6);
        color = vec4(
            vec3(0.77,0.37,0.12) - 0.14 * vec3(r + g + b),
            1.0
        );
    }
    else if (m3mType == 6) { //XP glass, but clean!
        float pos2 = mod((Pos.x+Pos.z+Pos.y)*0.4, 7);
        if ( pos2 > 4 ) {
            float alpha = (1-abs(pos2-5));
            if (alpha < 0.06) {
                discard;
            }
            color = vec4(vec3(1.0), alpha);
        }
        else {
            color = vec4(0,0,0,0);
            discard;
        }
    }
    else if (m3mType == 7) { // poolrooms sky
        float dist = sqrt(Pos.x*Pos.x + Pos.y*Pos.y + Pos.z*Pos.z);
        float Y = (Pos.y) / dist;
        float X = (Pos.z+Pos.x)/2 / dist;

        color = vec4(
            mix(skyColorA, skyColorB, Y) + vec3(perlin(vec2(X*9, Y*9))+1.02) * clamp(Y, 0.0, 1.0),
            1.0
        );
        
        // color = vec4(mix(
        //     mix(skyColorA, skyColorB, Y),
        //     vec3(perlin(vec2(X*20, Y*20))),
        //     clamp(Y, 0.0, 1.0)
        // ), 1.0);
    }
    else if (m3mType == 8) { // not_sky
        float dist = sqrt(Pos.x*Pos.x + Pos.y*Pos.y + Pos.z*Pos.z) / 40;

        float x = (Pos.x + Pos.z) / dist * 0.25;
        float y = Pos.y / dist * 0.25;
        float h = mod(cos(x*sin(y)), sin(x*cos(y))) - 1/2*(sin(250*x)+sin(250*y));

        color = vec4(vec3(h), 1.0);
    }



    // else if (false) { // IDK 2
    //     float t0 = Pos.z + Pos.y - vertexColor.r * 3.145*2 + 0.3;
    //     float t1 = Pos.x - Pos.y + vertexColor.r * 3.145*2 - 0.2;
    //     float t2 = - Pos.x + Pos.z + vertexColor.r * 3.145*2 - 0.2;
    //     color = vec4(
    //         vec3(
    //             abs( sin(t0) ), abs( sin(t1) ) ,abs( sin(t2) )
    //             ),
    //         0.85
    //     );
    // }
    // else if (false) { //IDK 1
    //     float t0 = (vertexColor.r*5*3.145*2 + Pos.x+Pos.z);
    //     float t1 = (vertexColor.r*5*3.145*2 + Pos.y+Pos.z);
    //     float t2 = (vertexColor.r*5*3.145*2 + Pos.x+Pos.y);
    //     float r = sin(t0) + cos((t0)*5);
    //     float g = sin(t1) + cos((t1)*2.5);
    //     float b = sin(t2*2.5) + cos((t2)*5);
    //     color = vec4(
    //         vec3(0.9,0.5,0.2) * vec3(
    //             r, g, b
    //             ),
    //         0.85
    //     );
    // }
    else {
        discard;
    }

    fragColor = color;
    
}