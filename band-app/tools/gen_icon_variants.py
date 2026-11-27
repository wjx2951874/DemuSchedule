#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""三版图标（都满幅无透明角，适配手环圆形裁切）"""
from PIL import Image, ImageDraw, ImageFilter, ImageFont

SIZE, SS = 192, 4
W = SIZE * SS
FONT_B = "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc"

def base():
    grad = Image.new('RGB', (1, W))
    for y in range(W):
        t = y / (W - 1)
        grad.putpixel((0, y), tuple(int(a + (b - a) * t) for a, b in zip((59, 130, 246), (23, 74, 200))))
    img = grad.resize((W, W))
    glow = Image.new('L', (W, W), 0)
    ImageDraw.Draw(glow).ellipse([-W * 0.25, -W * 0.45, W * 1.25, W * 0.45], fill=70)
    img = Image.composite(Image.new('RGB', (W, W), (120, 175, 255)), img, glow.filter(ImageFilter.GaussianBlur(W // 12)))
    return img

def calendar(img, cy_ratio=0.50, scale=1.0):
    d = ImageDraw.Draw(img)
    cx, cy = W // 2, int(W * cy_ratio)
    cw, ch = int(W * 0.52 * scale), int(W * 0.48 * scale)
    x0, y0 = cx - cw // 2, cy - ch // 2
    x1, y1 = x0 + cw, y0 + ch
    r = int(cw * 0.16)
    d.rounded_rectangle([x0, y0, x1, y1], radius=r, fill=(255, 255, 255))
    head_h = int(ch * 0.30)
    d.rounded_rectangle([x0, y0, x1, y0 + head_h + r], radius=r, fill=(37, 99, 235))
    d.rectangle([x0, y0 + head_h - r, x1, y0 + head_h], fill=(37, 99, 235))
    pin_w, pin_h = int(cw * 0.095), int(ch * 0.19)
    for px in (x0 + int(cw * 0.24), x0 + int(cw * 0.66)):
        ty = y0 - int(ch * 0.07)
        d.rounded_rectangle([px, ty, px + pin_w, ty + pin_h], radius=pin_w // 2, fill=(255, 255, 255))
    lx0, lx1 = x0 + int(cw * 0.14), x1 - int(cw * 0.14)
    lh, gap = int(ch * 0.11), int(ch * 0.13)
    ly = y0 + head_h + int(ch * 0.07)
    for i in range(3):
        rx1 = lx1 if i < 2 else lx0 + int((lx1 - lx0) * 0.62)
        d.rounded_rectangle([lx0, ly, rx1, ly + lh], radius=lh // 2, fill=(96, 145, 240))
        ly += lh + gap
    return img

def variant_a():
    return calendar(base(), 0.52, 1.0)

def variant_b():
    img = calendar(base(), 0.45, 0.86)
    d = ImageDraw.Draw(img)
    f = ImageFont.truetype(FONT_B, int(W * 0.135))
    t = 'Demu'
    tw = d.textlength(t, font=f)
    d.text(((W - tw) / 2, W * 0.80), t, font=f, fill=(255, 255, 255))
    return img

def variant_c():
    img = base()
    d = ImageDraw.Draw(img)
    f = ImageFont.truetype(FONT_B, int(W * 0.52))
    t = '课'
    bb = d.textbbox((0, 0), t, font=f)
    d.text(((W - (bb[2] - bb[0])) / 2 - bb[0], (W - (bb[3] - bb[1])) / 2 - bb[1] - W * 0.02), t, font=f, fill=(255, 255, 255))
    return img

VAR = {'a': variant_a, 'b': variant_b, 'c': variant_c}

if __name__ == '__main__':
    import sys
    for k, fn in VAR.items():
        img = fn().resize((SIZE, SIZE), Image.LANCZOS)
        img.save(f'/tmp/icon_{k}.png')
    print('variants ok')
