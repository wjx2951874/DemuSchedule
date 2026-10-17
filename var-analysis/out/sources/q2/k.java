package q2;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f3405a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f3406b;
    public final CheckableImageButton c;

    public k(TextInputLayout textInputLayout) {
        this.f3405a = textInputLayout;
        this.f3406b = textInputLayout.getContext();
        this.c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i4) {
        return true;
    }

    public void c(boolean z3) {
    }
}
