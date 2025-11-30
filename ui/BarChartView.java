package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.DSExtensionsKt;
import io.sentry.Session;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarChartView.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0003\u0010\u0010\u001a\u00020\fJ\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0015J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\fH\u0002J`\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!H\u0002R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/BarChartView;", "Landroid/view/View;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mCompositionList", "", "Lcom/moneyfarm/ui/BarChartView$CompositionEntity;", "mBorderRadius", "", "setup", "", "compositionList", "borderRadius", "onDraw", "canvas", "Landroid/graphics/Canvas;", "getPaint", "Landroid/graphics/Paint;", "colorRes", "createRoundedRect", "Landroid/graphics/Path;", RRWebVideoEvent.JsonKeys.LEFT, "", RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "inputRX", "inputRY", "tl", "", "tr", "br", "bl", "CompositionEntity", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BarChartView extends View {
    public static final int $stable = 8;
    private int mBorderRadius;
    private List<CompositionEntity> mCompositionList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BarChartView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BarChartView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCompositionList = CollectionsKt.emptyList();
        this.mBorderRadius = -1;
    }

    public /* synthetic */ BarChartView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public static /* synthetic */ void setup$default(BarChartView barChartView, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = R.dimen.CommonMargin4;
        }
        barChartView.setup(list, i);
    }

    public final void setup(List<CompositionEntity> compositionList, int borderRadius) {
        Intrinsics.checkNotNullParameter(compositionList, "compositionList");
        this.mCompositionList = compositionList;
        this.mBorderRadius = borderRadius;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        setVisibility(!this.mCompositionList.isEmpty() ? 0 : 8);
        float f = 0.0f;
        int i = 0;
        for (Object obj : this.mCompositionList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CompositionEntity compositionEntity = (CompositionEntity) obj;
            float measuredWidth = (getMeasuredWidth() * compositionEntity.getWeight()) + f;
            float measuredHeight = getMeasuredHeight();
            float dimensionPixelSize = getResources().getDimensionPixelSize(this.mBorderRadius);
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(this.mBorderRadius);
            boolean z = i == 0;
            boolean z2 = i == 0;
            canvas.drawPath(createRoundedRect(f, 0.0f, measuredWidth, measuredHeight, dimensionPixelSize, dimensionPixelSize2, z, i == CollectionsKt.getLastIndex(this.mCompositionList), i == CollectionsKt.getLastIndex(this.mCompositionList), z2), getPaint(compositionEntity.getColorRes()));
            f = measuredWidth;
            i = i2;
        }
    }

    private final Paint getPaint(int colorRes) {
        Paint paint = new Paint();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        paint.setColor(DSExtensionsKt.tokenToColor(context, colorRes));
        return paint;
    }

    /* compiled from: BarChartView.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/BarChartView$CompositionEntity;", "", "weight", "", "colorRes", "", "<init>", "(FI)V", "getWeight", "()F", "getColorRes", "()I", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class CompositionEntity {
        public static final int $stable = 0;
        private final int colorRes;
        private final float weight;

        public static /* synthetic */ CompositionEntity copy$default(CompositionEntity compositionEntity, float f, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f = compositionEntity.weight;
            }
            if ((i2 & 2) != 0) {
                i = compositionEntity.colorRes;
            }
            return compositionEntity.copy(f, i);
        }

        /* renamed from: component1, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        /* renamed from: component2, reason: from getter */
        public final int getColorRes() {
            return this.colorRes;
        }

        public final CompositionEntity copy(float weight, int colorRes) {
            return new CompositionEntity(weight, colorRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CompositionEntity)) {
                return false;
            }
            CompositionEntity compositionEntity = (CompositionEntity) other;
            return Float.compare(this.weight, compositionEntity.weight) == 0 && this.colorRes == compositionEntity.colorRes;
        }

        public int hashCode() {
            return (Float.hashCode(this.weight) * 31) + Integer.hashCode(this.colorRes);
        }

        public String toString() {
            return "CompositionEntity(weight=" + this.weight + ", colorRes=" + this.colorRes + ")";
        }

        public CompositionEntity(float f, int i) {
            this.weight = f;
            this.colorRes = i;
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        public final float getWeight() {
            return this.weight;
        }
    }

    static /* synthetic */ Path createRoundedRect$default(BarChartView barChartView, float f, float f2, float f3, float f4, float f5, float f6, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 64) != 0) {
            z = false;
        }
        if ((i & 128) != 0) {
            z2 = false;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        if ((i & 512) != 0) {
            z4 = false;
        }
        return barChartView.createRoundedRect(f, f2, f3, f4, f5, f6, z, z2, z3, z4);
    }

    private final Path createRoundedRect(float left, float top, float right, float bottom, float inputRX, float inputRY, boolean tl, boolean tr, boolean br, boolean bl) {
        Path path = new Path();
        if (inputRX < 0.0f) {
            inputRX = 0.0f;
        }
        if (inputRY < 0.0f) {
            inputRY = 0.0f;
        }
        float f = right - left;
        float f2 = bottom - top;
        float f3 = 2;
        float f4 = f / f3;
        if (inputRX > f4) {
            inputRX = f4;
        }
        float f5 = f2 / f3;
        if (inputRY > f5) {
            inputRY = f5;
        }
        float f6 = f - (f3 * inputRX);
        float f7 = f2 - (f3 * inputRY);
        path.moveTo(right, top + inputRY);
        if (tr) {
            float f8 = -inputRY;
            path.rQuadTo(0.0f, f8, -inputRX, f8);
        } else {
            path.rLineTo(0.0f, -inputRY);
            path.rLineTo(-inputRX, 0.0f);
        }
        path.rLineTo(-f6, 0.0f);
        if (tl) {
            float f9 = -inputRX;
            path.rQuadTo(f9, 0.0f, f9, inputRY);
        } else {
            path.rLineTo(-inputRX, 0.0f);
            path.rLineTo(0.0f, inputRY);
        }
        path.rLineTo(0.0f, f7);
        if (bl) {
            path.rQuadTo(0.0f, inputRY, inputRX, inputRY);
        } else {
            path.rLineTo(0.0f, inputRY);
            path.rLineTo(inputRX, 0.0f);
        }
        path.rLineTo(f6, 0.0f);
        if (br) {
            path.rQuadTo(inputRX, 0.0f, inputRX, -inputRY);
        } else {
            path.rLineTo(inputRX, 0.0f);
            path.rLineTo(0.0f, -inputRY);
        }
        path.rLineTo(0.0f, -f7);
        path.close();
        return path;
    }
}
