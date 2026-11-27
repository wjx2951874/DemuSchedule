#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""三种配色的首页对比图（192x490 @2x）"""
import glob
from PIL import Image, ImageDraw, ImageFont

S = 2
W, H = 192 * S, 490 * S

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

def rr(d, x, y, w, h, r, fill, outline=None, ow=1):
    d.rounded_rectangle([x * S, y * S, (x + w) * S, (y + h) * S], radius=r * S,
                        fill=fill, outline=outline, width=ow)

def tx(d, x, y, s, size, face, color, max_w=None):
    f = font(face, size)
    d.text((x * S, y * S), s, font=f, fill=color)

def tw(d, s, size, face):
    return d.textlength(s, font=font(face, size)) / S


def draw_home(p):
    BG, HERO, CARD = p['bg'], p['hero'], p['card']
    TXT, MID, DIM = p['txt'], p['mid'], p['dim']
    ACC, GREEN = p['acc'], p['green']
    BORDER = p.get('border')

    img = Image.new('RGBA', (W, H), BG)
    d = ImageDraw.Draw(img)

    # 顶部
    tx(d, 16, 10, '11月27日', 21, 'bold', TXT)
    tx(d, 16, 36, '周五 · 每周', 13, 'reg', DIM)
    lw = tw(d, '本周', 13, 'reg')
    tx(d, 176 - lw, 13, '本周', 13, 'reg', ACC)

    # 主卡
    rr(d, 16, 52, 160, 124, 18, HERO, BORDER, 1)
    tagbg = p['taglive']
    tw1 = tw(d, '上课中', 12, 'med') + 14
    rr(d, 28, 62, tw1, 17, 8, tagbg)
    tx(d, 35, 63, '上课中', 12, 'med', GREEN)
    tx(d, 28 + tw1 + 5, 62, '第5节', 12, 'reg', DIM)
    tx(d, 28, 82, '化学', 28, 'bold', TXT)
    tx(d, 28, 116, '10:40-11:25', 13, 'reg', MID)
    tx(d, 28, 134, '还剩 26 分钟', 12, 'reg', GREEN)
    rr(d, 28, 156, 136, 4, 2, p['track'])
    rr(d, 28, 156, 68, 4, 2, rgb(course_color('化学')))

    # 接下来
    tx(d, 16, 186, '接下来', 12, 'reg', DIM)
    for y, start, name, per, cn in [(202, '13:30', '生物', '第6节', '生物'), (247, '14:25', '体育', '第7节', '体育')]:
        rr(d, 16, y, 160, 42, 12, CARD, BORDER, 1)
        tx(d, 28, y + 11, start, 15, 'med', TXT)
        tx(d, 76, y + 4, name, 17, 'med', TXT)
        tx(d, 76, y + 25, per, 10, 'reg', DIM)
        c = course_color(cn)
        d.ellipse([(168 - 6) * S, (y + 18) * S, 168 * S, (y + 24) * S], fill=rgb(c))

    # 入口
    tx(d, 16, 296, '课程表', 12, 'reg', DIM)
    for x, (t, sub) in [(16, ('今日', '6 节 ›')), (98, ('明日', '7 节 ›'))]:
        rr(d, x, 312, 78, 40, 12, HERO, BORDER, 1)
        tx(d, x + 12, 318, t, 14, 'reg', TXT)
        tx(d, x + 12, 336, sub, 11, 'reg', ACC)

    tx(d, 16, 462, '设置 与 关于', 12, 'reg', DIM)
    pill(img)
    return img


def main():
    variants = [
        ('A 中性灰（去蓝）', dict(bg=(9, 9, 10), hero=(30, 30, 33), card=(23, 23, 25),
                              txt=(255, 255, 255), mid=(150, 150, 155), dim=(98, 98, 103),
                              acc=(235, 235, 240), green=(61, 220, 132), taglive=(34, 56, 44),
                              track=(56, 56, 59))),
        ('B 灰阶亮卡', dict(bg=(0, 0, 0), hero=(52, 52, 55), card=(36, 36, 39),
                          txt=(255, 255, 255), mid=(176, 176, 182), dim=(116, 116, 121),
                          acc=(255, 255, 255), green=(61, 220, 132), taglive=(38, 62, 48),
                          track=(76, 76, 79))),
        ('C 纯黑描边卡', dict(bg=(0, 0, 0), hero=(16, 16, 18), card=(16, 16, 18),
                            txt=(255, 255, 255), mid=(148, 148, 153), dim=(96, 96, 101),
                            acc=(226, 226, 232), green=(61, 220, 132), taglive=(26, 46, 36),
                            track=(44, 44, 47), border=(58, 58, 62))),
    ]
    imgs = [(label, draw_home(p)) for label, p in variants]
    gap, lab = 24, 56
    out = Image.new('RGB', (len(imgs) * W + (len(imgs) - 1) * gap, H + lab), (0, 0, 0))
    dd = ImageDraw.Draw(out)
    for i, (label, im) in enumerate(imgs):
        x = i * (W + gap)
        out.paste(im, (x, 0), im)
        f = ImageFont.truetype(F['med'], 26)
        dd.text((x + 30, H + 14), label, font=f, fill=(160, 160, 168))
    path = 'release/band-preview/band-palette.png'
    out.save(path)
    print('saved', path, out.size)


if __name__ == '__main__':
    main()
