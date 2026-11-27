#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""v1.0.8 预览：完全按物理屏重排（192x490, 跑道形 R=96）"""
from PIL import Image, ImageDraw, ImageFont
S=3; W,H=192*S,490*S
F={'bold':"/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc",
   'med':"/usr/share/fonts/opentype/noto/NotoSansCJK-Medium.ttc",
   'reg':"/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc"}
_c={}
def font(f,s):
    k=(f,s)
    if k not in _c: _c[k]=ImageFont.truetype(F[f], int(s*S))
    return _c[k]
def rr(d,x,y,w,h,r,fill,outline=None,ow=1):
    d.rounded_rectangle([x*S,y*S,(x+w)*S,(y+h)*S],radius=r*S,fill=fill,outline=outline,width=int(ow*S))
def tx(d,x,y,s,size,face,color): d.text((x*S,y*S),s,font=font(face,size),fill=color)
def tw(d,s,size,face): return d.textlength(s,font=font(face,size))/S
PAL=['#5B8DEF','#F2994A','#27AE60','#9B51E0','#EB5757','#2D9CDB','#F2C94C','#00B8D9']
def cc(n):
    h=0
    for ch in n: h=h*31+ord(ch)
    return PAL[h%len(PAL)]
def ns(n): return 26 if n<=3 else 23 if n==4 else 20 if n==5 else 16 if n<=7 else 14
def hero_ns(n): return 30 if n<=3 else 26 if n==4 else 20 if n<=6 else 17

def screen(hero, rows, label='接下来'):
    img=Image.new('RGBA',(W,H),(0,0,0,255)); d=ImageDraw.Draw(img)
    tx(d,20,40,'周五',28,'bold',(255,255,255))
    tx(d,20+tw(d,'周五',28,'bold')+8,40+28-14-2,'第13周',14,'reg',(194,194,204))
    tx(d,172-tw(d,'设置',14,'reg'),40+28-14-2,'设置',14,'reg',(176,176,186))
    y=40+34+6
    if hero:
        hh=132
        rr(d,12,y,168,hh,22,(22,56,110,255),(58,123,255,255),2)
        tag='上课中'; twr=tw(d,tag,13,'med')+16
        rr(d,24,y+10,twr,20,10,(60,92,145,255))
        tx(d,24+8,y+12,tag,13,'med',(255,255,255))
        tx(d,24+twr+8,y+12,'第3节',13,'reg',(211,226,255))
        tx(d,24,y+29,'数学',30,'bold',(255,255,255))
        tx(d,24,y+29+36+3,'10:40-11:25',15,'reg',(211,226,255))
        tx(d,24,y+29+36+3+17+3,'还剩 26 分钟',16,'bold',(125,255,176))
        rr(d,24,y+hh-10-6,144,6,3,(255,255,255,70))
        rr(d,24,y+hh-10-6,96,6,3,(61,220,132))
        y+=hh+10
    elif label:
        tx(d,16,y,'接下来',15,'reg',(166,166,176)); y+=7+19+4
    for (st,en,nm,meta,live) in rows:
        rr(d,10,y,172,54,15,(27,43,34,255) if live else (31,31,37,255),(47,107,70,255) if live else None,2 if live else 1)
        tx(d,20,y+6,st,15,'bold',(93,240,141) if live else (236,236,240))
        tx(d,20,y+6+19+2,en,11,'reg',(160,160,170))
        rr(d,66,y+14,3,26,2,cc(nm))
        tx(d,75,y+5,nm,ns(len(nm)),'bold',(255,255,255))
        if meta: tx(d,75,y+7+ns(len(nm))+3,meta,12,'reg',(93,240,141) if live else (179,179,189))
        y+=54+4
    by=490-34-54
    rr(d,26,by,140,54,27,(42,42,49,255),(69,69,79,255),2)
    tx(d,96-(tw(d,'课程表',20,'bold')+6)/2,by+27-14,'课程表',20,'bold',(255,255,255))
    tx(d,96+(tw(d,'课程表',20,'bold'))/2+2,by+27-12,'›',18,'reg',(194,194,204))
    return img

a=screen(True,[('13:30','14:15','物理','教室 2-3',True),
               ('14:25','15:10','语文','教室 1-2',False),
               ('15:20','16:05','信息技术','机房',False)])
b=screen(False,[('08:00','08:45','语文','教室 1-2',False),
                ('08:55','09:40','数学','教室 3-1',False),
                ('10:00','10:45','英语','教室 2-4',False),
                ('10:55','11:40','物理','实验室',False),
                ('13:30','14:15','化学','实验室',False)],label='今天')
def pill(im):
    m=Image.new('L',(W,H),0)
    ImageDraw.Draw(m).rounded_rectangle([0,0,W-1,H-1],radius=96*S,fill=255)
    im.putalpha(m)
out=Image.new('RGBA',(W*2+40,H),(245,245,245,255))
for i,im in enumerate([a,b]):
    im=im.copy(); pill(im); out.paste(im,(i*(W+40),0),im)
out.convert('RGB').save('band-v8-physical.png'); print('saved')
