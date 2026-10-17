package com.xiaomi.xms.wearable;

import android.util.ArrayMap;
import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.OnDataChangedListener;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class g extends t2.h<Void> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DataItem f2157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2159f;

    public g(d dVar, DataItem dataItem, String str) {
        this.f2159f = dVar;
        this.f2157d = dataItem;
        this.f2158e = str;
    }

    @Override // t2.h
    public final void a() {
        d dVar = this.f2159f;
        ArrayMap<Integer, OnDataChangedListener> arrayMap = dVar.f2143i;
        DataItem dataItem = this.f2157d;
        arrayMap.remove(Integer.valueOf(dataItem.getType()));
        dVar.f2140e.g(this.f2158e, dataItem);
        this.c.b(null);
    }
}
