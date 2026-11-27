#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""手环端 UI v5.1 紧凑版预览（192x490 设计单位，2x=384x980 画布）
所有坐标/字号与 comm.css 中的实际值一一对应，用于检查 192 宽下的排版
"""
from PIL import Image, ImageDraw, ImageFont

S = 2
W, H = 192 * S, 490 * S
BG = (11, 13, 18)
BLUE = (76, 141, 255)
GREEN = (61, 220, 132)
HERO = (20, 26, 38)
CARD = (16, 22, 31)
DIM = (92, 100, 114)
MID = (138, 147, 163)
TXT = (255, 255, 255)

F = {
    'bold': "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc",
    'med': "/usr/share/fonts/opentype/noto/NotoSansCJK-Medium.ttc",
    'reg': "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc",
}
_fc = {}
def font(face, size):
    key = (face, size)
    if key not in _fc:
        _fc[key] = ImageFont.truetype(F[face], int(size * S))
    return _fc[key]

PALETTE = ['#5B8DEF', '#F2994A', '#27AE60', '#9B51E0', '#EB5757', '#2D9CDB', '#F2C94C', '#00B8D9', '#FF8FB1', '#6FCF97']
def course_color(name):
    h = 0
    for ch in name:
        h = h * 31 + ord(ch)
    return PALETTE[(h % len(PALETTE) + len(PALETTE)) % len(PALETTE)]

def rgb(s):
    s = s.lstrip('#')
    return tuple(int(s[i:i + 2], 16) for i in (0, 2, 4))

def pill(img):
    mask = Image.new('L', (W, H), 0)
    ImageDraw.Draw(mask).rounded_rectangle([0, 0, W - 1, H - 1], radius=60, fill=255)
    img.putalpha(mask)

def page():
    img = Image.new('RGBA', (W, H), BG)
    return img, ImageDraw.Draw(img)

def rr(d, x, y, w, h, r, fill):
    d.rounded_rectangle([x * S, y * S, (x + w) * S, (y + h) * S], radius=r * S, fill=fill)

def tx(d, x, y, s, size, face='reg', color=TXT, max_w=None):
    f = font(face, size)
    d.text((x * S, y * S), s, font=f, fill=color)
    if max_w:
        w = d.textlength(s, font=f) / S
        if w > max_w + 0.5:
            print('OVERFLOW', repr(s), round(w, 1), '>', max_w)

def tw(d, s, size, face='reg'):
    return d.textlength(s, font=font(face, size)) / S

def tag(d, x, y, s, color, bg):
    w = tw(d, s, 12, 'med') + 14
    rr(d, x, y, w, 17, 8, bg)
    tx(d, x + 7, y + 1, s, 12, 'med', color)
    return w

def home_top(d, date, sub, link='本周'):
    tx(d, 16, 10, date, 21, 'bold', TXT, max_w=120)
    tx(d, 16, 36, sub, 13, 'reg', DIM, max_w=100)
    w = tw(d, link, 13)
    tx(d, 176 - w, 13, link, 13, 'reg', BLUE)

def hero(d, y, state, tag_text, period, name, sub, remain, progress, color):
    rr(d, 16, y, 160, 124, 18, HERO)
    tag_bg = {'live': (18, 52, 42), 'next': (30, 44, 74)}.get(state, (32, 36, 44))
    tag_col = {'live': GREEN, 'next': BLUE}.get(state, MID)
    w = tag(d, 28, y + 10, tag_text, tag_col, tag_bg)
    tx(d, 28 + w + 5, y + 10, period, 12, 'reg', DIM, max_w=70)
    nsize = 28 if len(name) <= 3 else (22 if len(name) <= 4 else 17)
    tx(d, 28, y + 30, name, nsize, 'bold', TXT, max_w=136)
    if sub:
        tx(d, 28, y + 64, sub, 13, 'reg', MID, max_w=136)
    if remain:
        tx(d, 28, y + 82, remain, 12, 'reg', GREEN if state == 'live' else MID, max_w=136)
    if progress > 0:
        rr(d, 28, y + 104, 136, 4, 2, (35, 42, 56))
        rr(d, 28, y + 104, max(6, int(136 * progress)), 4, 2, rgb(color))

def sec_title(d, y, s):
    tx(d, 16, y, s, 12, 'reg', DIM)

def next_card(d, y, start, pname, name, color):
    rr(d, 16, y, 160, 42, 12, CARD)
    tx(d, 28, y + 11, start, 15, 'med', TXT, max_w=42)
    tx(d, 76, y + 4, name, 17, 'med', TXT, max_w=66)
    tx(d, 76, y + 25, pname, 10, 'reg', DIM, max_w=66)
    d.ellipse([(168 - 6) * S, (y + 18) * S, 168 * S, (y + 24) * S], fill=rgb(color))

def entry(d, y, items):
    w = 76
    for i, (t, s) in enumerate(items):
        x = 16 + i * (w + 8)
        rr(d, x, y, w, 40, 12, HERO)
        tx(d, x + 12, y + 6, t, 14, 'reg', TXT, max_w=w - 24)
        tx(d, x + 12, y + 24, s, 11, 'reg', BLUE, max_w=w - 24)

def footer(d, s, on=False):
    w = tw(d, s, 13)
    tx(d, (192 - w) / 2, 462, s, 13, 'reg', BLUE if on else DIM)

def page_home_live():
    img, d = page()
    home_top(d, '11月27日', '周五 · 每周')
    hero(d, 52, 'live', '上课中', '第5节', '化学', '10:40-11:25', '还剩 26 分钟', 0.5, course_color('化学'))
    sec_title(d, 186, '接下来')
    next_card(d, 202, '13:30', '第6节', '生物', course_color('生物'))
    next_card(d, 247, '14:25', '第7节', '体育', course_color('体育'))
    sec_title(d, 296, '课程表')
    entry(d, 312, [('今日', '6 节 ›'), ('明日', '7 节 ›')])
    footer(d, '设 置 与 关 于')
    pill(img)
    return img

def page_home_next():
    img, d = page()
    home_top(d, '11月27日', '周五 · 每周')
    hero(d, 52, 'next', '下一节', '第5节', '化学', '10:40 开始', '还有 12 分钟', 0, course_color('化学'))
    sec_title(d, 186, '接下来')
    next_card(d, 202, '11:25', '第6节', '英语', course_color('英语'))
    next_card(d, 247, '13:30', '第7节', '生物', course_color('生物'))
    sec_title(d, 296, '课程表')
    entry(d, 312, [('今日', '6 节 ›'), ('明日', '7 节 ›')])
    footer(d, '设 置 与 关 于')
    pill(img)
    return img

def page_day():
    img, d = page()
    back = '‹ 返回'
    tx(d, 16, 14, back, 15, 'reg', MID)
    title_x = 16 + tw(d, back, 15) + 12 + 6
    tx(d, title_x, 14, '课程表', 20, 'bold', TXT)
    rr(d, 16, 40, 46, 26, 13, BLUE)
    tx(d, 27, 44, '今天', 15, 'med', TXT)
    rr(d, 68, 40, 46, 26, 13, (20, 25, 32))
    tx(d, 79, 44, '明天', 15, 'med', MID)
    tx(d, 16, 74, '11月27日 周五 · 第13周', 12, 'reg', DIM, max_w=164)

    rows = [
        ('07:00', '07:40', '语文', '早读 · 王老师', ''),
        ('07:50', '08:35', '数学', '李老师', ''),
        ('08:50', '09:35', '化学', '单周 · 王老师', ''),
        ('09:45', '10:30', '英语', '张老师', ''),
        ('10:40', '11:25', '化学', '上课中', 'hot'),
        ('13:30', '14:15', '生物', '赵老师', ''),
    ]
    y = 94
    for start, end, name, sub, hot in rows:
        rr(d, 16, y, 160, 50, 12, (22, 32, 58) if hot else HERO)
        tx(d, 26, y + 7, start, 13, 'med', TXT)
        tx(d, 26, y + 26, end, 9, 'reg', DIM)
        rr(d, 66, y + 10, 3, 26, 2, rgb(course_color(name)))
        nsize = 17 if len(name) <= 3 else (14 if len(name) <= 4 else 12)
        tx(d, 76, y + 5, name, nsize, 'med', TXT, max_w=90)
        tx(d, 76, y + 27, sub, 10, 'reg', GREEN if hot else MID, max_w=90)
        y += 52
    footer(d, '长按课程可编辑')
    pill(img)
    return img

def main():
    pages = [page_home_live(), page_home_next(), page_day()]
    gap = 12 * S
    canvas = Image.new('RGBA', (W * 3 + gap * 2, H), (4, 5, 8, 255))
    for i, p in enumerate(pages):
        canvas.paste(p, (i * (W + gap), 0), p)
    canvas.convert('RGB').save('release/band-preview/band-preview-v5.png')
    print('ok')

if __name__ == '__main__':
    main()
