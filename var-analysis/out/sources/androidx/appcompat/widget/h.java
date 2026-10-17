package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h extends CheckedTextView {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f506d = {R.attr.checkMark};
    public final a0 c;

    public h(Context context, AttributeSet attributeSet) {
        super(x0.a(context), attributeSet, R.attr.checkedTextViewStyle);
        v0.a(this, getContext());
        a0 a0Var = new a0(this);
        this.c = a0Var;
        a0Var.d(attributeSet, R.attr.checkedTextViewStyle);
        a0Var.b();
        a1 m4 = a1.m(getContext(), attributeSet, f506d, R.attr.checkedTextViewStyle);
        setCheckMarkDrawable(m4.e(0));
        m4.n();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a0 a0Var = this.c;
        if (a0Var != null) {
            a0Var.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        androidx.navigation.s.x(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i4) {
        setCheckMarkDrawable(e.a.c(getContext(), i4));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(j0.g.f(callback, this));
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i4) {
        super.setTextAppearance(context, i4);
        a0 a0Var = this.c;
        if (a0Var != null) {
            a0Var.e(context, i4);
        }
    }
}
