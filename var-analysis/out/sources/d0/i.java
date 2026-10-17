package d0;

import d0.j;
import java.util.ArrayList;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i implements f0.a<j.a> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2330a;

    public i(String str) {
        this.f2330a = str;
    }

    @Override // f0.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(j.a aVar) {
        synchronized (j.c) {
            n.h<String, ArrayList<f0.a<j.a>>> hVar = j.f2333d;
            ArrayList<f0.a<j.a>> orDefault = hVar.getOrDefault(this.f2330a, null);
            if (orDefault == null) {
                return;
            }
            hVar.remove(this.f2330a);
            for (int i4 = 0; i4 < orDefault.size(); i4++) {
                orDefault.get(i4).accept(aVar);
            }
        }
    }
}
