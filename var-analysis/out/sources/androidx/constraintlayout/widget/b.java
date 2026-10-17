package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.u0;
import androidx.navigation.s;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import org.yaml.snakeyaml.emitter.Emitter;
import p.g;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f707d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f708e;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap<String, s.a> f709a = new HashMap<>();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f710b = true;
    public final HashMap<Integer, a> c = new HashMap<>();

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f711a;

        /* renamed from: b, reason: collision with root package name */
        public final d f712b = new d();
        public final c c = new c();

        /* renamed from: d, reason: collision with root package name */
        public final C0006b f713d = new C0006b();

        /* renamed from: e, reason: collision with root package name */
        public final e f714e = new e();

        /* renamed from: f, reason: collision with root package name */
        public HashMap<String, s.a> f715f = new HashMap<>();

        public final void a(ConstraintLayout.a aVar) {
            C0006b c0006b = this.f713d;
            aVar.f667d = c0006b.g;
            aVar.f669e = c0006b.f729h;
            aVar.f671f = c0006b.f731i;
            aVar.g = c0006b.f733j;
            aVar.f674h = c0006b.f734k;
            aVar.f676i = c0006b.f735l;
            aVar.f678j = c0006b.f736m;
            aVar.f680k = c0006b.f737n;
            aVar.f682l = c0006b.o;
            aVar.f686p = c0006b.f738p;
            aVar.f687q = c0006b.f739q;
            aVar.f688r = c0006b.f740r;
            aVar.f689s = c0006b.f741s;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = c0006b.C;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = c0006b.D;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = c0006b.E;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = c0006b.F;
            aVar.f692x = c0006b.N;
            aVar.f693y = c0006b.M;
            aVar.f690u = c0006b.J;
            aVar.f691w = c0006b.L;
            aVar.f694z = c0006b.t;
            aVar.A = c0006b.f742u;
            aVar.f684m = c0006b.f743w;
            aVar.f685n = c0006b.f744x;
            aVar.o = c0006b.f745y;
            aVar.B = c0006b.v;
            aVar.P = c0006b.f746z;
            aVar.Q = c0006b.A;
            aVar.E = c0006b.O;
            aVar.D = c0006b.P;
            aVar.G = c0006b.R;
            aVar.F = c0006b.Q;
            aVar.S = c0006b.f728g0;
            aVar.T = c0006b.f730h0;
            aVar.H = c0006b.S;
            aVar.I = c0006b.T;
            aVar.L = c0006b.U;
            aVar.M = c0006b.V;
            aVar.J = c0006b.W;
            aVar.K = c0006b.X;
            aVar.N = c0006b.Y;
            aVar.O = c0006b.Z;
            aVar.R = c0006b.B;
            aVar.c = c0006b.f726f;
            aVar.f662a = c0006b.f722d;
            aVar.f664b = c0006b.f724e;
            ((ViewGroup.MarginLayoutParams) aVar).width = c0006b.f719b;
            ((ViewGroup.MarginLayoutParams) aVar).height = c0006b.c;
            String str = c0006b.f727f0;
            if (str != null) {
                aVar.U = str;
            }
            aVar.setMarginStart(c0006b.H);
            aVar.setMarginEnd(c0006b.G);
            aVar.a();
        }

        public final void b(int i4, ConstraintLayout.a aVar) {
            this.f711a = i4;
            int i5 = aVar.f667d;
            C0006b c0006b = this.f713d;
            c0006b.g = i5;
            c0006b.f729h = aVar.f669e;
            c0006b.f731i = aVar.f671f;
            c0006b.f733j = aVar.g;
            c0006b.f734k = aVar.f674h;
            c0006b.f735l = aVar.f676i;
            c0006b.f736m = aVar.f678j;
            c0006b.f737n = aVar.f680k;
            c0006b.o = aVar.f682l;
            c0006b.f738p = aVar.f686p;
            c0006b.f739q = aVar.f687q;
            c0006b.f740r = aVar.f688r;
            c0006b.f741s = aVar.f689s;
            c0006b.t = aVar.f694z;
            c0006b.f742u = aVar.A;
            c0006b.v = aVar.B;
            c0006b.f743w = aVar.f684m;
            c0006b.f744x = aVar.f685n;
            c0006b.f745y = aVar.o;
            c0006b.f746z = aVar.P;
            c0006b.A = aVar.Q;
            c0006b.B = aVar.R;
            c0006b.f726f = aVar.c;
            c0006b.f722d = aVar.f662a;
            c0006b.f724e = aVar.f664b;
            c0006b.f719b = ((ViewGroup.MarginLayoutParams) aVar).width;
            c0006b.c = ((ViewGroup.MarginLayoutParams) aVar).height;
            c0006b.C = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            c0006b.D = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            c0006b.E = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            c0006b.F = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            c0006b.O = aVar.E;
            c0006b.P = aVar.D;
            c0006b.R = aVar.G;
            c0006b.Q = aVar.F;
            c0006b.f728g0 = aVar.S;
            c0006b.f730h0 = aVar.T;
            c0006b.S = aVar.H;
            c0006b.T = aVar.I;
            c0006b.U = aVar.L;
            c0006b.V = aVar.M;
            c0006b.W = aVar.J;
            c0006b.X = aVar.K;
            c0006b.Y = aVar.N;
            c0006b.Z = aVar.O;
            c0006b.f727f0 = aVar.U;
            c0006b.J = aVar.f690u;
            c0006b.L = aVar.f691w;
            c0006b.I = aVar.t;
            c0006b.K = aVar.v;
            c0006b.N = aVar.f692x;
            c0006b.M = aVar.f693y;
            c0006b.G = aVar.getMarginEnd();
            c0006b.H = aVar.getMarginStart();
        }

        public final void c(int i4, c.a aVar) {
            b(i4, aVar);
            this.f712b.c = aVar.f765m0;
            float f4 = aVar.f767p0;
            e eVar = this.f714e;
            eVar.f755a = f4;
            eVar.f756b = aVar.q0;
            eVar.c = aVar.f768r0;
            eVar.f757d = aVar.s0;
            eVar.f758e = aVar.f769t0;
            eVar.f759f = aVar.f770u0;
            eVar.g = aVar.f771v0;
            eVar.f760h = aVar.f772w0;
            eVar.f761i = aVar.f773x0;
            eVar.f762j = aVar.f774y0;
            eVar.f764l = aVar.f766o0;
            eVar.f763k = aVar.n0;
        }

        public final Object clone() {
            a aVar = new a();
            C0006b c0006b = aVar.f713d;
            c0006b.getClass();
            C0006b c0006b2 = this.f713d;
            c0006b.f717a = c0006b2.f717a;
            c0006b.f719b = c0006b2.f719b;
            c0006b.c = c0006b2.c;
            c0006b.f722d = c0006b2.f722d;
            c0006b.f724e = c0006b2.f724e;
            c0006b.f726f = c0006b2.f726f;
            c0006b.g = c0006b2.g;
            c0006b.f729h = c0006b2.f729h;
            c0006b.f731i = c0006b2.f731i;
            c0006b.f733j = c0006b2.f733j;
            c0006b.f734k = c0006b2.f734k;
            c0006b.f735l = c0006b2.f735l;
            c0006b.f736m = c0006b2.f736m;
            c0006b.f737n = c0006b2.f737n;
            c0006b.o = c0006b2.o;
            c0006b.f738p = c0006b2.f738p;
            c0006b.f739q = c0006b2.f739q;
            c0006b.f740r = c0006b2.f740r;
            c0006b.f741s = c0006b2.f741s;
            c0006b.t = c0006b2.t;
            c0006b.f742u = c0006b2.f742u;
            c0006b.v = c0006b2.v;
            c0006b.f743w = c0006b2.f743w;
            c0006b.f744x = c0006b2.f744x;
            c0006b.f745y = c0006b2.f745y;
            c0006b.f746z = c0006b2.f746z;
            c0006b.A = c0006b2.A;
            c0006b.B = c0006b2.B;
            c0006b.C = c0006b2.C;
            c0006b.D = c0006b2.D;
            c0006b.E = c0006b2.E;
            c0006b.F = c0006b2.F;
            c0006b.G = c0006b2.G;
            c0006b.H = c0006b2.H;
            c0006b.I = c0006b2.I;
            c0006b.J = c0006b2.J;
            c0006b.K = c0006b2.K;
            c0006b.L = c0006b2.L;
            c0006b.M = c0006b2.M;
            c0006b.N = c0006b2.N;
            c0006b.O = c0006b2.O;
            c0006b.P = c0006b2.P;
            c0006b.Q = c0006b2.Q;
            c0006b.R = c0006b2.R;
            c0006b.S = c0006b2.S;
            c0006b.T = c0006b2.T;
            c0006b.U = c0006b2.U;
            c0006b.V = c0006b2.V;
            c0006b.W = c0006b2.W;
            c0006b.X = c0006b2.X;
            c0006b.Y = c0006b2.Y;
            c0006b.Z = c0006b2.Z;
            c0006b.f718a0 = c0006b2.f718a0;
            c0006b.f720b0 = c0006b2.f720b0;
            c0006b.f721c0 = c0006b2.f721c0;
            c0006b.f727f0 = c0006b2.f727f0;
            int[] iArr = c0006b2.f723d0;
            if (iArr != null) {
                c0006b.f723d0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                c0006b.f723d0 = null;
            }
            c0006b.f725e0 = c0006b2.f725e0;
            c0006b.f728g0 = c0006b2.f728g0;
            c0006b.f730h0 = c0006b2.f730h0;
            c0006b.f732i0 = c0006b2.f732i0;
            c cVar = aVar.c;
            cVar.getClass();
            c cVar2 = this.c;
            cVar2.getClass();
            cVar.f748a = cVar2.f748a;
            cVar.f749b = cVar2.f749b;
            cVar.f750d = cVar2.f750d;
            cVar.c = cVar2.c;
            d dVar = aVar.f712b;
            dVar.getClass();
            d dVar2 = this.f712b;
            dVar2.getClass();
            dVar.f751a = dVar2.f751a;
            dVar.c = dVar2.c;
            dVar.f753d = dVar2.f753d;
            dVar.f752b = dVar2.f752b;
            e eVar = aVar.f714e;
            eVar.getClass();
            e eVar2 = this.f714e;
            eVar2.getClass();
            eVar.f755a = eVar2.f755a;
            eVar.f756b = eVar2.f756b;
            eVar.c = eVar2.c;
            eVar.f757d = eVar2.f757d;
            eVar.f758e = eVar2.f758e;
            eVar.f759f = eVar2.f759f;
            eVar.g = eVar2.g;
            eVar.f760h = eVar2.f760h;
            eVar.f761i = eVar2.f761i;
            eVar.f762j = eVar2.f762j;
            eVar.f763k = eVar2.f763k;
            eVar.f764l = eVar2.f764l;
            aVar.f711a = this.f711a;
            return aVar;
        }
    }

    /* renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0006b {

        /* renamed from: j0, reason: collision with root package name */
        public static final SparseIntArray f716j0;

        /* renamed from: b, reason: collision with root package name */
        public int f719b;
        public int c;

        /* renamed from: d0, reason: collision with root package name */
        public int[] f723d0;

        /* renamed from: e0, reason: collision with root package name */
        public String f725e0;

        /* renamed from: f0, reason: collision with root package name */
        public String f727f0;

        /* renamed from: a, reason: collision with root package name */
        public boolean f717a = false;

        /* renamed from: d, reason: collision with root package name */
        public int f722d = -1;

        /* renamed from: e, reason: collision with root package name */
        public int f724e = -1;

        /* renamed from: f, reason: collision with root package name */
        public float f726f = -1.0f;
        public int g = -1;

        /* renamed from: h, reason: collision with root package name */
        public int f729h = -1;

        /* renamed from: i, reason: collision with root package name */
        public int f731i = -1;

        /* renamed from: j, reason: collision with root package name */
        public int f733j = -1;

        /* renamed from: k, reason: collision with root package name */
        public int f734k = -1;

        /* renamed from: l, reason: collision with root package name */
        public int f735l = -1;

        /* renamed from: m, reason: collision with root package name */
        public int f736m = -1;

        /* renamed from: n, reason: collision with root package name */
        public int f737n = -1;
        public int o = -1;

        /* renamed from: p, reason: collision with root package name */
        public int f738p = -1;

        /* renamed from: q, reason: collision with root package name */
        public int f739q = -1;

        /* renamed from: r, reason: collision with root package name */
        public int f740r = -1;

        /* renamed from: s, reason: collision with root package name */
        public int f741s = -1;
        public float t = 0.5f;

        /* renamed from: u, reason: collision with root package name */
        public float f742u = 0.5f;
        public String v = null;

        /* renamed from: w, reason: collision with root package name */
        public int f743w = -1;

        /* renamed from: x, reason: collision with root package name */
        public int f744x = 0;

        /* renamed from: y, reason: collision with root package name */
        public float f745y = 0.0f;

        /* renamed from: z, reason: collision with root package name */
        public int f746z = -1;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public float O = -1.0f;
        public float P = -1.0f;
        public int Q = 0;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = -1;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public float Y = 1.0f;
        public float Z = 1.0f;

        /* renamed from: a0, reason: collision with root package name */
        public int f718a0 = -1;

        /* renamed from: b0, reason: collision with root package name */
        public int f720b0 = 0;

        /* renamed from: c0, reason: collision with root package name */
        public int f721c0 = -1;

        /* renamed from: g0, reason: collision with root package name */
        public boolean f728g0 = false;

        /* renamed from: h0, reason: collision with root package name */
        public boolean f730h0 = false;

        /* renamed from: i0, reason: collision with root package name */
        public boolean f732i0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f716j0 = sparseIntArray;
            sparseIntArray.append(39, 24);
            sparseIntArray.append(40, 25);
            sparseIntArray.append(42, 28);
            sparseIntArray.append(43, 29);
            sparseIntArray.append(48, 35);
            sparseIntArray.append(47, 34);
            sparseIntArray.append(21, 4);
            sparseIntArray.append(20, 3);
            sparseIntArray.append(18, 1);
            sparseIntArray.append(56, 6);
            sparseIntArray.append(57, 7);
            sparseIntArray.append(28, 17);
            sparseIntArray.append(29, 18);
            sparseIntArray.append(30, 19);
            sparseIntArray.append(0, 26);
            sparseIntArray.append(44, 31);
            sparseIntArray.append(45, 32);
            sparseIntArray.append(27, 10);
            sparseIntArray.append(26, 9);
            sparseIntArray.append(60, 13);
            sparseIntArray.append(63, 16);
            sparseIntArray.append(61, 14);
            sparseIntArray.append(58, 11);
            sparseIntArray.append(62, 15);
            sparseIntArray.append(59, 12);
            sparseIntArray.append(51, 38);
            sparseIntArray.append(37, 37);
            sparseIntArray.append(36, 39);
            sparseIntArray.append(50, 40);
            sparseIntArray.append(35, 20);
            sparseIntArray.append(49, 36);
            sparseIntArray.append(25, 5);
            sparseIntArray.append(38, 76);
            sparseIntArray.append(46, 76);
            sparseIntArray.append(41, 76);
            sparseIntArray.append(19, 76);
            sparseIntArray.append(17, 76);
            sparseIntArray.append(3, 23);
            sparseIntArray.append(5, 27);
            sparseIntArray.append(7, 30);
            sparseIntArray.append(8, 8);
            sparseIntArray.append(4, 33);
            sparseIntArray.append(6, 2);
            sparseIntArray.append(1, 22);
            sparseIntArray.append(2, 21);
            sparseIntArray.append(22, 61);
            sparseIntArray.append(24, 62);
            sparseIntArray.append(23, 63);
            sparseIntArray.append(55, 69);
            sparseIntArray.append(34, 70);
            sparseIntArray.append(12, 71);
            sparseIntArray.append(10, 72);
            sparseIntArray.append(11, 73);
            sparseIntArray.append(13, 74);
            sparseIntArray.append(9, 75);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.K0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                SparseIntArray sparseIntArray = f716j0;
                int i5 = sparseIntArray.get(index);
                if (i5 == 80) {
                    this.f728g0 = obtainStyledAttributes.getBoolean(index, this.f728g0);
                } else if (i5 != 81) {
                    switch (i5) {
                        case 1:
                            this.o = b.f(obtainStyledAttributes, index, this.o);
                            break;
                        case 2:
                            this.F = obtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 3:
                            this.f737n = b.f(obtainStyledAttributes, index, this.f737n);
                            break;
                        case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                            this.f736m = b.f(obtainStyledAttributes, index, this.f736m);
                            break;
                        case 5:
                            this.v = obtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.f746z = obtainStyledAttributes.getDimensionPixelOffset(index, this.f746z);
                            break;
                        case 7:
                            this.A = obtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 8:
                            this.G = obtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 9:
                            this.f741s = b.f(obtainStyledAttributes, index, this.f741s);
                            break;
                        case Emitter.MAX_INDENT /* 10 */:
                            this.f740r = b.f(obtainStyledAttributes, index, this.f740r);
                            break;
                        case 11:
                            this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 12:
                            this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 13:
                            this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 14:
                            this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 15:
                            this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 16:
                            this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 17:
                            this.f722d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f722d);
                            break;
                        case 18:
                            this.f724e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f724e);
                            break;
                        case 19:
                            this.f726f = obtainStyledAttributes.getFloat(index, this.f726f);
                            break;
                        case 20:
                            this.t = obtainStyledAttributes.getFloat(index, this.t);
                            break;
                        case 21:
                            this.c = obtainStyledAttributes.getLayoutDimension(index, this.c);
                            break;
                        case 22:
                            this.f719b = obtainStyledAttributes.getLayoutDimension(index, this.f719b);
                            break;
                        case 23:
                            this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                            break;
                        case 24:
                            this.g = b.f(obtainStyledAttributes, index, this.g);
                            break;
                        case 25:
                            this.f729h = b.f(obtainStyledAttributes, index, this.f729h);
                            break;
                        case 26:
                            this.B = obtainStyledAttributes.getInt(index, this.B);
                            break;
                        case 27:
                            this.D = obtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 28:
                            this.f731i = b.f(obtainStyledAttributes, index, this.f731i);
                            break;
                        case 29:
                            this.f733j = b.f(obtainStyledAttributes, index, this.f733j);
                            break;
                        case 30:
                            this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 31:
                            this.f738p = b.f(obtainStyledAttributes, index, this.f738p);
                            break;
                        case 32:
                            this.f739q = b.f(obtainStyledAttributes, index, this.f739q);
                            break;
                        case 33:
                            this.E = obtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 34:
                            this.f735l = b.f(obtainStyledAttributes, index, this.f735l);
                            break;
                        case 35:
                            this.f734k = b.f(obtainStyledAttributes, index, this.f734k);
                            break;
                        case 36:
                            this.f742u = obtainStyledAttributes.getFloat(index, this.f742u);
                            break;
                        case 37:
                            this.P = obtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case 38:
                            this.O = obtainStyledAttributes.getFloat(index, this.O);
                            break;
                        case 39:
                            this.Q = obtainStyledAttributes.getInt(index, this.Q);
                            break;
                        case 40:
                            this.R = obtainStyledAttributes.getInt(index, this.R);
                            break;
                        default:
                            switch (i5) {
                                case 54:
                                    this.S = obtainStyledAttributes.getInt(index, this.S);
                                    break;
                                case 55:
                                    this.T = obtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case 56:
                                    this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                    break;
                                case 57:
                                    this.V = obtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case 58:
                                    this.W = obtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 59:
                                    this.X = obtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                default:
                                    switch (i5) {
                                        case 61:
                                            this.f743w = b.f(obtainStyledAttributes, index, this.f743w);
                                            break;
                                        case 62:
                                            this.f744x = obtainStyledAttributes.getDimensionPixelSize(index, this.f744x);
                                            break;
                                        case 63:
                                            this.f745y = obtainStyledAttributes.getFloat(index, this.f745y);
                                            break;
                                        default:
                                            switch (i5) {
                                                case 69:
                                                    this.Y = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 70:
                                                    this.Z = obtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.f718a0 = obtainStyledAttributes.getInt(index, this.f718a0);
                                                    continue;
                                                case 73:
                                                    this.f720b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f720b0);
                                                    continue;
                                                case 74:
                                                    this.f725e0 = obtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.f732i0 = obtainStyledAttributes.getBoolean(index, this.f732i0);
                                                    continue;
                                                case 76:
                                                    sb = new StringBuilder("unused attribute 0x");
                                                    break;
                                                case 77:
                                                    this.f727f0 = obtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    sb = new StringBuilder("Unknown attribute 0x");
                                                    break;
                                            }
                                            sb.append(Integer.toHexString(index));
                                            sb.append("   ");
                                            sb.append(sparseIntArray.get(index));
                                            Log.w("ConstraintSet", sb.toString());
                                            break;
                                    }
                            }
                    }
                } else {
                    this.f730h0 = obtainStyledAttributes.getBoolean(index, this.f730h0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* renamed from: e, reason: collision with root package name */
        public static final SparseIntArray f747e;

        /* renamed from: a, reason: collision with root package name */
        public int f748a = -1;

        /* renamed from: b, reason: collision with root package name */
        public int f749b = -1;
        public float c = Float.NaN;

        /* renamed from: d, reason: collision with root package name */
        public float f750d = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f747e = sparseIntArray;
            sparseIntArray.append(2, 1);
            sparseIntArray.append(4, 2);
            sparseIntArray.append(5, 3);
            sparseIntArray.append(1, 4);
            sparseIntArray.append(0, 5);
            sparseIntArray.append(3, 6);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.L0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                switch (f747e.get(index)) {
                    case 1:
                        this.f750d = obtainStyledAttributes.getFloat(index, this.f750d);
                        break;
                    case 2:
                        this.f749b = obtainStyledAttributes.getInt(index, this.f749b);
                        break;
                    case 3:
                        if (obtainStyledAttributes.peekValue(index).type == 3) {
                            obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            String str = s.V[obtainStyledAttributes.getInteger(index, 0)];
                            break;
                        }
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f748a = b.f(obtainStyledAttributes, index, this.f748a);
                        break;
                    case 6:
                        this.c = obtainStyledAttributes.getFloat(index, this.c);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int f751a = 0;

        /* renamed from: b, reason: collision with root package name */
        public int f752b = 0;
        public float c = 1.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f753d = Float.NaN;

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.M0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                if (index == 1) {
                    this.c = obtainStyledAttributes.getFloat(index, this.c);
                } else if (index == 0) {
                    int i5 = obtainStyledAttributes.getInt(index, this.f751a);
                    this.f751a = i5;
                    this.f751a = b.f707d[i5];
                } else if (index == 4) {
                    this.f752b = obtainStyledAttributes.getInt(index, this.f752b);
                } else if (index == 3) {
                    this.f753d = obtainStyledAttributes.getFloat(index, this.f753d);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* renamed from: m, reason: collision with root package name */
        public static final SparseIntArray f754m;

        /* renamed from: a, reason: collision with root package name */
        public float f755a = 0.0f;

        /* renamed from: b, reason: collision with root package name */
        public float f756b = 0.0f;
        public float c = 0.0f;

        /* renamed from: d, reason: collision with root package name */
        public float f757d = 1.0f;

        /* renamed from: e, reason: collision with root package name */
        public float f758e = 1.0f;

        /* renamed from: f, reason: collision with root package name */
        public float f759f = Float.NaN;
        public float g = Float.NaN;

        /* renamed from: h, reason: collision with root package name */
        public float f760h = 0.0f;

        /* renamed from: i, reason: collision with root package name */
        public float f761i = 0.0f;

        /* renamed from: j, reason: collision with root package name */
        public float f762j = 0.0f;

        /* renamed from: k, reason: collision with root package name */
        public boolean f763k = false;

        /* renamed from: l, reason: collision with root package name */
        public float f764l = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f754m = sparseIntArray;
            sparseIntArray.append(6, 1);
            sparseIntArray.append(7, 2);
            sparseIntArray.append(8, 3);
            sparseIntArray.append(4, 4);
            sparseIntArray.append(5, 5);
            sparseIntArray.append(0, 6);
            sparseIntArray.append(1, 7);
            sparseIntArray.append(2, 8);
            sparseIntArray.append(3, 9);
            sparseIntArray.append(9, 10);
            sparseIntArray.append(10, 11);
        }

        public final void a(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.O0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = obtainStyledAttributes.getIndex(i4);
                switch (f754m.get(index)) {
                    case 1:
                        this.f755a = obtainStyledAttributes.getFloat(index, this.f755a);
                        break;
                    case 2:
                        this.f756b = obtainStyledAttributes.getFloat(index, this.f756b);
                        break;
                    case 3:
                        this.c = obtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        this.f757d = obtainStyledAttributes.getFloat(index, this.f757d);
                        break;
                    case 5:
                        this.f758e = obtainStyledAttributes.getFloat(index, this.f758e);
                        break;
                    case 6:
                        this.f759f = obtainStyledAttributes.getDimension(index, this.f759f);
                        break;
                    case 7:
                        this.g = obtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 8:
                        this.f760h = obtainStyledAttributes.getDimension(index, this.f760h);
                        break;
                    case 9:
                        this.f761i = obtainStyledAttributes.getDimension(index, this.f761i);
                        break;
                    case Emitter.MAX_INDENT /* 10 */:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f762j = obtainStyledAttributes.getDimension(index, this.f762j);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (Build.VERSION.SDK_INT >= 21) {
                            this.f763k = true;
                            this.f764l = obtainStyledAttributes.getDimension(index, this.f764l);
                            break;
                        } else {
                            break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f708e = sparseIntArray;
        sparseIntArray.append(77, 25);
        sparseIntArray.append(78, 26);
        sparseIntArray.append(80, 29);
        sparseIntArray.append(81, 30);
        sparseIntArray.append(87, 36);
        sparseIntArray.append(86, 35);
        sparseIntArray.append(59, 4);
        sparseIntArray.append(58, 3);
        sparseIntArray.append(56, 1);
        sparseIntArray.append(95, 6);
        sparseIntArray.append(96, 7);
        sparseIntArray.append(66, 17);
        sparseIntArray.append(67, 18);
        sparseIntArray.append(68, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(82, 32);
        sparseIntArray.append(83, 33);
        sparseIntArray.append(65, 10);
        sparseIntArray.append(64, 9);
        sparseIntArray.append(99, 13);
        sparseIntArray.append(102, 16);
        sparseIntArray.append(100, 14);
        sparseIntArray.append(97, 11);
        sparseIntArray.append(101, 15);
        sparseIntArray.append(98, 12);
        sparseIntArray.append(90, 40);
        sparseIntArray.append(75, 39);
        sparseIntArray.append(74, 41);
        sparseIntArray.append(89, 42);
        sparseIntArray.append(73, 20);
        sparseIntArray.append(88, 37);
        sparseIntArray.append(63, 5);
        sparseIntArray.append(76, 82);
        sparseIntArray.append(85, 82);
        sparseIntArray.append(79, 82);
        sparseIntArray.append(57, 82);
        sparseIntArray.append(55, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(91, 54);
        sparseIntArray.append(69, 55);
        sparseIntArray.append(92, 56);
        sparseIntArray.append(70, 57);
        sparseIntArray.append(93, 58);
        sparseIntArray.append(71, 59);
        sparseIntArray.append(60, 61);
        sparseIntArray.append(62, 62);
        sparseIntArray.append(61, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(107, 65);
        sparseIntArray.append(34, 66);
        sparseIntArray.append(108, 67);
        sparseIntArray.append(104, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(103, 68);
        sparseIntArray.append(94, 69);
        sparseIntArray.append(72, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(105, 76);
        sparseIntArray.append(84, 77);
        sparseIntArray.append(109, 78);
        sparseIntArray.append(54, 80);
        sparseIntArray.append(53, 81);
    }

    public static int[] c(Barrier barrier, String str) {
        int i4;
        HashMap<String, Integer> hashMap;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[split.length];
        int i5 = 0;
        int i6 = 0;
        while (i5 < split.length) {
            String trim = split[i5].trim();
            Integer num = null;
            try {
                i4 = s.d.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i4 = 0;
            }
            if (i4 == 0) {
                i4 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i4 == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                constraintLayout.getClass();
                if ((trim instanceof String) && (hashMap = constraintLayout.o) != null && hashMap.containsKey(trim)) {
                    num = constraintLayout.o.get(trim);
                }
                if (num != null && (num instanceof Integer)) {
                    i4 = num.intValue();
                }
            }
            iArr[i6] = i4;
            i5++;
            i6++;
        }
        return i6 != split.length ? Arrays.copyOf(iArr, i6) : iArr;
    }

    public static a d(Context context, AttributeSet attributeSet) {
        StringBuilder sb;
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.G0);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i4 = 0; i4 < indexCount; i4++) {
            int index = obtainStyledAttributes.getIndex(i4);
            d dVar = aVar.f712b;
            c cVar = aVar.c;
            e eVar = aVar.f714e;
            C0006b c0006b = aVar.f713d;
            if (index != 1 && 23 != index && 24 != index) {
                cVar.getClass();
                c0006b.getClass();
                dVar.getClass();
                eVar.getClass();
            }
            SparseIntArray sparseIntArray = f708e;
            switch (sparseIntArray.get(index)) {
                case 1:
                    c0006b.o = f(obtainStyledAttributes, index, c0006b.o);
                    break;
                case 2:
                    c0006b.F = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.F);
                    break;
                case 3:
                    c0006b.f737n = f(obtainStyledAttributes, index, c0006b.f737n);
                    break;
                case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                    c0006b.f736m = f(obtainStyledAttributes, index, c0006b.f736m);
                    break;
                case 5:
                    c0006b.v = obtainStyledAttributes.getString(index);
                    break;
                case 6:
                    c0006b.f746z = obtainStyledAttributes.getDimensionPixelOffset(index, c0006b.f746z);
                    break;
                case 7:
                    c0006b.A = obtainStyledAttributes.getDimensionPixelOffset(index, c0006b.A);
                    break;
                case 8:
                    c0006b.G = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.G);
                    break;
                case 9:
                    c0006b.f741s = f(obtainStyledAttributes, index, c0006b.f741s);
                    break;
                case Emitter.MAX_INDENT /* 10 */:
                    c0006b.f740r = f(obtainStyledAttributes, index, c0006b.f740r);
                    break;
                case 11:
                    c0006b.L = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.L);
                    break;
                case 12:
                    c0006b.M = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.M);
                    break;
                case 13:
                    c0006b.I = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.I);
                    break;
                case 14:
                    c0006b.K = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.K);
                    break;
                case 15:
                    c0006b.N = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.N);
                    break;
                case 16:
                    c0006b.J = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.J);
                    break;
                case 17:
                    c0006b.f722d = obtainStyledAttributes.getDimensionPixelOffset(index, c0006b.f722d);
                    break;
                case 18:
                    c0006b.f724e = obtainStyledAttributes.getDimensionPixelOffset(index, c0006b.f724e);
                    break;
                case 19:
                    c0006b.f726f = obtainStyledAttributes.getFloat(index, c0006b.f726f);
                    break;
                case 20:
                    c0006b.t = obtainStyledAttributes.getFloat(index, c0006b.t);
                    break;
                case 21:
                    c0006b.c = obtainStyledAttributes.getLayoutDimension(index, c0006b.c);
                    break;
                case 22:
                    dVar.f751a = f707d[obtainStyledAttributes.getInt(index, dVar.f751a)];
                    break;
                case 23:
                    c0006b.f719b = obtainStyledAttributes.getLayoutDimension(index, c0006b.f719b);
                    break;
                case 24:
                    c0006b.C = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.C);
                    break;
                case 25:
                    c0006b.g = f(obtainStyledAttributes, index, c0006b.g);
                    break;
                case 26:
                    c0006b.f729h = f(obtainStyledAttributes, index, c0006b.f729h);
                    break;
                case 27:
                    c0006b.B = obtainStyledAttributes.getInt(index, c0006b.B);
                    break;
                case 28:
                    c0006b.D = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.D);
                    break;
                case 29:
                    c0006b.f731i = f(obtainStyledAttributes, index, c0006b.f731i);
                    break;
                case 30:
                    c0006b.f733j = f(obtainStyledAttributes, index, c0006b.f733j);
                    break;
                case 31:
                    c0006b.H = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.H);
                    break;
                case 32:
                    c0006b.f738p = f(obtainStyledAttributes, index, c0006b.f738p);
                    break;
                case 33:
                    c0006b.f739q = f(obtainStyledAttributes, index, c0006b.f739q);
                    break;
                case 34:
                    c0006b.E = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.E);
                    break;
                case 35:
                    c0006b.f735l = f(obtainStyledAttributes, index, c0006b.f735l);
                    break;
                case 36:
                    c0006b.f734k = f(obtainStyledAttributes, index, c0006b.f734k);
                    break;
                case 37:
                    c0006b.f742u = obtainStyledAttributes.getFloat(index, c0006b.f742u);
                    break;
                case 38:
                    aVar.f711a = obtainStyledAttributes.getResourceId(index, aVar.f711a);
                    break;
                case 39:
                    c0006b.P = obtainStyledAttributes.getFloat(index, c0006b.P);
                    break;
                case 40:
                    c0006b.O = obtainStyledAttributes.getFloat(index, c0006b.O);
                    break;
                case 41:
                    c0006b.Q = obtainStyledAttributes.getInt(index, c0006b.Q);
                    break;
                case 42:
                    c0006b.R = obtainStyledAttributes.getInt(index, c0006b.R);
                    break;
                case 43:
                    dVar.c = obtainStyledAttributes.getFloat(index, dVar.c);
                    break;
                case 44:
                    if (Build.VERSION.SDK_INT >= 21) {
                        eVar.f763k = true;
                        eVar.f764l = obtainStyledAttributes.getDimension(index, eVar.f764l);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    eVar.f756b = obtainStyledAttributes.getFloat(index, eVar.f756b);
                    break;
                case 46:
                    eVar.c = obtainStyledAttributes.getFloat(index, eVar.c);
                    break;
                case 47:
                    eVar.f757d = obtainStyledAttributes.getFloat(index, eVar.f757d);
                    break;
                case 48:
                    eVar.f758e = obtainStyledAttributes.getFloat(index, eVar.f758e);
                    break;
                case 49:
                    eVar.f759f = obtainStyledAttributes.getDimension(index, eVar.f759f);
                    break;
                case 50:
                    eVar.g = obtainStyledAttributes.getDimension(index, eVar.g);
                    break;
                case 51:
                    eVar.f760h = obtainStyledAttributes.getDimension(index, eVar.f760h);
                    break;
                case 52:
                    eVar.f761i = obtainStyledAttributes.getDimension(index, eVar.f761i);
                    break;
                case 53:
                    if (Build.VERSION.SDK_INT >= 21) {
                        eVar.f762j = obtainStyledAttributes.getDimension(index, eVar.f762j);
                        break;
                    } else {
                        break;
                    }
                case 54:
                    c0006b.S = obtainStyledAttributes.getInt(index, c0006b.S);
                    break;
                case 55:
                    c0006b.T = obtainStyledAttributes.getInt(index, c0006b.T);
                    break;
                case 56:
                    c0006b.U = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.U);
                    break;
                case 57:
                    c0006b.V = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.V);
                    break;
                case 58:
                    c0006b.W = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.W);
                    break;
                case 59:
                    c0006b.X = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.X);
                    break;
                case 60:
                    eVar.f755a = obtainStyledAttributes.getFloat(index, eVar.f755a);
                    break;
                case 61:
                    c0006b.f743w = f(obtainStyledAttributes, index, c0006b.f743w);
                    break;
                case 62:
                    c0006b.f744x = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.f744x);
                    break;
                case 63:
                    c0006b.f745y = obtainStyledAttributes.getFloat(index, c0006b.f745y);
                    break;
                case 64:
                    cVar.f748a = f(obtainStyledAttributes, index, cVar.f748a);
                    break;
                case 65:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                    } else {
                        String str = s.V[obtainStyledAttributes.getInteger(index, 0)];
                    }
                    cVar.getClass();
                    break;
                case 66:
                    obtainStyledAttributes.getInt(index, 0);
                    cVar.getClass();
                    break;
                case 67:
                    cVar.f750d = obtainStyledAttributes.getFloat(index, cVar.f750d);
                    break;
                case 68:
                    dVar.f753d = obtainStyledAttributes.getFloat(index, dVar.f753d);
                    break;
                case 69:
                    c0006b.Y = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    c0006b.Z = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case 72:
                    c0006b.f718a0 = obtainStyledAttributes.getInt(index, c0006b.f718a0);
                    break;
                case 73:
                    c0006b.f720b0 = obtainStyledAttributes.getDimensionPixelSize(index, c0006b.f720b0);
                    break;
                case 74:
                    c0006b.f725e0 = obtainStyledAttributes.getString(index);
                    break;
                case 75:
                    c0006b.f732i0 = obtainStyledAttributes.getBoolean(index, c0006b.f732i0);
                    break;
                case 76:
                    cVar.f749b = obtainStyledAttributes.getInt(index, cVar.f749b);
                    break;
                case 77:
                    c0006b.f727f0 = obtainStyledAttributes.getString(index);
                    break;
                case 78:
                    dVar.f752b = obtainStyledAttributes.getInt(index, dVar.f752b);
                    break;
                case 79:
                    cVar.c = obtainStyledAttributes.getFloat(index, cVar.c);
                    break;
                case 80:
                    c0006b.f728g0 = obtainStyledAttributes.getBoolean(index, c0006b.f728g0);
                    break;
                case 81:
                    c0006b.f730h0 = obtainStyledAttributes.getBoolean(index, c0006b.f730h0);
                    break;
                case 82:
                    sb = new StringBuilder("unused attribute 0x");
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(sparseIntArray.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
                default:
                    sb = new StringBuilder("Unknown attribute 0x");
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(sparseIntArray.get(index));
                    Log.w("ConstraintSet", sb.toString());
                    break;
            }
        }
        obtainStyledAttributes.recycle();
        return aVar;
    }

    public static int f(TypedArray typedArray, int i4, int i5) {
        int resourceId = typedArray.getResourceId(i4, i5);
        return resourceId == -1 ? typedArray.getInt(i4, -1) : resourceId;
    }

    public final void a(ConstraintLayout constraintLayout) {
        int i4;
        Iterator<String> it;
        StringBuilder sb;
        String str;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> hashMap = bVar.c;
        HashSet hashSet = new HashSet(hashMap.keySet());
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout.getChildAt(i5);
            int id = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = "UNKNOWN";
                }
                sb2.append(str);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (bVar.f710b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (hashMap.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = hashMap.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            aVar.f713d.f721c0 = 1;
                        }
                        int i6 = aVar.f713d.f721c0;
                        if (i6 != -1 && i6 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            C0006b c0006b = aVar.f713d;
                            barrier.setType(c0006b.f718a0);
                            barrier.setMargin(c0006b.f720b0);
                            barrier.setAllowsGoneWidget(c0006b.f732i0);
                            int[] iArr = c0006b.f723d0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str2 = c0006b.f725e0;
                                if (str2 != null) {
                                    int[] c4 = c(barrier, str2);
                                    c0006b.f723d0 = c4;
                                    barrier.setReferencedIds(c4);
                                }
                            }
                        }
                        ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
                        aVar2.a();
                        aVar.a(aVar2);
                        HashMap<String, s.a> hashMap2 = aVar.f715f;
                        Class<?> cls = childAt.getClass();
                        Iterator<String> it2 = hashMap2.keySet().iterator();
                        while (it2.hasNext()) {
                            String next = it2.next();
                            s.a aVar3 = hashMap2.get(next);
                            int i7 = childCount;
                            String f4 = u0.f("set", next);
                            HashMap<String, s.a> hashMap3 = hashMap2;
                            try {
                                switch (g.b(aVar3.f3546a)) {
                                    case 0:
                                        it = it2;
                                        cls.getMethod(f4, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.f3547b));
                                        break;
                                    case 1:
                                        it = it2;
                                        cls.getMethod(f4, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.c));
                                        break;
                                    case 2:
                                        it = it2;
                                        cls.getMethod(f4, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.f3550f));
                                        break;
                                    case 3:
                                        it = it2;
                                        Method method = cls.getMethod(f4, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(aVar3.f3550f);
                                        method.invoke(childAt, colorDrawable);
                                        break;
                                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                                        it = it2;
                                        cls.getMethod(f4, CharSequence.class).invoke(childAt, aVar3.f3548d);
                                        break;
                                    case 5:
                                        it = it2;
                                        cls.getMethod(f4, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar3.f3549e));
                                        break;
                                    case 6:
                                        it = it2;
                                        try {
                                            cls.getMethod(f4, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.c));
                                        } catch (IllegalAccessException e4) {
                                            e = e4;
                                            sb = new StringBuilder(" Custom Attribute \"");
                                            sb.append(next);
                                            sb.append("\" not found on ");
                                            sb.append(cls.getName());
                                            Log.e("TransitionLayout", sb.toString());
                                            e.printStackTrace();
                                            childCount = i7;
                                            hashMap2 = hashMap3;
                                            it2 = it;
                                        } catch (NoSuchMethodException e5) {
                                            e = e5;
                                            Log.e("TransitionLayout", e.getMessage());
                                            Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                            Log.e("TransitionLayout", cls.getName() + " must have a method " + f4);
                                            childCount = i7;
                                            hashMap2 = hashMap3;
                                            it2 = it;
                                        } catch (InvocationTargetException e6) {
                                            e = e6;
                                            sb = new StringBuilder(" Custom Attribute \"");
                                            sb.append(next);
                                            sb.append("\" not found on ");
                                            sb.append(cls.getName());
                                            Log.e("TransitionLayout", sb.toString());
                                            e.printStackTrace();
                                            childCount = i7;
                                            hashMap2 = hashMap3;
                                            it2 = it;
                                        }
                                    default:
                                        it = it2;
                                        break;
                                }
                            } catch (IllegalAccessException e7) {
                                e = e7;
                                it = it2;
                            } catch (NoSuchMethodException e8) {
                                e = e8;
                                it = it2;
                            } catch (InvocationTargetException e9) {
                                e = e9;
                                it = it2;
                            }
                            childCount = i7;
                            hashMap2 = hashMap3;
                            it2 = it;
                        }
                        i4 = childCount;
                        childAt.setLayoutParams(aVar2);
                        d dVar = aVar.f712b;
                        if (dVar.f752b == 0) {
                            childAt.setVisibility(dVar.f751a);
                        }
                        int i8 = Build.VERSION.SDK_INT;
                        childAt.setAlpha(dVar.c);
                        e eVar = aVar.f714e;
                        childAt.setRotation(eVar.f755a);
                        childAt.setRotationX(eVar.f756b);
                        childAt.setRotationY(eVar.c);
                        childAt.setScaleX(eVar.f757d);
                        childAt.setScaleY(eVar.f758e);
                        if (!Float.isNaN(eVar.f759f)) {
                            childAt.setPivotX(eVar.f759f);
                        }
                        if (!Float.isNaN(eVar.g)) {
                            childAt.setPivotY(eVar.g);
                        }
                        childAt.setTranslationX(eVar.f760h);
                        childAt.setTranslationY(eVar.f761i);
                        if (i8 >= 21) {
                            childAt.setTranslationZ(eVar.f762j);
                            if (eVar.f763k) {
                                childAt.setElevation(eVar.f764l);
                            }
                        }
                    } else {
                        i4 = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                    i5++;
                    bVar = this;
                    childCount = i4;
                }
            }
            i4 = childCount;
            i5++;
            bVar = this;
            childCount = i4;
        }
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            Integer num = (Integer) it3.next();
            a aVar4 = hashMap.get(num);
            C0006b c0006b2 = aVar4.f713d;
            int i9 = c0006b2.f721c0;
            if (i9 != -1 && i9 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = c0006b2.f723d0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str3 = c0006b2.f725e0;
                    if (str3 != null) {
                        int[] c5 = c(barrier2, str3);
                        c0006b2.f723d0 = c5;
                        barrier2.setReferencedIds(c5);
                    }
                }
                barrier2.setType(c0006b2.f718a0);
                barrier2.setMargin(c0006b2.f720b0);
                int i10 = ConstraintLayout.t;
                ConstraintLayout.a aVar5 = new ConstraintLayout.a();
                barrier2.h();
                aVar4.a(aVar5);
                constraintLayout.addView(barrier2, aVar5);
            }
            if (c0006b2.f717a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                int i11 = ConstraintLayout.t;
                ConstraintLayout.a aVar6 = new ConstraintLayout.a();
                aVar4.a(aVar6);
                constraintLayout.addView(guideline, aVar6);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        float translationZ;
        float elevation;
        int i4;
        s.a aVar;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap<Integer, a> hashMap = bVar.c;
        hashMap.clear();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout.getChildAt(i5);
            ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f710b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id))) {
                hashMap.put(Integer.valueOf(id), new a());
            }
            a aVar3 = hashMap.get(Integer.valueOf(id));
            HashMap<String, s.a> hashMap2 = bVar.f709a;
            HashMap<String, s.a> hashMap3 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : hashMap2.keySet()) {
                s.a aVar4 = hashMap2.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        aVar = new s.a(aVar4, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                        i4 = childCount;
                    } else {
                        i4 = childCount;
                        try {
                            aVar = new s.a(aVar4, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0]));
                        } catch (IllegalAccessException e4) {
                            e = e4;
                            e.printStackTrace();
                            childCount = i4;
                        } catch (NoSuchMethodException e5) {
                            e = e5;
                            e.printStackTrace();
                            childCount = i4;
                        } catch (InvocationTargetException e6) {
                            e = e6;
                            e.printStackTrace();
                            childCount = i4;
                        }
                    }
                    hashMap3.put(str, aVar);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e7) {
                    e = e7;
                    i4 = childCount;
                }
                childCount = i4;
            }
            int i6 = childCount;
            aVar3.f715f = hashMap3;
            aVar3.b(id, aVar2);
            int visibility = childAt.getVisibility();
            d dVar = aVar3.f712b;
            dVar.f751a = visibility;
            int i7 = Build.VERSION.SDK_INT;
            dVar.c = childAt.getAlpha();
            float rotation = childAt.getRotation();
            e eVar = aVar3.f714e;
            eVar.f755a = rotation;
            eVar.f756b = childAt.getRotationX();
            eVar.c = childAt.getRotationY();
            eVar.f757d = childAt.getScaleX();
            eVar.f758e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                eVar.f759f = pivotX;
                eVar.g = pivotY;
            }
            eVar.f760h = childAt.getTranslationX();
            eVar.f761i = childAt.getTranslationY();
            if (i7 >= 21) {
                translationZ = childAt.getTranslationZ();
                eVar.f762j = translationZ;
                if (eVar.f763k) {
                    elevation = childAt.getElevation();
                    eVar.f764l = elevation;
                }
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                boolean z3 = barrier.f647l.f3302p0;
                C0006b c0006b = aVar3.f713d;
                c0006b.f732i0 = z3;
                c0006b.f723d0 = barrier.getReferencedIds();
                c0006b.f718a0 = barrier.getType();
                c0006b.f720b0 = barrier.getMargin();
            }
            i5++;
            bVar = this;
            childCount = i6;
        }
    }

    public final void e(Context context, int i4) {
        XmlResourceParser xml = context.getResources().getXml(i4);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a d4 = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        d4.f713d.f717a = true;
                    }
                    this.c.put(Integer.valueOf(d4.f711a), d4);
                }
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        } catch (XmlPullParserException e5) {
            e5.printStackTrace();
        }
    }
}
