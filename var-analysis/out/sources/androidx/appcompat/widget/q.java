package androidx.appcompat.widget;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class q {
    public static final int[] c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* renamed from: a, reason: collision with root package name */
    public final ProgressBar f578a;

    /* renamed from: b, reason: collision with root package name */
    public Bitmap f579b;

    public q(ProgressBar progressBar) {
        this.f578a = progressBar;
    }

    public void a(AttributeSet attributeSet, int i4) {
        ProgressBar progressBar = this.f578a;
        a1 m4 = a1.m(progressBar.getContext(), attributeSet, c, i4);
        Drawable f4 = m4.f(0);
        if (f4 != null) {
            if (f4 instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) f4;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i5 = 0; i5 < numberOfFrames; i5++) {
                    Drawable b4 = b(animationDrawable.getFrame(i5), true);
                    b4.setLevel(10000);
                    animationDrawable2.addFrame(b4, animationDrawable.getDuration(i5));
                }
                animationDrawable2.setLevel(10000);
                f4 = animationDrawable2;
            }
            progressBar.setIndeterminateDrawable(f4);
        }
        Drawable f5 = m4.f(1);
        if (f5 != null) {
            progressBar.setProgressDrawable(b(f5, false));
        }
        m4.n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Drawable b(Drawable drawable, boolean z3) {
        if (drawable instanceof a0.f) {
            a0.f fVar = (a0.f) drawable;
            Drawable a4 = fVar.a();
            if (a4 != null) {
                fVar.b(b(a4, z3));
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i4 = 0; i4 < numberOfLayers; i4++) {
                    int id = layerDrawable.getId(i4);
                    drawableArr[i4] = b(layerDrawable.getDrawable(i4), id == 16908301 || id == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i5 = 0; i5 < numberOfLayers; i5++) {
                    layerDrawable2.setId(i5, layerDrawable.getId(i5));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f579b == null) {
                    this.f579b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z3 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
