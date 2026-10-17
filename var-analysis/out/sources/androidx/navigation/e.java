package androidx.navigation;

import android.os.Bundle;
import androidx.lifecycle.d;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e implements androidx.lifecycle.h, androidx.lifecycle.s, androidx.savedstate.c {
    public final i c;

    /* renamed from: d, reason: collision with root package name */
    public Bundle f1124d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.i f1125e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.savedstate.b f1126f;
    public final UUID g;

    /* renamed from: h, reason: collision with root package name */
    public d.c f1127h;

    /* renamed from: i, reason: collision with root package name */
    public d.c f1128i;

    /* renamed from: j, reason: collision with root package name */
    public final g f1129j;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1130a;

        static {
            int[] iArr = new int[d.b.values().length];
            f1130a = iArr;
            try {
                iArr[d.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1130a[d.b.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1130a[d.b.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1130a[d.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1130a[d.b.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1130a[d.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1130a[d.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public e(i iVar, Bundle bundle, androidx.lifecycle.h hVar, g gVar) {
        this(iVar, bundle, hVar, gVar, UUID.randomUUID(), null);
    }

    public e(i iVar, Bundle bundle, androidx.lifecycle.h hVar, g gVar, UUID uuid, Bundle bundle2) {
        this.f1125e = new androidx.lifecycle.i(this);
        androidx.savedstate.b bVar = new androidx.savedstate.b(this);
        this.f1126f = bVar;
        this.f1127h = d.c.CREATED;
        this.f1128i = d.c.RESUMED;
        this.g = uuid;
        this.c = iVar;
        this.f1124d = bundle;
        this.f1129j = gVar;
        bVar.a(bundle2);
        if (hVar != null) {
            this.f1127h = hVar.j().f1089b;
        }
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a b() {
        return this.f1126f.f1561b;
    }

    public final void c() {
        this.f1125e.g(this.f1127h.ordinal() < this.f1128i.ordinal() ? this.f1127h : this.f1128i);
    }

    @Override // androidx.lifecycle.s
    public final androidx.lifecycle.r g() {
        g gVar = this.f1129j;
        if (gVar == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        HashMap<UUID, androidx.lifecycle.r> hashMap = gVar.f1143b;
        UUID uuid = this.g;
        androidx.lifecycle.r rVar = hashMap.get(uuid);
        if (rVar != null) {
            return rVar;
        }
        androidx.lifecycle.r rVar2 = new androidx.lifecycle.r();
        hashMap.put(uuid, rVar2);
        return rVar2;
    }

    @Override // androidx.lifecycle.h
    public final androidx.lifecycle.i j() {
        return this.f1125e;
    }
}
