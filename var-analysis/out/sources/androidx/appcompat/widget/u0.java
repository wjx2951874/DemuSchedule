package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class u0 extends k0.c implements View.OnClickListener {

    /* renamed from: z, reason: collision with root package name */
    public static final /* synthetic */ int f598z = 0;

    /* renamed from: m, reason: collision with root package name */
    public final SearchView f599m;

    /* renamed from: n, reason: collision with root package name */
    public final SearchableInfo f600n;
    public final Context o;

    /* renamed from: p, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f601p;

    /* renamed from: q, reason: collision with root package name */
    public final int f602q;

    /* renamed from: r, reason: collision with root package name */
    public int f603r;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f604s;
    public int t;

    /* renamed from: u, reason: collision with root package name */
    public int f605u;
    public int v;

    /* renamed from: w, reason: collision with root package name */
    public int f606w;

    /* renamed from: x, reason: collision with root package name */
    public int f607x;

    /* renamed from: y, reason: collision with root package name */
    public int f608y;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final TextView f609a;

        /* renamed from: b, reason: collision with root package name */
        public final TextView f610b;
        public final ImageView c;

        /* renamed from: d, reason: collision with root package name */
        public final ImageView f611d;

        /* renamed from: e, reason: collision with root package name */
        public final ImageView f612e;

        public a(View view) {
            this.f609a = (TextView) view.findViewById(R.id.text1);
            this.f610b = (TextView) view.findViewById(R.id.text2);
            this.c = (ImageView) view.findViewById(R.id.icon1);
            this.f611d = (ImageView) view.findViewById(R.id.icon2);
            this.f612e = (ImageView) view.findViewById(2131230909);
        }
    }

    public u0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout());
        this.f603r = 1;
        this.t = -1;
        this.f605u = -1;
        this.v = -1;
        this.f606w = -1;
        this.f607x = -1;
        this.f608y = -1;
        this.f599m = searchView;
        this.f600n = searchableInfo;
        this.f602q = searchView.getSuggestionCommitIconResId();
        this.o = context;
        this.f601p = weakHashMap;
    }

    public static String i(Cursor cursor, int i4) {
        if (i4 == -1) {
            return null;
        }
        try {
            return cursor.getString(i4);
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e4);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013c  */
    @Override // k0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(android.view.View r22, android.database.Cursor r23) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.u0.b(android.view.View, android.database.Cursor):void");
    }

    @Override // k0.a
    public final void c(Cursor cursor) {
        try {
            super.c(cursor);
            if (cursor != null) {
                this.t = cursor.getColumnIndex("suggest_text_1");
                this.f605u = cursor.getColumnIndex("suggest_text_2");
                this.v = cursor.getColumnIndex("suggest_text_2_url");
                this.f606w = cursor.getColumnIndex("suggest_icon_1");
                this.f607x = cursor.getColumnIndex("suggest_icon_2");
                this.f608y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e4) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e4);
        }
    }

    @Override // k0.a
    public final String d(Cursor cursor) {
        String i4;
        String i5;
        if (cursor == null) {
            return null;
        }
        String i6 = i(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (i6 != null) {
            return i6;
        }
        SearchableInfo searchableInfo = this.f600n;
        if (searchableInfo.shouldRewriteQueryFromData() && (i5 = i(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return i5;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (i4 = i(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return i4;
    }

    @Override // k0.a
    public final View e(ViewGroup viewGroup) {
        View inflate = this.f2841l.inflate(this.f2839j, viewGroup, false);
        inflate.setTag(new a(inflate));
        ((ImageView) inflate.findViewById(2131230909)).setImageResource(this.f602q);
        return inflate;
    }

    public final Drawable f(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.o.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable g(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.u0.g(java.lang.String):android.graphics.drawable.Drawable");
    }

    @Override // k0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i4, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View inflate = this.f2841l.inflate(this.f2840k, viewGroup, false);
            if (inflate != null) {
                ((a) inflate.getTag()).f609a.setText(e4.toString());
            }
            return inflate;
        }
    }

    @Override // k0.a, android.widget.Adapter
    public final View getView(int i4, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i4, view, viewGroup);
        } catch (RuntimeException e4) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e4);
            View e5 = e(viewGroup);
            ((a) e5.getTag()).f609a.setText(e4.toString());
            return e5;
        }
    }

    public final Cursor h(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.o.getContentResolver().query(fragment.build(), null, suggestSelection, strArr, null);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f2832e;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f2832e;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f599m.p((CharSequence) tag);
        }
    }
}
