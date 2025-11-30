package com.moneyfarm.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleProgressBar.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0012J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010 \u001a\u00020\u001aJ\u0016\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010!\u001a\u00020\nJ\u001a\u0010\"\u001a\u00020\u001a2\b\b\u0001\u0010#\u001a\u00020\n2\b\b\u0001\u0010$\u001a\u00020\nR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/views/SimpleProgressBar;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "paint", "Landroid/graphics/Paint;", "getPaint$app_playStoreRelease", "()Landroid/graphics/Paint;", "bgColor", "progress", "", "animator", "Landroid/animation/ObjectAnimator;", "getAnimator$annotations", "()V", "duration", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "setProgress", "getProgress", "animateProgress", "resetProgress", "max", "setColors", "barColorRes", "bgColorRes", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SimpleProgressBar extends View {
    public static final int $stable = 8;
    private final ObjectAnimator animator;
    private int bgColor;
    private final long duration;
    private final Paint paint;
    private float progress;

    private static /* synthetic */ void getAnimator$annotations() {
    }

    public SimpleProgressBar(Context context) {
        super(context);
        this.paint = new Paint();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", 0.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        this.animator = ofFloat;
        this.duration = ofFloat.getDuration();
    }

    public SimpleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.paint = new Paint();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", 0.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        this.animator = ofFloat;
        this.duration = ofFloat.getDuration();
    }

    public SimpleProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.paint = new Paint();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", 0.0f);
        Intrinsics.checkNotNullExpressionValue(ofFloat, "ofFloat(...)");
        this.animator = ofFloat;
        this.duration = ofFloat.getDuration();
    }

    /* renamed from: getPaint$app_playStoreRelease, reason: from getter */
    public final Paint getPaint() {
        return this.paint;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawColor(this.bgColor, PorterDuff.Mode.SRC);
        canvas.drawRect(0.0f, 0.0f, getWidth() * this.progress, getHeight(), this.paint);
    }

    public final void setProgress(float progress) {
        this.progress = progress;
        invalidate();
    }

    public final float getProgress() {
        return this.progress;
    }

    private final void animateProgress(float progress) {
        this.animator.setFloatValues(progress);
        this.animator.setDuration(this.duration);
        this.animator.start();
    }

    public final void resetProgress() {
        this.animator.setFloatValues(0.0f);
        this.animator.setDuration(0L);
        this.animator.start();
    }

    public final void animateProgress(int progress, int max) {
        animateProgress((progress <= 0 || max <= 0) ? 0.0f : progress / max);
    }

    public final void setColors(int barColorRes, int bgColorRes) {
        Paint paint = this.paint;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setColor(DSExtensionsKt.tokenToColor(context, barColorRes));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.bgColor = DSExtensionsKt.tokenToColor(context2, bgColorRes);
    }
}
