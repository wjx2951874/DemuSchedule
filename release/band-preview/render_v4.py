#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""手环端 UI v4 模拟预览（192x490 物理 / 2x = 384x980 画布，胶囊裁切）
对齐微风天气形态（2026-10-24）：
- header: 今日|本周 小文字胶囊 + 日期小字
- 今日页: 可滑动时间流列表，当前课行高亮（不钉顶，自动滚动定位）
- 底部: 极小圆钮(24px)进设置与关于
- 设置页: 返回 + 分组 + 关于卡片(小标签) 
"""
from PIL import Image, ImageDraw, ImageFont
import re

W, H = 384, 980          # 2x 画布（物理 192x490）
BG = (11, 13, 18)        # #0b0d12
BLUE = (76, 141, 255)    # #4C8DFF
GREEN = (61, 220, 132)   # #3DDC84
CARD = (20, 25, 33)      # #141920
DIM = (138, 147, 163)    # #8a93a3
TXT = (235, 238, 245)

F = {
    'bold':  "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc",
    'med':   "/usr/share/fonts/opentype/noto/NotoSansCJK-Medium.ttc",
    'reg':   "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc",
}
def font(face, size):
    return ImageFont.truetype(F[face], size)

PALETTE = ['#5B8DEF','#F2994A','#27AE60','#9B51E0','#EB5757','#2D9CDB','#F2C94C','#00B8D9','#FF8FB1','#6FCF97']
def course_color(name):
    h = 0
    for ch in name:
        h = h * 31 + ord(ch)
    return PALETTE[(h % len(PALETTE) + len(PALETTE)) % len(PALETTE)]

def hex_rgb(s):
    s = s.lstrip('#')
    return tuple(int(s[i:i+2], 16) for i in (0, 2, 4))

def pill(img):
    mask = Image.new('L', (W, H), 0)
    d = ImageDraw.Draw(mask)
    d.rounded_rectangle([0, 0, W - 1, H - 1], radius=60, fill=255)
    img.putalpha(mask)

def rounded(draw, box, r, fill):
    draw.rounded_rectangle(box, radius=r, fill=fill)

def page_canvas():
    img = Image.new('RGBA', (W, H), BG)
    return img, ImageDraw.Draw(img)

def header(draw, active='today', date='10-24 周六'):
    """顶部：今日|本周 小文字胶囊 + 日期小字"""
    items = [('今日', 0), ('本周', 1)]
    active_idx = 0 if active == 'today' else 1
    total = 46 * 2 + 16  # 两个胶囊 + 间距（2x 逻辑翻倍）
    x0 = (W - total) // 2
    for i, (label, _) in enumerate(items):
        w = 92
        x = x0 + i * (w + 16)
        if i == active_idx:
            draw.rounded_rectangle([x, 24, x + w, 84], radius=30, fill=(24, 32, 52))
            col = BLUE
            f = font('bold', 28)
        else:
            col = DIM
            f = font('reg', 28)
        draw.text((x + w // 2, 54), label, font=f, fill=col, anchor='mm')
    draw.text((W // 2, 100), date, font=font('reg', 22), fill=(92, 100, 114), anchor='mm')

def mini_dock(draw, active=False):
    """底部极小圆钮：24px 直径（2x=48），三点"""
    y = H - 88
    cx = W // 2
    btn_c = (30, 38, 54) if not active else (44, 72, 120)
    draw.ellipse([cx - 24, y, cx + 24, y + 48], fill=btn_c)
    dot_c = (200, 208, 220) if active else (138, 147, 163)
    for dx in (-12, 0, 12):
        draw.ellipse([cx + dx - 4, y + 22 - 4, cx + dx + 4, y + 22 + 4], fill=dot_c)

def flow_row(draw, y, dot, name, time, hot=False, teacher='', week=''):
    h = 54 if hot else 48
    if hot:
        rounded(draw, [28, y, W - 28, y + h], 20, (22, 32, 58))
    if dot:
        draw.ellipse([48, y + h // 2 - 10, 68, y + h // 2 + 10], fill=hex_rgb(dot) if dot != 'dim' else (58, 67, 84))
    x = 84
    draw.text((x, y + h // 2), name, font=font('med', 25), fill=TXT, anchor='lm')
    if teacher:
        draw.text((x, y + h // 2 + 22), teacher, font=font('reg', 18), fill=(92, 100, 114), anchor='lm')
    if week:
        draw.text((W - 190, y + h // 2), week, font=font('reg', 18), fill=(242, 201, 76), anchor='lm')
    draw.text((W - 46, y + h // 2), time, font=font('reg', 20), fill=DIM, anchor='rm')
    if hot:
        tw = 72
        rounded(draw, [W - 140, y + h - 34, W - 40, y + h - 10], 12, (18, 52, 42))
        draw.text((W - 90, y + h - 22), '上课中', font=font('med', 18), fill=GREEN, anchor='mm')

# ---------- 页 1：今日（时间流，当前课高亮不钉顶） ----------
img, d = page_canvas()
header(d, 'today', '10-24 周六')
d.text((44, 132), '第 9 周 · 单周', font=font('reg', 20), fill=BLUE)
d.text((W - 44, 132), '提醒：开', font=font('reg', 20), fill=GREEN, anchor='ra')
rows = [
    ('#F2994A', '语文', '07:00-07:40', '', '', False),
    ('#5B8DEF', '数学', '07:50-08:35', '', '', False),
    ('#27AE60', '化学', '08:50-09:35', '王老师', '单', True),   # 当前课
    ('#9B51E0', '英语', '09:45-10:30', '', '', False),
    ('#EB5757', '物理', '10:40-11:25', '', '', False),
    ('#2D9CDB', '生物', '13:40-14:25', '', '', False),
]
y = 176
for dot, name, tm, teacher, week, hot in rows:
    flow_row(d, y, dot, name, tm, hot, teacher, week)
    y += 76 if not hot else 82
mini_dock(d, False)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page1-today.png')

# ---------- 页 2：本周（星期胶囊 + 列表） ----------
img, d = page_canvas()
header(d, 'week', '第 9 周 · 单周')
days = ['一','二','三','四','五','六','日']
cw = (W - 48) // 7
for i, day in enumerate(days):
    x = 24 + i * cw
    active = (day == '三')
    if active:
        rounded(d, [x + 4, 128, x + cw - 4, 180], 26, BLUE)
        col = (255, 255, 255)
    else:
        rounded(d, [x + 4, 128, x + cw - 4, 180], 26, (30, 36, 52))
        col = DIM
    d.text((x + cw // 2, 154), day, font=font('bold', 24), fill=col, anchor='mm')
rows2 = [
    ('#5B8DEF', '数学', '07:50-08:35', '', '', False),
    ('#27AE60', '化学', '08:50-09:35', '王老师', '单', False),
    ('#9B51E0', '英语', '09:45-10:30', '', '', False),
    ('#EB5757', '物理', '10:40-11:25', '', '', False),
]
y = 208
for dot, name, tm, teacher, week, hot in rows2:
    flow_row(d, y, dot, name, tm, False, teacher, week)
    y += 72
mini_dock(d, False)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page2-week.png')

# ---------- 页 3：设置与关于 ----------
img, d = page_canvas()
d.text((40, 30), '‹ 返回', font=font('reg', 22), fill=DIM)
d.text((W // 2, 30), '设置与关于', font=font('bold', 26), fill=TXT, anchor='mm')
# 提醒组
d.text((44, 84), '提醒', font=font('reg', 20), fill=(92, 100, 114))
rounded(d, [28, 112, W - 28, 232], 16, CARD)
d.text((52, 126), '课前提醒', font=font('med', 24), fill=TXT)
d.text((W - 52, 126), '开', font=font('reg', 22), fill=GREEN, anchor='ra')
d.line([36, 172, W - 36, 172], fill=(28, 33, 43), width=3)
d.text((52, 180), '提前提醒', font=font('med', 24), fill=TXT)
d.text((W - 52, 180), '5分', font=font('reg', 22), fill=DIM, anchor='ra')
# 课表组
d.text((44, 250), '课表', font=font('reg', 20), fill=(92, 100, 114))
rounded(d, [28, 278, W - 28, 474], 16, CARD)
d.text((52, 292), '周型', font=font('med', 24), fill=TXT)
d.text((W - 52, 292), '自动', font=font('reg', 22), fill=BLUE, anchor='ra')
d.line([36, 340, W - 36, 340], fill=(28, 33, 43), width=3)
d.text((52, 348), '同步到手机', font=font('med', 24), fill=TXT)
d.text((W - 52, 348), '上传', font=font('reg', 22), fill=BLUE, anchor='ra')
d.line([36, 396, W - 36, 396], fill=(28, 33, 43), width=3)
d.text((52, 404), '编辑课程', font=font('med', 24), fill=TXT)
d.text((W - 52, 404), '进入', font=font('reg', 22), fill=DIM, anchor='ra')
# 关于卡片
d.text((44, 494), '关于', font=font('reg', 20), fill=(92, 100, 114))
rounded(d, [28, 522, W - 28, 668], 16, CARD)
d.text((W // 2, 546), 'Demu课程表', font=font('bold', 26), fill=TXT, anchor='mm')
tw = 250
rounded(d, [W // 2 - tw // 2, 584, W // 2 + tw // 2, 616], 12, (26, 40, 54))
d.text((W // 2, 600), 'v1.0.0 · com.schedule.demu', font=font('reg', 17), fill=(66, 130, 181), anchor='mm')
d.text((W // 2, 634), '自研开源课程表 · 离线提醒', font=font('reg', 17), fill=(190, 198, 210), anchor='mm')
mini_dock(d, True)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page3-settings.png')

# ---------- 页 4：编辑浮层（时间入口 + 系统滚轮 picker） ----------
img, d = page_canvas()
d.text((40, 30), '‹ 返回', font=font('reg', 22), fill=DIM)
d.text((W // 2, 30), '编辑课程', font=font('bold', 26), fill=TXT, anchor='mm')
# 星期胶囊
days = ['一','二','三','四','五','六','日']
cw = (W - 48) // 7
for i, day in enumerate(days):
    x = 24 + i * cw
    active = (day == '三')
    if active:
        rounded(d, [x + 4, 76, x + cw - 4, 126], 25, BLUE)
        col = (255, 255, 255)
    else:
        rounded(d, [x + 4, 76, x + cw - 4, 126], 25, (30, 36, 52))
        col = DIM
    d.text((x + cw // 2, 101), day, font=font('bold', 22), fill=col, anchor='mm')
# 时段列表
rows3 = [
    ('第 1 节', '数学', '07:50-08:35'),
    ('第 2 节', '化学', '08:50-09:35'),
    ('第 3 节', '英语', '09:45-10:30'),
]
y = 148
for pname, cname, tm in rows3:
    d.text((44, y), pname, font=font('reg', 20), fill=DIM)
    d.text((150, y), cname, font=font('med', 24), fill=TXT)
    d.text((W - 44, y), tm, font=font('reg', 20), fill=DIM, anchor='ra')
    d.text((W - 90, y), '›', font=font('reg', 22), fill=(92, 100, 114), anchor='ra')
    y += 64
# 编辑浮层：课程名视图 + 时间入口
d.rectangle([0, 0, W, H], fill=(0, 0, 0, 140))
d.rectangle([0, 280, W, H], fill=(11, 13, 18))
d.text((W // 2, 300), '第 2 节 · 周三', font=font('med', 22), fill=BLUE, anchor='mm')
d.text((W // 2, 336), '化学', font=font('bold', 34), fill=TXT, anchor='mm')
# 时间入口行
rounded(d, [36, 372, W - 36, 430], 16, CARD)
d.text((56, 401), '时间', font=font('reg', 20), fill=DIM, anchor='lm')
d.text((W - 100, 401), '08:50-09:35', font=font('med', 24), fill=TXT, anchor='rm')
d.text((W - 64, 401), '›', font=font('reg', 24), fill=(92, 100, 114), anchor='rm')
# 快速选择 chips
d.text((44, 452), '快速选择', font=font('reg', 20), fill=DIM)
chips = ['化学', '数学', '英语', '物理']
cx = 44
for c in chips:
    tw = 20 + len(c) * 26
    rounded(d, [cx, 484, cx + tw, 532], 18, (20, 25, 33))
    d.text((cx + tw // 2, 508), c, font=font('med', 22), fill=TXT, anchor='mm')
    cx += tw + 16
# 按钮行
rounded(d, [36, 556, 170, 610], 16, (20, 25, 33))
d.text((103, 583), '打字输入', font=font('reg', 22), fill=DIM, anchor='mm')
rounded(d, [186, 556, 320, 610], 16, (20, 25, 33))
d.text((253, 583), '清除', font=font('reg', 22), fill=DIM, anchor='mm')
rounded(d, [336, 556, W - 36, 610], 16, (36, 64, 107))
d.text((W - 36 - 14, 583), '完成', font=font('bold', 22), fill=TXT, anchor='rm')
mini_dock(d, False)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page4-edit.png')

# ---------- 拼图 ----------
pages = [
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page1-today.png'),
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page2-week.png'),
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page3-settings.png'),
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-v4-page4-edit.png'),
]
gap = 32
out = Image.new('RGBA', (W * 4 + gap * 3, H), (8, 10, 14))
for i, p in enumerate(pages):
    out.alpha_composite(p, (i * (W + gap), 0))
out.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-preview-v4.png')
print('v4 预览已生成')
