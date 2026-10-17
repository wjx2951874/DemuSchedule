package q2;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements View.OnTouchListener {
    public final /* synthetic */ AutoCompleteTextView c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f3402d;

    public h(com.google.android.material.textfield.b bVar, AutoCompleteTextView autoCompleteTextView) {
        this.f3402d = bVar;
        this.c = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z3 = true;
        if (action == 1) {
            com.google.android.material.textfield.b bVar = this.f3402d;
            bVar.getClass();
            long currentTimeMillis = System.currentTimeMillis() - bVar.f2078k;
            if (currentTimeMillis >= 0 && currentTimeMillis <= 300) {
                z3 = false;
            }
            if (z3) {
                bVar.f2076i = false;
            }
            com.google.android.material.textfield.b.d(bVar, this.c);
        }
        return false;
    }
}
