package v1;

import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f3782a;

    public a(b bVar) {
        this.f3782a = bVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        b bVar = this.f3782a;
        if (bVar.f3788i.getVisibility() == 0) {
            s1.a aVar = bVar.f3796r;
            if (aVar != null) {
                Rect rect = new Rect();
                ImageView imageView = bVar.f3788i;
                imageView.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.f(imageView, null);
            }
        }
    }
}
