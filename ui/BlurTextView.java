package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurTextView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bJ!\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0014J\b\u0010\u001d\u001a\u00020\u0012H\u0014J\b\u0010\u001e\u001a\u00020\u0012H\u0014J\b\u0010\u001f\u001a\u00020\u0012H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/ui/BlurTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBlurEnabled", "", "mBlurSupportEnabled", "setBlurSupport", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "setTextSize", RRWebVideoEvent.JsonKeys.SIZE, "", "setTextAppearance", "resId", "setBlur", "setText", "text", "", "blurEnabled", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "renderBlur", "getLeftFadingEdgeStrength", "getRightFadingEdgeStrength", "getTopFadingEdgeStrength", "getBottomFadingEdgeStrength", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BlurTextView extends AppCompatTextView {
    public static final int $stable = 8;
    private boolean mBlurEnabled;
    private boolean mBlurSupportEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BlurTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayerType(1, null);
    }

    public /* synthetic */ BlurTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setBlurSupport(boolean enabled) {
        this.mBlurSupportEnabled = enabled;
        renderBlur();
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
        super.setTextSize(size);
        renderBlur();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, resId);
        renderBlur();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) {
        super.setTextAppearance(resId);
        renderBlur();
    }

    public final void setBlur(boolean enabled) {
        this.mBlurEnabled = enabled;
        renderBlur();
    }

    public static /* synthetic */ void setText$default(BlurTextView blurTextView, String str, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        blurTextView.setText(str, bool);
    }

    public final void setText(String text, Boolean blurEnabled) {
        super.setText(text);
        setBlur(blurEnabled != null ? blurEnabled.booleanValue() : this.mBlurEnabled);
    }

    private final void renderBlur() {
        BlurMaskFilter blurMaskFilter;
        TextPaint paint = getPaint();
        if (this.mBlurEnabled && this.mBlurSupportEnabled) {
            setHorizontalFadingEdgeEnabled(true);
            setVerticalFadingEdgeEnabled(true);
            setFadingEdgeLength((int) (getTextSize() * 0.5f));
            blurMaskFilter = new BlurMaskFilter(getTextSize() * 0.4f, BlurMaskFilter.Blur.NORMAL);
        } else {
            setHorizontalFadingEdgeEnabled(false);
            setVerticalFadingEdgeEnabled(false);
            setFadingEdgeLength(0);
            blurMaskFilter = null;
        }
        paint.setMaskFilter(blurMaskFilter);
    }

    @Override // android.widget.TextView, android.view.View
    protected float getLeftFadingEdgeStrength() {
        return (this.mBlurEnabled && this.mBlurSupportEnabled) ? 1.0f : 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    protected float getRightFadingEdgeStrength() {
        return (this.mBlurEnabled && this.mBlurSupportEnabled) ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        return (this.mBlurEnabled && this.mBlurSupportEnabled) ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        return (this.mBlurEnabled && this.mBlurSupportEnabled) ? 1.0f : 0.0f;
    }
}
