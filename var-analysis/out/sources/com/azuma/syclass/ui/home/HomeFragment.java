package com.azuma.syclass.ui.home;

import android.app.TimePickerDialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.fragment.app.n;
import androidx.navigation.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import c1.f;
import com.azuma.syclass.ui.home.HomeFragment;
import com.google.android.material.button.MaterialButton;
import f1.b;
import f1.c;
import i3.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;
import p.g;
import u2.d;
import v2.e;
import v2.h;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class HomeFragment extends n {
    public static final /* synthetic */ int Z = 0;
    public f U;
    public final ArrayList V = new ArrayList();
    public final String[] W = {"一", "二", "三", "四", "五", "六", "日"};
    public int X = 1;
    public b Y;

    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t3) {
            String str = ((e1.a) t).c;
            int i4 = HomeFragment.Z;
            HomeFragment.this.getClass();
            return e.d(Integer.valueOf(HomeFragment.Z(str)), Integer.valueOf(HomeFragment.Z(((e1.a) t3).c)));
        }
    }

    public static int Z(String str) {
        Integer t;
        Integer t3;
        int i4 = 0;
        try {
            List N = j.N(str, new String[]{":"});
            String str2 = (String) h.u(0, N);
            int intValue = (str2 == null || (t3 = i3.f.t(str2)) == null) ? 0 : t3.intValue();
            String str3 = (String) h.u(1, N);
            if (str3 != null && (t = i3.f.t(str3)) != null) {
                i4 = t.intValue();
            }
            return i4 + (intValue * 60);
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // androidx.fragment.app.n
    public final void B() {
        this.E = true;
        U();
        a0();
        T();
        V();
    }

    @Override // androidx.fragment.app.n
    public final void F(View view) {
        c3.b.e(view, "view");
        f fVar = this.U;
        c3.b.c(fVar);
        int i4 = 0;
        f fVar2 = this.U;
        c3.b.c(fVar2);
        int i5 = 1;
        f fVar3 = this.U;
        c3.b.c(fVar3);
        f fVar4 = this.U;
        c3.b.c(fVar4);
        f fVar5 = this.U;
        c3.b.c(fVar5);
        f fVar6 = this.U;
        c3.b.c(fVar6);
        f fVar7 = this.U;
        c3.b.c(fVar7);
        TextView[] textViewArr = {fVar.f1618f, fVar2.g, fVar3.f1619h, fVar4.f1620i, fVar5.f1621j, fVar6.f1622k, fVar7.f1623l};
        int i6 = 0;
        int i7 = 0;
        while (i6 < 7) {
            TextView textView = textViewArr[i6];
            textView.setText(this.W[i7]);
            textView.setOnClickListener(new f1.e(i7, i4, this));
            i6++;
            i7++;
        }
        this.Y = new b(new f1.n(this));
        f fVar8 = this.U;
        c3.b.c(fVar8);
        O();
        fVar8.f1616d.setLayoutManager(new LinearLayoutManager(1));
        f fVar9 = this.U;
        c3.b.c(fVar9);
        b bVar = this.Y;
        if (bVar == null) {
            c3.b.h("adapter");
            throw null;
        }
        fVar9.f1616d.setAdapter(bVar);
        f fVar10 = this.U;
        c3.b.c(fVar10);
        fVar10.f1614a.setOnClickListener(new c(this, i4));
        f fVar11 = this.U;
        c3.b.c(fVar11);
        fVar11.f1615b.setOnClickListener(new c(this, i5));
        T();
        int i8 = Calendar.getInstance().get(7);
        this.X = i8 != 1 ? i8 - 1 : 7;
        U();
        b0();
        a0();
        V();
    }

    public final void T() {
        l1.e eVar = l1.e.f2921a;
        Context O = O();
        eVar.getClass();
        int c = l1.e.c(O);
        f fVar = this.U;
        c3.b.c(fVar);
        Button button = fVar.f1614a;
        c3.b.d(button, "binding.btnAddCourse");
        l1.e.b(button, c);
        f fVar2 = this.U;
        c3.b.c(fVar2);
        MaterialButton materialButton = fVar2.f1615b;
        c3.b.d(materialButton, "binding.btnOpenImportExport");
        l1.e.a(materialButton, O());
        b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ba A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x000f, B:7:0x0025, B:10:0x0030, B:12:0x003d, B:17:0x0049, B:19:0x006d, B:21:0x0077, B:22:0x0089, B:26:0x009f, B:28:0x00ba, B:29:0x00cc, B:31:0x00d5, B:37:0x00f6, B:45:0x0105, B:48:0x0112, B:49:0x0133, B:55:0x0147, B:57:0x014e, B:59:0x0158, B:61:0x0162, B:68:0x011a, B:69:0x00ff, B:70:0x0092), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0112 A[Catch: Exception -> 0x017a, TRY_ENTER, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x000f, B:7:0x0025, B:10:0x0030, B:12:0x003d, B:17:0x0049, B:19:0x006d, B:21:0x0077, B:22:0x0089, B:26:0x009f, B:28:0x00ba, B:29:0x00cc, B:31:0x00d5, B:37:0x00f6, B:45:0x0105, B:48:0x0112, B:49:0x0133, B:55:0x0147, B:57:0x014e, B:59:0x0158, B:61:0x0162, B:68:0x011a, B:69:0x00ff, B:70:0x0092), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x000f, B:7:0x0025, B:10:0x0030, B:12:0x003d, B:17:0x0049, B:19:0x006d, B:21:0x0077, B:22:0x0089, B:26:0x009f, B:28:0x00ba, B:29:0x00cc, B:31:0x00d5, B:37:0x00f6, B:45:0x0105, B:48:0x0112, B:49:0x0133, B:55:0x0147, B:57:0x014e, B:59:0x0158, B:61:0x0162, B:68:0x011a, B:69:0x00ff, B:70:0x0092), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011a A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x000f, B:7:0x0025, B:10:0x0030, B:12:0x003d, B:17:0x0049, B:19:0x006d, B:21:0x0077, B:22:0x0089, B:26:0x009f, B:28:0x00ba, B:29:0x00cc, B:31:0x00d5, B:37:0x00f6, B:45:0x0105, B:48:0x0112, B:49:0x0133, B:55:0x0147, B:57:0x014e, B:59:0x0158, B:61:0x0162, B:68:0x011a, B:69:0x00ff, B:70:0x0092), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:3:0x000f, B:7:0x0025, B:10:0x0030, B:12:0x003d, B:17:0x0049, B:19:0x006d, B:21:0x0077, B:22:0x0089, B:26:0x009f, B:28:0x00ba, B:29:0x00cc, B:31:0x00d5, B:37:0x00f6, B:45:0x0105, B:48:0x0112, B:49:0x0133, B:55:0x0147, B:57:0x014e, B:59:0x0158, B:61:0x0162, B:68:0x011a, B:69:0x00ff, B:70:0x0092), top: B:2:0x000f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.home.HomeFragment.U():void");
    }

    public final void V() {
        String a4;
        ArrayList arrayList = this.V;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((((e1.a) next).f2375a == this.X ? 1 : 0) != 0) {
                arrayList2.add(next);
            }
        }
        List x3 = h.x(arrayList2, new a());
        l1.h hVar = l1.h.f2925a;
        Context O = O();
        hVar.getClass();
        String f4 = l1.h.f(O);
        b bVar = this.Y;
        if (bVar == null) {
            c3.b.h("adapter");
            throw null;
        }
        Integer b4 = l1.h.b(O());
        ArrayList arrayList3 = bVar.f2431d;
        arrayList3.clear();
        arrayList3.addAll(x3);
        bVar.f2432e = b4;
        bVar.f2433f = f4;
        bVar.f1309a.b();
        int size = x3.size();
        String str = "周" + this.W[e.c(this.X - 1, 0, 6)];
        f fVar = this.U;
        c3.b.c(fVar);
        if (size > 0) {
            a4 = str + "  " + size + " 节课";
        } else {
            a4 = g.a(str, "  暂无课程");
        }
        fVar.f1624m.setText(a4);
        boolean isEmpty = x3.isEmpty();
        f fVar2 = this.U;
        c3.b.c(fVar2);
        fVar2.f1616d.setVisibility(isEmpty ? 8 : 0);
        f fVar3 = this.U;
        c3.b.c(fVar3);
        fVar3.c.setVisibility(isEmpty ? 0 : 8);
    }

    public final void W() {
        String str;
        String obj;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.V.iterator();
            while (it.hasNext()) {
                e1.a aVar = (e1.a) it.next();
                JSONObject jSONObject = new JSONObject();
                int i4 = aVar.f2375a;
                List<Integer> list = aVar.f2380h;
                String str2 = aVar.g;
                String str3 = aVar.f2378e;
                jSONObject.put("day", i4);
                jSONObject.put("name", aVar.f2376b);
                jSONObject.put("start", aVar.c);
                jSONObject.put("end", aVar.f2377d);
                if (!i3.g.v(str3)) {
                    jSONObject.put("room", str3);
                }
                if (!i3.g.v(str2)) {
                    jSONObject.put("keyword", str2);
                }
                String str4 = aVar.f2379f;
                if (str4 == null || (obj = j.Q(str4).toString()) == null) {
                    str = null;
                } else {
                    str = obj.toLowerCase(Locale.ROOT);
                    c3.b.d(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                String str5 = "a";
                if (!c3.b.a(str, "a")) {
                    str5 = "b";
                    if (!c3.b.a(str, "b")) {
                        str5 = "all";
                    }
                }
                jSONObject.put("weekType", str5);
                if (!list.isEmpty()) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put(((Number) it2.next()).intValue());
                    }
                    jSONObject.put("weeks", jSONArray2);
                }
                jSONArray.put(jSONObject);
            }
            File file = new File(O().getFilesDir(), "timetable.json");
            String jSONArray3 = jSONArray.toString();
            c3.b.d(jSONArray3, "arr.toString()");
            e.q(file, jSONArray3);
            s.H(O());
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x01a6, code lost:
    
        if (r0 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x01d1, code lost:
    
        r0.setVisibility(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01ce, code lost:
    
        if (r0 == null) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(final e1.a r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.azuma.syclass.ui.home.HomeFragment.X(e1.a, boolean):void");
    }

    public final void Y(String str, final b3.b<? super String, d> bVar) {
        Integer t;
        Integer t3;
        List N = j.N(str, new String[]{":"});
        String str2 = (String) h.u(0, N);
        int intValue = (str2 == null || (t3 = i3.f.t(str2)) == null) ? 8 : t3.intValue();
        String str3 = (String) h.u(1, N);
        new TimePickerDialog(O(), new TimePickerDialog.OnTimeSetListener() { // from class: f1.d
            @Override // android.app.TimePickerDialog.OnTimeSetListener
            public final void onTimeSet(TimePicker timePicker, int i4, int i5) {
                int i6 = HomeFragment.Z;
                b3.b bVar2 = b3.b.this;
                c3.b.e(bVar2, "$onSelected");
                String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4), Integer.valueOf(i5)}, 2));
                c3.b.d(format, "format(format, *args)");
                bVar2.c(format);
            }
        }, intValue, (str3 == null || (t = i3.f.t(str3)) == null) ? 0 : t.intValue(), true).show();
    }

    public final void a0() {
        l1.h hVar = l1.h.f2925a;
        Context O = O();
        hVar.getClass();
        if (c3.b.a(l1.h.f(O), "none")) {
            f fVar = this.U;
            c3.b.c(fVar);
            fVar.f1617e.setVisibility(8);
            return;
        }
        f fVar2 = this.U;
        c3.b.c(fVar2);
        fVar2.f1617e.setVisibility(0);
        f fVar3 = this.U;
        c3.b.c(fVar3);
        fVar3.f1617e.setText(l1.h.d(O()));
    }

    public final void b0() {
        f fVar = this.U;
        c3.b.c(fVar);
        f fVar2 = this.U;
        c3.b.c(fVar2);
        f fVar3 = this.U;
        c3.b.c(fVar3);
        f fVar4 = this.U;
        c3.b.c(fVar4);
        f fVar5 = this.U;
        c3.b.c(fVar5);
        f fVar6 = this.U;
        c3.b.c(fVar6);
        f fVar7 = this.U;
        c3.b.c(fVar7);
        TextView[] textViewArr = {fVar.f1618f, fVar2.g, fVar3.f1619h, fVar4.f1620i, fVar5.f1621j, fVar6.f1622k, fVar7.f1623l};
        int i4 = 0;
        for (int i5 = 0; i5 < 7; i5++) {
            TextView textView = textViewArr[i5];
            i4++;
            boolean z3 = i4 == this.X;
            if (z3) {
                l1.e eVar = l1.e.f2921a;
                c3.b.d(textView, "textView");
                Context O = O();
                eVar.getClass();
                int c = l1.e.c(O);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(textView.getResources().getDisplayMetrics().density * 12.0f);
                gradientDrawable.setColor(c);
                textView.setBackground(gradientDrawable);
            } else {
                textView.setBackgroundResource(2131165279);
            }
            textView.setTextColor(x.a.a(O(), z3 ? 2131034152 : 2131034219));
        }
    }

    @Override // androidx.fragment.app.n
    public final View v(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c3.b.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(2131427382, viewGroup, false);
        int i4 = 2131230807;
        Button button = (Button) s.t(inflate, 2131230807);
        if (button != null) {
            i4 = 2131230826;
            MaterialButton materialButton = (MaterialButton) s.t(inflate, 2131230826);
            if (materialButton != null) {
                i4 = 2131230977;
                LinearLayout linearLayout = (LinearLayout) s.t(inflate, 2131230977);
                if (linearLayout != null) {
                    i4 = 2131230978;
                    if (((LinearLayout) s.t(inflate, 2131230978)) != null) {
                        i4 = 2131230985;
                        if (((LinearLayout) s.t(inflate, 2131230985)) != null) {
                            i4 = 2131231094;
                            RecyclerView recyclerView = (RecyclerView) s.t(inflate, 2131231094);
                            if (recyclerView != null) {
                                i4 = 2131231226;
                                TextView textView = (TextView) s.t(inflate, 2131231226);
                                if (textView != null) {
                                    i4 = 2131231228;
                                    TextView textView2 = (TextView) s.t(inflate, 2131231228);
                                    if (textView2 != null) {
                                        i4 = 2131231229;
                                        TextView textView3 = (TextView) s.t(inflate, 2131231229);
                                        if (textView3 != null) {
                                            i4 = 2131231230;
                                            TextView textView4 = (TextView) s.t(inflate, 2131231230);
                                            if (textView4 != null) {
                                                i4 = 2131231231;
                                                TextView textView5 = (TextView) s.t(inflate, 2131231231);
                                                if (textView5 != null) {
                                                    i4 = 2131231232;
                                                    TextView textView6 = (TextView) s.t(inflate, 2131231232);
                                                    if (textView6 != null) {
                                                        i4 = 2131231233;
                                                        TextView textView7 = (TextView) s.t(inflate, 2131231233);
                                                        if (textView7 != null) {
                                                            i4 = 2131231234;
                                                            TextView textView8 = (TextView) s.t(inflate, 2131231234);
                                                            if (textView8 != null) {
                                                                i4 = 2131231235;
                                                                TextView textView9 = (TextView) s.t(inflate, 2131231235);
                                                                if (textView9 != null) {
                                                                    i4 = 2131231238;
                                                                    if (((TextView) s.t(inflate, 2131231238)) != null) {
                                                                        i4 = 2131231239;
                                                                        if (((TextView) s.t(inflate, 2131231239)) != null) {
                                                                            LinearLayout linearLayout2 = (LinearLayout) inflate;
                                                                            this.U = new f(linearLayout2, button, materialButton, linearLayout, recyclerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
                                                                            c3.b.d(linearLayout2, "binding.root");
                                                                            return linearLayout2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i4)));
    }

    @Override // androidx.fragment.app.n
    public final void w() {
        this.E = true;
        this.U = null;
    }
}
