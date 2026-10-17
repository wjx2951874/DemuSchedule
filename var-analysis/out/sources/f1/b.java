package f1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import e1.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class b extends RecyclerView.d<a> {
    public final b3.c<Integer, e1.a, u2.d> c;

    /* renamed from: e, reason: collision with root package name */
    public Integer f2432e;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2431d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f2433f = "none";

    public static final class a extends RecyclerView.z {
        public final TextView t;

        /* renamed from: u, reason: collision with root package name */
        public final TextView f2434u;

        public a(View view) {
            super(view);
            View findViewById = view.findViewById(2131231224);
            c3.b.d(findViewById, "itemView.findViewById(R.id.tvCourseTitle)");
            this.t = (TextView) findViewById;
            View findViewById2 = view.findViewById(2131231223);
            c3.b.d(findViewById2, "itemView.findViewById(R.id.tvCourseMeta)");
            this.f2434u = (TextView) findViewById2;
        }
    }

    public b(n nVar) {
        this.c = nVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final int a() {
        return this.f2431d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final void c(a aVar, final int i4) {
        String a4;
        String str;
        String obj;
        a aVar2 = aVar;
        final e1.a aVar3 = (e1.a) this.f2431d.get(i4);
        Integer num = this.f2432e;
        String str2 = this.f2433f;
        c3.b.e(aVar3, "c");
        c3.b.e(str2, "weekMode");
        aVar2.t.setText(aVar3.b());
        boolean a5 = c3.b.a(str2, "ab");
        boolean z3 = true;
        List<Integer> list = aVar3.f2380h;
        if (a5) {
            String str3 = aVar3.f2379f;
            if (str3 == null || (obj = i3.j.Q(str3).toString()) == null) {
                str = null;
            } else {
                str = obj.toLowerCase(Locale.ROOT);
                c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            }
            String str4 = c3.b.a(str, "a") ? "a" : c3.b.a(str, "b") ? "b" : "all";
            a4 = c3.b.a(str4, "a") ? "A周" : c3.b.a(str4, "b") ? "B周" : "全周";
        } else {
            a4 = (c3.b.a(str2, "multi") && (list.isEmpty() ^ true)) ? a.C0037a.a(list) : "";
        }
        String str5 = "周" + aVar3.f2375a + "  " + aVar3.c + " - " + aVar3.f2377d;
        if (a4.length() > 0) {
            str5 = str5 + "  " + a4;
        }
        aVar2.f2434u.setText(str5);
        if (c3.b.a(str2, "multi") && (!list.isEmpty()) && num != null) {
            z3 = list.contains(num);
        }
        float f4 = z3 ? 1.0f : 0.4f;
        View view = aVar2.f1381a;
        view.setAlpha(f4);
        view.setOnClickListener(new View.OnClickListener() { // from class: f1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b bVar = b.this;
                c3.b.e(bVar, "this$0");
                e1.a aVar4 = aVar3;
                c3.b.e(aVar4, "$item");
                bVar.c.b(Integer.valueOf(i4), aVar4);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.d
    public final RecyclerView.z d(RecyclerView recyclerView) {
        c3.b.e(recyclerView, "parent");
        View inflate = LayoutInflater.from(recyclerView.getContext()).inflate(2131427386, (ViewGroup) recyclerView, false);
        c3.b.d(inflate, "view");
        return new a(inflate);
    }
}
