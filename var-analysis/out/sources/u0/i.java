package u0;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public final class i {
    public static <T> ObjectAnimator a(T t, Property<T, PointF> property, Path path) {
        ObjectAnimator ofObject;
        if (Build.VERSION.SDK_INT < 21) {
            return ObjectAnimator.ofFloat(t, new j(property, path), 0.0f, 1.0f);
        }
        ofObject = ObjectAnimator.ofObject(t, (Property<Object, V>) property, (TypeConverter) null, path);
        return ofObject;
    }
}
