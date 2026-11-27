#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""生成满幅（无透明边）的手环图标 logo.png —— 手环会把图标裁成圆形，满幅才不会露黑边"""
from PIL import Image, ImageDraw, ImageFilter

SIZE = 192
SS = 4                      # 超采样倍数
W = SIZE * SS

def lerp(a, b, t):
    return tuple(int(a[i] + (b[i] - a[i]) * t) for i in range(3))

img = Image.new('RGB', (W, W), (0, 0, 0))

# 1) 满幅竖向渐变底
top, bot = (59, 130, 246), (23, 74, 200)
grad = Image.new('RGB', (1, W))
for y in range(W):
    grad.putpixel((0, y), lerp(top, bot, y / (W - 1)))
img = grad.resize((W, W))
d = ImageDraw.Draw(img)

# 2) 中上部柔光
glow = Image.new('L', (W, W), 0)
ImageDraw.Draw(glow).ellipse([-W * 0.25, -W * 0.45, W * 1.25, W * 0.45], fill=70)
img = Image.composite(Image.new('RGB', (W, W), (120, 175, 255)), img, glow.filter(ImageFilter.GaussianBlur(W // 12)))
d = ImageDraw.Draw(img)

# 3) 日历图形（画布内 100x92，圆角白卡 + 两枚装订点 + 3 行课）
cx, cy = W // 2, int(W * 0.52)
cw, ch = int(W * 0.52), int(W * 0.48)
x0, y0 = cx - cw // 2, cy - ch // 2
x1, y1 = x0 + cw, y0 + ch
r = int(cw * 0.16)
d.rounded_rectangle([x0, y0, x1, y1], radius=r, fill=(255, 255, 255))

# 头部（品牌蓝）
head_h = int(ch * 0.30)
d.rounded_rectangle([x0, y0, x1, y0 + head_h + r], radius=r, fill=(37, 99, 235))
d.rectangle([x0, y0 + head_h - r, x1, y0 + head_h], fill=(37, 99, 235))

# 装订点
pin_w, pin_h = int(cw * 0.095), int(ch * 0.19)
for px in (x0 + int(cw * 0.24), x0 + int(cw * 0.66)):
    top_y = y0 - int(ch * 0.07)
    d.rounded_rectangle([px, top_y, px + pin_w, top_y + pin_h], radius=pin_w // 2, fill=(255, 255, 255))

# 三条课（末条短一截，像排课）
line_x0 = x0 + int(cw * 0.14)
line_x1 = x1 - int(cw * 0.14)
lh = int(ch * 0.11)
gap = int(ch * 0.13)
ly = y0 + head_h + int(ch * 0.07)
for i in range(3):
    lx1 = line_x1 if i < 2 else line_x0 + int((line_x1 - line_x0) * 0.62)
    d.rounded_rectangle([line_x0, ly, lx1, ly + lh], radius=lh // 2, fill=(96, 145, 240))
    ly += lh + gap

img = img.resize((SIZE, SIZE), Image.LANCZOS)
img.convert('RGBA').save('src/common/logo.png')
print('logo.png', img.size)

# 4) 圆形裁切示意（手环实际显示效果）
mask = Image.new('L', (SIZE * 4,) * 2, 0)
ImageDraw.Draw(mask).ellipse([0, 0, SIZE * 4 - 1, SIZE * 4 - 1], fill=255)
circ = img.resize((SIZE * 4,) * 2, Image.LANCZOS).convert('RGBA')
circ.putalpha(mask)
circ.save('tools/logo_preview.png')
print('preview ok')
