#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""v7 预览：按新 CSS（大字号/亮配色）复刻 192x490"""
from PIL import Image, ImageDraw, ImageFont

S = 3
W, H = 192 * S, 490 * S
F = {
    'bold': "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc",
    'med': "/usr/share/fonts/opentype/noto/NotoSansCJK-Medium.ttc",
    'reg': "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc",
}
_c = {}
def font(face, size):
    k = (face, size)
    if k not in _c:
        _c[k] = ImageFont.truetype(F[face], int(size * S))
    return _c[k]

def rr(d, x, y, w, h, r, fill, outline=None, ow=1):
    d.rounded_rectangle([x*S, y*S, (x+w)*S, (y+h)*S], radius=r*S, fill=fill,
                        outline=outline, width=int(ow*S))

def tx(d, x, y, s, size, face, color):
    d.text((x*S, y*S), s, font=font(face, size), fill=color)

def tw(d, s, size, face):
    return d.textlength(s, font=font(face, size)) / S

def txc(d, cx, y, s, size, face, color):
    tx(d, cx - tw(d, s, size, face)/2, y, s, size, face, color)

PALETTE = ['#5B8DEF', '#F2994A', '#27AE60', '#9B51E0', '#EB5757', '#2D9CDB', '#F2C94C', '#00B8D9']
def cc(name):
    h = 0
    for ch in name:
        h = h*31 + ord(ch)
    return PALETTE[h % len(PALETTE)]

def home(hero, rows, week='第13周', weekday='周五', label='接下来'):
    img = Image.new('RGBA', (W, H), (0, 0, 0, 255))
    d = ImageDraw.Draw(img)
    W_WD, W_WK, W_LK = 30, 16, 16
    tx(d, 14, 10, weekday, W_WD, 'bold', (255, 255, 255))
    wk_x = 14 + tw(d, weekday, W_WD, 'bold') + 8
    tx(d, wk_x, 10 + 30 - 16 - 3, week, W_WK, 'reg', (185, 185, 196))
    lw = tw(d, '设置', W_LK, 'reg')
    tx(d, 192 - 14 - lw, 10 + 30 - 16 - 4, '设置', W_LK, 'reg', (169, 169, 179))
    y = 10 + 34 + 2

    if hero:
        name, per, sub, remain = '数学', '第3节', '10:40-11:25', '还剩 26 分钟'
        hh = 12 + 24 + 6 + 38 + 3 + 21 + 3 + 25 + 8 + 8 + 12
        rr(d, 12, y, 168, hh, 20, (20, 49, 95, 255), (45, 107, 232, 255), 2)
        tag = '上课中'
        tw_ = tw(d, tag, 14, 'med') + 16
        rr(d, 26, y+12, tw_, 22, 10, (60, 90, 140, 255))
        tx(d, 26+8, y+12+3, tag, 14, 'med', (255, 255, 255))
        tx(d, 26+tw_+8, y+12+3, per, 14, 'reg', (207, 224, 255))
        tx(d, 26, y+12+24+6, name, 30, 'bold', (255, 255, 255))
        tx(d, 26, y+12+24+6+38+3, sub, 17, 'reg', (213, 227, 255))
        tx(d, 26, y+12+24+6+38+3+21+3, remain, 18, 'bold', (125, 255, 176))
        rr(d, 26, y+hh-14-8, 140, 8, 4, (255, 255, 255, 64))
        rr(d, 26, y+hh-14-8, 92, 8, 4, (61, 220, 132))
        y += hh + 8

    tx(d, 14, y, label, 16, 'reg', (154, 154, 164))
    y += 4 + 23 + 4

    for (st, en, nm, meta, live) in rows:
        rr(d, 10, y, 172, 52, 16, (27, 43, 34, 255) if live else (30, 30, 35, 255),
           (47, 107, 70, 255) if live else None, 2 if live else 1)
        tx(d, 20, y+8, st, 15, 'bold', (93, 240, 141) if live else (230, 230, 234))
        tx(d, 20, y+8+19+2, en, 12, 'reg', (155, 155, 164))
        rr(d, 64, y+13, 3, 26, 2, cc(nm))
        n = len(nm)
        ns = 24 if n <= 3 else (22 if n <= 4 else (16 if n <= 6 else 14))
        tx(d, 73, y+6, nm, ns, 'bold', (255, 255, 255))
        if meta:
            tx(d, 73, y+6+ns+4, meta, 13, 'reg', (93, 240, 141) if live else (168, 168, 178))
        y += 52 + 5

    # 底部按钮
    by = 490 - 10 - 52
    rr(d, 12, by, 168, 52, 26, (38, 38, 44, 255), (58, 58, 66, 255), 2)
    s = '课程表'
    tx(d, 96 - (tw(d, s, 22, 'bold')+8)/2, by+52/2-15, s, 22, 'bold', (255, 255, 255))
    tx(d, 96 + (tw(d, s, 22, 'bold'))/2 + 2, by+52/2-13, '›', 20, 'reg', (185, 185, 196))
    return img

a = home(True, [('13:30', '14:15', '物理', '教室 2-3', True),
                ('14:25', '15:10', '语文', '教室 1-2', False),
                ('15:20', '16:05', '信息技术', '机房', False)])
b = home(False, [('08:00', '08:45', '语文', '教室 1-2', False),
                 ('08:55', '09:40', '数学', '教室 3-1', False),
                 ('10:00', '10:45', '英语', '教室 2-4', False),
                 ('10:55', '11:40', '物理', '实验室', False),
                 ('13:30', '14:15', '化学', '实验室', False)], label='今天')
def pill(img):
    m = Image.new('L', (W, H), 0)
    ImageDraw.Draw(m).rounded_rectangle([0, 0, W-1, H-1], radius=int(60*S), fill=255)
    img.putalpha(m)
out = Image.new('RGBA', (W*2 + 40, H), (245, 245, 245, 255))
for i, im in enumerate([a, b]):
    im = im.copy(); pill(im)
    out.paste(im, (i*(W+40), 0), im)
out.convert('RGB').save('band-v7-fix.png')
print('saved')
