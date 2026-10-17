package v2;

import java.util.Iterator;
import java.util.List;

@z2.b(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, 40, 49, 55, 58}, m = "invokeSuspend")
/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class o extends z2.e implements b3.c<h3.d<? super List<Object>>, x2.d<? super u2.d>, Object> {

    /* renamed from: d, reason: collision with root package name */
    public Object f3829d;

    /* renamed from: e, reason: collision with root package name */
    public Iterator f3830e;

    /* renamed from: f, reason: collision with root package name */
    public int f3831f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f3832h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f3833i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3834j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Iterator<Object> f3835k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f3836l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f3837m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(int i4, int i5, Iterator<Object> it, boolean z3, boolean z4, x2.d<? super o> dVar) {
        super(dVar);
        this.f3833i = i4;
        this.f3834j = i5;
        this.f3835k = it;
        this.f3836l = z3;
        this.f3837m = z4;
    }

    @Override // b3.c
    public final Object b(h3.d<? super List<Object>> dVar, x2.d<? super u2.d> dVar2) {
        o oVar = new o(this.f3833i, this.f3834j, this.f3835k, this.f3836l, this.f3837m, dVar2);
        oVar.f3832h = dVar;
        return oVar.e(u2.d.f3706a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x018a -> B:12:0x018d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0156 -> B:30:0x0159). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x00a1 -> B:68:0x00a4). Please report as a decompilation issue!!! */
    @Override // z2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v2.o.e(java.lang.Object):java.lang.Object");
    }
}
