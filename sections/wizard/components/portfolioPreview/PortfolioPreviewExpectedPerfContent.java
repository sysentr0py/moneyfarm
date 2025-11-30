package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.utils.ChartDataSetAnimator;
import com.moneyfarm.data.legacy.IbbotsonInfo;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.databinding.EntryPortfolioPreviewExpectedChanceRowCardBinding;
import com.moneyfarm.databinding.ScreenPortfolioPreviewExpectedPerfContentBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* compiled from: PortfolioPreviewExpectedPerfContent.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002/0B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\u001e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ=\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2%\b\u0002\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001dJ\u001e\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010&\u001a\u00020\rH\u0002J\u000e\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u000e\u0010+\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u000e\u0010,\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u000e\u0010-\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u000e\u0010.\u001a\u00020\"2\u0006\u0010(\u001a\u00020)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000e¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent;", "", "<init>", "()V", "mAnimator", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "mData", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent$IbbotsonData;", "mCacheLow", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent$IbbotsonCache;", "mCacheMedium", "mCacheHigh", "mLastSelectedX", "", "Ljava/lang/Float;", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewExpectedPerfContentBinding;", "getPageFragment", "Lkotlin/Function0;", "Landroidx/fragment/app/Fragment;", "setup", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "portfolioPreviewState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "select", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "data", "getValue", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/github/mikephil/charting/data/Entry;", "x", "getValueMean", "year", "", "getValueInvested", "getValuePerc0025", "getValuePerc0275", "getValuePerc0725", "getValuePerc0975", "IbbotsonData", "IbbotsonCache", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewExpectedPerfContent {
    public static final int $stable = 8;
    private ChartDataSetAnimator mAnimator;
    private IbbotsonData mData;
    private Float mLastSelectedX;
    private final IbbotsonCache mCacheLow = new IbbotsonCache(null, null, null, null, null, null, 63, null);
    private final IbbotsonCache mCacheMedium = new IbbotsonCache(null, null, null, null, null, null, 63, null);
    private final IbbotsonCache mCacheHigh = new IbbotsonCache(null, null, null, null, null, null, 63, null);

    /* compiled from: PortfolioPreviewExpectedPerfContent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioRisk.values().length];
            try {
                iArr[PortfolioRisk.Low.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioRisk.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioRisk.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: PortfolioPreviewExpectedPerfContent.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J<\u0010 \u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020'H\u0002J(\u0010)\u001a\u00020*2\u0006\u0010 \u001a\u00020\u00072\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\b\b\u0002\u0010.\u001a\u00020'H\u0002J\u001e\u0010/\u001a\u00020*2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201J\u000e\u00104\u001a\u00020*2\u0006\u00105\u001a\u000201R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\tR\u0011\u0010\u0018\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\tR\u0011\u0010\u001a\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\tR\u0011\u0010\u001c\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\tR\u0011\u0010\u001e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\t¨\u00066"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent$IbbotsonData;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "perc0975", "Lcom/github/mikephil/charting/data/LineDataSet;", "getPerc0975", "()Lcom/github/mikephil/charting/data/LineDataSet;", "perc0725", "getPerc0725", "perc0275", "getPerc0275", "perc0025", "getPerc0025", "mean", "getMean", "investedAmount", "getInvestedAmount", "perc0975Low", "getPerc0975Low", "perc0025Low", "getPerc0025Low", "perc0975Medium", "getPerc0975Medium", "perc0025Medium", "getPerc0025Medium", "perc0975High", "getPerc0975High", "perc0025High", "getPerc0025High", "dataSet", "label", "", "fillColor", "", "lineColor", "drawCircles", "", "highlightEnabled", XmlAnimatorParser_androidKt.TagSet, "", "data", "", "Lcom/github/mikephil/charting/data/Entry;", "visible", "setHiddenEntries", "entriesLow", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent$IbbotsonCache;", "entriesMedium", "entriesHigh", "setEntries", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class IbbotsonData {
        public static final int $stable = 8;
        private final LineDataSet investedAmount;
        private final LineDataSet mean;
        private final LineDataSet perc0025;
        private final LineDataSet perc0025High;
        private final LineDataSet perc0025Low;
        private final LineDataSet perc0025Medium;
        private final LineDataSet perc0275;
        private final LineDataSet perc0725;
        private final LineDataSet perc0975;
        private final LineDataSet perc0975High;
        private final LineDataSet perc0975Low;
        private final LineDataSet perc0975Medium;

        public IbbotsonData(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.perc0975 = dataSet$default(this, context, "perc0975", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02), 0, false, false, 48, null);
            this.perc0725 = dataSet$default(this, context, "perc0725", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild01), 0, false, false, 48, null);
            this.perc0275 = dataSet$default(this, context, "perc0275", DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryChild02), 0, false, false, 48, null);
            this.perc0025 = dataSet$default(this, context, "perc0025", DSExtensionsKt.tokenToColor(context, R.color.SpaceSurfaceRegular), 0, false, false, 48, null);
            this.mean = dataSet$default(this, context, "mean", 0, DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryMain), true, false, 32, null);
            this.investedAmount = dataSet(context, "investedAmount", 0, DSExtensionsKt.tokenToColor(context, R.color.ChartSecondaryMain), true, true);
            this.perc0975Low = dataSet$default(this, context, "perc0975L", 0, 0, false, false, 48, null);
            this.perc0025Low = dataSet$default(this, context, "perc0025L", 0, 0, false, false, 48, null);
            this.perc0975Medium = dataSet$default(this, context, "perc0975M", 0, 0, false, false, 48, null);
            this.perc0025Medium = dataSet$default(this, context, "perc0025M", 0, 0, false, false, 48, null);
            this.perc0975High = dataSet$default(this, context, "perc0975H", 0, 0, false, false, 48, null);
            this.perc0025High = dataSet$default(this, context, "perc0025H", 0, 0, false, false, 48, null);
        }

        public final LineDataSet getPerc0975() {
            return this.perc0975;
        }

        public final LineDataSet getPerc0725() {
            return this.perc0725;
        }

        public final LineDataSet getPerc0275() {
            return this.perc0275;
        }

        public final LineDataSet getPerc0025() {
            return this.perc0025;
        }

        public final LineDataSet getMean() {
            return this.mean;
        }

        public final LineDataSet getInvestedAmount() {
            return this.investedAmount;
        }

        public final LineDataSet getPerc0975Low() {
            return this.perc0975Low;
        }

        public final LineDataSet getPerc0025Low() {
            return this.perc0025Low;
        }

        public final LineDataSet getPerc0975Medium() {
            return this.perc0975Medium;
        }

        public final LineDataSet getPerc0025Medium() {
            return this.perc0025Medium;
        }

        public final LineDataSet getPerc0975High() {
            return this.perc0975High;
        }

        public final LineDataSet getPerc0025High() {
            return this.perc0025High;
        }

        static /* synthetic */ LineDataSet dataSet$default(IbbotsonData ibbotsonData, Context context, String str, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
            if ((i3 & 16) != 0) {
                z = false;
            }
            if ((i3 & 32) != 0) {
                z2 = false;
            }
            return ibbotsonData.dataSet(context, str, i, i2, z, z2);
        }

        private final LineDataSet dataSet(Context context, String label, int fillColor, int lineColor, boolean drawCircles, boolean highlightEnabled) {
            LineDataSet lineDataSet = new LineDataSet(new ArrayList(), label);
            lineDataSet.setDrawHorizontalHighlightIndicator(false);
            lineDataSet.setDrawVerticalHighlightIndicator(true);
            lineDataSet.enableDashedHighlightLine(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashSize), context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineDashGap), 0.0f);
            lineDataSet.setHighlightLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartHighlightLineWidth));
            lineDataSet.setHighLightColor(DSExtensionsKt.tokenToColor(context, R.color.ChartPrimaryMain));
            lineDataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
            lineDataSet.setLineWidth(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineWidth));
            lineDataSet.setDrawCircles(drawCircles);
            lineDataSet.setCircleColor(lineColor);
            lineDataSet.setDrawCircleHole(false);
            lineDataSet.setCircleRadius(context.getResources().getDimension(com.moneyfarm.R.dimen.ChartLineCircleSize));
            lineDataSet.setColor(lineColor);
            lineDataSet.setDrawFilled(true);
            lineDataSet.setFillDrawable(new ColorDrawable(fillColor));
            lineDataSet.setHighlightEnabled(highlightEnabled);
            lineDataSet.setDrawValues(false);
            return lineDataSet;
        }

        static /* synthetic */ void set$default(IbbotsonData ibbotsonData, LineDataSet lineDataSet, List list, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = true;
            }
            ibbotsonData.set(lineDataSet, list, z);
        }

        private final void set(LineDataSet lineDataSet, List<? extends Entry> list, boolean z) {
            lineDataSet.clear();
            lineDataSet.getValues().addAll(list);
            lineDataSet.notifyDataSetChanged();
            lineDataSet.setVisible(z);
        }

        public final void setHiddenEntries(IbbotsonCache entriesLow, IbbotsonCache entriesMedium, IbbotsonCache entriesHigh) {
            Intrinsics.checkNotNullParameter(entriesLow, "entriesLow");
            Intrinsics.checkNotNullParameter(entriesMedium, "entriesMedium");
            Intrinsics.checkNotNullParameter(entriesHigh, "entriesHigh");
            set(this.perc0975Low, entriesLow.getPerc0975(), false);
            set(this.perc0025Low, entriesLow.getPerc0725(), false);
            set(this.perc0975Medium, entriesMedium.getPerc0975(), false);
            set(this.perc0025Medium, entriesMedium.getPerc0725(), false);
            set(this.perc0975High, entriesHigh.getPerc0975(), false);
            set(this.perc0025High, entriesHigh.getPerc0725(), false);
        }

        public final void setEntries(IbbotsonCache r14) {
            Intrinsics.checkNotNullParameter(r14, "entries");
            set$default(this, this.perc0975, r14.getPerc0975(), false, 4, null);
            set$default(this, this.perc0725, r14.getPerc0725(), false, 4, null);
            set$default(this, this.perc0275, r14.getPerc0275(), false, 4, null);
            set$default(this, this.perc0025, r14.getPerc0025(), false, 4, null);
            set$default(this, this.mean, r14.getMean(), false, 4, null);
            set$default(this, this.investedAmount, r14.getInvestedAmount(), false, 4, null);
        }
    }

    /* compiled from: PortfolioPreviewExpectedPerfContent.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003Ji\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewExpectedPerfContent$IbbotsonCache;", "", "perc0975", "", "Lcom/github/mikephil/charting/data/Entry;", "perc0725", "perc0275", "perc0025", "mean", "investedAmount", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getPerc0975", "()Ljava/util/List;", "getPerc0725", "getPerc0275", "getPerc0025", "getMean", "getInvestedAmount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class IbbotsonCache {
        public static final int $stable = 8;
        private final List<Entry> investedAmount;
        private final List<Entry> mean;
        private final List<Entry> perc0025;
        private final List<Entry> perc0275;
        private final List<Entry> perc0725;
        private final List<Entry> perc0975;

        public IbbotsonCache() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ IbbotsonCache copy$default(IbbotsonCache ibbotsonCache, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
            if ((i & 1) != 0) {
                list = ibbotsonCache.perc0975;
            }
            if ((i & 2) != 0) {
                list2 = ibbotsonCache.perc0725;
            }
            if ((i & 4) != 0) {
                list3 = ibbotsonCache.perc0275;
            }
            if ((i & 8) != 0) {
                list4 = ibbotsonCache.perc0025;
            }
            if ((i & 16) != 0) {
                list5 = ibbotsonCache.mean;
            }
            if ((i & 32) != 0) {
                list6 = ibbotsonCache.investedAmount;
            }
            List list7 = list5;
            List list8 = list6;
            return ibbotsonCache.copy(list, list2, list3, list4, list7, list8);
        }

        public final List<Entry> component1() {
            return this.perc0975;
        }

        public final List<Entry> component2() {
            return this.perc0725;
        }

        public final List<Entry> component3() {
            return this.perc0275;
        }

        public final List<Entry> component4() {
            return this.perc0025;
        }

        public final List<Entry> component5() {
            return this.mean;
        }

        public final List<Entry> component6() {
            return this.investedAmount;
        }

        public final IbbotsonCache copy(List<Entry> perc0975, List<Entry> perc0725, List<Entry> perc0275, List<Entry> perc0025, List<Entry> mean, List<Entry> investedAmount) {
            Intrinsics.checkNotNullParameter(perc0975, "perc0975");
            Intrinsics.checkNotNullParameter(perc0725, "perc0725");
            Intrinsics.checkNotNullParameter(perc0275, "perc0275");
            Intrinsics.checkNotNullParameter(perc0025, "perc0025");
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
            return new IbbotsonCache(perc0975, perc0725, perc0275, perc0025, mean, investedAmount);
        }

        public boolean equals(Object r5) {
            if (this == r5) {
                return true;
            }
            if (!(r5 instanceof IbbotsonCache)) {
                return false;
            }
            IbbotsonCache ibbotsonCache = (IbbotsonCache) r5;
            return Intrinsics.areEqual(this.perc0975, ibbotsonCache.perc0975) && Intrinsics.areEqual(this.perc0725, ibbotsonCache.perc0725) && Intrinsics.areEqual(this.perc0275, ibbotsonCache.perc0275) && Intrinsics.areEqual(this.perc0025, ibbotsonCache.perc0025) && Intrinsics.areEqual(this.mean, ibbotsonCache.mean) && Intrinsics.areEqual(this.investedAmount, ibbotsonCache.investedAmount);
        }

        public int hashCode() {
            return (((((((((this.perc0975.hashCode() * 31) + this.perc0725.hashCode()) * 31) + this.perc0275.hashCode()) * 31) + this.perc0025.hashCode()) * 31) + this.mean.hashCode()) * 31) + this.investedAmount.hashCode();
        }

        public String toString() {
            return "IbbotsonCache(perc0975=" + this.perc0975 + ", perc0725=" + this.perc0725 + ", perc0275=" + this.perc0275 + ", perc0025=" + this.perc0025 + ", mean=" + this.mean + ", investedAmount=" + this.investedAmount + ")";
        }

        public IbbotsonCache(List<Entry> perc0975, List<Entry> perc0725, List<Entry> perc0275, List<Entry> perc0025, List<Entry> mean, List<Entry> investedAmount) {
            Intrinsics.checkNotNullParameter(perc0975, "perc0975");
            Intrinsics.checkNotNullParameter(perc0725, "perc0725");
            Intrinsics.checkNotNullParameter(perc0275, "perc0275");
            Intrinsics.checkNotNullParameter(perc0025, "perc0025");
            Intrinsics.checkNotNullParameter(mean, "mean");
            Intrinsics.checkNotNullParameter(investedAmount, "investedAmount");
            this.perc0975 = perc0975;
            this.perc0725 = perc0725;
            this.perc0275 = perc0275;
            this.perc0025 = perc0025;
            this.mean = mean;
            this.investedAmount = investedAmount;
        }

        public /* synthetic */ IbbotsonCache(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new ArrayList() : arrayList2, (i & 4) != 0 ? new ArrayList() : arrayList3, (i & 8) != 0 ? new ArrayList() : arrayList4, (i & 16) != 0 ? new ArrayList() : arrayList5, (i & 32) != 0 ? new ArrayList() : arrayList6);
        }

        public final List<Entry> getPerc0975() {
            return this.perc0975;
        }

        public final List<Entry> getPerc0725() {
            return this.perc0725;
        }

        public final List<Entry> getPerc0275() {
            return this.perc0275;
        }

        public final List<Entry> getPerc0025() {
            return this.perc0025;
        }

        public final List<Entry> getMean() {
            return this.mean;
        }

        public final List<Entry> getInvestedAmount() {
            return this.investedAmount;
        }
    }

    public final void init(ScreenPortfolioPreviewExpectedPerfContentBinding binding, final Function0<? extends Fragment> getPageFragment) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(getPageFragment, "getPageFragment");
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mData = new IbbotsonData(context);
        binding.expectedPerformanceExpectedValue.headerEntryLine.setVisibility(0);
        binding.expectedPerformanceExpectedValue.headerEntryLine.setBackgroundResource(R.color.ChartPrimaryMain);
        binding.expectedPerformanceExpectedValue.headerEntryLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17865x2f139706(), new MfSParam[0]));
        binding.expectedPerformanceInvestmentValue.headerEntryLine.setVisibility(0);
        binding.expectedPerformanceInvestmentValue.headerEntryLine.setBackgroundResource(R.color.ChartSecondaryMain);
        binding.expectedPerformanceInvestmentValue.headerEntryLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17866x239f390b(), new MfSParam[0]));
        binding.expectedPerformanceDisclaimer.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17857x29e01458(), new MfSParam[0]));
        LineChart lineChart = binding.expectedPerformanceChart;
        Intrinsics.checkNotNull(lineChart);
        PortfolioPreviewCommonsKt.initChart(lineChart, new ValueFormatter() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExpectedPerfContent$init$1$1
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return String.valueOf((int) value);
            }
        }, new ValueFormatter() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExpectedPerfContent$init$1$2
            @Override // com.github.mikephil.charting.formatter.ValueFormatter
            public String getFormattedValue(float value) {
                return MfStringUtils.formatAmountBig$default(MfStringUtils.INSTANCE, value, true, null, null, 12, null);
            }
        });
        this.mAnimator = new ChartDataSetAnimator(lineChart, 500L, new BounceInterpolator());
        EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding = binding.expectedPerformanceChartChance0025;
        ImageView imageView = entryPortfolioPreviewExpectedChanceRowCardBinding.chanceCardContent.chanceIcon;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setColorFilter(DSExtensionsKt.tokenToColor(context2, R.color.ChartPrimaryChild02));
        entryPortfolioPreviewExpectedChanceRowCardBinding.chanceCardContent.chanceTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17855xe1ccba9e(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(0.975d), false, 2, null))));
        entryPortfolioPreviewExpectedChanceRowCardBinding.chanceCardContent.chanceSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17856x98728c8a(), new MfSParam[0]));
        EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding2 = binding.expectedPerformanceChartChance0275;
        ImageView imageView2 = entryPortfolioPreviewExpectedChanceRowCardBinding2.chanceCardContent.chanceIcon;
        Context context3 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        imageView2.setColorFilter(DSExtensionsKt.tokenToColor(context3, R.color.ChartPrimaryChild01));
        entryPortfolioPreviewExpectedChanceRowCardBinding2.chanceCardContent.chanceTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17855xe1ccba9e(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(0.725d), false, 2, null))));
        entryPortfolioPreviewExpectedChanceRowCardBinding2.chanceCardContent.chanceSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17856x98728c8a(), new MfSParam[0]));
        EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding3 = binding.expectedPerformanceChartChance0725;
        ImageView imageView3 = entryPortfolioPreviewExpectedChanceRowCardBinding3.chanceCardContent.chanceIcon;
        Context context4 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        imageView3.setColorFilter(DSExtensionsKt.tokenToColor(context4, R.color.ChartPrimaryChild01));
        entryPortfolioPreviewExpectedChanceRowCardBinding3.chanceCardContent.chanceTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17855xe1ccba9e(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(0.275d), false, 2, null))));
        entryPortfolioPreviewExpectedChanceRowCardBinding3.chanceCardContent.chanceSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17856x98728c8a(), new MfSParam[0]));
        EntryPortfolioPreviewExpectedChanceRowCardBinding entryPortfolioPreviewExpectedChanceRowCardBinding4 = binding.expectedPerformanceChartChance0975;
        ImageView imageView4 = entryPortfolioPreviewExpectedChanceRowCardBinding4.chanceCardContent.chanceIcon;
        Context context5 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        imageView4.setColorFilter(DSExtensionsKt.tokenToColor(context5, R.color.ChartPrimaryChild02));
        entryPortfolioPreviewExpectedChanceRowCardBinding4.chanceCardContent.chanceTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17855xe1ccba9e(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(0.025000000000000022d), false, 2, null))));
        entryPortfolioPreviewExpectedChanceRowCardBinding4.chanceCardContent.chanceSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17856x98728c8a(), new MfSParam[0]));
        final LinkSimple linkSimple = binding.expectedPerformanceDisclaimerCTA;
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17859x556b157f(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExpectedPerfContent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioPreviewExpectedPerfContent.init$lambda$7$lambda$6(LinkSimple.this, getPageFragment, view);
            }
        });
    }

    public static final void init$lambda$7$lambda$6(LinkSimple linkSimple, Function0 function0, View view) {
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17864getWizardComponentPortfolioPreviewGraphExpectedTitleJxLJQgU(), new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17858x1a7df1cb(), new MfSParam[0]));
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty((Fragment) function0.invoke()), text, null, 2, null);
        BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExpectedPerfContent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    public final void setup(ScreenPortfolioPreviewExpectedPerfContentBinding binding, VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState) {
        IbbotsonCache ibbotsonCache;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        int maxIbbotsonYears = component.maxIbbotsonYears(11);
        component.setupEntries(Calendar.getInstance().get(1), maxIbbotsonYears, component.getInitialAmount().doubleValue(), component.getMonthlyContribution().doubleValue());
        setup$mapEntries(component.getIbbotsonDataLow(), this.mCacheLow);
        setup$mapEntries(component.getIbbotsonDataMedium(), this.mCacheMedium);
        setup$mapEntries(component.getIbbotsonDataHigh(), this.mCacheHigh);
        IbbotsonData ibbotsonData = this.mData;
        IbbotsonData ibbotsonData2 = null;
        if (ibbotsonData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData = null;
        }
        ibbotsonData.setHiddenEntries(this.mCacheLow, this.mCacheMedium, this.mCacheHigh);
        IbbotsonData ibbotsonData3 = this.mData;
        if (ibbotsonData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData3 = null;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[portfolioPreviewState.getPortfolioRisk().ordinal()];
        if (i == 1) {
            ibbotsonCache = this.mCacheLow;
        } else if (i == 2) {
            ibbotsonCache = this.mCacheMedium;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ibbotsonCache = this.mCacheHigh;
        }
        ibbotsonData3.setEntries(ibbotsonCache);
        LineChart lineChart = binding.expectedPerformanceChart;
        LineData lineData = new LineData();
        IbbotsonData ibbotsonData4 = this.mData;
        if (ibbotsonData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
        } else {
            ibbotsonData2 = ibbotsonData4;
        }
        lineData.addDataSet(ibbotsonData2.getPerc0975Low());
        lineData.addDataSet(ibbotsonData2.getPerc0025Low());
        lineData.addDataSet(ibbotsonData2.getPerc0975Medium());
        lineData.addDataSet(ibbotsonData2.getPerc0025Medium());
        lineData.addDataSet(ibbotsonData2.getPerc0975High());
        lineData.addDataSet(ibbotsonData2.getPerc0025High());
        lineData.addDataSet(ibbotsonData2.getPerc0975());
        lineData.addDataSet(ibbotsonData2.getPerc0725());
        lineData.addDataSet(ibbotsonData2.getPerc0275());
        lineData.addDataSet(ibbotsonData2.getPerc0025());
        lineData.addDataSet(ibbotsonData2.getMean());
        lineData.addDataSet(ibbotsonData2.getInvestedAmount());
        lineChart.setData(lineData);
        lineChart.getXAxis().setLabelCount(Math.min(6, maxIbbotsonYears), true);
        lineChart.invalidate();
    }

    private static final void setup$mapEntries$map(List<VMPortfolioPreview.IbbotsonEntries.Entry> list, List<Entry> list2) {
        list2.clear();
        List<VMPortfolioPreview.IbbotsonEntries.Entry> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (VMPortfolioPreview.IbbotsonEntries.Entry entry : list3) {
            arrayList.add(new Entry(entry.getX(), entry.getY(), entry.getData()));
        }
        list2.addAll(arrayList);
    }

    private static final void setup$mapEntries(VMPortfolioPreview.IbbotsonEntries ibbotsonEntries, IbbotsonCache ibbotsonCache) {
        setup$mapEntries$map(ibbotsonEntries.getPerc0975(), ibbotsonCache.getPerc0975());
        setup$mapEntries$map(ibbotsonEntries.getPerc0725(), ibbotsonCache.getPerc0725());
        setup$mapEntries$map(ibbotsonEntries.getPerc0275(), ibbotsonCache.getPerc0275());
        setup$mapEntries$map(ibbotsonEntries.getPerc0025(), ibbotsonCache.getPerc0025());
        setup$mapEntries$map(ibbotsonEntries.getMean(), ibbotsonCache.getMean());
        setup$mapEntries$map(ibbotsonEntries.getInvestedAmount(), ibbotsonCache.getInvestedAmount());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void select$default(PortfolioPreviewExpectedPerfContent portfolioPreviewExpectedPerfContent, ScreenPortfolioPreviewExpectedPerfContentBinding screenPortfolioPreviewExpectedPerfContentBinding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        portfolioPreviewExpectedPerfContent.select(screenPortfolioPreviewExpectedPerfContentBinding, portfolioPreviewState, function1);
    }

    public final void select(final ScreenPortfolioPreviewExpectedPerfContentBinding binding, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function1<? super IbbotsonCache, Unit> callback) {
        IbbotsonCache ibbotsonCache;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(portfolioPreviewState, "portfolioPreviewState");
        int i = WhenMappings.$EnumSwitchMapping$0[portfolioPreviewState.getPortfolioRisk().ordinal()];
        if (i == 1) {
            ibbotsonCache = this.mCacheLow;
        } else if (i == 2) {
            ibbotsonCache = this.mCacheMedium;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ibbotsonCache = this.mCacheHigh;
        }
        final IbbotsonCache ibbotsonCache2 = ibbotsonCache;
        final int i2 = Calendar.getInstance().get(1);
        final LineChart lineChart = binding.expectedPerformanceChart;
        lineChart.setOnChartValueSelectedListener(new OnChartValueSelectedListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewExpectedPerfContent$select$1$1
            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onNothingSelected() {
                PortfolioPreviewExpectedPerfContent.select$lambda$12$highlightValue(i2, ibbotsonCache2, lineChart, this);
            }

            @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
            public void onValueSelected(Entry e, Highlight h) {
                float x;
                double value;
                double value2;
                double value3;
                double value4;
                double value5;
                double value6;
                if (e != null) {
                    x = e.getX();
                } else if (h == null) {
                    return;
                } else {
                    x = h.getX();
                }
                this.mLastSelectedX = Float.valueOf(x);
                TextView textView = binding.expectedPerformanceExpectedValue.headerEntryValue;
                MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
                value = this.getValue(ibbotsonCache2.getMean(), x);
                textView.setText(MfStringUtils.formatAmount$default(mfStringUtils, value, false, false, (String) null, false, 28, (Object) null));
                TextView textView2 = binding.expectedPerformanceInvestmentValue.headerEntryValue;
                MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
                value2 = this.getValue(ibbotsonCache2.getInvestedAmount(), x);
                textView2.setText(MfStringUtils.formatAmount$default(mfStringUtils2, value2, false, false, (String) null, false, 28, (Object) null));
                binding.expectedPerformanceYear.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17867xbf85f3c5(), new MfSParam[0]) + StringUtils.SPACE + ((int) x));
                TextView textView3 = binding.expectedPerformanceChartChance0025.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils3 = MfStringUtils.INSTANCE;
                value3 = this.getValue(ibbotsonCache2.getPerc0025(), x);
                textView3.setText(MfStringUtils.formatAmount$default(mfStringUtils3, value3, false, false, (String) null, false, 28, (Object) null));
                TextView textView4 = binding.expectedPerformanceChartChance0275.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils4 = MfStringUtils.INSTANCE;
                value4 = this.getValue(ibbotsonCache2.getPerc0275(), x);
                textView4.setText(MfStringUtils.formatAmount$default(mfStringUtils4, value4, false, false, (String) null, false, 28, (Object) null));
                TextView textView5 = binding.expectedPerformanceChartChance0725.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils5 = MfStringUtils.INSTANCE;
                value5 = this.getValue(ibbotsonCache2.getPerc0725(), x);
                textView5.setText(MfStringUtils.formatAmount$default(mfStringUtils5, value5, false, false, (String) null, false, 28, (Object) null));
                TextView textView6 = binding.expectedPerformanceChartChance0975.chanceCardContent.chanceValue;
                MfStringUtils mfStringUtils6 = MfStringUtils.INSTANCE;
                value6 = this.getValue(ibbotsonCache2.getPerc0975(), x);
                textView6.setText(MfStringUtils.formatAmount$default(mfStringUtils6, value6, false, false, (String) null, false, 28, (Object) null));
                LineChart lineChart2 = lineChart;
                Intrinsics.checkNotNull(lineChart2);
                isNotAttached.performHapticFeedback(lineChart2);
            }
        });
        ChartDataSetAnimator chartDataSetAnimator = this.mAnimator;
        IbbotsonData ibbotsonData = null;
        if (chartDataSetAnimator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAnimator");
            chartDataSetAnimator = null;
        }
        ChartDataSetAnimator.Bundle[] bundleArr = new ChartDataSetAnimator.Bundle[5];
        LineData lineData = (LineData) lineChart.getData();
        IbbotsonData ibbotsonData2 = this.mData;
        if (ibbotsonData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData2 = null;
        }
        bundleArr[0] = new ChartDataSetAnimator.Bundle(lineData.getIndexOfDataSet(ibbotsonData2.getPerc0975()), ibbotsonCache2.getPerc0975());
        LineData lineData2 = (LineData) lineChart.getData();
        IbbotsonData ibbotsonData3 = this.mData;
        if (ibbotsonData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData3 = null;
        }
        bundleArr[1] = new ChartDataSetAnimator.Bundle(lineData2.getIndexOfDataSet(ibbotsonData3.getPerc0725()), ibbotsonCache2.getPerc0725());
        LineData lineData3 = (LineData) lineChart.getData();
        IbbotsonData ibbotsonData4 = this.mData;
        if (ibbotsonData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData4 = null;
        }
        bundleArr[2] = new ChartDataSetAnimator.Bundle(lineData3.getIndexOfDataSet(ibbotsonData4.getPerc0275()), ibbotsonCache2.getPerc0275());
        LineData lineData4 = (LineData) lineChart.getData();
        IbbotsonData ibbotsonData5 = this.mData;
        if (ibbotsonData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData5 = null;
        }
        bundleArr[3] = new ChartDataSetAnimator.Bundle(lineData4.getIndexOfDataSet(ibbotsonData5.getPerc0025()), ibbotsonCache2.getPerc0025());
        LineData lineData5 = (LineData) lineChart.getData();
        IbbotsonData ibbotsonData6 = this.mData;
        if (ibbotsonData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
        } else {
            ibbotsonData = ibbotsonData6;
        }
        bundleArr[4] = new ChartDataSetAnimator.Bundle(lineData5.getIndexOfDataSet(ibbotsonData.getMean()), ibbotsonCache2.getMean());
        chartDataSetAnimator.animate(bundleArr);
        select$lambda$12$highlightValue(i2, ibbotsonCache2, lineChart, this);
        if (callback != null) {
            callback.invoke(ibbotsonCache2);
        }
    }

    public static final void select$lambda$12$highlightValue(int i, IbbotsonCache ibbotsonCache, LineChart lineChart, PortfolioPreviewExpectedPerfContent portfolioPreviewExpectedPerfContent) {
        float size = i + ibbotsonCache.getMean().size();
        Float f = portfolioPreviewExpectedPerfContent.mLastSelectedX;
        if (f != null) {
            size = f.floatValue();
        }
        LineData lineData = (LineData) lineChart.getData();
        IbbotsonData ibbotsonData = portfolioPreviewExpectedPerfContent.mData;
        if (ibbotsonData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mData");
            ibbotsonData = null;
        }
        lineChart.highlightValue(size, lineData.getIndexOfDataSet(ibbotsonData.getInvestedAmount()), true);
    }

    public final double getValue(List<? extends Entry> r4, float x) {
        Object obj;
        Iterator<T> it = r4.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Entry) obj).getX() == x) {
                break;
            }
        }
        Entry entry = (Entry) obj;
        Object data = entry != null ? entry.getData() : null;
        IbbotsonInfo.ProjectedValue projectedValue = data instanceof IbbotsonInfo.ProjectedValue ? (IbbotsonInfo.ProjectedValue) data : null;
        if (projectedValue != null) {
            return projectedValue.getMarketValue();
        }
        return 0.0d;
    }

    public final double getValueMean(long year) {
        return getValue(this.mCacheMedium.getMean(), (float) year);
    }

    public final double getValueInvested(long year) {
        return getValue(this.mCacheMedium.getInvestedAmount(), (float) year);
    }

    public final double getValuePerc0025(long year) {
        return getValue(this.mCacheMedium.getPerc0025(), (float) year);
    }

    public final double getValuePerc0275(long year) {
        return getValue(this.mCacheMedium.getPerc0275(), (float) year);
    }

    public final double getValuePerc0725(long year) {
        return getValue(this.mCacheMedium.getPerc0725(), (float) year);
    }

    public final double getValuePerc0975(long year) {
        return getValue(this.mCacheMedium.getPerc0975(), (float) year);
    }
}
