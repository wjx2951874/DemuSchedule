package androidx.lifecycle;

import androidx.lifecycle.d;
import com.xiaomi.xms.wearable.node.DataSubscribeResult;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
class FullLifecycleObserverAdapter implements f {

    /* renamed from: a, reason: collision with root package name */
    public final b f1059a;

    /* renamed from: b, reason: collision with root package name */
    public final f f1060b;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1061a;

        static {
            int[] iArr = new int[d.b.values().length];
            f1061a = iArr;
            try {
                iArr[d.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1061a[d.b.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1061a[d.b.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1061a[d.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1061a[d.b.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1061a[d.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1061a[d.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(b bVar, f fVar) {
        this.f1059a = bVar;
        this.f1060b = fVar;
    }

    @Override // androidx.lifecycle.f
    public final void c(h hVar, d.b bVar) {
        int i4 = a.f1061a[bVar.ordinal()];
        b bVar2 = this.f1059a;
        switch (i4) {
            case 1:
                bVar2.a();
                break;
            case 2:
                bVar2.f();
                break;
            case 3:
                bVar2.b();
                break;
            case DataSubscribeResult.RESULT_WARNING_ACTIVE_HEART_RATE_LOW /* 4 */:
                bVar2.e();
                break;
            case 5:
                bVar2.d();
                break;
            case 6:
                bVar2.g();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        f fVar = this.f1060b;
        if (fVar != null) {
            fVar.c(hVar, bVar);
        }
    }
}
