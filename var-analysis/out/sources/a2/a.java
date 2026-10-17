package a2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import androidx.appcompat.widget.g;
import androidx.navigation.s;
import i2.n;
import j0.c;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a extends g {

    /* renamed from: h, reason: collision with root package name */
    public static final int[][] f37h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f38f;
    public boolean g;

    public a(Context context, AttributeSet attributeSet) {
        super(r2.a.a(context, attributeSet, 2130903171, 2131821189), attributeSet, 2130903171);
        Context context2 = getContext();
        TypedArray d4 = n.d(context2, attributeSet, s.f1215m0, 2130903171, 2131821189, new int[0]);
        if (d4.hasValue(0)) {
            c.a(this, k2.c.a(context2, d4, 0));
        }
        this.g = d4.getBoolean(1, false);
        d4.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f38f == null) {
            int u3 = s.u(this, 2130903226);
            int u4 = s.u(this, 2130903242);
            int u5 = s.u(this, 2130903235);
            this.f38f = new ColorStateList(f37h, new int[]{s.w(u4, u3, 1.0f), s.w(u4, u5, 0.54f), s.w(u4, u5, 0.38f), s.w(u4, u5, 0.38f)});
        }
        return this.f38f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.g) {
            if ((Build.VERSION.SDK_INT >= 21 ? getButtonTintList() : getSupportButtonTintList()) == null) {
                setUseMaterialThemeColors(true);
            }
        }
    }

    public void setUseMaterialThemeColors(boolean z3) {
        this.g = z3;
        c.a(this, z3 ? getMaterialThemeColorsTintList() : null);
    }
}
