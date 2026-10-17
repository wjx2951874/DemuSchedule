package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.s;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.util.ArrayList;
import java.util.HashMap;
import org.yaml.snakeyaml.emitter.Emitter;
import q.e;
import q.f;
import r.b;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static final /* synthetic */ int t = 0;
    public final SparseArray<View> c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<androidx.constraintlayout.widget.a> f648d;

    /* renamed from: e, reason: collision with root package name */
    public final e f649e;

    /* renamed from: f, reason: collision with root package name */
    public int f650f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f651h;

    /* renamed from: i, reason: collision with root package name */
    public int f652i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f653j;

    /* renamed from: k, reason: collision with root package name */
    public int f654k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.constraintlayout.widget.b f655l;

    /* renamed from: m, reason: collision with root package name */
    public s.b f656m;

    /* renamed from: n, reason: collision with root package name */
    public int f657n;
    public HashMap<String, Integer> o;

    /* renamed from: p, reason: collision with root package name */
    public final SparseArray<q.d> f658p;

    /* renamed from: q, reason: collision with root package name */
    public final b f659q;

    /* renamed from: r, reason: collision with root package name */
    public int f660r;

    /* renamed from: s, reason: collision with root package name */
    public int f661s;

    public static class a extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public final int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public String U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;

        /* renamed from: a, reason: collision with root package name */
        public int f662a;

        /* renamed from: a0, reason: collision with root package name */
        public boolean f663a0;

        /* renamed from: b, reason: collision with root package name */
        public int f664b;

        /* renamed from: b0, reason: collision with root package name */
        public int f665b0;
        public float c;

        /* renamed from: c0, reason: collision with root package name */
        public int f666c0;

        /* renamed from: d, reason: collision with root package name */
        public int f667d;

        /* renamed from: d0, reason: collision with root package name */
        public int f668d0;

        /* renamed from: e, reason: collision with root package name */
        public int f669e;

        /* renamed from: e0, reason: collision with root package name */
        public int f670e0;

        /* renamed from: f, reason: collision with root package name */
        public int f671f;

        /* renamed from: f0, reason: collision with root package name */
        public int f672f0;
        public int g;

        /* renamed from: g0, reason: collision with root package name */
        public int f673g0;

        /* renamed from: h, reason: collision with root package name */
        public int f674h;

        /* renamed from: h0, reason: collision with root package name */
        public float f675h0;

        /* renamed from: i, reason: collision with root package name */
        public int f676i;

        /* renamed from: i0, reason: collision with root package name */
        public int f677i0;

        /* renamed from: j, reason: collision with root package name */
        public int f678j;

        /* renamed from: j0, reason: collision with root package name */
        public int f679j0;

        /* renamed from: k, reason: collision with root package name */
        public int f680k;

        /* renamed from: k0, reason: collision with root package name */
        public float f681k0;

        /* renamed from: l, reason: collision with root package name */
        public int f682l;

        /* renamed from: l0, reason: collision with root package name */
        public q.d f683l0;

        /* renamed from: m, reason: collision with root package name */
        public int f684m;

        /* renamed from: n, reason: collision with root package name */
        public int f685n;
        public float o;

        /* renamed from: p, reason: collision with root package name */
        public int f686p;

        /* renamed from: q, reason: collision with root package name */
        public int f687q;

        /* renamed from: r, reason: collision with root package name */
        public int f688r;

        /* renamed from: s, reason: collision with root package name */
        public int f689s;
        public final int t;

        /* renamed from: u, reason: collision with root package name */
        public int f690u;
        public final int v;

        /* renamed from: w, reason: collision with root package name */
        public int f691w;

        /* renamed from: x, reason: collision with root package name */
        public int f692x;

        /* renamed from: y, reason: collision with root package name */
        public int f693y;

        /* renamed from: z, reason: collision with root package name */
        public float f694z;

        /* renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        public static class C0005a {

            /* renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f695a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f695a = sparseIntArray;
                sparseIntArray.append(64, 8);
                sparseIntArray.append(65, 9);
                sparseIntArray.append(67, 10);
                sparseIntArray.append(68, 11);
                sparseIntArray.append(74, 12);
                sparseIntArray.append(73, 13);
                sparseIntArray.append(46, 14);
                sparseIntArray.append(45, 15);
                sparseIntArray.append(43, 16);
                sparseIntArray.append(47, 2);
                sparseIntArray.append(49, 3);
                sparseIntArray.append(48, 4);
                sparseIntArray.append(82, 49);
                sparseIntArray.append(83, 50);
                sparseIntArray.append(53, 5);
                sparseIntArray.append(54, 6);
                sparseIntArray.append(55, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(69, 17);
                sparseIntArray.append(70, 18);
                sparseIntArray.append(52, 19);
                sparseIntArray.append(51, 20);
                sparseIntArray.append(86, 21);
                sparseIntArray.append(89, 22);
                sparseIntArray.append(87, 23);
                sparseIntArray.append(84, 24);
                sparseIntArray.append(88, 25);
                sparseIntArray.append(85, 26);
                sparseIntArray.append(60, 29);
                sparseIntArray.append(75, 30);
                sparseIntArray.append(50, 44);
                sparseIntArray.append(62, 45);
                sparseIntArray.append(77, 46);
                sparseIntArray.append(61, 47);
                sparseIntArray.append(76, 48);
                sparseIntArray.append(41, 27);
                sparseIntArray.append(40, 28);
                sparseIntArray.append(78, 31);
                sparseIntArray.append(56, 32);
                sparseIntArray.append(80, 33);
                sparseIntArray.append(79, 34);
                sparseIntArray.append(81, 35);
                sparseIntArray.append(58, 36);
                sparseIntArray.append(57, 37);
                sparseIntArray.append(59, 38);
                sparseIntArray.append(63, 39);
                sparseIntArray.append(72, 40);
                sparseIntArray.append(66, 41);
                sparseIntArray.append(44, 42);
                sparseIntArray.append(42, 43);
                sparseIntArray.append(71, 51);
            }
        }

        public a() {
            super(-2, -2);
            this.f662a = -1;
            this.f664b = -1;
            this.c = -1.0f;
            this.f667d = -1;
            this.f669e = -1;
            this.f671f = -1;
            this.g = -1;
            this.f674h = -1;
            this.f676i = -1;
            this.f678j = -1;
            this.f680k = -1;
            this.f682l = -1;
            this.f684m = -1;
            this.f685n = 0;
            this.o = 0.0f;
            this.f686p = -1;
            this.f687q = -1;
            this.f688r = -1;
            this.f689s = -1;
            this.t = -1;
            this.f690u = -1;
            this.v = -1;
            this.f691w = -1;
            this.f692x = -1;
            this.f693y = -1;
            this.f694z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f663a0 = false;
            this.f665b0 = -1;
            this.f666c0 = -1;
            this.f668d0 = -1;
            this.f670e0 = -1;
            this.f672f0 = -1;
            this.f673g0 = -1;
            this.f675h0 = 0.5f;
            this.f683l0 = new q.d();
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            String str;
            int i4;
            this.f662a = -1;
            this.f664b = -1;
            this.c = -1.0f;
            this.f667d = -1;
            this.f669e = -1;
            this.f671f = -1;
            this.g = -1;
            this.f674h = -1;
            this.f676i = -1;
            this.f678j = -1;
            this.f680k = -1;
            this.f682l = -1;
            this.f684m = -1;
            this.f685n = 0;
            this.o = 0.0f;
            this.f686p = -1;
            this.f687q = -1;
            this.f688r = -1;
            this.f689s = -1;
            this.t = -1;
            this.f690u = -1;
            this.v = -1;
            this.f691w = -1;
            this.f692x = -1;
            this.f693y = -1;
            this.f694z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f663a0 = false;
            this.f665b0 = -1;
            this.f666c0 = -1;
            this.f668d0 = -1;
            this.f670e0 = -1;
            this.f672f0 = -1;
            this.f673g0 = -1;
            this.f675h0 = 0.5f;
            this.f683l0 = new q.d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.H0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                int i6 = C0005a.f695a.get(index);
                switch (i6) {
                    case 1:
                        this.R = obtainStyledAttributes.getInt(index, this.R);
                        continue;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f684m);
                        this.f684m = resourceId;
                        if (resourceId == -1) {
                            this.f684m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 3:
                        this.f685n = obtainStyledAttributes.getDimensionPixelSize(index, this.f685n);
                        continue;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        float f4 = obtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        this.o = f4;
                        if (f4 < 0.0f) {
                            this.o = (360.0f - f4) % 360.0f;
                            break;
                        } else {
                            continue;
                        }
                    case 5:
                        this.f662a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f662a);
                        continue;
                    case 6:
                        this.f664b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f664b);
                        continue;
                    case 7:
                        this.c = obtainStyledAttributes.getFloat(index, this.c);
                        continue;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f667d);
                        this.f667d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f667d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f669e);
                        this.f669e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f669e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case Emitter.MAX_INDENT /* 10 */:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f671f);
                        this.f671f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f671f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId5;
                        if (resourceId5 == -1) {
                            this.g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f674h);
                        this.f674h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f674h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f676i);
                        this.f676i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f676i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f678j);
                        this.f678j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f678j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f680k);
                        this.f680k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f680k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f682l);
                        this.f682l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f682l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f686p);
                        this.f686p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f686p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f687q);
                        this.f687q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f687q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f688r);
                        this.f688r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f688r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f689s);
                        this.f689s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f689s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            continue;
                        }
                    case 21:
                        this.t = obtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        continue;
                    case 22:
                        this.f690u = obtainStyledAttributes.getDimensionPixelSize(index, this.f690u);
                        continue;
                    case 23:
                        this.v = obtainStyledAttributes.getDimensionPixelSize(index, this.v);
                        continue;
                    case 24:
                        this.f691w = obtainStyledAttributes.getDimensionPixelSize(index, this.f691w);
                        continue;
                    case 25:
                        this.f692x = obtainStyledAttributes.getDimensionPixelSize(index, this.f692x);
                        continue;
                    case 26:
                        this.f693y = obtainStyledAttributes.getDimensionPixelSize(index, this.f693y);
                        continue;
                    case 27:
                        this.S = obtainStyledAttributes.getBoolean(index, this.S);
                        continue;
                    case 28:
                        this.T = obtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                    case 29:
                        this.f694z = obtainStyledAttributes.getFloat(index, this.f694z);
                        continue;
                    case 30:
                        this.A = obtainStyledAttributes.getFloat(index, this.A);
                        continue;
                    case 31:
                        int i7 = obtainStyledAttributes.getInt(index, 0);
                        this.H = i7;
                        if (i7 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i8 = obtainStyledAttributes.getInt(index, 0);
                        this.I = i8;
                        if (i8 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                            break;
                        } else {
                            break;
                        }
                    case 33:
                        try {
                            this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.N = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        continue;
                    case 36:
                        try {
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                    default:
                        switch (i6) {
                            case 44:
                                String string = obtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string == null) {
                                    break;
                                } else {
                                    int length = string.length();
                                    int indexOf = this.B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i4 = 0;
                                    } else {
                                        String substring = this.B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i4 = indexOf + 1;
                                    }
                                    int indexOf2 = this.B.indexOf(58);
                                    if (indexOf2 >= 0 && indexOf2 < length - 1) {
                                        String substring2 = this.B.substring(i4, indexOf2);
                                        String substring3 = this.B.substring(indexOf2 + 1);
                                        if (substring2.length() > 0 && substring3.length() > 0) {
                                            try {
                                                float parseFloat = Float.parseFloat(substring2);
                                                float parseFloat2 = Float.parseFloat(substring3);
                                                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(parseFloat2 / parseFloat);
                                                        break;
                                                    } else {
                                                        Math.abs(parseFloat / parseFloat2);
                                                        break;
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    } else {
                                        String substring4 = this.B.substring(i4);
                                        if (substring4.length() <= 0) {
                                            break;
                                        } else {
                                            Float.parseFloat(substring4);
                                            continue;
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = obtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.P = obtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case 51:
                                this.U = obtainStyledAttributes.getString(index);
                                break;
                        }
                }
                Log.e("ConstraintLayout", str);
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f662a = -1;
            this.f664b = -1;
            this.c = -1.0f;
            this.f667d = -1;
            this.f669e = -1;
            this.f671f = -1;
            this.g = -1;
            this.f674h = -1;
            this.f676i = -1;
            this.f678j = -1;
            this.f680k = -1;
            this.f682l = -1;
            this.f684m = -1;
            this.f685n = 0;
            this.o = 0.0f;
            this.f686p = -1;
            this.f687q = -1;
            this.f688r = -1;
            this.f689s = -1;
            this.t = -1;
            this.f690u = -1;
            this.v = -1;
            this.f691w = -1;
            this.f692x = -1;
            this.f693y = -1;
            this.f694z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f663a0 = false;
            this.f665b0 = -1;
            this.f666c0 = -1;
            this.f668d0 = -1;
            this.f670e0 = -1;
            this.f672f0 = -1;
            this.f673g0 = -1;
            this.f675h0 = 0.5f;
            this.f683l0 = new q.d();
        }

        public final void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i4 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i4 == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i5 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i5 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i4 == 0 || i4 == -1) {
                this.V = false;
                if (i4 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i5 == 0 || i5 == -1) {
                this.W = false;
                if (i5 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.c == -1.0f && this.f662a == -1 && this.f664b == -1) {
                return;
            }
            this.Y = true;
            this.V = true;
            this.W = true;
            if (!(this.f683l0 instanceof f)) {
                this.f683l0 = new f();
            }
            ((f) this.f683l0).F(this.R);
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x00ca, code lost:
        
            if (r1 > 0) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00cc, code lost:
        
            ((android.view.ViewGroup.MarginLayoutParams) r9).rightMargin = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00d9, code lost:
        
            if (r1 > 0) goto L73;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @android.annotation.TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void resolveLayoutDirection(int r10) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.a.resolveLayoutDirection(int):void");
        }
    }

    public class b implements b.InterfaceC0062b {

        /* renamed from: a, reason: collision with root package name */
        public final ConstraintLayout f696a;

        /* renamed from: b, reason: collision with root package name */
        public int f697b;
        public int c;

        /* renamed from: d, reason: collision with root package name */
        public int f698d;

        /* renamed from: e, reason: collision with root package name */
        public int f699e;

        /* renamed from: f, reason: collision with root package name */
        public int f700f;
        public int g;

        public b(ConstraintLayout constraintLayout) {
            this.f696a = constraintLayout;
        }

        public static boolean a(int i4, int i5, int i6) {
            if (i4 == i5) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i4);
            View.MeasureSpec.getSize(i4);
            int mode2 = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i6 == size;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:150:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x01b5  */
        /* JADX WARN: Removed duplicated region for block: B:185:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x019f  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x01b8  */
        /* JADX WARN: Removed duplicated region for block: B:74:0x01e5 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01e6  */
        @android.annotation.SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void b(q.d r19, r.b.a r20) {
            /*
                Method dump skipped, instructions count: 735
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.b(q.d, r.b$a):void");
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new SparseArray<>();
        this.f648d = new ArrayList<>(4);
        this.f649e = new e();
        this.f650f = 0;
        this.g = 0;
        this.f651h = Integer.MAX_VALUE;
        this.f652i = Integer.MAX_VALUE;
        this.f653j = true;
        this.f654k = 257;
        this.f655l = null;
        this.f656m = null;
        this.f657n = -1;
        this.o = new HashMap<>();
        this.f658p = new SparseArray<>();
        this.f659q = new b(this);
        this.f660r = 0;
        this.f661s = 0;
        c(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i4) {
        super(context, attributeSet, i4);
        this.c = new SparseArray<>();
        this.f648d = new ArrayList<>(4);
        this.f649e = new e();
        this.f650f = 0;
        this.g = 0;
        this.f651h = Integer.MAX_VALUE;
        this.f652i = Integer.MAX_VALUE;
        this.f653j = true;
        this.f654k = 257;
        this.f655l = null;
        this.f656m = null;
        this.f657n = -1;
        this.o = new HashMap<>();
        this.f658p = new SparseArray<>();
        this.f659q = new b(this);
        this.f660r = 0;
        this.f661s = 0;
        c(attributeSet, i4);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i4, layoutParams);
    }

    public final q.d b(View view) {
        if (view == this) {
            return this.f649e;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).f683l0;
    }

    public final void c(AttributeSet attributeSet, int i4) {
        e eVar = this.f649e;
        eVar.f3336c0 = this;
        b bVar = this.f659q;
        eVar.f3366p0 = bVar;
        eVar.f3365o0.f3464f = bVar;
        this.c.put(getId(), this);
        this.f655l = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.H0, i4, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = obtainStyledAttributes.getIndex(i5);
                if (index == 9) {
                    this.f650f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f650f);
                } else if (index == 10) {
                    this.g = obtainStyledAttributes.getDimensionPixelOffset(index, this.g);
                } else if (index == 7) {
                    this.f651h = obtainStyledAttributes.getDimensionPixelOffset(index, this.f651h);
                } else if (index == 8) {
                    this.f652i = obtainStyledAttributes.getDimensionPixelOffset(index, this.f652i);
                } else if (index == 90) {
                    this.f654k = obtainStyledAttributes.getInt(index, this.f654k);
                } else if (index == 39) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            this.f656m = new s.b(getContext(), resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f656m = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        this.f655l = bVar2;
                        bVar2.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f655l = null;
                    }
                    this.f657n = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        eVar.f3373y0 = this.f654k;
        p.d.f3259p = eVar.L(512);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final boolean d() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f648d;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.get(i4).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i6 = (int) ((parseInt / 1080.0f) * width);
                        int i7 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f4 = i6;
                        float f5 = i7;
                        float f6 = i6 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f4, f5, f6, f5, paint);
                        float parseInt4 = i7 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f6, f5, f6, parseInt4, paint);
                        canvas.drawLine(f6, parseInt4, f4, parseInt4, paint);
                        canvas.drawLine(f4, parseInt4, f4, f5, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f4, f5, f6, parseInt4, paint);
                        canvas.drawLine(f4, parseInt4, f6, f5, paint);
                    }
                }
            }
        }
    }

    public final void e(int i4, int i5, int i6, int i7, boolean z3, boolean z4) {
        b bVar = this.f659q;
        int i8 = bVar.f699e;
        int resolveSizeAndState = View.resolveSizeAndState(i6 + bVar.f698d, i4, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i7 + i8, i5, 0) & 16777215;
        int min = Math.min(this.f651h, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f652i, resolveSizeAndState2);
        if (z3) {
            min |= 16777216;
        }
        if (z4) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
    }

    public final void f(String str, Integer num) {
        if ((str instanceof String) && (num instanceof Integer)) {
            if (this.o == null) {
                this.o = new HashMap<>();
            }
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.o.put(str, Integer.valueOf(num.intValue()));
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f653j = true;
        super.forceLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:270:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x031b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g() {
        /*
            Method dump skipped, instructions count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.g():boolean");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public int getMaxHeight() {
        return this.f652i;
    }

    public int getMaxWidth() {
        return this.f651h;
    }

    public int getMinHeight() {
        return this.g;
    }

    public int getMinWidth() {
        return this.f650f;
    }

    public int getOptimizationLevel() {
        return this.f649e.f3373y0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i4, int i5, int i6, int i7) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            a aVar = (a) childAt.getLayoutParams();
            q.d dVar = aVar.f683l0;
            if ((childAt.getVisibility() != 8 || aVar.Y || aVar.Z || isInEditMode) && !aVar.f663a0) {
                int l4 = dVar.l();
                int m4 = dVar.m();
                int k4 = dVar.k() + l4;
                int i9 = dVar.i() + m4;
                childAt.layout(l4, m4, k4, i9);
                if ((childAt instanceof d) && (content = ((d) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(l4, m4, k4, i9);
                }
            }
        }
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f648d;
        int size = arrayList.size();
        if (size > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0548 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0238  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r29, int r30) {
        /*
            Method dump skipped, instructions count: 2018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        q.d b4 = b(view);
        if ((view instanceof Guideline) && !(b4 instanceof f)) {
            a aVar = (a) view.getLayoutParams();
            f fVar = new f();
            aVar.f683l0 = fVar;
            aVar.Y = true;
            fVar.F(aVar.R);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) view;
            aVar2.h();
            ((a) view.getLayoutParams()).Z = true;
            ArrayList<androidx.constraintlayout.widget.a> arrayList = this.f648d;
            if (!arrayList.contains(aVar2)) {
                arrayList.add(aVar2);
            }
        }
        this.c.put(view.getId(), view);
        this.f653j = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.c.remove(view.getId());
        q.d b4 = b(view);
        this.f649e.f3379m0.remove(b4);
        b4.v();
        this.f648d.remove(view);
        this.f653j = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f653j = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.f655l = bVar;
    }

    @Override // android.view.View
    public void setId(int i4) {
        int id = getId();
        SparseArray<View> sparseArray = this.c;
        sparseArray.remove(id);
        super.setId(i4);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i4) {
        if (i4 == this.f652i) {
            return;
        }
        this.f652i = i4;
        requestLayout();
    }

    public void setMaxWidth(int i4) {
        if (i4 == this.f651h) {
            return;
        }
        this.f651h = i4;
        requestLayout();
    }

    public void setMinHeight(int i4) {
        if (i4 == this.g) {
            return;
        }
        this.g = i4;
        requestLayout();
    }

    public void setMinWidth(int i4) {
        if (i4 == this.f650f) {
            return;
        }
        this.f650f = i4;
        requestLayout();
    }

    public void setOnConstraintsChanged(s.c cVar) {
        s.b bVar = this.f656m;
        if (bVar != null) {
            bVar.getClass();
        }
    }

    public void setOptimizationLevel(int i4) {
        this.f654k = i4;
        e eVar = this.f649e;
        eVar.f3373y0 = i4;
        p.d.f3259p = eVar.L(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
