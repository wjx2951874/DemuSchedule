package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class d extends View {
    public int c;

    /* renamed from: d, reason: collision with root package name */
    public View f775d;

    /* renamed from: e, reason: collision with root package name */
    public int f776e;

    public View getContent() {
        return this.f775d;
    }

    public int getEmptyVisibility() {
        return this.f776e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int height = rect.height();
            int width = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((width / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (height / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i4) {
        View findViewById;
        if (this.c == i4) {
            return;
        }
        View view = this.f775d;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.a) this.f775d.getLayoutParams()).f663a0 = false;
            this.f775d = null;
        }
        this.c = i4;
        if (i4 == -1 || (findViewById = ((View) getParent()).findViewById(i4)) == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i4) {
        this.f776e = i4;
    }
}
