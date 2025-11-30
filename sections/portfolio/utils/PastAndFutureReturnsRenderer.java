package com.moneyfarm.sections.portfolio.utils;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.Range;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.model.GradientColor;
import com.github.mikephil.charting.renderer.BarLineScatterCandleBubbleRenderer;
import com.github.mikephil.charting.utils.MPPointF;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.Utils;
import com.github.mikephil.charting.utils.ViewPortHandler;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* compiled from: PastAndFutureReturnsRenderer.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u001f\u001a\u00020 H\u0016J\u0012\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J \u0010$\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J0\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020/H\u0002J\u0012\u00100\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J4\u00101\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u00102\u001a\u0004\u0018\u0001032\u0006\u0010*\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020(H\u0016J)\u00106\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0010\u00107\u001a\f\u0012\u0006\b\u0001\u0012\u000209\u0018\u000108H\u0016¢\u0006\u0002\u0010:J\u0018\u0010;\u001a\u00020 2\u0006\u0010<\u001a\u0002092\u0006\u0010=\u001a\u00020\rH\u0002J\u0012\u0010>\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u000e\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u0016J\u000e\u0010A\u001a\u00020 2\u0006\u0010B\u001a\u00020\u0018J\u000e\u0010C\u001a\u00020 2\u0006\u00105\u001a\u00020(J\u000e\u0010D\u001a\u00020 2\u0006\u00105\u001a\u00020(J\u000e\u0010E\u001a\u00020 2\u0006\u0010F\u001a\u00020\u0016J\u0010\u0010G\u001a\u00020 2\b\u0010H\u001a\u0004\u0018\u00010IR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/moneyfarm/sections/portfolio/utils/PastAndFutureReturnsRenderer;", "Lcom/github/mikephil/charting/renderer/BarLineScatterCandleBubbleRenderer;", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "getChart", "()Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "mBarRect", "Landroid/graphics/RectF;", "mBarBuffers", "", "Lcom/github/mikephil/charting/buffer/BarBuffer;", "mBarShadowRectBuffer", "mShadowPaint", "Landroid/graphics/Paint;", "mBarBorderPaint", "mBarCornerRadius", "", "mHighlightFormatter", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "mHighlightBgPaint", "mHighlightTextPaint", "mHighlightTextRect", "Landroid/graphics/Rect;", "mHighlightTextPadding", "mHighlightBubbleMargin", "initBuffers", "", "drawData", "c", "Landroid/graphics/Canvas;", "drawDataSet", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "index", "", "prepareBarHighlight", "x", RRWebVideoEvent.JsonKeys.TOP, "bottom", "barWidthHalf", "trans", "Lcom/github/mikephil/charting/utils/Transformer;", "drawValues", "drawValue", "valueText", "", "y", TypedValues.Custom.S_COLOR, "drawHighlighted", "indices", "", "Lcom/github/mikephil/charting/highlight/Highlight;", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/Highlight;)V", "setHighlightDrawPos", Constants.HIGH, "bar", "drawExtras", "setBarCornerRadiusDp", "barCornerRadiusDp", "setHighlightFormatter", "highlightFormatter", "setHighlightBgColor", "setHighlightTextColor", "setHighlightTextSize", "textSizeDp", "setHighlightTypeface", "typeface", "Landroid/graphics/Typeface;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PastAndFutureReturnsRenderer extends BarLineScatterCandleBubbleRenderer {
    public static final int $stable = 8;
    private final BarDataProvider chart;
    private final Paint mBarBorderPaint;
    private final List<BarBuffer> mBarBuffers;
    private float mBarCornerRadius;
    private final RectF mBarRect;
    private final RectF mBarShadowRectBuffer;
    private final Paint mHighlightBgPaint;
    private final float mHighlightBubbleMargin;
    private ValueFormatter mHighlightFormatter;
    private final float mHighlightTextPadding;
    private final Paint mHighlightTextPaint;
    private final Rect mHighlightTextRect;
    private final Paint mShadowPaint;

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawExtras(Canvas c) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastAndFutureReturnsRenderer(BarDataProvider chart, ChartAnimator animator, ViewPortHandler viewPortHandler) {
        super(animator, viewPortHandler);
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(animator, "animator");
        Intrinsics.checkNotNullParameter(viewPortHandler, "viewPortHandler");
        this.chart = chart;
        this.mBarRect = new RectF();
        this.mBarBuffers = new ArrayList();
        this.mBarShadowRectBuffer = new RectF();
        this.mHighlightBgPaint = new Paint();
        Paint paint = new Paint();
        this.mHighlightTextPaint = paint;
        this.mHighlightTextRect = new Rect();
        this.mHighlightTextPadding = Utils.convertDpToPixel(4.0f);
        this.mHighlightBubbleMargin = Utils.convertDpToPixel(4.0f);
        this.mHighlightPaint = new Paint(1);
        this.mHighlightPaint.setStyle(Paint.Style.FILL);
        this.mHighlightPaint.setColor(Color.rgb(0, 0, 0));
        this.mHighlightPaint.setAlpha(MenuKt.InTransitionDuration);
        Paint paint2 = new Paint(1);
        this.mShadowPaint = paint2;
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.mBarBorderPaint = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setTypeface(Typeface.DEFAULT);
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.CENTER);
    }

    public final BarDataProvider getChart() {
        return this.chart;
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void initBuffers() {
        BarData barData = this.chart.getBarData();
        this.mBarBuffers.clear();
        int dataSetCount = barData.getDataSetCount();
        for (int i = 0; i < dataSetCount; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            this.mBarBuffers.add(new BarBuffer(iBarDataSet.getEntryCount() * 4 * (iBarDataSet.isStacked() ? iBarDataSet.getStackSize() : 1), barData.getDataSetCount(), iBarDataSet.isStacked()));
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawData(Canvas c) {
        if (c == null) {
            return;
        }
        BarData barData = this.chart.getBarData();
        int dataSetCount = barData.getDataSetCount();
        for (int i = 0; i < dataSetCount; i++) {
            IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(i);
            if (iBarDataSet.isVisible()) {
                Intrinsics.checkNotNull(iBarDataSet);
                drawDataSet(c, iBarDataSet, i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void drawDataSet(Canvas c, IBarDataSet dataSet, int index) {
        Transformer transformer = this.chart.getTransformer(dataSet.getAxisDependency());
        this.mBarBorderPaint.setColor(dataSet.getBarBorderColor());
        this.mBarBorderPaint.setStrokeWidth(Utils.convertDpToPixel(dataSet.getBarBorderWidth()));
        boolean z = dataSet.getBarBorderWidth() > 0.0f;
        float phaseX = this.mAnimator.getPhaseX();
        float phaseY = this.mAnimator.getPhaseY();
        if (this.chart.isDrawBarShadowEnabled()) {
            this.mShadowPaint.setColor(dataSet.getBarShadowColor());
            float barWidth = this.chart.getBarData().getBarWidth() / 2.0f;
            int min = Math.min((int) Math.ceil(dataSet.getEntryCount() * phaseX), dataSet.getEntryCount());
            for (int i = 0; i < min; i++) {
                float x = ((BarEntry) dataSet.getEntryForIndex(i)).getX();
                this.mBarShadowRectBuffer.left = x - barWidth;
                this.mBarShadowRectBuffer.right = x + barWidth;
                transformer.rectValueToPixel(this.mBarShadowRectBuffer);
                if (this.mViewPortHandler.isInBoundsLeft(this.mBarShadowRectBuffer.right)) {
                    if (!this.mViewPortHandler.isInBoundsRight(this.mBarShadowRectBuffer.left)) {
                        break;
                    }
                    this.mBarShadowRectBuffer.top = this.mViewPortHandler.contentTop();
                    this.mBarShadowRectBuffer.bottom = this.mViewPortHandler.contentBottom();
                    RectF rectF = this.mBarShadowRectBuffer;
                    float f = this.mBarCornerRadius;
                    c.drawRoundRect(rectF, f, f, this.mShadowPaint);
                }
            }
        }
        Canvas canvas = c;
        BarBuffer barBuffer = this.mBarBuffers.get(index);
        barBuffer.setPhases(phaseX, phaseY);
        barBuffer.setDataSet(index);
        barBuffer.setInverted(this.chart.isInverted(dataSet.getAxisDependency()));
        barBuffer.setBarWidth(this.chart.getBarData().getBarWidth());
        barBuffer.feed(dataSet);
        transformer.pointValuesToPixel(barBuffer.buffer);
        boolean z2 = dataSet.getColors().size() == 1;
        if (z2) {
            this.mRenderPaint.setColor(dataSet.getColor());
        }
        IntProgression step = RangesKt.step(RangesKt.until(0, barBuffer.size()), 4);
        int first = step.getFirst();
        int last = step.getLast();
        int step2 = step.getStep();
        if ((step2 <= 0 || first > last) && (step2 >= 0 || last > first)) {
            return;
        }
        while (true) {
            int i2 = first + 2;
            if (this.mViewPortHandler.isInBoundsLeft(barBuffer.buffer[i2])) {
                if (!this.mViewPortHandler.isInBoundsRight(barBuffer.buffer[first])) {
                    return;
                }
                if (!z2) {
                    this.mRenderPaint.setColor(dataSet.getColor(first / 4));
                }
                GradientColor gradientColor = dataSet.getGradientColor();
                if (gradientColor != null) {
                    this.mRenderPaint.setShader(new LinearGradient(barBuffer.buffer[first], barBuffer.buffer[first + 3], barBuffer.buffer[first], barBuffer.buffer[first + 1], gradientColor.getStartColor(), gradientColor.getEndColor(), Shader.TileMode.MIRROR));
                }
                if (dataSet.getGradientColors() != null) {
                    int i3 = first / 4;
                    this.mRenderPaint.setShader(new LinearGradient(barBuffer.buffer[first], barBuffer.buffer[first + 3], barBuffer.buffer[first], barBuffer.buffer[first + 1], dataSet.getGradientColor(i3).getStartColor(), dataSet.getGradientColor(i3).getEndColor(), Shader.TileMode.MIRROR));
                }
                float f2 = barBuffer.buffer[first];
                int i4 = first + 1;
                float f3 = barBuffer.buffer[i4];
                float f4 = barBuffer.buffer[i2];
                int i5 = first + 3;
                float f5 = barBuffer.buffer[i5];
                float f6 = this.mBarCornerRadius;
                canvas.drawRoundRect(f2, f3, f4, f5, f6, f6, this.mRenderPaint);
                if (z) {
                    float f7 = barBuffer.buffer[first];
                    float f8 = barBuffer.buffer[i4];
                    float f9 = barBuffer.buffer[i2];
                    float f10 = barBuffer.buffer[i5];
                    float f11 = this.mBarCornerRadius;
                    c.drawRoundRect(f7, f8, f9, f10, f11, f11, this.mBarBorderPaint);
                }
            }
            if (first == last) {
                return;
            }
            first += step2;
            canvas = c;
        }
    }

    private final void prepareBarHighlight(float x, float top, float bottom, float barWidthHalf, Transformer trans) {
        this.mBarRect.set(x - barWidthHalf, top, x + barWidthHalf, bottom);
        trans.rectToPixelPhase(this.mBarRect, this.mAnimator.getPhaseY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03e5  */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawValues(Canvas c) {
        List list;
        float f;
        boolean z;
        int i;
        MPPointF mPPointF;
        char c2;
        int i2;
        int i3;
        float[] fArr;
        ValueFormatter valueFormatter;
        int i4;
        float f2;
        int i5;
        boolean z2;
        int i6;
        float f3;
        float f4;
        BarEntry barEntry;
        int i7;
        ValueFormatter valueFormatter2;
        int i8;
        int i9;
        float f5;
        float f6;
        PastAndFutureReturnsRenderer pastAndFutureReturnsRenderer = this;
        if (pastAndFutureReturnsRenderer.isDrawingValuesAllowed(pastAndFutureReturnsRenderer.chart)) {
            List dataSets = pastAndFutureReturnsRenderer.chart.getBarData().getDataSets();
            float convertDpToPixel = Utils.convertDpToPixel(4.5f);
            boolean isDrawValueAboveBarEnabled = pastAndFutureReturnsRenderer.chart.isDrawValueAboveBarEnabled();
            int dataSetCount = pastAndFutureReturnsRenderer.chart.getBarData().getDataSetCount();
            int i10 = 0;
            int i11 = 0;
            while (i11 < dataSetCount) {
                IBarDataSet iBarDataSet = (IBarDataSet) dataSets.get(i11);
                IBarDataSet iBarDataSet2 = iBarDataSet;
                if (pastAndFutureReturnsRenderer.shouldDrawValues(iBarDataSet2)) {
                    pastAndFutureReturnsRenderer.applyValueTextStyle(iBarDataSet2);
                    boolean isInverted = pastAndFutureReturnsRenderer.chart.isInverted(iBarDataSet.getAxisDependency());
                    int calcTextHeight = Utils.calcTextHeight(pastAndFutureReturnsRenderer.mValuePaint, "8");
                    float f7 = isDrawValueAboveBarEnabled ? -convertDpToPixel : calcTextHeight + convertDpToPixel;
                    float f8 = isDrawValueAboveBarEnabled ? calcTextHeight + convertDpToPixel : -convertDpToPixel;
                    if (isInverted) {
                        float f9 = calcTextHeight;
                        f7 = (-f7) - f9;
                        f8 = (-f8) - f9;
                    }
                    float f10 = f7;
                    float f11 = f8;
                    BarBuffer barBuffer = pastAndFutureReturnsRenderer.mBarBuffers.get(i11);
                    float phaseY = pastAndFutureReturnsRenderer.mAnimator.getPhaseY();
                    ValueFormatter valueFormatter3 = iBarDataSet.getValueFormatter();
                    MPPointF mPPointF2 = MPPointF.getInstance(iBarDataSet.getIconsOffset());
                    mPPointF2.x = Utils.convertDpToPixel(mPPointF2.x);
                    mPPointF2.y = Utils.convertDpToPixel(mPPointF2.y);
                    char c3 = 4;
                    if (!iBarDataSet.isStacked()) {
                        IntProgression step = RangesKt.step(RangesKt.until(i10, (int) (barBuffer.buffer.length * pastAndFutureReturnsRenderer.mAnimator.getPhaseX())), 4);
                        int first = step.getFirst();
                        int last = step.getLast();
                        int step2 = step.getStep();
                        if ((step2 > 0 && first <= last) || (step2 < 0 && last <= first)) {
                            while (true) {
                                float f12 = (barBuffer.buffer[first] + barBuffer.buffer[first + 2]) / 2.0f;
                                if (!pastAndFutureReturnsRenderer.mViewPortHandler.isInBoundsRight(f12)) {
                                    list = dataSets;
                                    f = convertDpToPixel;
                                    z = isDrawValueAboveBarEnabled;
                                    i = dataSetCount;
                                    i7 = 0;
                                    mPPointF = mPPointF2;
                                    break;
                                }
                                MPPointF mPPointF3 = mPPointF2;
                                int i12 = first + 1;
                                if (pastAndFutureReturnsRenderer.mViewPortHandler.isInBoundsY(barBuffer.buffer[i12]) && pastAndFutureReturnsRenderer.mViewPortHandler.isInBoundsLeft(f12)) {
                                    int i13 = first / 4;
                                    BarEntry barEntry2 = (BarEntry) iBarDataSet.getEntryForIndex(i13);
                                    float y = barEntry2.getY();
                                    if (iBarDataSet.isDrawValuesEnabled()) {
                                        String barLabel = valueFormatter3.getBarLabel(barEntry2);
                                        if (y >= 0.0f) {
                                            f6 = barBuffer.buffer[i12] + f10;
                                        } else {
                                            f6 = barBuffer.buffer[first + 3] + f11;
                                        }
                                        z = isDrawValueAboveBarEnabled;
                                        i9 = last;
                                        f = convertDpToPixel;
                                        mPPointF = mPPointF3;
                                        list = dataSets;
                                        i = dataSetCount;
                                        valueFormatter2 = valueFormatter3;
                                        i8 = first;
                                        float f13 = f6;
                                        pastAndFutureReturnsRenderer = this;
                                        pastAndFutureReturnsRenderer.drawValue(c, barLabel, f12, f13, iBarDataSet.getValueTextColor(i13));
                                    } else {
                                        f = convertDpToPixel;
                                        mPPointF = mPPointF3;
                                        list = dataSets;
                                        z = isDrawValueAboveBarEnabled;
                                        i = dataSetCount;
                                        valueFormatter2 = valueFormatter3;
                                        i8 = first;
                                        i9 = last;
                                    }
                                    if (barEntry2.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                        Drawable icon = barEntry2.getIcon();
                                        if (y >= 0.0f) {
                                            f5 = barBuffer.buffer[i12] + f10;
                                        } else {
                                            f5 = barBuffer.buffer[i8 + 3] + f11;
                                        }
                                        Utils.drawImage(c, icon, (int) (f12 + mPPointF.x), (int) (f5 + mPPointF.y), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                    }
                                } else {
                                    f = convertDpToPixel;
                                    mPPointF = mPPointF3;
                                    list = dataSets;
                                    z = isDrawValueAboveBarEnabled;
                                    i = dataSetCount;
                                    valueFormatter2 = valueFormatter3;
                                    i8 = first;
                                    i9 = last;
                                }
                                if (i8 == i9) {
                                    break;
                                }
                                first = i8 + step2;
                                valueFormatter3 = valueFormatter2;
                                mPPointF2 = mPPointF;
                                last = i9;
                                convertDpToPixel = f;
                                isDrawValueAboveBarEnabled = z;
                                dataSets = list;
                                dataSetCount = i;
                            }
                        } else {
                            list = dataSets;
                            f = convertDpToPixel;
                            z = isDrawValueAboveBarEnabled;
                            i = dataSetCount;
                            mPPointF = mPPointF2;
                            i7 = i10;
                        }
                        MPPointF.recycleInstance(mPPointF);
                    } else {
                        list = dataSets;
                        f = convertDpToPixel;
                        z = isDrawValueAboveBarEnabled;
                        i = dataSetCount;
                        ValueFormatter valueFormatter4 = valueFormatter3;
                        mPPointF = mPPointF2;
                        Transformer transformer = pastAndFutureReturnsRenderer.chart.getTransformer(iBarDataSet.getAxisDependency());
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < iBarDataSet.getEntryCount() * pastAndFutureReturnsRenderer.mAnimator.getPhaseX()) {
                            BarEntry barEntry3 = (BarEntry) iBarDataSet.getEntryForIndex(i14);
                            float[] yVals = barEntry3.getYVals();
                            float f14 = (barBuffer.buffer[i15] + barBuffer.buffer[i15 + 2]) / 2.0f;
                            int valueTextColor = iBarDataSet.getValueTextColor(i14);
                            if (yVals == null) {
                                if (!pastAndFutureReturnsRenderer.mViewPortHandler.isInBoundsRight(f14)) {
                                    break;
                                }
                                int i16 = i15 + 1;
                                if (pastAndFutureReturnsRenderer.mViewPortHandler.isInBoundsY(barBuffer.buffer[i16]) && pastAndFutureReturnsRenderer.mViewPortHandler.isInBoundsLeft(f14)) {
                                    if (iBarDataSet.isDrawValuesEnabled()) {
                                        barEntry = barEntry3;
                                        i2 = i14;
                                        fArr = yVals;
                                        c2 = 4;
                                        pastAndFutureReturnsRenderer.drawValue(c, valueFormatter4.getBarLabel(barEntry3), f14, barBuffer.buffer[i16] + (barEntry3.getY() >= 0.0f ? f10 : f11), valueTextColor);
                                    } else {
                                        barEntry = barEntry3;
                                        i2 = i14;
                                        fArr = yVals;
                                        c2 = 4;
                                    }
                                    if (barEntry.getIcon() == null || !iBarDataSet.isDrawIconsEnabled()) {
                                        i3 = i15;
                                    } else {
                                        Drawable icon2 = barEntry.getIcon();
                                        float f15 = barBuffer.buffer[i16] + (barEntry.getY() >= 0.0f ? f10 : f11);
                                        i3 = i15;
                                        Utils.drawImage(c, icon2, (int) (f14 + mPPointF.x), (int) (f15 + mPPointF.y), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                    }
                                } else {
                                    pastAndFutureReturnsRenderer = pastAndFutureReturnsRenderer;
                                    i14 = i14;
                                    c3 = 4;
                                    i15 = i15;
                                }
                            } else {
                                BarEntry barEntry4 = barEntry3;
                                c2 = c3;
                                i2 = i14;
                                i3 = i15;
                                PastAndFutureReturnsRenderer pastAndFutureReturnsRenderer2 = pastAndFutureReturnsRenderer;
                                fArr = yVals;
                                float[] fArr2 = new float[0];
                                float f16 = -barEntry4.getNegativeSum();
                                int i17 = valueTextColor;
                                int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, -1, 2);
                                float f17 = 0.0f;
                                if (progressionLastElement >= 0) {
                                    int i18 = 0;
                                    int i19 = 0;
                                    while (true) {
                                        int i20 = i18 + 1;
                                        float f18 = fArr[i18];
                                        if (f18 == 0.0f && (f17 == 0.0f || f16 == 0.0f)) {
                                            float f19 = f16;
                                            f16 = f18;
                                            f4 = f19;
                                        } else if (f18 >= 0.0f) {
                                            f17 += f18;
                                            f4 = f16;
                                            f16 = f17;
                                        } else {
                                            f4 = f16 - f18;
                                        }
                                        fArr2[i19 + 1] = f16 * phaseY;
                                        if (i19 == progressionLastElement) {
                                            break;
                                        }
                                        i19 += 2;
                                        f16 = f4;
                                        i18 = i20;
                                    }
                                    f16 = f4;
                                }
                                transformer.pointValuesToPixel(fArr2);
                                boolean z3 = false;
                                int progressionLastElement2 = ProgressionUtilKt.getProgressionLastElement(0, -1, 2);
                                if (progressionLastElement2 >= 0) {
                                    int i21 = 0;
                                    while (true) {
                                        float f20 = fArr[i21 / 2];
                                        float f21 = fArr2[i21 + 1] + ((((f20 > 0.0f ? 1 : (f20 == 0.0f ? 0 : -1)) != 0 || (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1)) != 0 || (f17 > 0.0f ? 1 : (f17 == 0.0f ? 0 : -1)) <= 0) && (f20 > 0.0f ? 1 : (f20 == 0.0f ? 0 : -1)) >= 0) ? z3 : true ? f11 : f10);
                                        float[] fArr3 = fArr2;
                                        if (!pastAndFutureReturnsRenderer2.mViewPortHandler.isInBoundsRight(f14)) {
                                            break;
                                        }
                                        if (pastAndFutureReturnsRenderer2.mViewPortHandler.isInBoundsY(f21) && pastAndFutureReturnsRenderer2.mViewPortHandler.isInBoundsLeft(f14)) {
                                            if (iBarDataSet.isDrawValuesEnabled()) {
                                                BarEntry barEntry5 = barEntry4;
                                                String barStackedLabel = valueFormatter4.getBarStackedLabel(f20, barEntry5);
                                                int i22 = i21;
                                                f3 = f21;
                                                PastAndFutureReturnsRenderer pastAndFutureReturnsRenderer3 = pastAndFutureReturnsRenderer2;
                                                i4 = progressionLastElement2;
                                                int i23 = i17;
                                                valueFormatter = valueFormatter4;
                                                i6 = i22;
                                                barEntry4 = barEntry5;
                                                z2 = false;
                                                pastAndFutureReturnsRenderer3.drawValue(c, barStackedLabel, f14, f3, i23);
                                                i5 = i23;
                                            } else {
                                                i4 = progressionLastElement2;
                                                i5 = i17;
                                                z2 = false;
                                                valueFormatter = valueFormatter4;
                                                i6 = i21;
                                                f3 = f21;
                                            }
                                            f2 = f14;
                                            if (barEntry4.getIcon() != null && iBarDataSet.isDrawIconsEnabled()) {
                                                Drawable icon3 = barEntry4.getIcon();
                                                Utils.drawImage(c, icon3, (int) (f2 + mPPointF.x), (int) (mPPointF.y + f3), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                            }
                                        } else {
                                            i4 = progressionLastElement2;
                                            f2 = f14;
                                            i5 = i17;
                                            z2 = false;
                                            valueFormatter = valueFormatter4;
                                            i6 = i21;
                                        }
                                        if (i6 == i4) {
                                            break;
                                        }
                                        i21 = i6 + 2;
                                        progressionLastElement2 = i4;
                                        fArr2 = fArr3;
                                        valueFormatter4 = valueFormatter;
                                        f14 = f2;
                                        z3 = z2;
                                        i17 = i5;
                                        pastAndFutureReturnsRenderer2 = this;
                                    }
                                } else {
                                    valueFormatter = valueFormatter4;
                                }
                                i15 = fArr != null ? i3 + 4 : i3 + (fArr.length * 4);
                                i14 = i2 + 1;
                                pastAndFutureReturnsRenderer = this;
                                c3 = c2;
                                valueFormatter4 = valueFormatter;
                            }
                            valueFormatter = valueFormatter4;
                            if (fArr != null) {
                            }
                            i14 = i2 + 1;
                            pastAndFutureReturnsRenderer = this;
                            c3 = c2;
                            valueFormatter4 = valueFormatter;
                        }
                    }
                    i7 = 0;
                    MPPointF.recycleInstance(mPPointF);
                } else {
                    list = dataSets;
                    f = convertDpToPixel;
                    z = isDrawValueAboveBarEnabled;
                    i = dataSetCount;
                    i7 = i10;
                }
                i11++;
                pastAndFutureReturnsRenderer = this;
                convertDpToPixel = f;
                isDrawValueAboveBarEnabled = z;
                dataSets = list;
                dataSetCount = i;
                i10 = i7;
            }
        }
    }

    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawValue(Canvas c, String valueText, float x, float y, int color) {
        if (c == null || valueText == null) {
            return;
        }
        this.mValuePaint.setColor(color);
        c.drawText(valueText, x, y, this.mValuePaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.renderer.DataRenderer
    public void drawHighlighted(Canvas c, Highlight[] indices) {
        PastAndFutureReturnsRenderer pastAndFutureReturnsRenderer;
        Canvas canvas;
        float y;
        float f;
        float f2;
        float f3;
        PastAndFutureReturnsRenderer pastAndFutureReturnsRenderer2 = this;
        Canvas canvas2 = c;
        if (canvas2 != null && indices != null) {
            BarData barData = pastAndFutureReturnsRenderer2.chart.getBarData();
            int length = indices.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                Highlight highlight = indices[i2];
                IBarDataSet iBarDataSet = (IBarDataSet) barData.getDataSetByIndex(highlight.getDataSetIndex());
                if (iBarDataSet != null && iBarDataSet.isHighlightEnabled()) {
                    BarEntry barEntry = (BarEntry) iBarDataSet.getEntryForXValue(highlight.getX(), highlight.getY());
                    if (pastAndFutureReturnsRenderer2.isInBoundsX(barEntry, iBarDataSet)) {
                        Transformer transformer = pastAndFutureReturnsRenderer2.chart.getTransformer(iBarDataSet.getAxisDependency());
                        pastAndFutureReturnsRenderer2.mHighlightPaint.setColor(iBarDataSet.getHighLightColor());
                        pastAndFutureReturnsRenderer2.mHighlightPaint.setAlpha(iBarDataSet.getHighLightAlpha());
                        if (((highlight.getStackIndex() < 0 || !barEntry.isStacked()) ? i : 1) != 0) {
                            if (pastAndFutureReturnsRenderer2.chart.isHighlightFullBarEnabled()) {
                                float positiveSum = barEntry.getPositiveSum();
                                f = -barEntry.getNegativeSum();
                                y = positiveSum;
                            } else {
                                Range range = barEntry.getRanges()[highlight.getStackIndex()];
                                y = range.from;
                                f = range.to;
                            }
                        } else {
                            y = barEntry.getY();
                            f = 0.0f;
                        }
                        float x = barEntry.getX();
                        float barWidth = barData.getBarWidth() / 2.0f;
                        Intrinsics.checkNotNull(transformer);
                        pastAndFutureReturnsRenderer2.prepareBarHighlight(x, y, f, barWidth, transformer);
                        pastAndFutureReturnsRenderer2.setHighlightDrawPos(highlight, pastAndFutureReturnsRenderer2.mBarRect);
                        RectF rectF = pastAndFutureReturnsRenderer2.mBarRect;
                        float f4 = pastAndFutureReturnsRenderer2.mBarCornerRadius;
                        canvas2.drawRoundRect(rectF, f4, f4, pastAndFutureReturnsRenderer2.mHighlightPaint);
                        ValueFormatter valueFormatter = pastAndFutureReturnsRenderer2.mHighlightFormatter;
                        String formattedValue = valueFormatter != null ? valueFormatter.getFormattedValue(barEntry.getX()) : null;
                        if (formattedValue != null && pastAndFutureReturnsRenderer2.mBarRect.right >= 0.0f && pastAndFutureReturnsRenderer2.mBarRect.left <= canvas2.getWidth()) {
                            pastAndFutureReturnsRenderer2.mHighlightTextPaint.getTextBounds(formattedValue, i, formattedValue.length(), pastAndFutureReturnsRenderer2.mHighlightTextRect);
                            int i3 = pastAndFutureReturnsRenderer2.mHighlightTextRect.right - pastAndFutureReturnsRenderer2.mHighlightTextRect.left;
                            int i4 = pastAndFutureReturnsRenderer2.mHighlightTextRect.bottom - pastAndFutureReturnsRenderer2.mHighlightTextRect.top;
                            float f5 = (pastAndFutureReturnsRenderer2.mBarRect.top - pastAndFutureReturnsRenderer2.mHighlightBubbleMargin) - pastAndFutureReturnsRenderer2.mHighlightTextPadding;
                            float f6 = f5 - i4;
                            if (pastAndFutureReturnsRenderer2.mBarRect.left <= canvas2.getWidth() - pastAndFutureReturnsRenderer2.mBarRect.right) {
                                float f7 = i3;
                                f2 = Math.max(((pastAndFutureReturnsRenderer2.mBarRect.left + pastAndFutureReturnsRenderer2.mBarRect.right) / 2.0f) - (f7 / 2.0f), pastAndFutureReturnsRenderer2.mHighlightBubbleMargin + pastAndFutureReturnsRenderer2.mHighlightTextPadding);
                                f3 = f7 + f2;
                            } else {
                                float f8 = i3;
                                float min = Math.min(((pastAndFutureReturnsRenderer2.mBarRect.left + pastAndFutureReturnsRenderer2.mBarRect.right) / 2.0f) + (f8 / 2.0f), (canvas2.getWidth() - pastAndFutureReturnsRenderer2.mHighlightBubbleMargin) - pastAndFutureReturnsRenderer2.mHighlightTextPadding);
                                f2 = min - f8;
                                f3 = min;
                            }
                            float f9 = (f2 + f3) / 2.0f;
                            float f10 = f5 - (pastAndFutureReturnsRenderer2.mHighlightTextPaint.getFontMetrics().descent / 2.0f);
                            float f11 = pastAndFutureReturnsRenderer2.mHighlightTextPadding;
                            float f12 = f2 - f11;
                            float f13 = f6 - f11;
                            float f14 = f3 + f11;
                            float f15 = f5 + f11;
                            float f16 = pastAndFutureReturnsRenderer2.mBarCornerRadius;
                            Paint paint = pastAndFutureReturnsRenderer2.mHighlightBgPaint;
                            pastAndFutureReturnsRenderer = pastAndFutureReturnsRenderer2;
                            canvas = c;
                            canvas.drawRoundRect(f12, f13, f14, f15, f16, f16, paint);
                            canvas.drawText(formattedValue, f9, f10, pastAndFutureReturnsRenderer.mHighlightTextPaint);
                        } else {
                            pastAndFutureReturnsRenderer = pastAndFutureReturnsRenderer2;
                            canvas = canvas2;
                            ValueFormatter valueFormatter2 = pastAndFutureReturnsRenderer.mHighlightFormatter;
                            if (valueFormatter2 != null) {
                                valueFormatter2.getFormattedValue(Float.NEGATIVE_INFINITY);
                            }
                        }
                        i2++;
                        canvas2 = canvas;
                        pastAndFutureReturnsRenderer2 = pastAndFutureReturnsRenderer;
                        i = 0;
                    }
                }
                pastAndFutureReturnsRenderer = pastAndFutureReturnsRenderer2;
                canvas = canvas2;
                i2++;
                canvas2 = canvas;
                pastAndFutureReturnsRenderer2 = pastAndFutureReturnsRenderer;
                i = 0;
            }
        }
    }

    private final void setHighlightDrawPos(Highlight high, RectF bar) {
        high.setDraw(bar.centerX(), bar.top);
    }

    public final void setBarCornerRadiusDp(float barCornerRadiusDp) {
        this.mBarCornerRadius = Utils.convertDpToPixel(barCornerRadiusDp);
    }

    public final void setHighlightFormatter(ValueFormatter highlightFormatter) {
        Intrinsics.checkNotNullParameter(highlightFormatter, "highlightFormatter");
        this.mHighlightFormatter = highlightFormatter;
    }

    public final void setHighlightBgColor(int color) {
        this.mHighlightBgPaint.setColor(color);
    }

    public final void setHighlightTextColor(int color) {
        this.mHighlightTextPaint.setColor(color);
    }

    public final void setHighlightTextSize(float textSizeDp) {
        this.mHighlightTextPaint.setTextSize(Utils.convertDpToPixel(textSizeDp));
    }

    public final void setHighlightTypeface(Typeface typeface) {
        if (typeface == null) {
            return;
        }
        this.mHighlightTextPaint.setTypeface(typeface);
    }
}
