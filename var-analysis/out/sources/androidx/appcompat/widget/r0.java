package androidx.appcompat.widget;

import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Movie;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.io.InputStream;

/* loaded from: /home/user/Doubao/chats/38447649732000770/band9-schedule/var-analysis/apk/classes.dex */
public class r0 extends Resources {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f590a;

    public r0(Resources resources) {
        super(resources.getAssets(), resources.getDisplayMetrics(), resources.getConfiguration());
        this.f590a = resources;
    }

    @Override // android.content.res.Resources
    public final XmlResourceParser getAnimation(int i4) {
        return this.f590a.getAnimation(i4);
    }

    @Override // android.content.res.Resources
    public final boolean getBoolean(int i4) {
        return this.f590a.getBoolean(i4);
    }

    @Override // android.content.res.Resources
    public final int getColor(int i4) {
        return this.f590a.getColor(i4);
    }

    @Override // android.content.res.Resources
    public final ColorStateList getColorStateList(int i4) {
        return this.f590a.getColorStateList(i4);
    }

    @Override // android.content.res.Resources
    public final Configuration getConfiguration() {
        return this.f590a.getConfiguration();
    }

    @Override // android.content.res.Resources
    public final float getDimension(int i4) {
        return this.f590a.getDimension(i4);
    }

    @Override // android.content.res.Resources
    public final int getDimensionPixelOffset(int i4) {
        return this.f590a.getDimensionPixelOffset(i4);
    }

    @Override // android.content.res.Resources
    public final int getDimensionPixelSize(int i4) {
        return this.f590a.getDimensionPixelSize(i4);
    }

    @Override // android.content.res.Resources
    public final DisplayMetrics getDisplayMetrics() {
        return this.f590a.getDisplayMetrics();
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i4) {
        return this.f590a.getDrawable(i4);
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawable(int i4, Resources.Theme theme) {
        Drawable drawable;
        drawable = this.f590a.getDrawable(i4, theme);
        return drawable;
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawableForDensity(int i4, int i5) {
        return this.f590a.getDrawableForDensity(i4, i5);
    }

    @Override // android.content.res.Resources
    public final Drawable getDrawableForDensity(int i4, int i5, Resources.Theme theme) {
        Drawable drawableForDensity;
        drawableForDensity = this.f590a.getDrawableForDensity(i4, i5, theme);
        return drawableForDensity;
    }

    @Override // android.content.res.Resources
    public final float getFraction(int i4, int i5, int i6) {
        return this.f590a.getFraction(i4, i5, i6);
    }

    @Override // android.content.res.Resources
    public final int getIdentifier(String str, String str2, String str3) {
        return this.f590a.getIdentifier(str, str2, str3);
    }

    @Override // android.content.res.Resources
    public final int[] getIntArray(int i4) {
        return this.f590a.getIntArray(i4);
    }

    @Override // android.content.res.Resources
    public final int getInteger(int i4) {
        return this.f590a.getInteger(i4);
    }

    @Override // android.content.res.Resources
    public final XmlResourceParser getLayout(int i4) {
        return this.f590a.getLayout(i4);
    }

    @Override // android.content.res.Resources
    public final Movie getMovie(int i4) {
        return this.f590a.getMovie(i4);
    }

    @Override // android.content.res.Resources
    public final String getQuantityString(int i4, int i5) {
        return this.f590a.getQuantityString(i4, i5);
    }

    @Override // android.content.res.Resources
    public final String getQuantityString(int i4, int i5, Object... objArr) {
        return this.f590a.getQuantityString(i4, i5, objArr);
    }

    @Override // android.content.res.Resources
    public final CharSequence getQuantityText(int i4, int i5) {
        return this.f590a.getQuantityText(i4, i5);
    }

    @Override // android.content.res.Resources
    public final String getResourceEntryName(int i4) {
        return this.f590a.getResourceEntryName(i4);
    }

    @Override // android.content.res.Resources
    public final String getResourceName(int i4) {
        return this.f590a.getResourceName(i4);
    }

    @Override // android.content.res.Resources
    public final String getResourcePackageName(int i4) {
        return this.f590a.getResourcePackageName(i4);
    }

    @Override // android.content.res.Resources
    public final String getResourceTypeName(int i4) {
        return this.f590a.getResourceTypeName(i4);
    }

    @Override // android.content.res.Resources
    public final String getString(int i4) {
        return this.f590a.getString(i4);
    }

    @Override // android.content.res.Resources
    public final String getString(int i4, Object... objArr) {
        return this.f590a.getString(i4, objArr);
    }

    @Override // android.content.res.Resources
    public final String[] getStringArray(int i4) {
        return this.f590a.getStringArray(i4);
    }

    @Override // android.content.res.Resources
    public final CharSequence getText(int i4) {
        return this.f590a.getText(i4);
    }

    @Override // android.content.res.Resources
    public final CharSequence getText(int i4, CharSequence charSequence) {
        return this.f590a.getText(i4, charSequence);
    }

    @Override // android.content.res.Resources
    public final CharSequence[] getTextArray(int i4) {
        return this.f590a.getTextArray(i4);
    }

    @Override // android.content.res.Resources
    public final void getValue(int i4, TypedValue typedValue, boolean z3) {
        this.f590a.getValue(i4, typedValue, z3);
    }

    @Override // android.content.res.Resources
    public final void getValue(String str, TypedValue typedValue, boolean z3) {
        this.f590a.getValue(str, typedValue, z3);
    }

    @Override // android.content.res.Resources
    public final void getValueForDensity(int i4, int i5, TypedValue typedValue, boolean z3) {
        this.f590a.getValueForDensity(i4, i5, typedValue, z3);
    }

    @Override // android.content.res.Resources
    public final XmlResourceParser getXml(int i4) {
        return this.f590a.getXml(i4);
    }

    @Override // android.content.res.Resources
    public final TypedArray obtainAttributes(AttributeSet attributeSet, int[] iArr) {
        return this.f590a.obtainAttributes(attributeSet, iArr);
    }

    @Override // android.content.res.Resources
    public final TypedArray obtainTypedArray(int i4) {
        return this.f590a.obtainTypedArray(i4);
    }

    @Override // android.content.res.Resources
    public final InputStream openRawResource(int i4) {
        return this.f590a.openRawResource(i4);
    }

    @Override // android.content.res.Resources
    public final InputStream openRawResource(int i4, TypedValue typedValue) {
        return this.f590a.openRawResource(i4, typedValue);
    }

    @Override // android.content.res.Resources
    public final AssetFileDescriptor openRawResourceFd(int i4) {
        return this.f590a.openRawResourceFd(i4);
    }

    @Override // android.content.res.Resources
    public final void parseBundleExtra(String str, AttributeSet attributeSet, Bundle bundle) {
        this.f590a.parseBundleExtra(str, attributeSet, bundle);
    }

    @Override // android.content.res.Resources
    public final void parseBundleExtras(XmlResourceParser xmlResourceParser, Bundle bundle) {
        this.f590a.parseBundleExtras(xmlResourceParser, bundle);
    }

    @Override // android.content.res.Resources
    public final void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        super.updateConfiguration(configuration, displayMetrics);
        Resources resources = this.f590a;
        if (resources != null) {
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }
}
