package q1;

import android.util.Property;
import android.view.ViewGroup;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class c extends Property<ViewGroup, Float> {

    /* renamed from: a, reason: collision with root package name */
    public static final c f3385a = new c();

    public c() {
        super(Float.class, "childrenAlpha");
    }

    @Override // android.util.Property
    public final Float get(ViewGroup viewGroup) {
        Float f4 = (Float) viewGroup.getTag(2131231035);
        return f4 != null ? f4 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    public final void set(ViewGroup viewGroup, Float f4) {
        ViewGroup viewGroup2 = viewGroup;
        float floatValue = f4.floatValue();
        viewGroup2.setTag(2131231035, Float.valueOf(floatValue));
        int childCount = viewGroup2.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            viewGroup2.getChildAt(i4).setAlpha(floatValue);
        }
    }
}
