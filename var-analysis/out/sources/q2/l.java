package q2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.c0;
import com.google.android.material.textfield.TextInputLayout;
import g0.s;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3407a;

    /* renamed from: b, reason: collision with root package name */
    public final TextInputLayout f3408b;
    public LinearLayout c;

    /* renamed from: d, reason: collision with root package name */
    public int f3409d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f3410e;

    /* renamed from: f, reason: collision with root package name */
    public Animator f3411f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public int f3412h;

    /* renamed from: i, reason: collision with root package name */
    public int f3413i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f3414j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3415k;

    /* renamed from: l, reason: collision with root package name */
    public c0 f3416l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f3417m;

    /* renamed from: n, reason: collision with root package name */
    public int f3418n;
    public ColorStateList o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f3419p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3420q;

    /* renamed from: r, reason: collision with root package name */
    public c0 f3421r;

    /* renamed from: s, reason: collision with root package name */
    public int f3422s;
    public ColorStateList t;

    /* renamed from: u, reason: collision with root package name */
    public Typeface f3423u;

    public class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f3424a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f3425b;
        public final /* synthetic */ int c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f3426d;

        public a(int i4, TextView textView, int i5, TextView textView2) {
            this.f3424a = i4;
            this.f3425b = textView;
            this.c = i5;
            this.f3426d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            c0 c0Var;
            int i4 = this.f3424a;
            l lVar = l.this;
            lVar.f3412h = i4;
            lVar.f3411f = null;
            TextView textView = this.f3425b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.c == 1 && (c0Var = lVar.f3416l) != null) {
                    c0Var.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f3426d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                textView2.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            TextView textView = this.f3426d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public l(TextInputLayout textInputLayout) {
        this.f3407a = textInputLayout.getContext();
        this.f3408b = textInputLayout;
        this.g = r0.getResources().getDimensionPixelSize(2131099792);
    }

    public final void a(TextView textView, int i4) {
        if (this.c == null && this.f3410e == null) {
            Context context = this.f3407a;
            LinearLayout linearLayout = new LinearLayout(context);
            this.c = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.c;
            TextInputLayout textInputLayout = this.f3408b;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f3410e = new FrameLayout(context);
            this.c.addView(this.f3410e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i4 == 0 || i4 == 1) {
            this.f3410e.setVisibility(0);
            this.f3410e.addView(textView);
        } else {
            this.c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.c.setVisibility(0);
        this.f3409d++;
    }

    public final void b() {
        LinearLayout linearLayout = this.c;
        TextInputLayout textInputLayout = this.f3408b;
        if ((linearLayout == null || textInputLayout.getEditText() == null) ? false : true) {
            EditText editText = textInputLayout.getEditText();
            Context context = this.f3407a;
            boolean d4 = k2.c.d(context);
            LinearLayout linearLayout2 = this.c;
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            int paddingStart = editText.getPaddingStart();
            if (d4) {
                paddingStart = context.getResources().getDimensionPixelSize(2131099831);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(2131099830);
            if (d4) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(2131099832);
            }
            int paddingEnd = editText.getPaddingEnd();
            if (d4) {
                paddingEnd = context.getResources().getDimensionPixelSize(2131099831);
            }
            linearLayout2.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
        }
    }

    public final void c() {
        Animator animator = this.f3411f;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z3, TextView textView, int i4, int i5, int i6) {
        if (textView == null || !z3) {
            return;
        }
        if (i4 == i6 || i4 == i5) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i6 == i4 ? 1.0f : 0.0f);
            ofFloat.setDuration(167L);
            ofFloat.setInterpolator(q1.a.f3380a);
            arrayList.add(ofFloat);
            if (i6 == i4) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.g, 0.0f);
                ofFloat2.setDuration(217L);
                ofFloat2.setInterpolator(q1.a.f3382d);
                arrayList.add(ofFloat2);
            }
        }
    }

    public final boolean e() {
        return (this.f3413i != 1 || this.f3416l == null || TextUtils.isEmpty(this.f3414j)) ? false : true;
    }

    public final TextView f(int i4) {
        if (i4 == 1) {
            return this.f3416l;
        }
        if (i4 != 2) {
            return null;
        }
        return this.f3421r;
    }

    public final int g() {
        c0 c0Var = this.f3416l;
        if (c0Var != null) {
            return c0Var.getCurrentTextColor();
        }
        return -1;
    }

    public final void h() {
        this.f3414j = null;
        c();
        if (this.f3412h == 1) {
            this.f3413i = (!this.f3420q || TextUtils.isEmpty(this.f3419p)) ? 0 : 2;
        }
        k(this.f3412h, this.f3413i, j(this.f3416l, null));
    }

    public final void i(TextView textView, int i4) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 == null) {
            return;
        }
        boolean z3 = true;
        if (i4 != 0 && i4 != 1) {
            z3 = false;
        }
        if (z3 && (viewGroup = this.f3410e) != null) {
            viewGroup2 = viewGroup;
        }
        viewGroup2.removeView(textView);
        int i5 = this.f3409d - 1;
        this.f3409d = i5;
        LinearLayout linearLayout = this.c;
        if (i5 == 0) {
            linearLayout.setVisibility(8);
        }
    }

    public final boolean j(TextView textView, CharSequence charSequence) {
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        TextInputLayout textInputLayout = this.f3408b;
        return textInputLayout.isLaidOut() && textInputLayout.isEnabled() && !(this.f3413i == this.f3412h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void k(int i4, int i5, boolean z3) {
        TextView f4;
        TextView f5;
        if (i4 == i5) {
            return;
        }
        if (z3) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f3411f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f3420q, this.f3421r, 2, i4, i5);
            d(arrayList, this.f3415k, this.f3416l, 1, i4, i5);
            androidx.navigation.s.y(animatorSet, arrayList);
            animatorSet.addListener(new a(i5, f(i4), i4, f(i5)));
            animatorSet.start();
        } else if (i4 != i5) {
            if (i5 != 0 && (f5 = f(i5)) != null) {
                f5.setVisibility(0);
                f5.setAlpha(1.0f);
            }
            if (i4 != 0 && (f4 = f(i4)) != null) {
                f4.setVisibility(4);
                if (i4 == 1) {
                    f4.setText((CharSequence) null);
                }
            }
            this.f3412h = i5;
        }
        TextInputLayout textInputLayout = this.f3408b;
        textInputLayout.q();
        textInputLayout.s(z3, false);
        textInputLayout.z();
    }
}
