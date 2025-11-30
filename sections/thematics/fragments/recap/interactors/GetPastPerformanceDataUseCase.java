package com.moneyfarm.sections.thematics.fragments.recap.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.ui.mappers.PerformanceMappersKt;
import com.moneyfarm.ui.portfolio.uimodels.PerformanceHistory;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetPastPerformanceDataUseCase.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r0\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002H\u0002J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "", "Lcom/moneyfarm/domain/entities/portfolio/ModelPortfolioEntity$HistoricalPerformance;", "Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase$Result;", "<init>", "()V", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPerformanceData", "Lkotlin/Pair;", "", "", "items", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "getYear", "item", "Result", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class GetPastPerformanceDataUseCase implements UseCase<List<? extends ModelPortfolioEntity.HistoricalPerformance>, Result> {
    public static final int $stable = 0;

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(List<? extends ModelPortfolioEntity.HistoricalPerformance> list, Continuation<? super Either<? extends MfErrorEntity, ? extends Result>> continuation) {
        return execute2((List<ModelPortfolioEntity.HistoricalPerformance>) list, (Continuation<? super Either<? extends MfErrorEntity, Result>>) continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(List<ModelPortfolioEntity.HistoricalPerformance> list, Continuation<? super Either<? extends MfErrorEntity, Result>> continuation) {
        List<Pair<Integer, Double>> performanceData = getPerformanceData(PerformanceMappersKt.toPerformanceHistoryList(list));
        List<PerformanceHistory> performanceHistoryList = PerformanceMappersKt.toPerformanceHistoryList(list);
        List<Pair<Integer, Double>> list2 = performanceData;
        Iterator<T> it = list2.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            next = (Pair) next;
            if (((Number) pair.getSecond()).doubleValue() > ((Number) next.getSecond()).doubleValue()) {
                next = pair;
            }
        }
        Pair pair2 = (Pair) next;
        Iterator<T> it2 = list2.iterator();
        if (!it2.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next2 = it2.next();
        while (it2.hasNext()) {
            Pair pair3 = (Pair) it2.next();
            next2 = (Pair) next2;
            if (((Number) pair3.getSecond()).doubleValue() < ((Number) next2.getSecond()).doubleValue()) {
                next2 = pair3;
            }
        }
        return new Either.Right(new Result(performanceHistoryList, (Pair) next2, pair2));
    }

    private final List<Pair<Integer, Double>> getPerformanceData(List<PerformanceHistory> items) {
        Number value;
        PerformanceHistory performanceHistory;
        int i = Calendar.getInstance().get(1);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (hashSet.add(Integer.valueOf(getYear((PerformanceHistory) obj)))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        for (Object obj2 : arrayList2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PerformanceHistory performanceHistory2 = (PerformanceHistory) obj2;
            if (i2 == CollectionsKt.getLastIndex(arrayList2)) {
                performanceHistory = (PerformanceHistory) CollectionsKt.last((List) items);
            } else {
                performanceHistory = (PerformanceHistory) arrayList2.get(i3);
            }
            int year = getYear(performanceHistory2);
            if (year != i) {
                double d = 1;
                arrayList3.add(TuplesKt.to(Integer.valueOf(year), Double.valueOf(((performanceHistory.getValue().doubleValue() + d) / (performanceHistory2.getValue().doubleValue() + d)) - d)));
            }
            i2 = i3;
        }
        if (arrayList3.isEmpty()) {
            Integer valueOf = Integer.valueOf(getYear((PerformanceHistory) CollectionsKt.getOrNull(arrayList2, 0)));
            PerformanceHistory performanceHistory3 = (PerformanceHistory) CollectionsKt.getOrNull(arrayList2, 0);
            arrayList3.add(TuplesKt.to(valueOf, Double.valueOf((performanceHistory3 == null || (value = performanceHistory3.getValue()) == null) ? 0.0d : value.doubleValue())));
        }
        return arrayList3;
    }

    private final int getYear(PerformanceHistory item) {
        if ((item != null ? item.getDate() : null) != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(item.getDate());
            return calendar.get(1);
        }
        return Calendar.getInstance().get(1);
    }

    /* compiled from: GetPastPerformanceDataUseCase.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J\u0015\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003JE\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/interactors/GetPastPerformanceDataUseCase$Result;", "", "history", "", "Lcom/moneyfarm/ui/portfolio/uimodels/PerformanceHistory;", "worstYearPerformance", "Lkotlin/Pair;", "", "", "bestYearPerformance", "<init>", "(Ljava/util/List;Lkotlin/Pair;Lkotlin/Pair;)V", "getHistory", "()Ljava/util/List;", "getWorstYearPerformance", "()Lkotlin/Pair;", "getBestYearPerformance", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Result {
        public static final int $stable = 8;
        private final Pair<Integer, Double> bestYearPerformance;
        private final List<PerformanceHistory> history;
        private final Pair<Integer, Double> worstYearPerformance;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Result copy$default(Result result, List list, Pair pair, Pair pair2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = result.history;
            }
            if ((i & 2) != 0) {
                pair = result.worstYearPerformance;
            }
            if ((i & 4) != 0) {
                pair2 = result.bestYearPerformance;
            }
            return result.copy(list, pair, pair2);
        }

        public final List<PerformanceHistory> component1() {
            return this.history;
        }

        public final Pair<Integer, Double> component2() {
            return this.worstYearPerformance;
        }

        public final Pair<Integer, Double> component3() {
            return this.bestYearPerformance;
        }

        public final Result copy(List<PerformanceHistory> history, Pair<Integer, Double> worstYearPerformance, Pair<Integer, Double> bestYearPerformance) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(worstYearPerformance, "worstYearPerformance");
            Intrinsics.checkNotNullParameter(bestYearPerformance, "bestYearPerformance");
            return new Result(history, worstYearPerformance, bestYearPerformance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return Intrinsics.areEqual(this.history, result.history) && Intrinsics.areEqual(this.worstYearPerformance, result.worstYearPerformance) && Intrinsics.areEqual(this.bestYearPerformance, result.bestYearPerformance);
        }

        public int hashCode() {
            return (((this.history.hashCode() * 31) + this.worstYearPerformance.hashCode()) * 31) + this.bestYearPerformance.hashCode();
        }

        public String toString() {
            return "Result(history=" + this.history + ", worstYearPerformance=" + this.worstYearPerformance + ", bestYearPerformance=" + this.bestYearPerformance + ")";
        }

        public Result(List<PerformanceHistory> history, Pair<Integer, Double> worstYearPerformance, Pair<Integer, Double> bestYearPerformance) {
            Intrinsics.checkNotNullParameter(history, "history");
            Intrinsics.checkNotNullParameter(worstYearPerformance, "worstYearPerformance");
            Intrinsics.checkNotNullParameter(bestYearPerformance, "bestYearPerformance");
            this.history = history;
            this.worstYearPerformance = worstYearPerformance;
            this.bestYearPerformance = bestYearPerformance;
        }

        public final Pair<Integer, Double> getBestYearPerformance() {
            return this.bestYearPerformance;
        }

        public final List<PerformanceHistory> getHistory() {
            return this.history;
        }

        public final Pair<Integer, Double> getWorstYearPerformance() {
            return this.worstYearPerformance;
        }
    }
}
