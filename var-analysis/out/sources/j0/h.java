package j0;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import g0.n;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class h implements n {
    public static void b(Editable editable, CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, max2);
        editable.replace(max, max2, charSequence);
    }

    @Override // g0.n
    public final g0.c a(View view, g0.c cVar) {
        CharSequence coerceToStyledText;
        CharSequence coerceToStyledText2;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Log.d("ReceiveContent", "onReceive: " + cVar);
        }
        int i4 = cVar.f2479b;
        if (i4 == 2) {
            return cVar;
        }
        TextView textView = (TextView) view;
        int i5 = 0;
        int i6 = cVar.c;
        ClipData clipData = cVar.f2478a;
        if (i4 == 3) {
            Context context = textView.getContext();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            while (i5 < clipData.getItemCount()) {
                ClipData.Item itemAt = clipData.getItemAt(i5);
                if ((i6 & 1) != 0) {
                    coerceToStyledText2 = itemAt.coerceToText(context);
                    if (coerceToStyledText2 instanceof Spanned) {
                        coerceToStyledText2 = coerceToStyledText2.toString();
                    }
                } else {
                    coerceToStyledText2 = itemAt.coerceToStyledText(context);
                }
                if (coerceToStyledText2 != null) {
                    spannableStringBuilder.append(coerceToStyledText2);
                }
                i5++;
            }
            b((Editable) textView.getText(), spannableStringBuilder);
            return null;
        }
        Editable editable = (Editable) textView.getText();
        Context context2 = textView.getContext();
        boolean z3 = false;
        while (i5 < clipData.getItemCount()) {
            ClipData.Item itemAt2 = clipData.getItemAt(i5);
            if ((i6 & 1) != 0) {
                coerceToStyledText = itemAt2.coerceToText(context2);
                if (coerceToStyledText instanceof Spanned) {
                    coerceToStyledText = coerceToStyledText.toString();
                }
            } else {
                coerceToStyledText = itemAt2.coerceToStyledText(context2);
            }
            if (coerceToStyledText != null) {
                if (z3) {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), coerceToStyledText);
                } else {
                    b(editable, coerceToStyledText);
                    z3 = true;
                }
            }
            i5++;
        }
        return null;
    }
}
