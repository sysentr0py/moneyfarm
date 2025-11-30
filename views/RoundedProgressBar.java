package com.moneyfarm.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import io.sentry.Session;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundedProgressBar.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0014J\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0010J\u000e\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 J\u001a\u0010!\u001a\u00020\u00192\b\b\u0001\u0010\"\u001a\u00020\n2\b\b\u0001\u0010#\u001a\u00020\nJ\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0010H\u0002J\u0016\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nJ\u0016\u0010$\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020&2\u0006\u0010%\u001a\u00020&R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/views/RoundedProgressBar;", "Landroid/view/View;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bgPaint", "Landroid/graphics/Paint;", "progressPaint", "progress", "", "animator", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "bgRect", "Landroid/graphics/RectF;", "progressRect", "progressGravity", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "setProgress", "getProgress", "setProgressGravity", "start", "", "setColor", "bgColorRes", "progressColorRes", "animateProgress", "max", "Ljava/math/BigDecimal;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class RoundedProgressBar extends View {
    public static final int $stable = 8;
    private final ObjectAnimator animator;
    private final Paint bgPaint;
    private final RectF bgRect;
    private float progress;
    private int progressGravity;
    private final Paint progressPaint;
    private final RectF progressRect;

    public RoundedProgressBar(Context context) {
        super(context);
        Paint paint = new Paint();
        this.bgPaint = paint;
        Paint paint2 = new Paint();
        this.progressPaint = paint2;
        this.animator = ObjectAnimator.ofFloat(this, "progress", 0.0f);
        this.bgRect = new RectF();
        this.progressRect = new RectF();
        this.progressGravity = GravityCompat.START;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        paint.setColor(DSExtensionsKt.tokenToColor(context2, R.color.SpacePrimaryRegular));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        paint2.setColor(DSExtensionsKt.tokenToColor(context3, R.color.AccentBasePrimaryRegular));
    }

    public RoundedProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.bgPaint = paint;
        Paint paint2 = new Paint();
        this.progressPaint = paint2;
        this.animator = ObjectAnimator.ofFloat(this, "progress", 0.0f);
        this.bgRect = new RectF();
        this.progressRect = new RectF();
        this.progressGravity = GravityCompat.START;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        paint.setColor(DSExtensionsKt.tokenToColor(context2, R.color.SpacePrimaryRegular));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        paint2.setColor(DSExtensionsKt.tokenToColor(context3, R.color.AccentBasePrimaryRegular));
    }

    public RoundedProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.bgPaint = paint;
        Paint paint2 = new Paint();
        this.progressPaint = paint2;
        this.animator = ObjectAnimator.ofFloat(this, "progress", 0.0f);
        this.bgRect = new RectF();
        this.progressRect = new RectF();
        this.progressGravity = GravityCompat.START;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        paint.setColor(DSExtensionsKt.tokenToColor(context2, R.color.SpacePrimaryRegular));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        paint2.setColor(DSExtensionsKt.tokenToColor(context3, R.color.AccentBasePrimaryRegular));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth();
        float height = getHeight();
        this.bgRect.set(0.0f, 0.0f, width, height);
        if (this.progressGravity == 8388611) {
            this.progressRect.set(0.0f, 0.0f, width * this.progress, height);
        } else {
            this.progressRect.set(width - (this.progress * width), 0.0f, width, height);
        }
        float f = height / 2;
        canvas.drawRoundRect(this.bgRect, f, f, this.bgPaint);
        canvas.drawRoundRect(this.progressRect, f, f, this.progressPaint);
    }

    public final void setProgress(float progress) {
        this.progress = progress;
        invalidate();
    }

    public final float getProgress() {
        return this.progress;
    }

    public final void setProgressGravity(boolean start) {
        this.progressGravity = start ? GravityCompat.START : GravityCompat.END;
        invalidate();
    }

    public final void setColor(int bgColorRes, int progressColorRes) {
        Paint paint = this.bgPaint;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setColor(DSExtensionsKt.tokenToColor(context, bgColorRes));
        Paint paint2 = this.progressPaint;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        paint2.setColor(DSExtensionsKt.tokenToColor(context2, progressColorRes));
        invalidate();
    }

    private final void animateProgress(float progress) {
        this.animator.setFloatValues(progress);
        this.animator.start();
    }

    private final void animateProgress(float progress, float max) {
        float f = 0.0f;
        if (progress > 0.0f && max > 0.0f) {
            f = progress / max;
        }
        animateProgress(f);
    }

    public final void animateProgress(int progress, int max) {
        animateProgress(progress, max);
    }

    public final void animateProgress(BigDecimal progress, BigDecimal max) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(max, "max");
        animateProgress(progress.floatValue(), max.floatValue());
    }
}
