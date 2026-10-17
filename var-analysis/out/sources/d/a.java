package d;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class a {

    /* renamed from: d.a$a, reason: collision with other inner class name */
    public static class C0032a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f2198a;

        public C0032a() {
            super(-2, -2);
            this.f2198a = 8388627;
        }

        public C0032a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2198a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.navigation.s.f1208j);
            this.f2198a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0032a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2198a = 0;
        }

        public C0032a(C0032a c0032a) {
            super((ViewGroup.MarginLayoutParams) c0032a);
            this.f2198a = 0;
            this.f2198a = c0032a.f2198a;
        }
    }

    public interface b {
        void a();
    }
}
