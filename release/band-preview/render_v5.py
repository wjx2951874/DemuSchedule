#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""手环端 UI v5 模拟预览（192x490 设计单位，2x=384x980 画布）
2026-11-27 卡片式首页：主卡片(上课中/下一节/已下课) + 接下来 + 今日/明日入口
"""
from PIL import Image, ImageDraw, ImageFont

S = 2
W, H = 192 * S, 490 * S
BG = (11, 13, 18)
BLUE = (76, 141, 255)
GREEN = (61, 220, 132)
HERO = (20, 26, 38)      # #141a26
CARD = (16, 22, 31)      # #10161f
DIM = (92, 100, 114)
MID = (138, 147, 163)
TXT = (255, 255, 255)
YELLOW = (242, 201, 76)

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
    ImageDraw.Draw(mask).rounded_rectangle([0, 0, W - 1, H - 1], radius=60 * S // 2, fill=255)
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
        if w > max_w:
            print('OVERFLOW', repr(s), round(w, 1), '>', max_w)

def tw(d, s, size, face='reg'):
    return d.textlength(s, font=font(face, size)) / S

def tag(d, x, y, s, color, bg, size=16):
    w = tw(d, s, size, 'med') + 18
    rr(d, x, y, w, 22, 11, bg)
    tx(d, x + 9, y + 2, s, size, 'med', color)
    return w

def home_top(d, date, sub, link='本周 ›'):
    tx(d, 16, 12, date, 26, 'bold', TXT, max_w=120)
    tx(d, 16, 42, sub, 16, 'reg', DIM, max_w=110)
    w = tw(d, link, 16)
    tx(d, 176 - w, 16, link, 16, 'reg', BLUE)

def hero(d, y, state, tag_text, period, name, sub, remain, progress, color):
    rr(d, 16, y, 160, 168, 20, HERO)
    tag_bg = {'live': (18, 52, 42), 'next': (30, 44, 74)}.get(state, (32, 36, 44))
    tag_col = {'live': GREEN, 'next': BLUE}.get(state, MID)
    tag_w = tag(d, 30, y + 12, tag_text, tag_col, tag_bg, 16)
    tx(d, 30 + tag_w + 8, y + 13, period, 16, 'reg', DIM, max_w=70)
    nsize = 34 if len(name) <= 4 else (27 if len(name) <= 6 else 21)
    tx(d, 30, y + 44, name, nsize, 'bold', TXT, max_w=132)
    if sub:
        tx(d, 30, y + 90, sub, 17, 'reg', MID, max_w=132)
    if remain:
        tx(d, 30, y + 114, remain, 16, 'reg', GREEN if state == 'live' else MID, max_w=132)
    if progress > 0:
        rr(d, 30, y + 144, 132, 5, 2, (35, 42, 56))
        rr(d, 30, y + 144, max(6, int(132 * progress)), 5, 2, rgb(color))

def sec_title(d, y, s):
    tx(d, 18, y, s, 16, 'reg', DIM)

def next_card(d, y, start, pname, name, left, color):
    rr(d, 16, y, 160, 50, 14, CARD)
    tx(d, 28, y + 15, start, 18, 'med', TXT, max_w=48)
    tx(d, 80, y + 7, name, 20, 'med', TXT, max_w=56)
    tx(d, 80, y + 31, pname, 12, 'reg', DIM, max_w=64)
    d.ellipse([(168 - 8) * S, (y + 21) * S, 168 * S, (y + 29) * S], fill=rgb(color))

def entry(d, y, items):
    w = (160 - 8) // 2
    for i, (t, s) in enumerate(items):
        x = 16 + i * (w + 8)
        rr(d, x, y, w, 58, 14, HERO)
        tx(d, x + 12, y + 9, t, 17, 'reg', TXT, max_w=w - 24)
        tx(d, x + 12, y + 32, s, 14, 'reg', BLUE, max_w=w - 24)

def footer(d, s, on=False):
    w = tw(d, s, 15)
    tx(d, (192 - w) / 2, 462, s, 15, 'reg', BLUE if on else DIM)

def page_home_live():
    img, d = page()
    home_top(d, '11月27日', '周五 · 每周')
    hero(d, 62, 'live', '上课中', '第5节', '化学', '10:40-11:25', '还剩 26 分钟', 0.5, course_color('化学'))
    sec_title(d, 238, '接下来')
    next_card(d, 258, '13:30', '第6节', '生物', '', course_color('生物'))
    next_card(d, 310, '14:25', '第7节', '体育', '', course_color('体育'))
    sec_title(d, 366, '课程表')
    entry(d, 386, [('今日', '6 节 ›'), ('明日', '7 节 ›')])
    footer(d, '设 置 与 关 于')
    pill(img)
    return img

def page_home_next():
    img, d = page()
    home_top(d, '11月27日', '周五 · 每周')
    hero(d, 62, 'next', '下一节', '第5节', '化学', '10:40 开始', '还有 12 分钟', 0, course_color('化学'))
    sec_title(d, 238, '接下来')
    next_card(d, 258, '11:25', '第6节', '英语', '', course_color('英语'))
    next_card(d, 310, '13:30', '第7节', '生物', '', course_color('生物'))
    sec_title(d, 366, '课程表')
    entry(d, 386, [('今日', '6 节 ›'), ('明日', '7 节 ›')])
    footer(d, '设 置 与 关 于')
    pill(img)
    return img

def page_day():
    img, d = page()
    tx(d, 14, 14, '‹ 返回', 18, 'reg', MID)
    tx(d, 66, 10, '课程表', 26, 'bold', TXT)
    rr(d, 16, 48, 54, 32, 16, BLUE)
    tx(d, 30, 53, '今天', 18, 'med', TXT)
    rr(d, 78, 48, 54, 32, 16, (20, 25, 32))
    tx(d, 92, 53, '明天', 18, 'med', MID)
    tx(d, 16, 90, '11月27日 周五 · 第13周', 15, 'reg', DIM, max_w=160)

    rows = [
        ('07:00', '07:40', '语文', '早读 · 王老师', ''),
        ('07:50', '08:35', '数学', '李老师', ''),
        ('08:50', '09:35', '化学', '单周 · 王老师', ''),
        ('09:45', '10:30', '英语', '张老师', ''),
        ('10:40', '11:25', '化学', '上课中', 'hot'),
        ('13:30', '14:15', '生物', '赵老师', ''),
    ][:5]
    y = 112
    for start, end, name, sub, hot in rows:
        rr(d, 12, y, 168, 58, 14, (22, 32, 58) if hot else HERO)
        tx(d, 22, y + 10, start, 16, 'med', TXT)
        tx(d, 22, y + 32, end, 12, 'reg', DIM)
        rr(d, 64, y + 11, 3, 36, 1, rgb(course_color(name)))
        nsize = 24 if len(name) <= 3 else (18 if len(name) <= 4 else 15)
        tx(d, 74, y + 7, name, nsize, 'med', TXT, max_w=74)
        tx(d, 74, y + 34, sub, 12, 'reg', GREEN if hot else MID, max_w=74)
        y += 62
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
