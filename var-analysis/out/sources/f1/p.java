package f1;

import android.widget.TextView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class p extends c3.c implements b3.b<String, u2.d> {
    public final /* synthetic */ c3.d<String> c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f2463d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TextView textView, c3.d dVar) {
        super(1);
        this.c = dVar;
        this.f2463d = textView;
    }

    @Override // b3.b
    public final u2.d c(String str) {
        String str2 = str;
        c3.b.e(str2, "newValue");
        this.c.c = str2;
        this.f2463d.setText(str2);
        return u2.d.f3706a;
    }
}
