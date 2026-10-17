package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.navigation.s;
import d.p;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class AlertController {

    /* renamed from: a, reason: collision with root package name */
    public final Context f90a;

    /* renamed from: b, reason: collision with root package name */
    public final p f91b;
    public final Window c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f92d;

    /* renamed from: e, reason: collision with root package name */
    public RecycleListView f93e;

    /* renamed from: f, reason: collision with root package name */
    public Button f94f;
    public Button g;

    /* renamed from: h, reason: collision with root package name */
    public Button f95h;

    /* renamed from: i, reason: collision with root package name */
    public NestedScrollView f96i;

    /* renamed from: k, reason: collision with root package name */
    public Drawable f98k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f99l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f100m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f101n;
    public View o;

    /* renamed from: p, reason: collision with root package name */
    public ListAdapter f102p;

    /* renamed from: r, reason: collision with root package name */
    public final int f104r;

    /* renamed from: s, reason: collision with root package name */
    public final int f105s;
    public final int t;

    /* renamed from: u, reason: collision with root package name */
    public final int f106u;
    public final boolean v;

    /* renamed from: w, reason: collision with root package name */
    public final c f107w;

    /* renamed from: j, reason: collision with root package name */
    public int f97j = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f103q = -1;

    /* renamed from: x, reason: collision with root package name */
    public final a f108x = new a();

    public static class RecycleListView extends ListView {
        public final int c;

        /* renamed from: d, reason: collision with root package name */
        public final int f109d;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.A);
            this.f109d = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.c = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AlertController alertController = AlertController.this;
            Button button = alertController.f94f;
            Button button2 = alertController.g;
            Button button3 = alertController.f95h;
            alertController.f107w.obtainMessage(1, alertController.f91b).sendToTarget();
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final Context f110a;

        /* renamed from: b, reason: collision with root package name */
        public final LayoutInflater f111b;
        public Drawable c;

        /* renamed from: d, reason: collision with root package name */
        public CharSequence f112d;

        /* renamed from: e, reason: collision with root package name */
        public View f113e;

        /* renamed from: f, reason: collision with root package name */
        public DialogInterface.OnKeyListener f114f;
        public ListAdapter g;

        /* renamed from: h, reason: collision with root package name */
        public DialogInterface.OnClickListener f115h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f116i;

        /* renamed from: j, reason: collision with root package name */
        public int f117j = -1;

        public b(ContextThemeWrapper contextThemeWrapper) {
            this.f110a = contextThemeWrapper;
            this.f111b = (LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater");
        }
    }

    public static final class c extends Handler {

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference<DialogInterface> f118a;

        public c(DialogInterface dialogInterface) {
            this.f118a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i4 = message.what;
            if (i4 == -3 || i4 == -2 || i4 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f118a.get(), message.what);
            } else {
                if (i4 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i4) {
            super(context, i4, R.id.text1, (Object[]) null);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i4) {
            return i4;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, p pVar, Window window) {
        this.f90a = context;
        this.f91b = pVar;
        this.c = window;
        this.f107w = new c(pVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, s.f1214m, 2130903080, 0);
        this.f104r = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f105s = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.t = obtainStyledAttributes.getResourceId(7, 0);
        this.f106u = obtainStyledAttributes.getResourceId(3, 0);
        this.v = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        pVar.a().q(1);
    }

    public static void a(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
