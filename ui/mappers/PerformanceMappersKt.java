package com.moneyfarm.ui.mappers;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceInfo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: PerformanceMappers.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\b\u0012\u0004\u0012\u00020\b0\u0006¨\u0006\t"}, d2 = {"toPerformanceInfo", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceInfo;", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$ExpectedPerformances;", "monthlyContribution", "", "toPerformanceHistoryList", "", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$HistoricalPerformance;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceMappersKt {
    public static final PerformanceInfo toPerformanceInfo(ModelPortfolioEntity.ExpectedPerformances expectedPerformances, double d) {
        ModelPortfolioEntity.ExpectedPerformances expectedPerformances2 = expectedPerformances;
        Intrinsics.checkNotNullParameter(expectedPerformances2, "<this>");
        int i = Calendar.getInstance().get(1);
        IntRange intRange = new IntRange(i, CollectionsKt.getLastIndex(expectedPerformances2.getMean()) + i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            arrayList.add(new SimpleDateFormat("dd-MM-yyyy", Locale.ITALIAN).parse("1-1-" + nextInt));
        }
        ArrayList arrayList2 = arrayList;
        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> mean = expectedPerformances2.getMean();
        Iterator it2 = arrayList2.iterator();
        Iterator<T> it3 = mean.iterator();
        ArrayList arrayList3 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(arrayList2, 10), CollectionsKt.collectionSizeOrDefault(mean, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            arrayList3.add(new PerformanceHistory((Date) it2.next(), ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it3.next()).getExpectedValue()));
        }
        ArrayList arrayList4 = arrayList3;
        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> percentage0025 = expectedPerformances2.getPercentage0025();
        Iterator it4 = arrayList2.iterator();
        Iterator<T> it5 = percentage0025.iterator();
        ArrayList arrayList5 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(arrayList2, 10), CollectionsKt.collectionSizeOrDefault(percentage0025, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            arrayList5.add(new PerformanceHistory((Date) it4.next(), ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it5.next()).getExpectedValue()));
        }
        ArrayList arrayList6 = arrayList5;
        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> percentage0275 = expectedPerformances2.getPercentage0275();
        Iterator it6 = arrayList2.iterator();
        Iterator<T> it7 = percentage0275.iterator();
        ArrayList arrayList7 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(arrayList2, 10), CollectionsKt.collectionSizeOrDefault(percentage0275, 10)));
        while (it6.hasNext() && it7.hasNext()) {
            arrayList7.add(new PerformanceHistory((Date) it6.next(), ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it7.next()).getExpectedValue()));
        }
        ArrayList arrayList8 = arrayList7;
        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> percentage0725 = expectedPerformances2.getPercentage0725();
        Iterator it8 = arrayList2.iterator();
        Iterator<T> it9 = percentage0725.iterator();
        ArrayList arrayList9 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(arrayList2, 10), CollectionsKt.collectionSizeOrDefault(percentage0725, 10)));
        while (it8.hasNext() && it9.hasNext()) {
            arrayList9.add(new PerformanceHistory((Date) it8.next(), ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it9.next()).getExpectedValue()));
        }
        ArrayList arrayList10 = arrayList9;
        List<ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance> percentage0975 = expectedPerformances2.getPercentage0975();
        Iterator it10 = arrayList2.iterator();
        Iterator<T> it11 = percentage0975.iterator();
        ArrayList arrayList11 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(arrayList2, 10), CollectionsKt.collectionSizeOrDefault(percentage0975, 10)));
        while (it10.hasNext() && it11.hasNext()) {
            arrayList11.add(new PerformanceHistory((Date) it10.next(), ((ModelPortfolioEntity.ExpectedPerformances.ExpectedPerformance) it11.next()).getExpectedValue()));
        }
        ArrayList arrayList12 = arrayList11;
        ArrayList arrayList13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it12 = arrayList2.iterator();
        int i2 = 0;
        int i3 = 0;
        while (it12.hasNext()) {
            Object next = it12.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList13.add(new PerformanceHistory((Date) next, Double.valueOf(expectedPerformances2.getMean().get(i2).getExpectedValue().doubleValue() + (12 * d * i3))));
            expectedPerformances2 = expectedPerformances;
            i3 = i4;
            it12 = it12;
            i2 = 0;
        }
        return new PerformanceInfo(arrayList4, arrayList12, arrayList10, arrayList8, arrayList6, arrayList13);
    }

    public static final List<PerformanceHistory> toPerformanceHistoryList(List<ModelPortfolioEntity.HistoricalPerformance> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ModelPortfolioEntity.HistoricalPerformance> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ModelPortfolioEntity.HistoricalPerformance historicalPerformance : list2) {
            double d = 100;
            arrayList.add(new PerformanceHistory(MfStringUtils.INSTANCE.parseServerDate(historicalPerformance.getDate()), Double.valueOf((historicalPerformance.getPerformance().doubleValue() - d) / d)));
        }
        return arrayList;
    }
}
