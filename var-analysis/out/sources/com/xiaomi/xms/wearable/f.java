package com.xiaomi.xms.wearable;

import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.OnDataChangedListener;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class f extends t2.h<Void> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DataItem f2155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OnDataChangedListener f2156f;
    public final /* synthetic */ d g;

    public f(d dVar, String str, DataItem dataItem, OnDataChangedListener onDataChangedListener) {
        this.g = dVar;
        this.f2154d = str;
        this.f2155e = dataItem;
        this.f2156f = onDataChangedListener;
    }

    @Override // t2.h
    public final void a() {
        d dVar = this.g;
        b bVar = dVar.f2140e;
        String str = this.f2154d;
        DataItem dataItem = this.f2155e;
        bVar.l(str, dataItem, dVar.f2142h);
        dVar.f2143i.put(Integer.valueOf(dataItem.getType()), this.f2156f);
        this.c.b(null);
    }
}
