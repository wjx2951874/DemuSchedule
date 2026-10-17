package v1;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.e1;
import g0.q;
import g0.s;
import h0.d;
import java.util.WeakHashMap;
import s1.a;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends FrameLayout implements k.a {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f3783s = {R.attr.state_checked};
    public final int c;

    /* renamed from: d, reason: collision with root package name */
    public float f3784d;

    /* renamed from: e, reason: collision with root package name */
    public float f3785e;

    /* renamed from: f, reason: collision with root package name */
    public float f3786f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3787h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f3788i;

    /* renamed from: j, reason: collision with root package name */
    public final ViewGroup f3789j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f3790k;

    /* renamed from: l, reason: collision with root package name */
    public final TextView f3791l;

    /* renamed from: m, reason: collision with root package name */
    public int f3792m;

    /* renamed from: n, reason: collision with root package name */
    public h f3793n;
    public ColorStateList o;

    /* renamed from: p, reason: collision with root package name */
    public Drawable f3794p;

    /* renamed from: q, reason: collision with root package name */
    public Drawable f3795q;

    /* renamed from: r, reason: collision with root package name */
    public s1.a f3796r;

    public b(Context context) {
        super(context, null, 0);
        this.f3792m = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(2131427365, (ViewGroup) this, true);
        setBackgroundResource(2131165291);
        this.c = resources.getDimensionPixelSize(2131099756);
        ImageView imageView = (ImageView) findViewById(2131230953);
        this.f3788i = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(2131230968);
        this.f3789j = viewGroup;
        TextView textView = (TextView) findViewById(2131231139);
        this.f3790k = textView;
        TextView textView2 = (TextView) findViewById(2131230970);
        this.f3791l = textView2;
        viewGroup.setTag(2131231046, Integer.valueOf(viewGroup.getPaddingBottom()));
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a(this));
        }
    }

    public static void c(ImageView imageView, int i4, int i5) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.topMargin = i4;
        layoutParams.gravity = i5;
        imageView.setLayoutParams(layoutParams);
    }

    public static void d(float f4, float f5, int i4, TextView textView) {
        textView.setScaleX(f4);
        textView.setScaleY(f5);
        textView.setVisibility(i4);
    }

    public static void e(ViewGroup viewGroup, int i4) {
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), i4);
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int indexOfChild = viewGroup.indexOfChild(this);
        int i4 = 0;
        for (int i5 = 0; i5 < indexOfChild; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if ((childAt instanceof b) && childAt.getVisibility() == 0) {
                i4++;
            }
        }
        return i4;
    }

    public final void a(float f4, float f5) {
        this.f3784d = f4 - f5;
        this.f3785e = (f5 * 1.0f) / f4;
        this.f3786f = (f4 * 1.0f) / f5;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void b(h hVar) {
        this.f3793n = hVar;
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setIcon(hVar.getIcon());
        setTitle(hVar.f214e);
        setId(hVar.f211a);
        if (!TextUtils.isEmpty(hVar.f224q)) {
            setContentDescription(hVar.f224q);
        }
        e1.a(!TextUtils.isEmpty(hVar.f225r) ? hVar.f225r : hVar.f214e, this);
        setVisibility(hVar.isVisible() ? 0 : 8);
    }

    public s1.a getBadge() {
        return this.f3796r;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f3793n;
    }

    public int getItemPosition() {
        return this.f3792m;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i4) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i4 + 1);
        h hVar = this.f3793n;
        if (hVar != null && hVar.isCheckable() && this.f3793n.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f3783s);
        }
        return onCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        Context context;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        s1.a aVar = this.f3796r;
        if (aVar != null && aVar.isVisible()) {
            h hVar = this.f3793n;
            CharSequence charSequence = hVar.f214e;
            if (!TextUtils.isEmpty(hVar.f224q)) {
                charSequence = this.f3793n.f224q;
            }
            StringBuilder sb = new StringBuilder();
            sb.append((Object) charSequence);
            sb.append(", ");
            s1.a aVar2 = this.f3796r;
            if (aVar2.isVisible()) {
                boolean e4 = aVar2.e();
                a.C0064a c0064a = aVar2.f3566j;
                if (!e4) {
                    str = c0064a.f3577h;
                } else if (c0064a.f3578i > 0 && (context = aVar2.c.get()) != null) {
                    int d4 = aVar2.d();
                    int i4 = aVar2.f3569m;
                    str = d4 <= i4 ? context.getResources().getQuantityString(c0064a.f3578i, aVar2.d(), Integer.valueOf(aVar2.d())) : context.getString(c0064a.f3579j, Integer.valueOf(i4));
                }
                sb.append((Object) str);
                accessibilityNodeInfo.setContentDescription(sb.toString());
            }
            str = null;
            sb.append((Object) str);
            accessibilityNodeInfo.setContentDescription(sb.toString());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) d.c.a(0, 1, getItemVisiblePosition(), 1, isSelected()).f2585a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            d.a aVar3 = d.a.f2574e;
            if (Build.VERSION.SDK_INT >= 21) {
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar3.f2581a);
            }
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(2131755054));
    }

    public void setBadge(s1.a aVar) {
        this.f3796r = aVar;
        ImageView imageView = this.f3788i;
        if (imageView != null) {
            if (aVar != null) {
                setClipChildren(false);
                setClipToPadding(false);
                s1.a aVar2 = this.f3796r;
                Rect rect = new Rect();
                imageView.getDrawingRect(rect);
                aVar2.setBounds(rect);
                aVar2.f(imageView, null);
                if (aVar2.c() != null) {
                    aVar2.c().setForeground(aVar2);
                } else {
                    imageView.getOverlay().add(aVar2);
                }
            }
        }
    }

    public void setCheckable(boolean z3) {
        refreshDrawableState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005f, code lost:
    
        if (r15 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00ac, code lost:
    
        c(r13, r12, 49);
        r2 = r14.f3786f;
        d(r2, r2, 4, r0);
        d(1.0f, 1.0f, 0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x009b, code lost:
    
        c(r13, (int) (r12 + r14.f3784d), 49);
        d(1.0f, 1.0f, 0, r0);
        r0 = r14.f3785e;
        d(r0, r0, 4, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r15 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007f, code lost:
    
        c(r13, r12, 17);
        e(r8, 0);
        r0.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0088, code lost:
    
        r1.setVisibility(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006b, code lost:
    
        c(r13, r12, 49);
        e(r8, ((java.lang.Integer) r8.getTag(2131231046)).intValue());
        r0.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        if (r15 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        if (r15 != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setChecked(boolean r15) {
        /*
            r14 = this;
            android.widget.TextView r0 = r14.f3791l
            int r1 = r0.getWidth()
            r2 = 2
            int r1 = r1 / r2
            float r1 = (float) r1
            r0.setPivotX(r1)
            int r1 = r0.getBaseline()
            float r1 = (float) r1
            r0.setPivotY(r1)
            android.widget.TextView r1 = r14.f3790k
            int r3 = r1.getWidth()
            int r3 = r3 / r2
            float r3 = (float) r3
            r1.setPivotX(r3)
            int r3 = r1.getBaseline()
            float r3 = (float) r3
            r1.setPivotY(r3)
            int r3 = r14.g
            r4 = -1
            r5 = 17
            r6 = 2131231046(0x7f080146, float:1.8078162E38)
            r7 = 49
            android.view.ViewGroup r8 = r14.f3789j
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 4
            r11 = 0
            int r12 = r14.c
            android.widget.ImageView r13 = r14.f3788i
            if (r3 == r4) goto L65
            if (r3 == 0) goto L62
            r4 = 1
            if (r3 == r4) goto L52
            if (r3 == r2) goto L46
            goto Lb7
        L46:
            c(r13, r12, r5)
            r2 = 8
            r0.setVisibility(r2)
            r1.setVisibility(r2)
            goto Lb7
        L52:
            java.lang.Object r2 = r8.getTag(r6)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            e(r8, r2)
            if (r15 == 0) goto Lac
            goto L9b
        L62:
            if (r15 == 0) goto L7f
            goto L6b
        L65:
            boolean r2 = r14.f3787h
            if (r2 == 0) goto L8c
            if (r15 == 0) goto L7f
        L6b:
            c(r13, r12, r7)
            java.lang.Object r2 = r8.getTag(r6)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            e(r8, r2)
            r0.setVisibility(r11)
            goto L88
        L7f:
            c(r13, r12, r5)
            e(r8, r11)
            r0.setVisibility(r10)
        L88:
            r1.setVisibility(r10)
            goto Lb7
        L8c:
            java.lang.Object r2 = r8.getTag(r6)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            e(r8, r2)
            if (r15 == 0) goto Lac
        L9b:
            float r2 = (float) r12
            float r3 = r14.f3784d
            float r2 = r2 + r3
            int r2 = (int) r2
            c(r13, r2, r7)
            d(r9, r9, r11, r0)
            float r0 = r14.f3785e
            d(r0, r0, r10, r1)
            goto Lb7
        Lac:
            c(r13, r12, r7)
            float r2 = r14.f3786f
            d(r2, r2, r10, r0)
            d(r9, r9, r11, r1)
        Lb7:
            r14.refreshDrawableState()
            r14.setSelected(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.b.setChecked(boolean):void");
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        PointerIcon systemIcon;
        super.setEnabled(z3);
        this.f3790k.setEnabled(z3);
        this.f3791l.setEnabled(z3);
        this.f3788i.setEnabled(z3);
        q qVar = null;
        if (z3) {
            Context context = getContext();
            if (Build.VERSION.SDK_INT >= 24) {
                systemIcon = PointerIcon.getSystemIcon(context, 1002);
                qVar = new q(systemIcon);
            } else {
                qVar = new q(null);
            }
        }
        s.u(this, qVar);
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f3794p) {
            return;
        }
        this.f3794p = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = a0.c.j(drawable).mutate();
            this.f3795q = drawable;
            ColorStateList colorStateList = this.o;
            if (colorStateList != null) {
                a0.c.h(drawable, colorStateList);
            }
        }
        this.f3788i.setImageDrawable(drawable);
    }

    public void setIconSize(int i4) {
        ImageView imageView = this.f3788i;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i4;
        layoutParams.height = i4;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.o = colorStateList;
        if (this.f3793n == null || (drawable = this.f3795q) == null) {
            return;
        }
        a0.c.h(drawable, colorStateList);
        this.f3795q.invalidateSelf();
    }

    public void setItemBackground(int i4) {
        setItemBackground(i4 == 0 ? null : x.a.b(getContext(), i4));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        WeakHashMap<View, String> weakHashMap = s.f2530a;
        setBackground(drawable);
    }

    public void setItemPosition(int i4) {
        this.f3792m = i4;
    }

    public void setLabelVisibilityMode(int i4) {
        if (this.g != i4) {
            this.g = i4;
            h hVar = this.f3793n;
            if (hVar != null) {
                setChecked(hVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z3) {
        if (this.f3787h != z3) {
            this.f3787h = z3;
            h hVar = this.f3793n;
            if (hVar != null) {
                setChecked(hVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i4) {
        TextView textView = this.f3791l;
        j0.g.e(textView, i4);
        a(this.f3790k.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceInactive(int i4) {
        TextView textView = this.f3790k;
        j0.g.e(textView, i4);
        a(textView.getTextSize(), this.f3791l.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f3790k.setTextColor(colorStateList);
            this.f3791l.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f3790k.setText(charSequence);
        this.f3791l.setText(charSequence);
        h hVar = this.f3793n;
        if (hVar == null || TextUtils.isEmpty(hVar.f224q)) {
            setContentDescription(charSequence);
        }
        h hVar2 = this.f3793n;
        if (hVar2 != null && !TextUtils.isEmpty(hVar2.f225r)) {
            charSequence = this.f3793n.f225r;
        }
        e1.a(charSequence, this);
    }
}
