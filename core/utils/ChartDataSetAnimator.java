package com.moneyfarm.core.utils;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.mikephil.charting.charts.Chart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.interfaces.datasets.IDataSet;
import io.sentry.protocol.Request;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ChartDataSetAnimator.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB#\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013H\u0002J\u001f\u0010\u0015\u001a\u00020\u00112\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0017\"\u00020\u0018¢\u0006\u0002\u0010\u0019J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bR\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/core/utils/ChartDataSetAnimator;", "", "chart", "Lcom/github/mikephil/charting/charts/Chart;", "duration", "", "interpolator", "Landroid/view/animation/Interpolator;", "<init>", "(Lcom/github/mikephil/charting/charts/Chart;JLandroid/view/animation/Interpolator;)V", "getChart", "()Lcom/github/mikephil/charting/charts/Chart;", "getDuration", "()J", "getInterpolator", "()Landroid/view/animation/Interpolator;", "startAnimation", "", "animateValue", "Lkotlin/Function1;", "", "animate", "bundles", "", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator$Bundle;", "([Lcom/moneyfarm/core/utils/ChartDataSetAnimator$Bundle;)V", "bundle", "Lcom/moneyfarm/core/utils/ChartDataSetAnimator$PieBundle;", "Bundle", "PieBundle", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class ChartDataSetAnimator {
    public static final int $stable = 8;
    private final Chart<?> chart;
    private final long duration;
    private final Interpolator interpolator;

    public ChartDataSetAnimator(Chart<?> chart, long j, Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.chart = chart;
        this.duration = j;
        this.interpolator = interpolator;
    }

    public final Chart<?> getChart() {
        return this.chart;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    /* compiled from: ChartDataSetAnimator.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/core/utils/ChartDataSetAnimator$Bundle;", "", "dataSetIndex", "", "newData", "", "Lcom/github/mikephil/charting/data/Entry;", "<init>", "(ILjava/util/List;)V", "getDataSetIndex", "()I", "getNewData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Bundle {
        public static final int $stable = 8;
        private final int dataSetIndex;
        private final List<Entry> newData;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Bundle copy$default(Bundle bundle, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = bundle.dataSetIndex;
            }
            if ((i2 & 2) != 0) {
                list = bundle.newData;
            }
            return bundle.copy(i, list);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDataSetIndex() {
            return this.dataSetIndex;
        }

        public final List<Entry> component2() {
            return this.newData;
        }

        public final Bundle copy(int dataSetIndex, List<? extends Entry> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            return new Bundle(dataSetIndex, newData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bundle)) {
                return false;
            }
            Bundle bundle = (Bundle) other;
            return this.dataSetIndex == bundle.dataSetIndex && Intrinsics.areEqual(this.newData, bundle.newData);
        }

        public int hashCode() {
            return (Integer.hashCode(this.dataSetIndex) * 31) + this.newData.hashCode();
        }

        public String toString() {
            return "Bundle(dataSetIndex=" + this.dataSetIndex + ", newData=" + this.newData + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Bundle(int i, List<? extends Entry> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            this.dataSetIndex = i;
            this.newData = newData;
        }

        public final int getDataSetIndex() {
            return this.dataSetIndex;
        }

        public final List<Entry> getNewData() {
            return this.newData;
        }
    }

    /* compiled from: ChartDataSetAnimator.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/core/utils/ChartDataSetAnimator$PieBundle;", "", "newData", "", "Lcom/github/mikephil/charting/data/PieEntry;", "colors", "", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getNewData", "()Ljava/util/List;", "getColors", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class PieBundle {
        public static final int $stable = 8;
        private final List<Integer> colors;
        private final List<PieEntry> newData;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PieBundle copy$default(PieBundle pieBundle, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = pieBundle.newData;
            }
            if ((i & 2) != 0) {
                list2 = pieBundle.colors;
            }
            return pieBundle.copy(list, list2);
        }

        public final List<PieEntry> component1() {
            return this.newData;
        }

        public final List<Integer> component2() {
            return this.colors;
        }

        public final PieBundle copy(List<? extends PieEntry> newData, List<Integer> colors) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            Intrinsics.checkNotNullParameter(colors, "colors");
            return new PieBundle(newData, colors);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PieBundle)) {
                return false;
            }
            PieBundle pieBundle = (PieBundle) other;
            return Intrinsics.areEqual(this.newData, pieBundle.newData) && Intrinsics.areEqual(this.colors, pieBundle.colors);
        }

        public int hashCode() {
            return (this.newData.hashCode() * 31) + this.colors.hashCode();
        }

        public String toString() {
            return "PieBundle(newData=" + this.newData + ", colors=" + this.colors + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PieBundle(List<? extends PieEntry> newData, List<Integer> colors) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            Intrinsics.checkNotNullParameter(colors, "colors");
            this.newData = newData;
            this.colors = colors;
        }

        public final List<Integer> getColors() {
            return this.colors;
        }

        public final List<PieEntry> getNewData() {
            return this.newData;
        }
    }

    private final void startAnimation(final Function1<? super Float, Unit> animateValue) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(this.duration);
        ofFloat.setInterpolator(this.interpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.core.utils.ChartDataSetAnimator$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ChartDataSetAnimator.startAnimation$lambda$1$lambda$0(Function1.this, this, valueAnimator);
            }
        });
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimation$lambda$1$lambda$0(Function1 function1, ChartDataSetAnimator chartDataSetAnimator, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        function1.invoke((Float) animatedValue);
        chartDataSetAnimator.chart.notifyDataSetChanged();
        chartDataSetAnimator.chart.refreshDrawableState();
        chartDataSetAnimator.chart.invalidate();
    }

    public final void animate(final Bundle... bundles) {
        Intrinsics.checkNotNullParameter(bundles, "bundles");
        startAnimation(new Function1() { // from class: com.moneyfarm.core.utils.ChartDataSetAnimator$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit animate$lambda$4;
                animate$lambda$4 = ChartDataSetAnimator.animate$lambda$4(bundles, this, ((Float) obj).floatValue());
                return animate$lambda$4;
            }
        });
    }

    public final void animate(final PieBundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        startAnimation(new Function1() { // from class: com.moneyfarm.core.utils.ChartDataSetAnimator$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit animate$lambda$6;
                animate$lambda$6 = ChartDataSetAnimator.animate$lambda$6(ChartDataSetAnimator.this, bundle, ((Float) obj).floatValue());
                return animate$lambda$6;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.github.mikephil.charting.data.ChartData] */
    public static final Unit animate$lambda$6(ChartDataSetAnimator chartDataSetAnimator, PieBundle pieBundle, float f) {
        IDataSet dataSetByIndex = chartDataSetAnimator.chart.getData().getDataSetByIndex(0);
        PieDataSet pieDataSet = dataSetByIndex instanceof PieDataSet ? (PieDataSet) dataSetByIndex : null;
        if (pieDataSet == null) {
            return Unit.INSTANCE;
        }
        List<PieEntry> values = pieDataSet.getValues();
        pieDataSet.clear();
        Iterator<Integer> it = CollectionsKt.getIndices(pieBundle.getNewData()).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            float value = pieBundle.getNewData().get(nextInt).getValue();
            Intrinsics.checkNotNull(values);
            PieEntry pieEntry = (PieEntry) CollectionsKt.getOrNull(values, nextInt);
            float value2 = pieEntry != null ? pieEntry.getValue() : value;
            pieDataSet.addEntry(new PieEntry(value2 + ((value - value2) * f), pieBundle.getNewData().get(nextInt).getData()));
        }
        pieDataSet.setColors(pieBundle.getColors());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.github.mikephil.charting.data.ChartData] */
    public static final Unit animate$lambda$4(Bundle[] bundleArr, ChartDataSetAnimator chartDataSetAnimator, float f) {
        for (Bundle bundle : bundleArr) {
            IDataSet dataSetByIndex = chartDataSetAnimator.chart.getData().getDataSetByIndex(bundle.getDataSetIndex());
            LineDataSet lineDataSet = dataSetByIndex instanceof LineDataSet ? (LineDataSet) dataSetByIndex : null;
            if (lineDataSet != null) {
                List<T> values = lineDataSet.getValues();
                lineDataSet.clear();
                Iterator<Integer> it = CollectionsKt.getIndices(bundle.getNewData()).iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    Intrinsics.checkNotNull(values);
                    Entry entry = (Entry) CollectionsKt.getOrNull(values, nextInt);
                    if (entry == null) {
                        entry = bundle.getNewData().get(nextInt);
                    }
                    float y = entry.getY();
                    Entry entry2 = (Entry) CollectionsKt.getOrNull(values, nextInt);
                    if (entry2 == null) {
                        entry2 = bundle.getNewData().get(nextInt);
                    }
                    float x = entry2.getX();
                    lineDataSet.addEntry(new Entry(x + ((bundle.getNewData().get(nextInt).getX() - x) * f), y + ((bundle.getNewData().get(nextInt).getY() - y) * f), bundle.getNewData().get(nextInt).getData()));
                }
            }
        }
        return Unit.INSTANCE;
    }
}
