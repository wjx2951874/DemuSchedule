package com.google.android.material.theme;

import a2.a;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.d;
import androidx.appcompat.widget.f;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.r;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import d.q;
import q2.n;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class MaterialComponentsViewInflater extends q {
    @Override // d.q
    public final d a(Context context, AttributeSet attributeSet) {
        return new n(context, attributeSet);
    }

    @Override // d.q
    public final f b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // d.q
    public final g c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // d.q
    public final r d(Context context, AttributeSet attributeSet) {
        return new j2.a(context, attributeSet);
    }

    @Override // d.q
    public final c0 e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
