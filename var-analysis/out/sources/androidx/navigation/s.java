package androidx.navigation;

import a3.a;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.RemoteViews;
import androidx.appcompat.widget.j1;
import com.azuma.syclass.MainActivity;
import com.azuma.syclass.widget.CourseLargeTransparentBlackWidgetProvider;
import com.azuma.syclass.widget.CourseLargeTransparentWhiteWidgetProvider;
import com.azuma.syclass.widget.CourseLargeWidgetProvider;
import com.azuma.syclass.widget.CourseMediumTransparentBlackWidgetProvider;
import com.azuma.syclass.widget.CourseMediumTransparentWhiteWidgetProvider;
import com.azuma.syclass.widget.CourseMediumWidgetProvider;
import com.azuma.syclass.widget.CourseSmallTransparentBlackWidgetProvider;
import com.azuma.syclass.widget.CourseSmallTransparentWhiteWidgetProvider;
import com.azuma.syclass.widget.CourseSmallWidgetProvider;
import com.azuma.syclass.widget.CourseWidgetRefreshReceiver;
import com.google.android.material.behavior.SwipeDismissBehavior;
import g0.a0;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import n2.f;
import o1.a;
import u2.c;
import x2.f;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class s implements a0, f.b, kotlinx.coroutines.scheduling.h {
    public static Method T0;
    public static boolean U0;
    public static Field V0;
    public static boolean W0;
    public static final int[] c = {R.attr.name, 2130903040, 2130903299, 2130903300, 2130903826};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f1197d = {2130903648};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f1199e = {2130903425};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f1201f = {R.attr.name};
    public static final int[] g = {R.attr.name};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f1204h = {2130903306};

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f1206i = {2130903102, 2130903109, 2130903110, 2130903253, 2130903254, 2130903255, 2130903256, 2130903257, 2130903258, 2130903296, 2130903316, 2130903317, 2130903342, 2130903429, 2130903436, 2130903442, 2130903443, 2130903446, 2130903457, 2130903475, 2130903585, 2130903652, 2130903700, 2130903707, 2130903708, 2130903786, 2130903789, 2130903880, 2130903890};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f1208j = {R.attr.layout_gravity};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f1210k = {R.attr.minWidth};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f1212l = {2130903102, 2130903109, 2130903215, 2130903429, 2130903789, 2130903890};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f1214m = {R.attr.layout, 2130903156, 2130903157, 2130903574, 2130903575, 2130903647, 2130903749, 2130903751};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f1216n = {R.attr.src, 2130903764, 2130903878, 2130903879};
    public static final int[] o = {R.attr.thumb, 2130903874, 2130903875, 2130903876};

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f1218p = {R.attr.textAppearance, R.attr.drawableTop, R.attr.drawableBottom, R.attr.drawableLeft, R.attr.drawableRight, R.attr.drawableStart, R.attr.drawableEnd};

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f1220q = {R.attr.textAppearance, 2130903096, 2130903097, 2130903098, 2130903099, 2130903100, 2130903325, 2130903326, 2130903327, 2130903328, 2130903330, 2130903331, 2130903332, 2130903333, 2130903387, 2130903409, 2130903418, 2130903497, 2130903567, 2130903830, 2130903858};

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f1221r = {R.attr.windowIsFloating, R.attr.windowAnimationStyle, 2130903041, 2130903042, 2130903043, 2130903044, 2130903045, 2130903046, 2130903047, 2130903048, 2130903049, 2130903050, 2130903051, 2130903052, 2130903053, 2130903055, 2130903056, 2130903057, 2130903058, 2130903059, 2130903060, 2130903061, 2130903062, 2130903063, 2130903064, 2130903065, 2130903066, 2130903067, 2130903068, 2130903069, 2130903070, 2130903071, 2130903072, 2130903073, 2130903077, 2130903078, 2130903079, 2130903080, 2130903081, 2130903095, 2130903132, 2130903149, 2130903150, 2130903151, 2130903152, 2130903153, 2130903158, 2130903159, 2130903171, 2130903180, 2130903223, 2130903224, 2130903225, 2130903226, 2130903227, 2130903228, 2130903229, 2130903236, 2130903237, 2130903243, 2130903268, 2130903313, 2130903314, 2130903315, 2130903318, 2130903320, 2130903336, 2130903337, 2130903339, 2130903340, 2130903341, 2130903442, 2130903455, 2130903570, 2130903571, 2130903572, 2130903573, 2130903576, 2130903577, 2130903578, 2130903579, 2130903580, 2130903581, 2130903582, 2130903583, 2130903584, 2130903674, 2130903675, 2130903676, 2130903699, 2130903701, 2130903711, 2130903713, 2130903714, 2130903715, 2130903731, 2130903732, 2130903733, 2130903734, 2130903761, 2130903762, 2130903796, 2130903841, 2130903843, 2130903844, 2130903845, 2130903847, 2130903848, 2130903849, 2130903850, 2130903853, 2130903854, 2130903892, 2130903893, 2130903894, 2130903895, 2130903924, 2130903933, 2130903934, 2130903935, 2130903936, 2130903937, 2130903938, 2130903939, 2130903940, 2130903941, 2130903942};

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f1223s = {2130903082};
    public static final int[] t = {R.attr.button, 2130903154, 2130903160, 2130903161};

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f1225u = {R.attr.gravity, R.attr.orientation, R.attr.baselineAligned, R.attr.baselineAlignedChildIndex, R.attr.weightSum, 2130903317, 2130903319, 2130903624, 2130903745};
    public static final int[] v = {R.attr.dropDownHorizontalOffset, R.attr.dropDownVerticalOffset};

    /* renamed from: w, reason: collision with root package name */
    public static final int[] f1228w = {R.attr.enabled, R.attr.id, R.attr.visible, R.attr.menuCategory, R.attr.orderInCategory, R.attr.checkableBehavior};

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f1230x = {R.attr.icon, R.attr.enabled, R.attr.id, R.attr.checked, R.attr.visible, R.attr.menuCategory, R.attr.orderInCategory, R.attr.title, R.attr.titleCondensed, R.attr.alphabeticShortcut, R.attr.numericShortcut, R.attr.checkable, R.attr.onClick, 2130903054, 2130903074, 2130903076, 2130903084, 2130903252, 2130903452, 2130903453, 2130903658, 2130903743, 2130903897};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f1232y = {R.attr.windowAnimationStyle, R.attr.itemTextAppearance, R.attr.horizontalDivider, R.attr.verticalDivider, R.attr.headerBackground, R.attr.itemBackground, R.attr.itemIconDisabledAlpha, 2130903705, 2130903784};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f1234z = {R.attr.popupBackground, R.attr.popupAnimationStyle, 2130903665};
    public static final int[] A = {2130903667, 2130903673};
    public static final int[] B = {R.attr.focusable, R.attr.maxWidth, R.attr.inputType, R.attr.imeOptions, 2130903208, 2130903244, 2130903307, 2130903424, 2130903454, 2130903499, 2130903709, 2130903710, 2130903729, 2130903730, 2130903785, 2130903793, 2130903926};
    public static final int[] C = {R.attr.entries, R.attr.popupBackground, R.attr.prompt, R.attr.dropDownWidth, 2130903700};
    public static final int[] D = {R.attr.textOn, R.attr.textOff, R.attr.thumb, 2130903748, 2130903763, 2130903794, 2130903795, 2130903797, 2130903868, 2130903869, 2130903870, 2130903901, 2130903908, 2130903909};
    public static final int[] E = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, 2130903409, 2130903418, 2130903830, 2130903858};
    public static final int[] F = {R.attr.gravity, R.attr.minHeight, 2130903155, 2130903216, 2130903217, 2130903253, 2130903254, 2130903255, 2130903256, 2130903257, 2130903258, 2130903585, 2130903586, 2130903617, 2130903625, 2130903649, 2130903650, 2130903700, 2130903786, 2130903787, 2130903788, 2130903880, 2130903882, 2130903883, 2130903884, 2130903885, 2130903886, 2130903887, 2130903888, 2130903889};
    public static final int[] G = {R.attr.theme, R.attr.focusable, 2130903669, 2130903672, 2130903860};
    public static final int[] H = {R.attr.background, 2130903111, 2130903112};
    public static final int[] I = {R.attr.id, R.attr.layout, R.attr.inflatedId};
    public static final Object[] J = new Object[0];
    public static final int[] K = {R.attr.dither, R.attr.visible, R.attr.variablePadding, R.attr.constantSize, R.attr.enterFadeDuration, R.attr.exitFadeDuration};
    public static final int[] L = {R.attr.id, R.attr.drawable};
    public static final int[] M = {R.attr.drawable, R.attr.toId, R.attr.fromId, R.attr.reversible};
    public static final /* synthetic */ s N = new s();
    public static final d.r O = new d.r("REMOVED_TASK");
    public static final d.r P = new d.r("CLOSED_EMPTY");
    public static final s Q = new s();
    public static final int[] R = new int[0];
    public static final Object[] S = new Object[0];
    public static final int[] T = {R.attr.name, R.attr.id, R.attr.tag};
    public static final int[] U = {R.attr.name, R.attr.tag};
    public static final String[] V = {"standard", "accelerate", "decelerate", "linear"};
    public static final int[] W = {2130903562, 2130903563};
    public static final int[] X = {2130903111, 2130903342, 2130903467, 2130903470, 2130903472, 2130903473, 2130903476, 2130903488, 2130903489, 2130903490, 2130903496, 2130903625};
    public static final int[] Y = {R.attr.elevation, 2130903111, 2130903122, 2130903123, 2130903124, 2130903125, 2130903126, 2130903128, 2130903129, 2130903130, 2130903423, 2130903737, 2130903740};
    public static final int[] Z = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.ellipsize, R.attr.maxWidth, R.attr.text, R.attr.checkable, 2130903174, 2130903175, 2130903178, 2130903179, 2130903181, 2130903182, 2130903183, 2130903185, 2130903186, 2130903187, 2130903188, 2130903189, 2130903190, 2130903191, 2130903196, 2130903197, 2130903198, 2130903200, 2130903208, 2130903209, 2130903210, 2130903211, 2130903212, 2130903213, 2130903214, 2130903353, 2130903435, 2130903447, 2130903451, 2130903722, 2130903737, 2130903740, 2130903746, 2130903855, 2130903859};

    /* renamed from: a0, reason: collision with root package name */
    public static final int[] f1192a0 = {2130903173, 2130903192, 2130903193, 2130903194, 2130903735, 2130903752, 2130903753};

    /* renamed from: b0, reason: collision with root package name */
    public static final int[] f1194b0 = {2130903204, 2130903207};

    /* renamed from: c0, reason: collision with root package name */
    public static final int[] f1196c0 = {2130903205, 2130903610, 2130903736};

    /* renamed from: d0, reason: collision with root package name */
    public static final int[] f1198d0 = {2130903120, 2130903121};

    /* renamed from: e0, reason: collision with root package name */
    public static final int[] f1200e0 = {2130903120};

    /* renamed from: f0, reason: collision with root package name */
    public static final int[] f1202f0 = {2130903484, 2130903568};

    /* renamed from: g0, reason: collision with root package name */
    public static final int[] f1203g0 = {R.attr.foreground, R.attr.foregroundGravity, 2130903420};

    /* renamed from: h0, reason: collision with root package name */
    public static final int[] f1205h0 = {R.attr.inputType};

    /* renamed from: i0, reason: collision with root package name */
    public static final int[] f1207i0 = {R.attr.background, R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, R.attr.checkable, 2130903111, 2130903112, 2130903275, 2130903342, 2130903446, 2130903448, 2130903449, 2130903450, 2130903452, 2130903453, 2130903722, 2130903737, 2130903740, 2130903782, 2130903783};

    /* renamed from: j0, reason: collision with root package name */
    public static final int[] f1209j0 = {2130903172, 2130903735, 2130903753};

    /* renamed from: k0, reason: collision with root package name */
    public static final int[] f1211k0 = {R.attr.windowFullscreen, 2130903301, 2130903302, 2130903303, 2130903304, 2130903655, 2130903712, 2130903943, 2130903944, 2130903945};

    /* renamed from: l0, reason: collision with root package name */
    public static final int[] f1213l0 = {R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, 2130903468, 2130903477, 2130903478, 2130903485, 2130903486, 2130903490};

    /* renamed from: m0, reason: collision with root package name */
    public static final int[] f1215m0 = {2130903160, 2130903921};
    public static final int[] n0 = {2130903160, 2130903921};

    /* renamed from: o0, reason: collision with root package name */
    public static final int[] f1217o0 = {2130903737, 2130903740};

    /* renamed from: p0, reason: collision with root package name */
    public static final int[] f1219p0 = {R.attr.letterSpacing, R.attr.lineHeight, 2130903567};
    public static final int[] q0 = {R.attr.textAppearance, R.attr.lineHeight, 2130903567};

    /* renamed from: r0, reason: collision with root package name */
    public static final int[] f1222r0 = {2130903651};
    public static final int[] s0 = {2130903610};

    /* renamed from: t0, reason: collision with root package name */
    public static final int[] f1224t0 = {2130903127};

    /* renamed from: u0, reason: collision with root package name */
    public static final int[] f1226u0 = {2130903270, 2130903271, 2130903272, 2130903273, 2130903274, 2130903276, 2130903277, 2130903278, 2130903279, 2130903280};

    /* renamed from: v0, reason: collision with root package name */
    public static final int[] f1227v0 = {R.attr.maxWidth, 2130903075, 2130903087, 2130903108, 2130903111, 2130903112, 2130903342, 2130903616};

    /* renamed from: w0, reason: collision with root package name */
    public static final int[] f1229w0 = {R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, 2130903409, 2130903418, 2130903830, 2130903858};

    /* renamed from: x0, reason: collision with root package name */
    public static final int[] f1231x0 = {2130903856};

    /* renamed from: y0, reason: collision with root package name */
    public static final int[] f1233y0 = {R.attr.enabled, R.attr.textColorHint, R.attr.hint, 2130903137, 2130903138, 2130903139, 2130903140, 2130903141, 2130903142, 2130903143, 2130903144, 2130903145, 2130903146, 2130903147, 2130903281, 2130903282, 2130903283, 2130903284, 2130903285, 2130903286, 2130903345, 2130903346, 2130903347, 2130903348, 2130903349, 2130903350, 2130903355, 2130903356, 2130903357, 2130903358, 2130903359, 2130903360, 2130903361, 2130903365, 2130903430, 2130903431, 2130903432, 2130903433, 2130903438, 2130903439, 2130903440, 2130903441, 2130903677, 2130903678, 2130903679, 2130903680, 2130903681, 2130903690, 2130903691, 2130903692, 2130903702, 2130903703, 2130903704, 2130903737, 2130903740, 2130903768, 2130903769, 2130903770, 2130903771, 2130903772, 2130903790, 2130903791, 2130903792};
    public static final int[] z0 = {R.attr.textAppearance, 2130903351, 2130903352};
    public static final boolean[] A0 = new boolean[3];
    public static final int[] B0 = {R.attr.id, 2130903312, 2130903354, 2130903362, 2130903498, 2130903694, 2130903695, 2130903696, 2130903697};
    public static final int[] C0 = {R.attr.name, R.attr.defaultValue, 2130903091, 2130903656};
    public static final int[] D0 = {R.attr.autoVerify, 2130903040, 2130903626, 2130903919};
    public static final int[] E0 = {2130903767};
    public static final int[] F0 = {R.attr.label, R.attr.id};
    public static final int[] G0 = {R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, 2130903086, 2130903117, 2130903118, 2130903119, 2130903170, 2130903248, 2130903249, 2130903324, 2130903389, 2130903390, 2130903391, 2130903392, 2130903393, 2130903394, 2130903395, 2130903396, 2130903397, 2130903398, 2130903399, 2130903400, 2130903401, 2130903403, 2130903404, 2130903405, 2130903406, 2130903407, 2130903508, 2130903509, 2130903510, 2130903511, 2130903512, 2130903513, 2130903514, 2130903515, 2130903516, 2130903517, 2130903518, 2130903519, 2130903520, 2130903521, 2130903522, 2130903523, 2130903524, 2130903525, 2130903526, 2130903527, 2130903528, 2130903529, 2130903530, 2130903531, 2130903532, 2130903533, 2130903534, 2130903535, 2130903536, 2130903537, 2130903538, 2130903539, 2130903540, 2130903541, 2130903542, 2130903543, 2130903544, 2130903545, 2130903546, 2130903547, 2130903548, 2130903549, 2130903551, 2130903552, 2130903553, 2130903554, 2130903555, 2130903556, 2130903557, 2130903558, 2130903641, 2130903642, 2130903682, 2130903689, 2130903911, 2130903913, 2130903925};
    public static final int[] H0 = {R.attr.orientation, R.attr.padding, R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom, R.attr.visibility, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.paddingStart, R.attr.paddingEnd, R.attr.elevation, 2130903117, 2130903118, 2130903119, 2130903170, 2130903245, 2130903248, 2130903249, 2130903389, 2130903390, 2130903391, 2130903392, 2130903393, 2130903394, 2130903395, 2130903396, 2130903397, 2130903398, 2130903399, 2130903400, 2130903401, 2130903403, 2130903404, 2130903405, 2130903406, 2130903407, 2130903500, 2130903508, 2130903509, 2130903510, 2130903511, 2130903512, 2130903513, 2130903514, 2130903515, 2130903516, 2130903517, 2130903518, 2130903519, 2130903520, 2130903521, 2130903522, 2130903523, 2130903524, 2130903525, 2130903526, 2130903527, 2130903528, 2130903529, 2130903530, 2130903531, 2130903532, 2130903533, 2130903534, 2130903535, 2130903536, 2130903537, 2130903538, 2130903539, 2130903540, 2130903541, 2130903542, 2130903543, 2130903544, 2130903545, 2130903546, 2130903547, 2130903548, 2130903549, 2130903551, 2130903552, 2130903553, 2130903554, 2130903555, 2130903556, 2130903557, 2130903558, 2130903561};
    public static final int[] I0 = {R.attr.orientation, R.attr.id, R.attr.visibility, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.maxWidth, R.attr.maxHeight, R.attr.minWidth, R.attr.minHeight, R.attr.pivotX, R.attr.pivotY, R.attr.alpha, R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.layout_marginStart, R.attr.layout_marginEnd, R.attr.translationZ, R.attr.elevation, 2130903086, 2130903117, 2130903118, 2130903119, 2130903170, 2130903248, 2130903249, 2130903311, 2130903324, 2130903389, 2130903390, 2130903391, 2130903392, 2130903393, 2130903394, 2130903395, 2130903396, 2130903397, 2130903398, 2130903399, 2130903400, 2130903401, 2130903403, 2130903404, 2130903405, 2130903406, 2130903407, 2130903508, 2130903509, 2130903510, 2130903511, 2130903512, 2130903513, 2130903514, 2130903515, 2130903516, 2130903517, 2130903518, 2130903519, 2130903520, 2130903521, 2130903522, 2130903523, 2130903524, 2130903525, 2130903526, 2130903527, 2130903528, 2130903529, 2130903530, 2130903531, 2130903532, 2130903533, 2130903534, 2130903535, 2130903536, 2130903537, 2130903538, 2130903539, 2130903540, 2130903541, 2130903542, 2130903543, 2130903544, 2130903545, 2130903546, 2130903547, 2130903548, 2130903549, 2130903551, 2130903552, 2130903553, 2130903554, 2130903555, 2130903556, 2130903557, 2130903558, 2130903641, 2130903642, 2130903682, 2130903689, 2130903911, 2130903913};
    public static final int[] J0 = {2130903094, 2130903290, 2130903291, 2130903292, 2130903293, 2130903294, 2130903295, 2130903297, 2130903298};
    public static final int[] K0 = {R.attr.orientation, R.attr.layout_width, R.attr.layout_height, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, R.attr.layout_marginStart, R.attr.layout_marginEnd, 2130903117, 2130903118, 2130903119, 2130903170, 2130903248, 2130903249, 2130903508, 2130903509, 2130903510, 2130903511, 2130903512, 2130903513, 2130903514, 2130903515, 2130903516, 2130903517, 2130903518, 2130903519, 2130903520, 2130903521, 2130903522, 2130903523, 2130903524, 2130903525, 2130903526, 2130903527, 2130903528, 2130903529, 2130903530, 2130903531, 2130903532, 2130903533, 2130903534, 2130903535, 2130903536, 2130903537, 2130903538, 2130903540, 2130903541, 2130903542, 2130903543, 2130903544, 2130903545, 2130903546, 2130903547, 2130903548, 2130903549, 2130903551, 2130903552, 2130903553, 2130903554, 2130903555, 2130903556, 2130903557, 2130903558, 2130903619, 2130903623, 2130903627, 2130903631};
    public static final int[] L0 = {2130903086, 2130903324, 2130903640, 2130903642, 2130903682, 2130903911};
    public static final int[] M0 = {R.attr.visibility, R.attr.alpha, 2130903539, 2130903641, 2130903925};
    public static final int[] N0 = {R.attr.id, 2130903250};
    public static final int[] O0 = {R.attr.transformPivotX, R.attr.transformPivotY, R.attr.translationX, R.attr.translationY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.rotationX, R.attr.rotationY, R.attr.translationZ, R.attr.elevation};
    public static final int[] P0 = {2130903250, 2130903717, 2130903718, 2130903719, 2130903720};
    public static final int[] Q0 = {R.attr.orientation, R.attr.clipToPadding, R.attr.descendantFocusability, 2130903382, 2130903383, 2130903384, 2130903385, 2130903386, 2130903502, 2130903721, 2130903759, 2130903765};
    public static final int[] R0 = {2130903493, 2130903779};
    public static final int[] S0 = {R.attr.layout_gravity, 2130903503, 2130903504, 2130903505, 2130903550, 2130903559, 2130903560};
    public static final int[] X0 = {R.attr.color, R.attr.alpha, 2130903083};
    public static final int[] Y0 = {2130903410, 2130903411, 2130903412, 2130903413, 2130903414, 2130903415, 2130903416};
    public static final int[] Z0 = {R.attr.font, R.attr.fontWeight, R.attr.fontStyle, R.attr.ttcIndex, R.attr.fontVariationSettings, 2130903408, 2130903417, 2130903418, 2130903419, 2130903918};

    /* renamed from: a1, reason: collision with root package name */
    public static final int[] f1193a1 = {R.attr.startColor, R.attr.endColor, R.attr.type, R.attr.centerX, R.attr.centerY, R.attr.gradientRadius, R.attr.tileMode, R.attr.centerColor, R.attr.startX, R.attr.startY, R.attr.endX, R.attr.endY};

    /* renamed from: b1, reason: collision with root package name */
    public static final int[] f1195b1 = {R.attr.color, R.attr.offset};

    public /* synthetic */ s() {
    }

    public static void A(View view, n2.f fVar) {
        f2.a aVar = fVar.c.f3103b;
        if (aVar != null && aVar.f2465a) {
            float f4 = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                f4 += g0.s.f((View) parent);
            }
            f.b bVar = fVar.c;
            if (bVar.f3112m != f4) {
                bVar.f3112m = f4;
                fVar.m();
            }
        }
    }

    public static final void C(Object obj) {
        if (obj instanceof c.a) {
            throw ((c.a) obj).c;
        }
    }

    public static final Object[] D(Collection collection) {
        c3.b.e(collection, "collection");
        int size = collection.size();
        Object[] objArr = J;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArr2 = new Object[size];
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            objArr2[i4] = it.next();
            if (i5 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i6 = ((i5 * 3) + 1) >>> 1;
                if (i6 <= i5) {
                    i6 = 2147483645;
                    if (i5 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i6);
                c3.b.d(objArr2, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                Object[] copyOf = Arrays.copyOf(objArr2, i5);
                c3.b.d(copyOf, "copyOf(result, size)");
                return copyOf;
            }
            i4 = i5;
        }
    }

    public static final Object[] E(Collection collection, Object[] objArr) {
        Object[] objArr2;
        c3.b.e(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i4 = 0;
        if (size == 0) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            if (objArr.length <= 0) {
                return objArr;
            }
            objArr[0] = null;
            return objArr;
        }
        if (size <= objArr.length) {
            objArr2 = objArr;
        } else {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
            if (newInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            objArr2 = (Object[]) newInstance;
        }
        while (true) {
            int i5 = i4 + 1;
            objArr2[i4] = it.next();
            if (i5 >= objArr2.length) {
                if (!it.hasNext()) {
                    return objArr2;
                }
                int i6 = ((i5 * 3) + 1) >>> 1;
                if (i6 <= i5) {
                    i6 = 2147483645;
                    if (i5 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArr2 = Arrays.copyOf(objArr2, i6);
                c3.b.d(objArr2, "copyOf(result, newSize)");
            } else if (!it.hasNext()) {
                if (objArr2 == objArr) {
                    objArr[i5] = null;
                    return objArr;
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i5);
                c3.b.d(copyOf, "copyOf(result, size)");
                return copyOf;
            }
            i4 = i5;
        }
    }

    public static void H(Context context) {
        int i4;
        int i5;
        int i6;
        int i7;
        c3.b.e(context, "context");
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        for (Class cls : v2.e.i(CourseSmallWidgetProvider.class, CourseMediumWidgetProvider.class, CourseLargeWidgetProvider.class, CourseSmallTransparentWhiteWidgetProvider.class, CourseMediumTransparentWhiteWidgetProvider.class, CourseLargeTransparentWhiteWidgetProvider.class, CourseSmallTransparentBlackWidgetProvider.class, CourseMediumTransparentBlackWidgetProvider.class, CourseLargeTransparentBlackWidgetProvider.class)) {
            int[] appWidgetIds = appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) cls));
            if (c3.b.a(cls, CourseSmallWidgetProvider.class)) {
                c3.b.d(appWidgetIds, "ids");
                K(context, appWidgetManager, appWidgetIds, 2131427462);
            } else if (c3.b.a(cls, CourseMediumWidgetProvider.class)) {
                c3.b.d(appWidgetIds, "ids");
                J(context, appWidgetManager, appWidgetIds, 2131427456);
            } else if (c3.b.a(cls, CourseLargeWidgetProvider.class)) {
                c3.b.d(appWidgetIds, "ids");
                I(context, appWidgetManager, appWidgetIds, 2131427453, 2131427459);
            } else {
                if (c3.b.a(cls, CourseSmallTransparentWhiteWidgetProvider.class)) {
                    c3.b.d(appWidgetIds, "ids");
                    i4 = 2131427464;
                } else {
                    if (c3.b.a(cls, CourseMediumTransparentWhiteWidgetProvider.class)) {
                        c3.b.d(appWidgetIds, "ids");
                        i5 = 2131427458;
                    } else {
                        if (c3.b.a(cls, CourseLargeTransparentWhiteWidgetProvider.class)) {
                            c3.b.d(appWidgetIds, "ids");
                            i6 = 2131427455;
                            i7 = 2131427461;
                        } else if (c3.b.a(cls, CourseSmallTransparentBlackWidgetProvider.class)) {
                            c3.b.d(appWidgetIds, "ids");
                            i4 = 2131427463;
                        } else if (c3.b.a(cls, CourseMediumTransparentBlackWidgetProvider.class)) {
                            c3.b.d(appWidgetIds, "ids");
                            i5 = 2131427457;
                        } else if (c3.b.a(cls, CourseLargeTransparentBlackWidgetProvider.class)) {
                            c3.b.d(appWidgetIds, "ids");
                            i6 = 2131427454;
                            i7 = 2131427460;
                        }
                        I(context, appWidgetManager, appWidgetIds, i6, i7);
                    }
                    J(context, appWidgetManager, appWidgetIds, i5);
                }
                K(context, appWidgetManager, appWidgetIds, i4);
            }
        }
        Context applicationContext = context.getApplicationContext();
        c3.b.d(applicationContext, "context.applicationContext");
        s(applicationContext);
    }

    public static void I(Context context, AppWidgetManager appWidgetManager, int[] iArr, int i4, int i5) {
        c3.b.e(context, "context");
        if (iArr.length == 0) {
            return;
        }
        o1.a.f3227a.getClass();
        a.C0058a a4 = o1.a.a(context);
        l1.e.f2921a.getClass();
        int c4 = l1.e.c(context);
        for (int i6 : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i4);
            j(context, remoteViews);
            remoteViews.setInt(2131231273, "setBackgroundColor", c4);
            remoteViews.setTextViewText(2131231283, "今日课程");
            remoteViews.setTextViewText(2131231281, a4.f3232e + " · " + a4.f3231d.size() + " 节");
            remoteViews.removeAllViews(2131231274);
            remoteViews.addView(2131231274, p(context, i5, "本节课", a4.f3230b));
            remoteViews.addView(2131231274, p(context, i5, "下节课", a4.c));
            appWidgetManager.updateAppWidget(i6, remoteViews);
        }
    }

    public static void J(Context context, AppWidgetManager appWidgetManager, int[] iArr, int i4) {
        CharSequence b4;
        c3.b.e(context, "context");
        if (iArr.length == 0) {
            return;
        }
        o1.a.f3227a.getClass();
        a.C0058a a4 = o1.a.a(context);
        l1.e.f2921a.getClass();
        int c4 = l1.e.c(context);
        for (int i5 : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i4);
            j(context, remoteViews);
            remoteViews.setInt(2131231273, "setBackgroundColor", c4);
            remoteViews.setTextViewText(2131231283, "今日 " + a4.f3231d.size() + " 节");
            remoteViews.setTextViewText(2131231281, a4.f3232e);
            e1.a aVar = a4.c;
            e1.a aVar2 = a4.f3230b;
            e1.a aVar3 = aVar2 == null ? aVar : aVar2;
            String str = aVar2 != null ? "本节课" : aVar != null ? "下节课" : "已无课";
            if (aVar3 == null) {
                remoteViews.setTextViewText(2131231276, str);
                b4 = "";
            } else {
                remoteViews.setTextViewText(2131231276, str + " · " + aVar3.c());
                o1.a.f3227a.getClass();
                b4 = o1.a.b(aVar3);
            }
            remoteViews.setTextViewText(2131231275, b4);
            appWidgetManager.updateAppWidget(i5, remoteViews);
        }
    }

    public static void K(Context context, AppWidgetManager appWidgetManager, int[] iArr, int i4) {
        String b4;
        c3.b.e(context, "context");
        if (iArr.length == 0) {
            return;
        }
        o1.a.f3227a.getClass();
        a.C0058a a4 = o1.a.a(context);
        l1.e.f2921a.getClass();
        int c4 = l1.e.c(context);
        for (int i5 : iArr) {
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i4);
            j(context, remoteViews);
            remoteViews.setInt(2131231273, "setBackgroundColor", c4);
            e1.a aVar = a4.f3230b;
            e1.a aVar2 = aVar == null ? a4.c : aVar;
            if (aVar2 == null) {
                remoteViews.setTextViewText(2131231283, "已无课");
                remoteViews.setTextViewText(2131231281, "今日课程已结束");
                b4 = a4.f3232e + " · " + a4.f3231d.size() + " 节";
            } else {
                remoteViews.setTextViewText(2131231283, aVar2.c());
                remoteViews.setTextViewText(2131231281, aVar != null ? "本节课" : "下节课");
                o1.a.f3227a.getClass();
                b4 = o1.a.b(aVar2);
            }
            remoteViews.setTextViewText(2131231282, b4);
            appWidgetManager.updateAppWidget(i5, remoteViews);
        }
    }

    public static final void f(Throwable th, Throwable th2) {
        c3.b.e(th, "<this>");
        c3.b.e(th2, "exception");
        if (th != th2) {
            a3.b.f40a.getClass();
            Method method = a.C0000a.f39a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x025f, code lost:
    
        if (r3.f3320d == r8) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f1, code lost:
    
        if (r4.f3320d == r13) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:253:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0561 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x069c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x06d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06f3 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void g(q.e r36, p.d r37, java.util.ArrayList r38, int r39) {
        /*
            Method dump skipped, instructions count: 1793
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.s.g(q.e, p.d, java.util.ArrayList, int):void");
    }

    public static int h(int i4, int i5, int[] iArr) {
        int i6 = i4 - 1;
        int i7 = 0;
        while (i7 <= i6) {
            int i8 = (i7 + i6) >>> 1;
            int i9 = iArr[i8];
            if (i9 < i5) {
                i7 = i8 + 1;
            } else {
                if (i9 <= i5) {
                    return i8;
                }
                i6 = i8 - 1;
            }
        }
        return i7 ^ (-1);
    }

    public static int i(long[] jArr, int i4, long j4) {
        int i5 = i4 - 1;
        int i6 = 0;
        while (i6 <= i5) {
            int i7 = (i6 + i5) >>> 1;
            long j5 = jArr[i7];
            if (j5 < j4) {
                i6 = i7 + 1;
            } else {
                if (j5 <= j4) {
                    return i7;
                }
                i5 = i7 - 1;
            }
        }
        return i6 ^ (-1);
    }

    public static void j(Context context, RemoteViews remoteViews) {
        remoteViews.setOnClickPendingIntent(2131231277, PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728));
    }

    public static void k(androidx.lifecycle.h hVar, StringBuilder sb) {
        String hexString;
        int lastIndexOf;
        if (hVar == null) {
            hexString = "null";
        } else {
            String simpleName = hVar.getClass().getSimpleName();
            if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = hVar.getClass().getName()).lastIndexOf(46)) > 0) {
                simpleName = simpleName.substring(lastIndexOf + 1);
            }
            sb.append(simpleName);
            sb.append('{');
            hexString = Integer.toHexString(System.identityHashCode(hVar));
        }
        sb.append(hexString);
    }

    public static void l(int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void m(q.e eVar, p.d dVar, q.d dVar2) {
        dVar2.f3350k = -1;
        dVar2.f3352l = -1;
        int i4 = eVar.P[0];
        int[] iArr = dVar2.P;
        if (i4 != 2 && iArr[0] == 4) {
            q.c cVar = dVar2.E;
            int i5 = cVar.g;
            int k4 = eVar.k();
            q.c cVar2 = dVar2.G;
            int i6 = k4 - cVar2.g;
            cVar.f3324i = dVar.l(cVar);
            cVar2.f3324i = dVar.l(cVar2);
            dVar.d(cVar.f3324i, i5);
            dVar.d(cVar2.f3324i, i6);
            dVar2.f3350k = 2;
            dVar2.V = i5;
            int i7 = i6 - i5;
            dVar2.R = i7;
            int i8 = dVar2.Y;
            if (i7 < i8) {
                dVar2.R = i8;
            }
        }
        if (eVar.P[1] == 2 || iArr[1] != 4) {
            return;
        }
        q.c cVar3 = dVar2.F;
        int i9 = cVar3.g;
        int i10 = eVar.i();
        q.c cVar4 = dVar2.H;
        int i11 = i10 - cVar4.g;
        cVar3.f3324i = dVar.l(cVar3);
        cVar4.f3324i = dVar.l(cVar4);
        dVar.d(cVar3.f3324i, i9);
        dVar.d(cVar4.f3324i, i11);
        if (dVar2.X > 0 || dVar2.f3338d0 == 8) {
            q.c cVar5 = dVar2.I;
            p.h l4 = dVar.l(cVar5);
            cVar5.f3324i = l4;
            dVar.d(l4, dVar2.X + i9);
        }
        dVar2.f3352l = 2;
        dVar2.W = i9;
        int i12 = i11 - i9;
        dVar2.S = i12;
        int i13 = dVar2.Z;
        if (i12 < i13) {
            dVar2.S = i13;
        }
    }

    public static int n(Context context, String str) {
        int i4;
        Object systemService;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        int i5 = Build.VERSION.SDK_INT;
        String permissionToOp = i5 >= 23 ? AppOpsManager.permissionToOp(str) : null;
        if (permissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            if (i5 >= 23) {
                systemService = context.getSystemService((Class<Object>) AppOpsManager.class);
                i4 = ((AppOpsManager) systemService).noteProxyOpNoThrow(permissionToOp, packageName);
            } else {
                i4 = 1;
            }
            if (i4 != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static int o(int i4, int i5, int i6) {
        return i4 < i5 ? i5 : i4 > i6 ? i6 : i4;
    }

    public static RemoteViews p(Context context, int i4, String str, e1.a aVar) {
        String b4;
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i4);
        remoteViews.setTextViewText(2131231278, str);
        if (aVar == null) {
            remoteViews.setTextViewText(2131231280, "已无课");
            b4 = "";
        } else {
            remoteViews.setTextViewText(2131231280, aVar.c());
            o1.a.f3227a.getClass();
            b4 = o1.a.b(aVar);
        }
        remoteViews.setTextViewText(2131231279, b4);
        return remoteViews;
    }

    public static s q(int i4) {
        return i4 != 0 ? i4 != 1 ? new n2.h() : new n2.d() : new n2.h();
    }

    public static final boolean r(int i4, int i5) {
        return (i4 & i5) == i5;
    }

    public static void s(Context context) {
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("alarm");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.AlarmManager");
        }
        AlarmManager alarmManager = (AlarmManager) systemService;
        Intent action = new Intent(applicationContext, (Class<?>) CourseWidgetRefreshReceiver.class).setAction("com.azuma.syclass.action.WIDGET_TIME_TICK");
        c3.b.d(action, "Intent(app, CourseWidget…a).setAction(ACTION_TICK)");
        PendingIntent broadcast = PendingIntent.getBroadcast(applicationContext, 92001, action, (Build.VERSION.SDK_INT >= 23 ? 67108864 : 0) | 134217728);
        c3.b.d(broadcast, "getBroadcast(app, REQUEST_CODE, intent, flags)");
        alarmManager.setInexactRepeating(3, 60000 + SystemClock.elapsedRealtime(), 900000L, broadcast);
    }

    public static View t(View view, int i4) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View findViewById = viewGroup.getChildAt(i5).findViewById(i4);
            if (findViewById != null) {
                return findViewById;
            }
        }
        return null;
    }

    public static int u(View view, int i4) {
        return k2.b.b(view.getContext(), i4, view.getClass().getCanonicalName());
    }

    public static int w(int i4, int i5, float f4) {
        return z.a.a(z.a.c(i5, Math.round(Color.alpha(i5) * f4)), i4);
    }

    public static void x(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof j1) {
                editorInfo.hintText = ((j1) parent).a();
                return;
            }
        }
    }

    public static void y(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long j4 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Animator animator = (Animator) arrayList.get(i4);
            j4 = Math.max(j4, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 0);
        ofInt.setDuration(j4);
        arrayList.add(0, ofInt);
        animatorSet.playTogether(arrayList);
    }

    public void B(View view, int i4) {
        if (!W0) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                V0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            W0 = true;
        }
        Field field = V0;
        if (field != null) {
            try {
                V0.setInt(view, i4 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public void F(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            F((View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    public void G(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            G((View) parent, matrix);
            matrix.postTranslate(r0.getScrollX(), r0.getScrollY());
        }
        matrix.postTranslate(-view.getLeft(), -view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        Matrix matrix3 = new Matrix();
        if (matrix2.invert(matrix3)) {
            matrix.postConcat(matrix3);
        }
    }

    @Override // kotlinx.coroutines.scheduling.h
    public int b() {
        return 0;
    }

    @Override // g0.a0
    public void c(View view) {
    }

    @Override // g0.a0
    public void d() {
    }

    @Override // kotlinx.coroutines.scheduling.h
    public void e() {
    }

    public void v(float f4, float f5, n2.l lVar) {
        throw null;
    }

    public void z(View view, int i4, int i5, int i6, int i7) {
        if (!U0) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", cls, cls, cls, cls);
                T0 = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException e4) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e4);
            }
            U0 = true;
        }
        Method method = T0;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e5) {
                throw new RuntimeException(e5.getCause());
            }
        }
    }

    public /* synthetic */ s(SwipeDismissBehavior swipeDismissBehavior) {
        swipeDismissBehavior.getClass();
        swipeDismissBehavior.f1760e = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        swipeDismissBehavior.f1761f = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        swipeDismissBehavior.c = 0;
    }
}
