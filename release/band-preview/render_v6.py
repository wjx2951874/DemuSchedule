#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""v6 列表式布局预览：三套配色（首页）+ 详情页，192x490 @2x"""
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
    d.rounded_rectangle([x * S, y * S, (x + w) * S, (y + h) * S], radius=r * S, fill=fill,
                        outline=outline, width=ow)

def tx(d, x, y, s, size, face, color):
    d.text((x * S, y * S), s, font=font(face, size), fill=color)

def tw(d, s, size, face):
    return d.textlength(s, font=font(face, size)) / S


def draw_home(p, hero=True):
    img = Image.new('RGBA', (W, H), p['bg'])
    d = ImageDraw.Draw(img)
    TXT, MID, DIM, ACC, GREEN = p['txt'], p['mid'], p['dim'], p['time'], (61, 220, 132)

    # 顶部：周几 + 周次 / 设置
    tx(d, 16, 12, '周五', 18, 'bold', TXT)
    tx(d, 16 + tw(d, '周五', 18, 'bold') + 6, 20, '第13周', 10, 'reg', MID)
    lw = tw(d, '设置', 11, 'reg')
    tx(d, 176 - lw, 18, '设置', 11, 'reg', DIM)

    rows = [
        ('10:40', '11:25', '化学', '还剩 26 分钟', True),
        ('13:30', '14:15', '生物', '第6节', False),
        ('14:25', '15:10', '体育', '第7节', False),
        ('16:00', '16:45', '英语', '第8节', False),
        ('18:50', '21:00', '晚自习', '第9节', False),
    ]
    if hero:
        # 正在上的课：大卡片
        rr(d, 16, 40, 160, 112, 16, p['hero'])
        tagw0 = tw(d, '上课中', 11, 'med') + 14
        rr(d, 28, 52, tagw0, 18, 9, p['tagbg'])
        tx(d, 35, 54, '上课中', 11, 'med', GREEN)
        tx(d, 28 + tagw0 + 6, 53, '第5节', 11, 'reg', MID)
        tx(d, 28, 76, '化学', 28, 'bold', TXT)
        tx(d, 28, 110, '10:40-11:25', 12, 'reg', MID)
        tx(d, 28, 128, '还剩 26 分钟', 12, 'reg', GREEN)
        rr(d, 28, 148, 136, 4, 2, p['track'])
        rr(d, 28, 148, 68, 4, 2, rgb(course_color('化学')))
        label_y = 164
        rows_start = 180
        rows = rows[1:]
    else:
        rows = rows[1:]
        label_y = 44
        rows_start = 60

    tx(d, 16, label_y, '接下来', 10, 'reg', DIM)
    y = rows_start
    for start, end, name, meta, live in rows:
        fill = p['live'] if live else p['row']
        if p.get('plain'):
            if live:
                rr(d, 16, y, 160, 44, 0, p['live'])
            d.line([16 * S, (y + 44) * S, 176 * S, (y + 44) * S], fill=p['line'], width=1)
        else:
            rr(d, 16, y, 160, 44, 12, fill, p.get('border'), 1)
        tx(d, 26, y + 9, start, 11, 'reg', GREEN if live else p['time'])
        tx(d, 26, y + 26, end, 8, 'reg', DIM)
        rr(d, 64, y + 12, 3, 20, 2, rgb(course_color(name)))
        tx(d, 75, y + 7, name, 16, 'med', TXT)
        tx(d, 75, y + 27, meta, 9, 'reg', GREEN if live else MID)
        if live:
            tagw = tw(d, '下一节', 9, 'med') + 8
            rr(d, 176 - 10 - tagw, y + 14, tagw, 16, 8, p['tagbg'])
            tx(d, 176 - 10 - tagw + 4, y + 16, '下一节', 9, 'med', GREEN)
        y += 48

    # 课程表按钮
    rr(d, 16, 430, 160, 34, 17, p['btn'], p.get('border'), 1)
    btw = tw(d, '课程表', 13, 'med')
    tx(d, 96 - btw / 2 - 4, 439, '课程表', 13, 'med', p['btntext'])
    tx(d, 96 - btw / 2 + btw + 3, 438, '›', 12, 'reg', MID)
    pill(img)
    return img


def draw_day(p):
    img = Image.new('RGBA', (W, H), p['bg'])
    d = ImageDraw.Draw(img)
    TXT, MID, DIM, ACC, GREEN = p['txt'], p['mid'], p['dim'], p['time'], (61, 220, 132)

    # 顶部 ‹ 周五 ›
    tx(d, 16, 12, '‹', 17, 'reg', MID)
    tx(d, 164, 12, '›', 17, 'reg', MID)
    tx(d, 96 - tw(d, '周五', 17, 'bold') / 2, 12, '周五', 17, 'bold', TXT)
    tx(d, 96 - tw(d, '11.27 · 今天 · 第13周', 9, 'reg') / 2, 38, '11.27 · 今天 · 第13周', 9, 'reg', DIM)

    rows = [
        ('07:00', '07:40', '语文', '早读 · 王老师', False),
        ('07:50', '08:35', '数学', '李老师', False),
        ('08:50', '09:35', '化学', '单周 · 王老师', False),
        ('09:45', '10:30', '英语', '张老师', False),
        ('10:40', '11:25', '化学', '上课中', True),
        ('13:30', '14:15', '生物', '赵老师', False),
        ('14:25', '15:10', '体育', '孙老师', False),
        ('15:20', '16:05', '物理', '周老师', False),
        ('18:50', '21:00', '晚自习', '', False),
    ]
    y = 54
    for start, end, name, meta, live in rows:
        fill = p['live'] if live else p['row']
        rr(d, 16, y, 160, 36, 10, fill, p.get('border'), 1)
        tx(d, 26, y + 6, start, 10, 'reg', GREEN if live else p['time'])
        tx(d, 26, y + 20, end, 7, 'reg', DIM)
        rr(d, 62, y + 10, 2, 16, 1, rgb(course_color(name)))
        tx(d, 71, y + 5, name, 14, 'med', TXT)
        tx(d, 71, y + 22, meta, 8, 'reg', GREEN if live else MID)
        y += 39
    pill(img)
    return img


def main():
    base = dict(txt=(255, 255, 255), mid=(150, 150, 156), dim=(105, 105, 111),
                time=(200, 200, 206), green=(61, 220, 132), tagbg=(26, 46, 36))
    variants = [
        ('A 中性灰', dict(base, bg=(10, 10, 12), row=(27, 27, 30), live=(27, 31, 28),
                       btn=(32, 32, 36), btntext=(242, 242, 245), hero=(28, 28, 32), track=(42, 42, 46), day=True)),
        ('B 纯黑细边', dict(base, bg=(0, 0, 0), row=(12, 12, 13), live=(13, 16, 14),
                        btn=(0, 0, 0), btntext=(235, 235, 240), border=(56, 56, 60), hero=(12, 12, 14), track=(40, 40, 44), day=False)),
        ('C 深蓝黑', dict(base, bg=(12, 14, 18), row=(22, 26, 33), live=(23, 28, 26),
                      btn=(30, 37, 49), btntext=(226, 232, 244), hero=(28, 33, 42), track=(40, 46, 56), day=False)),
        ('D 无卡片·分隔线', dict(base, bg=(0, 0, 0), row=(0, 0, 0), live=(16, 20, 17),
                          btn=(0, 0, 0), btntext=(235, 235, 240), border=(40, 40, 44), hero=(14, 14, 16), track=(40, 40, 44),
                          line=(34, 34, 37), plain=True, day=False)),
    ]
    panels = [
        ('上课中（A 中性灰）', draw_home(variants[0][1], True)),
        ('还没到课（A）', draw_home(variants[0][1], False)),
        ('上课中（B 纯黑细边）', draw_home(variants[1][1], True)),
        ('详情页（A）', draw_day(variants[0][1])),
    ]

    gap, lab = 20, 54
    out = Image.new('RGB', (len(panels) * W + (len(panels) - 1) * gap, H + lab), (0, 0, 0))
    dd = ImageDraw.Draw(out)
    f = ImageFont.truetype(F['med'], 24)
    for i, (label, im) in enumerate(panels):
        x = i * (W + gap)
        out.paste(im, (x, 0), im)
        dd.text((x + 26, H + 12), label, font=f, fill=(150, 150, 158))
    path = 'release/band-preview/band-v6.png'
    out.save(path)
    print('saved', path, out.size)


if __name__ == '__main__':
    main()
