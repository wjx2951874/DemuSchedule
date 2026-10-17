package com.xiaomi.xms.wearable;

import android.os.Bundle;
import com.xiaomi.xms.wearable.exception.ExceptionUtil;
import com.xiaomi.xms.wearable.node.DataItem;
import com.xiaomi.xms.wearable.node.DataQueryResult;
import com.xiaomi.xms.wearable.node.IDataCallback;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class e extends t2.h<DataQueryResult> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f2150d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DataItem f2151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f2152f;

    public class a extends IDataCallback.Stub {
        public a() {
        }

        @Override // com.xiaomi.xms.wearable.node.IDataCallback
        public final void onFailure(Status status) {
            Exception convertStatusToException = ExceptionUtil.convertStatusToException(status);
            e eVar = e.this;
            if (convertStatusToException != null) {
                eVar.c.a(convertStatusToException);
            } else {
                eVar.c.a(new Exception("query failed"));
            }
        }

        @Override // com.xiaomi.xms.wearable.node.IDataCallback
        public final void onResult(DataItem dataItem, Bundle bundle) {
            DataQueryResult dataQueryResult = new DataQueryResult();
            if (dataItem.getType() == DataItem.ITEM_CONNECTION.getType()) {
                dataQueryResult.isConnected = bundle.getInt(DataItem.KEY_CONNECTION_STATUS, 0) == 1;
            } else if (dataItem.getType() == DataItem.ITEM_CHARGING.getType()) {
                dataQueryResult.isCharging = bundle.getBoolean(DataItem.KEY_CHARGING_STATUS);
            } else if (dataItem.getType() == DataItem.ITEM_SLEEP.getType()) {
                dataQueryResult.isSleeping = bundle.getBoolean(DataItem.KEY_SLEEP_STATUS);
            } else if (dataItem.getType() == DataItem.ITEM_WEARING.getType()) {
                dataQueryResult.isWearing = bundle.getBoolean(DataItem.KEY_WEARING_STATUS);
            } else if (dataItem.getType() == DataItem.ITEM_BATTERY.getType()) {
                dataQueryResult.battery = bundle.getInt(DataItem.KEY_BATTERY_STATUS);
            }
            e.this.c.b(dataQueryResult);
        }
    }

    public e(d dVar, DataItem dataItem, String str) {
        this.f2152f = dVar;
        this.f2150d = str;
        this.f2151e = dataItem;
    }

    @Override // t2.h
    public final void a() {
        this.f2152f.f2140e.f(this.f2150d, this.f2151e, new a());
    }
}
