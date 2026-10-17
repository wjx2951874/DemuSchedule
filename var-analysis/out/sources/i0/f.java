package i0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final c f2665a;

    public static final class a implements c {

        /* renamed from: a, reason: collision with root package name */
        public final InputContentInfo f2666a;

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f2666a = new InputContentInfo(uri, clipDescription, uri2);
        }

        public a(Object obj) {
            this.f2666a = (InputContentInfo) obj;
        }

        @Override // i0.f.c
        public final void a() {
            this.f2666a.requestPermission();
        }

        @Override // i0.f.c
        public final Uri b() {
            Uri linkUri;
            linkUri = this.f2666a.getLinkUri();
            return linkUri;
        }

        @Override // i0.f.c
        public final ClipDescription c() {
            ClipDescription description;
            description = this.f2666a.getDescription();
            return description;
        }

        @Override // i0.f.c
        public final Object d() {
            return this.f2666a;
        }

        @Override // i0.f.c
        public final Uri e() {
            Uri contentUri;
            contentUri = this.f2666a.getContentUri();
            return contentUri;
        }
    }

    public static final class b implements c {

        /* renamed from: a, reason: collision with root package name */
        public final Uri f2667a;

        /* renamed from: b, reason: collision with root package name */
        public final ClipDescription f2668b;
        public final Uri c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f2667a = uri;
            this.f2668b = clipDescription;
            this.c = uri2;
        }

        @Override // i0.f.c
        public final void a() {
        }

        @Override // i0.f.c
        public final Uri b() {
            return this.c;
        }

        @Override // i0.f.c
        public final ClipDescription c() {
            return this.f2668b;
        }

        @Override // i0.f.c
        public final Object d() {
            return null;
        }

        @Override // i0.f.c
        public final Uri e() {
            return this.f2667a;
        }
    }

    public interface c {
        void a();

        Uri b();

        ClipDescription c();

        Object d();

        Uri e();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f2665a = Build.VERSION.SDK_INT >= 25 ? new a(uri, clipDescription, uri2) : new b(uri, clipDescription, uri2);
    }

    public f(a aVar) {
        this.f2665a = aVar;
    }
}
