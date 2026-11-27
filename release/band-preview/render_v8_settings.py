#!/usr/bin/env python3
from PIL import Image, ImageDraw, ImageFont
S=3; W,H=192*S,490*S
F={'bold':"/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc",
   'reg':"/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc"}
_c={}
def font(f,s):
    k=(f,s)
    if k not in _c: _c[k]=ImageFont.truetype(F[f],int(s*S))
    return _c[k]
def rr(d,x,y,w,h,r,fill,outline=None,ow=1):
    d.rounded_rectangle([x*S,y*S,(x+w)*S,(y+h)*S],radius=r*S,fill=fill,outline=outline,width=int(ow*S))
def tx(d,x,y,s,sz,f,c): d.text((x*S,y*S),s,font=font(f,sz),fill=c)
def tw(d,s,sz,f): return d.textlength(s,font=font(f,sz))/S
img=Image.new('RGBA',(W,H),(0,0,0,255)); d=ImageDraw.Draw(img)
tx(d,20,32+3,'‹ 返回',17,'reg',(176,176,186))
tx(d,172-tw(d,'设置',22,'bold'),32,'设置',22,'bold',(255,255,255))
y=32+31+2
def group(t):
    global y
    tx(d,18,y+5,t,13,'reg',(154,160,172)); y+=6+17+2
def card(rows):
    global y
    h=48*len(rows)+2
    rr(d,12,y,168,h,18,(28,28,34,255))
    for i,(l,v,val_col,step) in enumerate(rows):
        ry=y+i*48
        if i<len(rows)-1: d.line([12*S,(ry+48)*S,(180)*S,(ry+48)*S],fill=(42,42,49,255),width=S)
        tx(d,28,ry+14,l,19,'bold',(255,255,255))
        if step:
            bx=180-14-40*3-50
            rr(d,bx,ry+4,40,40,20,(42,42,51,255)); tx(d,bx+15,ry+8,'−',22,'reg',(143,184,255))
            tx(d,bx+40+6,ry+10,step,18,'reg',(255,255,255))
            rr(d,bx+40+6+50+4,ry+4,40,40,20,(42,42,51,255)); tx(d,bx+40+6+50+4+14,ry+8,'＋',22,'reg',(143,184,255))
        else:
            tx(d,180-14-tw(d,v,15,'reg'),ry+16,v,15,'reg',val_col)
    y+=h+4

group('提醒')
card([('课前提醒','开',(75,224,138),None),('提前提醒','5分钟',(107,164,255),None)])
group('课表')
card([('周型','自动',(107,164,255),None),('同步手机','上传',(107,164,255),None),('编辑课程','手机端',(154,160,172),None)])
group('关于')
card([('版本','1.0.8',(154,160,172),None)])
print('content ends at', y)
m=Image.new('L',(W,H),0)
ImageDraw.Draw(m).rounded_rectangle([0,0,W-1,H-1],radius=96*S,fill=255)
img.putalpha(m)
bg=Image.new('RGBA',(W,H),(245,245,245,255)); bg.paste(img,(0,0),img)
bg.convert('RGB').save('band-v8-settings.png')
