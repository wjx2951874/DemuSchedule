package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;
import g0.s;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class TimePickerView extends ConstraintLayout {
    public static final /* synthetic */ int v = 0;

    /* renamed from: u, reason: collision with root package name */
    public final MaterialButtonToggleGroup f2107u;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i4 = TimePickerView.v;
            TimePickerView.this.getClass();
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        a aVar = new a();
        LayoutInflater.from(context).inflate(2131427398, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(2131230999);
        this.f2107u = materialButtonToggleGroup;
        materialButtonToggleGroup.f1827f.add(new d(this));
        Chip chip = (Chip) findViewById(2131231004);
        Chip chip2 = (Chip) findViewById(2131231001);
        f fVar = new f(new GestureDetector(getContext(), new e(this)));
        chip.setOnTouchListener(fVar);
        chip2.setOnTouchListener(fVar);
        chip.setTag(2131231131, 12);
        chip2.setTag(2131231131, 10);
        chip.setOnClickListener(aVar);
        chip2.setOnClickListener(aVar);
    }

    public final void h() {
        if (this.f2107u.getVisibility() == 0) {
            androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
            bVar.b(this);
            WeakHashMap<View, String> weakHashMap = s.f2530a;
            char c = getLayoutDirection() == 0 ? (char) 2 : (char) 1;
            HashMap<Integer, b.a> hashMap = bVar.c;
            if (hashMap.containsKey(2131230994)) {
                b.a aVar = hashMap.get(2131230994);
                switch (c) {
                    case 1:
                        b.C0006b c0006b = aVar.f713d;
                        c0006b.f729h = -1;
                        c0006b.g = -1;
                        c0006b.C = -1;
                        c0006b.I = -1;
                        break;
                    case 2:
                        b.C0006b c0006b2 = aVar.f713d;
                        c0006b2.f733j = -1;
                        c0006b2.f731i = -1;
                        c0006b2.D = -1;
                        c0006b2.K = -1;
                        break;
                    case 3:
                        b.C0006b c0006b3 = aVar.f713d;
                        c0006b3.f735l = -1;
                        c0006b3.f734k = -1;
                        c0006b3.E = -1;
                        c0006b3.J = -1;
                        break;
                    case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                        b.C0006b c0006b4 = aVar.f713d;
                        c0006b4.f736m = -1;
                        c0006b4.f737n = -1;
                        c0006b4.F = -1;
                        c0006b4.L = -1;
                        break;
                    case 5:
                        aVar.f713d.o = -1;
                        break;
                    case 6:
                        b.C0006b c0006b5 = aVar.f713d;
                        c0006b5.f738p = -1;
                        c0006b5.f739q = -1;
                        c0006b5.H = -1;
                        c0006b5.N = -1;
                        break;
                    case 7:
                        b.C0006b c0006b6 = aVar.f713d;
                        c0006b6.f740r = -1;
                        c0006b6.f741s = -1;
                        c0006b6.G = -1;
                        c0006b6.M = -1;
                        break;
                    default:
                        throw new IllegalArgumentException("unknown constraint");
                }
            }
            bVar.a(this);
            setConstraintSet(null);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i4) {
        super.onVisibilityChanged(view, i4);
        if (view == this && i4 == 0) {
            h();
        }
    }
}
