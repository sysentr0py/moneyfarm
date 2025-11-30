package com.moneyfarm.ds;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.utils.TypefaceUtils;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: BadgeDrawable.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0001\u0010\u0019\u001a\u00020\u00052\b\b\u0001\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0005JL\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\f2\b\b\u0001\u0010\u0019\u001a\u00020\u00052\b\b\u0001\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0012\u0010%\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020\u0005H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/moneyfarm/ds/BadgeDrawable;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "badgeMaxChars", "", "mBadgePaint", "Landroid/graphics/Paint;", "mTextPaint", "mTxtRect", "Landroid/graphics/Rect;", "mCount", "", "mWillDraw", "", "mBadgeHeight", "", "mBadgePadding", "mIsLargeVariant", "mBoundsPadding", "setup", "context", "Landroid/content/Context;", "showBadge", "badgeCount", "badgeTextColorRes", "badgeBgColorRes", "badgeTextSizeRes", "largeVariant", "iconPaddingDp", "badgeValue", "draw", "", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "cf", "Landroid/graphics/ColorFilter;", "getOpacity", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BadgeDrawable extends Drawable {
    public static final int $stable = 8;
    private final int badgeMaxChars = 3;
    private float mBadgeHeight;
    private float mBadgePadding;
    private final Paint mBadgePaint;
    private float mBoundsPadding;
    private String mCount;
    private boolean mIsLargeVariant;
    private final Paint mTextPaint;
    private final Rect mTxtRect;
    private boolean mWillDraw;

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "PixelFormat.UNKNOWN", imports = {"android.graphics.PixelFormat"}))
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
    }

    public BadgeDrawable() {
        Paint paint = new Paint();
        this.mBadgePaint = paint;
        Paint paint2 = new Paint();
        this.mTextPaint = paint2;
        this.mTxtRect = new Rect();
        this.mCount = "";
        paint.setColor(-65281);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setColor(-1);
        paint2.setAntiAlias(true);
        paint2.setTextAlign(Paint.Align.CENTER);
    }

    public final Drawable setup(Context context, boolean showBadge, int badgeCount, int badgeTextColorRes, int badgeBgColorRes, int badgeTextSizeRes, boolean largeVariant, int iconPaddingDp) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Integer.MIN_VALUE <= badgeCount && badgeCount < 1) {
            str = "";
        } else if (1 <= badgeCount && badgeCount < 10) {
            str = StringsKt.trim((CharSequence) String.valueOf(badgeCount)).toString();
        } else {
            str = "9+";
        }
        return setup(context, showBadge, str, badgeTextColorRes, badgeBgColorRes, badgeTextSizeRes, largeVariant, iconPaddingDp);
    }

    public final Drawable setup(Context context, boolean showBadge, String badgeValue, int badgeTextColorRes, int badgeBgColorRes, int badgeTextSizeRes, boolean largeVariant, int iconPaddingDp) {
        float dimension;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(badgeValue, "badgeValue");
        this.mCount = StringsKt.take(StringsKt.trim((CharSequence) badgeValue).toString(), this.badgeMaxChars);
        if (largeVariant) {
            this.mBoundsPadding = iconPaddingDp * context.getResources().getDisplayMetrics().density;
        }
        Paint paint = this.mTextPaint;
        TypefaceUtils.INSTANCE.setTypeface(context, R.font.font_family_inter_semibold, (int) paint);
        paint.setTextSize(context.getResources().getDimension(badgeTextSizeRes));
        paint.setColor(ContextCompat.getColor(context, badgeTextColorRes));
        this.mBadgePaint.setColor(ContextCompat.getColor(context, badgeBgColorRes));
        this.mWillDraw = showBadge;
        this.mIsLargeVariant = largeVariant;
        if (largeVariant) {
            dimension = context.getResources().getDimension(R.dimen.Badge_Large);
        } else {
            dimension = this.mCount.length() == 0 ? context.getResources().getDimension(R.dimen.Badge_Empty) : context.getResources().getDimension(R.dimen.Badge_With_Content);
        }
        this.mBadgeHeight = dimension;
        this.mBadgePadding = context.getResources().getDimension(R.dimen.CommonMargin2);
        invalidateSelf();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float max;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.mWillDraw) {
            float f = this.mBadgeHeight / 2.0f;
            Paint paint = this.mTextPaint;
            String str = this.mCount;
            paint.getTextBounds(str, 0, str.length(), this.mTxtRect);
            if (this.mCount.length() == 0) {
                max = this.mBadgeHeight;
            } else {
                max = this.mCount.length() == 1 ? this.mBadgeHeight : Math.max(this.mBadgeHeight, this.mTxtRect.width() + (this.mBadgePadding * 2));
            }
            float f2 = this.mIsLargeVariant ? max / 2.0f : 0.0f;
            float f3 = ((getBounds().right - this.mBoundsPadding) + f2) - max;
            float f4 = (getBounds().right - this.mBoundsPadding) + f2;
            float f5 = this.mBadgeHeight;
            canvas.drawRoundRect(f3, 0.0f, f4, f5, f, f, this.mBadgePaint);
            canvas.drawText(this.mCount, (f3 + f4) / 2.0f, ((f5 + 0.0f) / 2.0f) - this.mTxtRect.exactCenterY(), this.mTextPaint);
        }
    }
}
