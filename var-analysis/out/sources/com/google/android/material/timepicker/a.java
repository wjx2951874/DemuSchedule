package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ ClockFaceView c;

    public a(ClockFaceView clockFaceView) {
        this.c = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.c;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f2096x.f2099d) - clockFaceView.E;
        if (height != clockFaceView.v) {
            clockFaceView.v = height;
            clockFaceView.h();
            int i4 = clockFaceView.v;
            ClockHandView clockHandView = clockFaceView.f2096x;
            clockHandView.f2106l = i4;
            clockHandView.invalidate();
        }
        return true;
    }
}
