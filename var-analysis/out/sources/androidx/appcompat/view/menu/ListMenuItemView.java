package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.a1;
import androidx.navigation.s;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class ListMenuItemView extends LinearLayout implements k.a, AbsListView.SelectionBoundsAdjuster {
    public h c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f135d;

    /* renamed from: e, reason: collision with root package name */
    public RadioButton f136e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f137f;
    public CheckBox g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f138h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f139i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f140j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f141k;

    /* renamed from: l, reason: collision with root package name */
    public final Drawable f142l;

    /* renamed from: m, reason: collision with root package name */
    public final int f143m;

    /* renamed from: n, reason: collision with root package name */
    public final Context f144n;
    public boolean o;

    /* renamed from: p, reason: collision with root package name */
    public final Drawable f145p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f146q;

    /* renamed from: r, reason: collision with root package name */
    public LayoutInflater f147r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f148s;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a1 m4 = a1.m(getContext(), attributeSet, s.f1232y, 2130903576);
        this.f142l = m4.e(5);
        this.f143m = m4.i(1, -1);
        this.o = m4.a(7, false);
        this.f144n = context;
        this.f145p = m4.e(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, 2130903336, 0);
        this.f146q = obtainStyledAttributes.hasValue(0);
        m4.n();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f147r == null) {
            this.f147r = LayoutInflater.from(getContext());
        }
        return this.f147r;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        ImageView imageView = this.f139i;
        if (imageView != null) {
            imageView.setVisibility(z3 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f140j;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f140j.getLayoutParams();
        rect.top = this.f140j.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0113  */
    @Override // androidx.appcompat.view.menu.k.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(androidx.appcompat.view.menu.h r11) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.b(androidx.appcompat.view.menu.h):void");
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.c;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap<View, String> weakHashMap = g0.s.f2530a;
        setBackground(this.f142l);
        TextView textView = (TextView) findViewById(2131231205);
        this.f137f = textView;
        int i4 = this.f143m;
        if (i4 != -1) {
            textView.setTextAppearance(this.f144n, i4);
        }
        this.f138h = (TextView) findViewById(2131231132);
        ImageView imageView = (ImageView) findViewById(2131231167);
        this.f139i = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f145p);
        }
        this.f140j = (ImageView) findViewById(2131230944);
        this.f141k = (LinearLayout) findViewById(2131230870);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i4, int i5) {
        if (this.f135d != null && this.o) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f135d.getLayoutParams();
            int i6 = layoutParams.height;
            if (i6 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i6;
            }
        }
        super.onMeasure(i4, i5);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        View view;
        if (!z3 && this.f136e == null && this.g == null) {
            return;
        }
        if ((this.c.f229x & 4) != 0) {
            if (this.f136e == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(2131427345, (ViewGroup) this, false);
                this.f136e = radioButton;
                LinearLayout linearLayout = this.f141k;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f136e;
            view = this.g;
        } else {
            if (this.g == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(2131427342, (ViewGroup) this, false);
                this.g = checkBox;
                LinearLayout linearLayout2 = this.f141k;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.g;
            view = this.f136e;
        }
        if (z3) {
            compoundButton.setChecked(this.c.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.g;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f136e;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.c.f229x & 4) != 0) {
            if (this.f136e == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(2131427345, (ViewGroup) this, false);
                this.f136e = radioButton;
                LinearLayout linearLayout = this.f141k;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f136e;
        } else {
            if (this.g == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(2131427342, (ViewGroup) this, false);
                this.g = checkBox;
                LinearLayout linearLayout2 = this.f141k;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.g;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f148s = z3;
        this.o = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        ImageView imageView = this.f140j;
        if (imageView != null) {
            imageView.setVisibility((this.f146q || !z3) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.c.f222n.getClass();
        boolean z3 = this.f148s;
        if (z3 || this.o) {
            ImageView imageView = this.f135d;
            if (imageView == null && drawable == null && !this.o) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(2131427343, (ViewGroup) this, false);
                this.f135d = imageView2;
                LinearLayout linearLayout = this.f141k;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.o) {
                this.f135d.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f135d;
            if (!z3) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f135d.getVisibility() != 0) {
                this.f135d.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i4;
        TextView textView;
        if (charSequence != null) {
            this.f137f.setText(charSequence);
            if (this.f137f.getVisibility() == 0) {
                return;
            }
            textView = this.f137f;
            i4 = 0;
        } else {
            i4 = 8;
            if (this.f137f.getVisibility() == 8) {
                return;
            } else {
                textView = this.f137f;
            }
        }
        textView.setVisibility(i4);
    }
}
