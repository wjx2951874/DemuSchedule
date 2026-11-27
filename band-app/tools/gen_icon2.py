#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""新图标生成器：满幅蓝色渐变 + 白色日历，三种画法
用法：
  python3 gen_icon2.py               # 只渲染三个候选到 /tmp/icon2_*.png
  python3 gen_icon2.py --apply 1     # 应用到 手环 logo.png + 手机 mipmap
"""
import sys
from PIL import Image, ImageDraw, ImageFont, ImageFilter

SIZE, SS = 192, 4
W = SIZE * SS
BLUE, BLUE2 = (59, 130, 246), (23, 74, 200)
BRAND = (37, 99, 235)
LINE = (96, 145, 240)
FONT_B = "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc"


def bg_layer():
    grad = Image.new('RGB', (1, W))
    for y in range(W):
        t = y / (W - 1)
        grad.putpixel((0, y), tuple(int(a + (b - a) * t) for a, b in zip(BLUE, BLUE2)))
    img = grad.resize((W, W))
    glow = Image.new('L', (W, W), 0)
    ImageDraw.Draw(glow).ellipse([-W * 0.25, -W * 0.45, W * 1.25, W * 0.45], fill=70)
    return Image.composite(Image.new('RGB', (W, W), (120, 175, 255)), img,
                           glow.filter(ImageFilter.GaussianBlur(W // 12)))


def body(d, scale=1.0, cy=0.50):
    """白色日历底板，返回 (x0, y0, x1, y1, head_h)"""
    cx = W // 2
    cw, ch = int(W * 0.54 * scale), int(W * 0.50 * scale)
    x0, y0 = cx - cw // 2, int(W * cy) - ch // 2
    x1, y1 = x0 + cw, y0 + ch
    r = int(cw * 0.14)
    d.rounded_rectangle([x0, y0, x1, y1], radius=r, fill=(255, 255, 255))
    head = int(ch * 0.30)
    d.rounded_rectangle([x0, y0, x1, y0 + head + r], radius=r, fill=BRAND)
    d.rectangle([x0, y0 + head - r, x1, y0 + head], fill=BRAND)
    pw, ph = int(cw * 0.085), int(ch * 0.18)
    for px in (x0 + int(cw * 0.20), x1 - int(cw * 0.20) - pw):
        ty = y0 - int(ch * 0.06)
        d.rounded_rectangle([px, ty, px + pw, ty + ph], radius=pw // 2, fill=(255, 255, 255))
    # 顶部日期点（白）
    dot = int(cw * 0.055)
    for i in range(3):
        dx = x0 + int(cw * 0.20) + i * int(cw * 0.24)
        dy = y0 + int(head * 0.45)
        d.rounded_rectangle([dx, dy, dx + dot, dy + dot], radius=dot // 2, fill=(255, 255, 255))
    return x0, y0, x1, y1, head


def v1_outline():
    """极简描边：白细框 + 内三条课"""
    img = bg_layer()
    d = ImageDraw.Draw(img)
    cx, cy = W // 2, int(W * 0.50)
    cw, ch = int(W * 0.56), int(W * 0.52)
    x0, y0 = cx - cw // 2, cy - ch // 2
    lw = max(2, int(W * 0.022))
    r = int(cw * 0.14)
    d.rounded_rectangle([x0, y0, x0 + cw, y0 + ch], radius=r, fill=None,
                        outline=(255, 255, 255), width=lw)
    hy = y0 + int(ch * 0.28)
    d.rounded_rectangle([x0, hy, x0 + cw, hy + lw], radius=lw // 2, fill=(255, 255, 255))
    pw, ph = int(cw * 0.06), int(ch * 0.16)
    for px in (x0 + int(cw * 0.28), x0 + int(cw * 0.66)):
        d.rounded_rectangle([px, y0 - ph // 2, px + pw, y0 + ph // 2], radius=pw // 2, fill=(255, 255, 255))
    lx0, lx1 = x0 + int(cw * 0.15), x0 + int(cw * 0.85)
    ly = hy + int(ch * 0.22)
    lh = max(2, int(ch * 0.075))
    for i in range(3):
        rx1 = lx1 if i < 2 else lx0 + int((lx1 - lx0) * 0.55)
        d.rounded_rectangle([lx0, ly, rx1, ly + lh], radius=lh // 2, fill=(255, 255, 255))
        ly += lh + int(ch * 0.14)
    return img


def v2_number():
    """日期数字：白卡，中间一个粗蓝色数字 27"""
    img = bg_layer()
    d = ImageDraw.Draw(img)
    x0, y0, x1, y1, head = body(d, 1.0, 0.50)
    f = ImageFont.truetype(FONT_B, int(W * 0.26))
    t = '27'
    bb = d.textbbox((0, 0), t, font=f)
    cx = (x0 + x1) // 2
    area_top = y0 + head
    ty = area_top + ((y1 - area_top) - (bb[3] - bb[1]) * 1.25) // 2
    d.text((cx - (bb[2] - bb[0]) / 2 - bb[0], ty), t, font=f, fill=BRAND)
    return img


def v3_grid():
    """课表格子：白卡内 2x2 四格"""
    img = bg_layer()
    d = ImageDraw.Draw(img)
    x0, y0, x1, y1, head = body(d, 1.0, 0.50)
    px = int((x1 - x0) * 0.10)
    gap = int((x1 - x0) * 0.06)
    top = y0 + head + int((y1 - y0 - head) * 0.12)
    wcell = (x1 - x0 - 2 * px - gap) // 2
    hcell = (y1 - top - px - gap) // 2
    r = int(wcell * 0.20)
    for i in range(2):
        for j in range(2):
            cx0 = x0 + px + i * (wcell + gap)
            cy0 = top + j * (hcell + gap)
            d.rounded_rectangle([cx0, cy0, cx0 + wcell, cy0 + hcell], radius=r, fill=LINE)
    return img


def to_circle(img, ratio=1.0):
    """圆形 + 四周留边：圆直径占画布 ratio，其余透明。
    其他快应用图标就是这个观感（小圆 + 黑边），铺满会显得比旁边应用大一号。"""
    img = img.convert('RGBA')
    d = int(img.size[0] * ratio)
    small = img.resize((d, d), Image.LANCZOS)
    mask = Image.new('L', (d, d), 0)
    ImageDraw.Draw(mask).ellipse([0, 0, d - 1, d - 1], fill=255)
    out = Image.new('RGBA', img.size, (0, 0, 0, 0))
    out.paste(small, ((img.size[0] - d) // 2, (img.size[1] - d) // 2), mask)
    return out


VAR = {'1': v1_outline, '2': v2_number, '3': v3_grid}
PHONE_DIRS = [('mdpi', 48), ('hdpi', 72), ('xhdpi', 96), ('xxhdpi', 144), ('xxxhdpi', 192)]


def main():
    arg = sys.argv[1:]
    keys = [arg[1]] if len(arg) >= 2 and arg[0] == '--apply' else sorted(VAR)
    for k in keys:
        img = VAR[k]().resize((SIZE, SIZE), Image.LANCZOS).convert('RGBA')
        if len(arg) >= 2 and arg[0] == '--apply':
            root = '../'
            # 手环图标：96×96 画布（手环9 逻辑宽度 96dp，DPR2，系统图标基准 48dp@2x=96px），
            # 圆形满幅、四角透明 —— 与 Vela Box 等系统/社区应用的实际打包一致（实测 96/128/144 满幅圆）
            BAND = 96
            to_circle(VAR[k]().resize((BAND, BAND), Image.LANCZOS), ratio=1.0).save('src/common/logo.png')
            # 手机端：方形 + 圆形两套 mipmap
            for dpi, px in PHONE_DIRS:
                big = VAR[k]().resize((px * 4, px * 4), Image.LANCZOS).convert('RGBA')
                sq = big.resize((px, px), Image.LANCZOS)
                sq.save(f'{root}phone-app/app/src/main/res/mipmap-{dpi}/ic_launcher.png')
                mask = Image.new('L', (px * 4, px * 4), 0)
                ImageDraw.Draw(mask).ellipse([0, 0, px * 4 - 1, px * 4 - 1], fill=255)
                rd = big.resize((px, px), Image.LANCZOS).convert('RGBA')
                rd.putalpha(mask.resize((px, px), Image.LANCZOS))
                rd.save(f'{root}phone-app/app/src/main/res/mipmap-{dpi}/ic_launcher_round.png')
            print('applied', k)
        else:
            img.save(f'/tmp/icon2_{k}.png')
            print('rendered', k)


if __name__ == '__main__':
    main()
