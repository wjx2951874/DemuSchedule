#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""手环端 UI v3 模拟预览渲染（192x490 物理 / 2x = 384x980 画布，胶囊裁切）
反映 2026-10-24 双向同步改动：
- 今日/本周顶部不再显示"手机已连接/未连接"
- 设置页课表组新增"同步到手机"行
"""
from PIL import Image, ImageDraw, ImageFont
import math

W, H = 384, 980          # 2x 画布（物理 192x490）
BG = (11, 13, 18)        # #0b0d12 深底
BLUE = (76, 141, 255)    # #4C8DFF 品牌蓝
GREEN = (61, 220, 132)   # #3DDC84 进行中绿
CARD = (24, 28, 38)      # 卡片底
DIM = (140, 148, 164)    # 次级文字
TXT = (235, 238, 245)    # 主文字

F = {
    'bold':  "/usr/share/fonts/opentype/noto/NotoSansCJK-Bold.ttc",
    'med':   "/usr/share/fonts/opentype/noto/NotoSansCJK-Medium.ttc",
    'reg':   "/usr/share/fonts/opentype/noto/NotoSansCJK-Regular.ttc",
}
def font(face, size):
    return ImageFont.truetype(F[face], size)

# 课程色板（与双端同一算法）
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
    """胶囊圆角遮罩（2x，圆角约 60px 对应物理 30px）"""
    mask = Image.new('L', (W, H), 0)
    d = ImageDraw.Draw(mask)
    d.rounded_rectangle([0, 0, W - 1, H - 1], radius=60, fill=255)
    img.putalpha(mask)

def rounded(draw, box, r, fill):
    draw.rounded_rectangle(box, radius=r, fill=fill)

def page_canvas():
    img = Image.new('RGBA', (W, H), BG)
    return img, ImageDraw.Draw(img)

def top(draw, title, sub):
    draw.text((36, 40), title, font=font('bold', 44), fill=TXT)
    draw.text((W - 36, 48), sub, font=font('reg', 26), fill=DIM, anchor='ra')

def tabbar(draw, items, active_idx, settings_active=False):
    """底部导航：今日/本周 胶囊 Tab + 右侧圆形设置按钮（圆弧屏形态）
    items=['今日','本周']，settings_active=当前在设置页时圆钮点亮"""
    y = H - 122
    # 两个胶囊 Tab 均分（左侧区域）
    left_w = W - 24 - 46 - 18 - 24   # 总宽 - 左pad - 圆钮 - 间距 - 右pad
    cw = left_w // 2
    for i, it in enumerate(items):
        cx = 24 + i * cw
        active = (i == active_idx)
        if active:
            draw.rounded_rectangle([cx + 4, y, cx + cw - 4, y + 88], radius=44, fill=BLUE)
            col = (255, 255, 255)
        else:
            col = DIM
        draw.text((cx + cw // 2, y + 44), it, font=font('bold', 28), fill=col, anchor='mm')
    # 圆形设置按钮
    bx = W - 24 - 92
    btn_c = (30, 36, 52) if not settings_active else BLUE
    draw.ellipse([bx, y - 2, bx + 92, y + 90], fill=btn_c)
    dot_col = (255, 255, 255) if settings_active else (138, 147, 163)
    for k, dx in enumerate((-22, 0, 22)):
        draw.ellipse([bx + 46 + dx - 7, y + 44 - 7, bx + 46 + dx + 7, y + 44 + 7], fill=dot_col)

def row(draw, y, dot, name, time, current=False):
    # 列表行：色点 + 课程名 + 时间
    if dot:
        draw.ellipse([36, y + 18, 58, y + 40], fill=hex_rgb(dot))
    draw.text((76, y + 10), name, font=font('med', 30), fill=TXT)
    draw.text((W - 36, y + 10), time, font=font('reg', 26), fill=DIM, anchor='ra')
    if current:
        # 上课中胶囊
        box = [W - 250, y + 52, W - 36, y + 82]
        draw.rounded_rectangle(box, radius=15, fill=(23, 48, 40))
        draw.text((W - 36 - 14, y + 67), '上课中', font=font('med', 22), fill=GREEN, anchor='rm')

# ---------- 页 1：今日 ----------
img, d = page_canvas()
top(d, '课程表', '10-24 周六')
# 当前课大卡片
card = [24, 96, W - 24, 310]
rounded(d, card, 40, CARD)
# 色点
d.ellipse([54, 128, 84, 158], fill=hex_rgb(course_color('化学')))
d.text((104, 112), '化学', font=font('bold', 44), fill=TXT)
d.text((W - 48, 126), '还剩 22 分钟', font=font('med', 26), fill=GREEN, anchor='ra')
# 进度条
bx = [54, 268, W - 54, 288]
rounded(d, bx, 10, (40, 46, 60))
pw = int((W - 108) * 0.55)
rounded(d, [54, 268, 54 + pw, 288], 10, GREEN)
d.text((54, 300), '第 2 节 · 08:50–09:35 · 进度 55%', font=font('reg', 24), fill=DIM)
# 列表
rows = [
    ('早读', '语文', '07:00–07:40'),
    ('第 1 节', '数学', '07:50–08:35'),
    ('第 2 节', '化学', '08:50–09:35'),
    ('第 3 节', '英语', '09:45–10:30'),
    ('第 4 节', '物理', '10:40–11:25'),
]
y = 372
for i, (pname, cname, tm) in enumerate(rows):
    row(d, y, course_color(cname), cname, tm, current=(i == 2))
    y += 92
tabbar(d, ['今日','本周'], 0)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-page1-today.png')

# ---------- 页 2：本周 ----------
img, d = page_canvas()
top(d, '本周课程', '第 9 周·单周')
# 星期胶囊
days = ['一','二','三','四','五','六','日']
cw = (W - 48) // 7
for i, day in enumerate(days):
    x = 24 + i * cw
    active = (day == '六')
    if active:
        rounded(d, [x + 4, 92, x + cw - 4, 148], 28, BLUE)
        col = (255, 255, 255)
    else:
        rounded(d, [x + 4, 92, x + cw - 4, 148], 28, (30, 36, 52))
        col = DIM
    d.text((x + cw // 2, 120), day, font=font('bold', 26), fill=col, anchor='mm')
rows = [
    ('第 1 节', '语文', '07:50–08:35'),
    ('第 2 节', '数学', '08:50–09:35'),
    ('第 3 节', '英语', '09:45–10:30'),
    ('第 4 节', '物理', '10:40–11:25'),
]
y = 186
for pname, cname, tm in rows:
    row(d, y, course_color(cname), cname, tm)
    y += 92
tabbar(d, ['今日','本周'], 1)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-page2-week.png')

# ---------- 页 3：设置（含"同步到手机"） ----------
img, d = page_canvas()
top(d, '设置', '')
# 提醒组
d.text((36, 100), '提醒', font=font('reg', 26), fill=DIM)
card = [24, 132, W - 24, 262]
rounded(d, card, 30, CARD)
def setrow(y, label, value, last=False):
    d.text((44, y), label, font=font('med', 28), fill=TXT)
    d.text((W - 44, y), value, font=font('reg', 26), fill=(150, 160, 178), anchor='ra')
    if not last:
        d.line([36, y + 64, W - 36, y + 64], fill=(32, 38, 52), width=3)
setrow(158, '课前提醒', '开')
setrow(222, '提前提醒', '5 分钟')
# 课表组
d.text((36, 290), '课表', font=font('reg', 26), fill=DIM)
card2 = [24, 322, W - 24, 556]
rounded(d, card2, 30, CARD)
setrow(348, '周型', '自动')
setrow(412, '同步到手机', '上传')
setrow(476, '编辑课程', '进入', last=True)
# 关于组
d.text((36, 584), '关于', font=font('reg', 26), fill=DIM)
card3 = [24, 616, W - 24, 750]
rounded(d, card3, 30, CARD)
setrow(642, '版本', 'v1.0.0')
setrow(706, '应用', 'Demu·com.schedule.demu', last=True)
tabbar(d, ['今日','本周'], 0, settings_active=True)
pill(img)
img.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-page3-settings.png')

# ---------- 拼图：三页并排 ----------
pages = [
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-page1-today.png'),
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-page2-week.png'),
    Image.open('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-page3-settings.png'),
]
gap = 44
out = Image.new('RGBA', (W * 3 + gap * 2, H), (8, 10, 14))
for i, p in enumerate(pages):
    out.alpha_composite(p, (i * (W + gap), 0))
out.save('/home/user/Doubao/chats/38447649732000770/band9-schedule/release/band-preview/band-preview-v3.png')
print('v3 预览已生成')
