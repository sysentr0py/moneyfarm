package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.trading.InstrumentDetailsUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.interactor.UseCase;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.ds.composables.models.ContributionLine;
import com.moneyfarm.ds.composables.models.ExpectedChartPoint;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.ds.composables.models.ProjectionLine;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import com.moneyfarm.ui.charts.extensions.ExpectedPerformanceChartMapperKt;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GeneratePotentialOfPacChartUseCase.kt */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\b\u0007\u0018\u0000 I2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0004FGHIB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00132\u0006\u0010\u0015\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\u0016J8\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\r2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001aH\u0002J,\u0010 \u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010\u000e2\b\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010#\u001a\u00020$H\u0002J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\r2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0\r2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010,\u001a\u0004\u0018\u00010$2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010.\u001a\u00020\u001eH\u0002J \u0010/\u001a\u0004\u0018\u00010\u00102\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0002\u00103J \u00104\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002J\u0019\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109H\u0000¢\u0006\u0004\b:\u0010;J*\u0010<\u001a\b\u0012\u0004\u0012\u0002H=0\r\"\u0004\b\u0000\u0010=2\f\u0010>\u001a\b\u0012\u0004\u0012\u0002H=0\r2\u0006\u0010?\u001a\u00020\u001eH\u0002J$\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020\u001a2\b\b\u0002\u0010B\u001a\u00020\u001a2\b\b\u0002\u0010C\u001a\u00020\u001aH\u0002J\u0010\u0010D\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase;", "Lcom/moneyfarm/domain/interactor/UseCase;", "Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$Params;", "Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "instrumentRepository", "Lcom/moneyfarm/domain/repository/InstrumentRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "instrumentDetailsUseCase", "Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;", "<init>", "(Lcom/moneyfarm/domain/repository/InstrumentRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/trading/InstrumentDetailsUseCase;)V", "historyData", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "instrumentDetail", "Lcom/moneyfarm/sections/instrument/model/DetailsInstrumentUIModel;", "cachedParams", "execute", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "input", "(Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$Params;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "projectedWealthPathContribAnnual", "Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$AnnualProjection;", "initialValue", "", "annualGrowthRate", "annualVolatility", "years", "", "monthlyContrib", "generateChart", "firstHistoryMarketPriceEntity", "latestHistoryMarketPriceEntity", "trend", "Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$Trend;", "getXLabels", "Ljava/util/Date;", "projectionLine", "Lcom/moneyfarm/ds/composables/models/ProjectionLine;", "contributionLine", "Lcom/moneyfarm/ds/composables/models/ContributionLine;", "getYLabels", "getAnnualizedReturnFromPrices", "prices", "periodsPerYear", "getInstrumentDetail", "portfolioId", "", "instrumentId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "normalizeLastMonth", "data", "isOlderThanFiveYears", "", "timestamp", "", "isOlderThanFiveYears$app_playStoreRelease", "(Ljava/lang/Long;)Z", "distributePointsEvenly", ExifInterface.GPS_DIRECTION_TRUE, "items", "maxPoints", "quantile", "p", "mean", "stdDev", "erfinv", "x", "AnnualProjection", "Trend", "Params", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class GeneratePotentialOfPacChartUseCase implements UseCase<Params, IbbotsonChartData> {
    public static final String ONE_MONTH = "1M";
    public static final int PERIOD_PER_YEAR = 12;
    private Params cachedParams;
    private List<HistoryMarketPriceEntity> historyData;
    private DetailsInstrumentUIModel instrumentDetail;
    private final InstrumentDetailsUseCase instrumentDetailsUseCase;
    private final InstrumentRepository instrumentRepository;
    private final UserDataSource userDataSource;
    public static final int $stable = 8;

    public GeneratePotentialOfPacChartUseCase(InstrumentRepository instrumentRepository, UserDataSource userDataSource, InstrumentDetailsUseCase instrumentDetailsUseCase) {
        Intrinsics.checkNotNullParameter(instrumentRepository, "instrumentRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(instrumentDetailsUseCase, "instrumentDetailsUseCase");
        this.instrumentRepository = instrumentRepository;
        this.userDataSource = userDataSource;
        this.instrumentDetailsUseCase = instrumentDetailsUseCase;
    }

    @Override // com.moneyfarm.domain.interactor.UseCase
    public /* bridge */ /* synthetic */ Object execute(Params params, Continuation<? super Either<? extends MfErrorEntity, ? extends IbbotsonChartData>> continuation) {
        return execute2(params, (Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>>) continuation);
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(Params params, Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GeneratePotentialOfPacChartUseCase$execute$2(this, params, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AnnualProjection> projectedWealthPathContribAnnual(double initialValue, double annualGrowthRate, double annualVolatility, int years, double monthlyContrib) {
        double d;
        List listOf = CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.1d), Double.valueOf(0.25d), Double.valueOf(0.5d), Double.valueOf(0.75d), Double.valueOf(0.9d)});
        double d2 = 1;
        double d3 = 2;
        double pow = (Math.pow(d2 + annualGrowthRate, 0.08333333333333333d) - d2) + d2;
        double log = Math.log(d2 + (Math.pow(annualVolatility / Math.sqrt(12.0d), d3) / Math.pow(pow, d3)));
        double log2 = Math.log(pow) - (log / d3);
        ArrayList arrayList = new ArrayList();
        if (years >= 0) {
            int i = 0;
            while (true) {
                int i2 = i * 12;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = listOf.iterator();
                while (it.hasNext()) {
                    double doubleValue = ((Number) it.next()).doubleValue();
                    double quantile$default = quantile$default(this, doubleValue, 0.0d, 0.0d, 6, null);
                    if (i2 > 0) {
                        double d4 = i2;
                        d = Math.exp((d4 * log2) + (Math.sqrt(d4 * log) * quantile$default)) * initialValue;
                        for (int i3 = 0; i3 < i2; i3++) {
                            double d5 = i2 - i3;
                            d += Math.exp((d5 * log2) + (Math.sqrt(d5 * log) * quantile$default)) * monthlyContrib;
                        }
                    } else {
                        d = initialValue;
                    }
                    linkedHashMap.put(Double.valueOf(doubleValue), Double.valueOf(d));
                }
                Double d6 = (Double) linkedHashMap.get(listOf.get(0));
                double doubleValue2 = d6 != null ? d6.doubleValue() : 0.0d;
                Double d7 = (Double) linkedHashMap.get(listOf.get(1));
                double doubleValue3 = d7 != null ? d7.doubleValue() : 0.0d;
                Double d8 = (Double) linkedHashMap.get(listOf.get(2));
                double doubleValue4 = d8 != null ? d8.doubleValue() : 0.0d;
                Double d9 = (Double) linkedHashMap.get(listOf.get(3));
                double doubleValue5 = d9 != null ? d9.doubleValue() : 0.0d;
                Double d10 = (Double) linkedHashMap.get(listOf.get(4));
                arrayList.add(new AnnualProjection(i, doubleValue2, doubleValue3, doubleValue4, doubleValue5, d10 != null ? d10.doubleValue() : 0.0d));
                if (i == years) {
                    break;
                }
                i++;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IbbotsonChartData generateChart(Params input, HistoryMarketPriceEntity firstHistoryMarketPriceEntity, HistoryMarketPriceEntity latestHistoryMarketPriceEntity, Trend trend) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        List<AnnualProjection> projectedWealthPathContribAnnual = projectedWealthPathContribAnnual(0.0d, trend.getAnnualizedReturn(), trend.getAnnualizedVolatility(), input.getYears(), input.getMonthlyContribution());
        LocalDate now = LocalDate.now();
        List<AnnualProjection> list = projectedWealthPathContribAnnual;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (AnnualProjection annualProjection : list) {
            LocalDate withYear = now.withYear(now.getYear() + annualProjection.getYear());
            Intrinsics.checkNotNullExpressionValue(withYear, "withYear(...)");
            arrayList.add(new ExpectedChartPoint.ProjectionPoint(withYear, annualProjection.getMedian(), annualProjection.getMin(), annualProjection.getConeInnerMin(), annualProjection.getConeInnerMax(), annualProjection.getMax()));
        }
        ProjectionLine projectionLine = new ProjectionLine(arrayList);
        IntRange intRange = new IntRange(0, input.getYears());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            LocalDate withYear2 = now.withYear(now.getYear() + nextInt);
            Intrinsics.checkNotNullExpressionValue(withYear2, "withYear(...)");
            arrayList2.add(new ExpectedChartPoint.ContributionPoint(withYear2, input.getMonthlyContribution() * 12 * nextInt));
        }
        ContributionLine contributionLine = new ContributionLine(arrayList2);
        double median = projectedWealthPathContribAnnual.get(input.getYears()).getMedian();
        double monthlyContribution = input.getMonthlyContribution() * 12 * input.getYears();
        DetailsInstrumentUIModel detailsInstrumentUIModel = this.instrumentDetail;
        String currency = (detailsInstrumentUIModel == null || (detailedInstrumentEntity = detailsInstrumentUIModel.getDetailedInstrumentEntity()) == null) ? null : detailedInstrumentEntity.getCurrency();
        if (currency == null) {
            currency = "";
        }
        return new IbbotsonChartData(projectionLine, contributionLine, firstHistoryMarketPriceEntity != null ? ExpectedPerformanceChartMapperKt.toHistoricalChartPoint(firstHistoryMarketPriceEntity) : null, latestHistoryMarketPriceEntity != null ? ExpectedPerformanceChartMapperKt.toHistoricalChartPoint(latestHistoryMarketPriceEntity) : null, getXLabels(projectionLine, contributionLine), getYLabels(projectionLine, contributionLine), Double.valueOf(median), Double.valueOf(monthlyContribution), currency);
    }

    private final List<Date> getXLabels(ProjectionLine projectionLine, ContributionLine contributionLine) {
        List<ExpectedChartPoint.ProjectionPoint> data = projectionLine.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(((ExpectedChartPoint.ProjectionPoint) it.next()).getX());
        }
        ArrayList arrayList2 = arrayList;
        List<ExpectedChartPoint.ContributionPoint> data2 = contributionLine.getData();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(data2, 10));
        Iterator<T> it2 = data2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ExpectedChartPoint.ContributionPoint) it2.next()).getX());
        }
        List distributePointsEvenly = distributePointsEvenly(CollectionsKt.sorted(CollectionsKt.distinct(CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList3))), 5);
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(distributePointsEvenly, 10));
        Iterator it3 = distributePointsEvenly.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Date.from(((LocalDate) it3.next()).atStartOfDay(ZoneId.systemDefault()).toInstant()));
        }
        return arrayList4;
    }

    private final List<Double> getYLabels(ProjectionLine projectionLine, ContributionLine contributionLine) {
        if (!projectionLine.getData().isEmpty()) {
            ExpectedChartPoint.ProjectionPoint projectionPoint = (ExpectedChartPoint.ProjectionPoint) CollectionsKt.lastOrNull((List) projectionLine.getData());
            Iterator<T> it = projectionLine.getData().iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            double y = ((ExpectedChartPoint.ProjectionPoint) it.next()).getY();
            while (it.hasNext()) {
                y = Math.min(y, ((ExpectedChartPoint.ProjectionPoint) it.next()).getY());
            }
            Iterator<T> it2 = projectionLine.getData().iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            double y2 = ((ExpectedChartPoint.ProjectionPoint) it2.next()).getY();
            while (it2.hasNext()) {
                y2 = Math.max(y2, ((ExpectedChartPoint.ProjectionPoint) it2.next()).getY());
            }
            Double valueOf = Double.valueOf(y);
            ExpectedChartPoint.ContributionPoint contributionPoint = (ExpectedChartPoint.ContributionPoint) CollectionsKt.getOrNull(contributionLine.getData(), contributionLine.getData().size() - 2);
            return CollectionsKt.sortedWith(CollectionsKt.listOfNotNull((Object[]) new Double[]{valueOf, contributionPoint != null ? Double.valueOf(contributionPoint.getY()) : null, projectionPoint != null ? Double.valueOf(projectionPoint.getOuterUpperBound()) : null, projectionPoint != null ? Double.valueOf(projectionPoint.getInnerLowerBound()) : null, projectionPoint != null ? Double.valueOf(projectionPoint.getInnerUpperBound()) : null, Double.valueOf(y2)}), new Comparator() { // from class: com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase$getYLabels$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Double.valueOf(((Number) t2).doubleValue()), Double.valueOf(((Number) t).doubleValue()));
                }
            });
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Trend getAnnualizedReturnFromPrices$default(GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase, List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 12;
        }
        return generatePotentialOfPacChartUseCase.getAnnualizedReturnFromPrices(list, i);
    }

    private final Trend getAnnualizedReturnFromPrices(List<HistoryMarketPriceEntity> prices, int periodsPerYear) {
        if (prices.size() < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = prices.size();
        for (int i = 1; i < size; i++) {
            BigDecimal divide = prices.get(i).getPrice().divide(prices.get(i - 1).getPrice(), RoundingMode.HALF_EVEN);
            Intrinsics.checkNotNullExpressionValue(divide, "divide(...)");
            arrayList.add(Double.valueOf(Math.log(divide.doubleValue())));
        }
        ArrayList arrayList2 = arrayList;
        double sumOfDouble = CollectionsKt.sumOfDouble(arrayList2) / arrayList.size();
        Iterator it = arrayList2.iterator();
        double d = 0.0d;
        while (it.hasNext()) {
            d += Math.pow(((Number) it.next()).doubleValue() - sumOfDouble, 2);
        }
        double d2 = periodsPerYear;
        return new Trend(Math.exp(sumOfDouble * d2) - 1, Math.sqrt(d / (arrayList.size() - 1)) * Math.sqrt(d2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0098, code lost:
    
        if (r10 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009a, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (r10 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getInstrumentDetail(String str, String str2, Continuation<? super DetailsInstrumentUIModel> continuation) {
        GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1 generatePotentialOfPacChartUseCase$getInstrumentDetail$1;
        int i;
        if (continuation instanceof GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1) {
            generatePotentialOfPacChartUseCase$getInstrumentDetail$1 = (GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1) continuation;
            if ((generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label & Integer.MIN_VALUE) != 0) {
                generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label -= Integer.MIN_VALUE;
                Object obj = generatePotentialOfPacChartUseCase$getInstrumentDetail$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = this.userDataSource;
                    generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$1 = str2;
                    generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label = 1;
                    obj = userDataSource.getPortfolioDetail(str, generatePotentialOfPacChartUseCase$getInstrumentDetail$1);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return ((Either) obj).getOrNull();
                    }
                    str2 = (String) generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$1;
                    str = (String) generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either) obj).getOrNull();
                InstrumentDetailsUseCase instrumentDetailsUseCase = this.instrumentDetailsUseCase;
                InstrumentDetailsUseCase.Params params = new InstrumentDetailsUseCase.Params(portfolioDefinition, str2, FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()));
                generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
                generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label = 2;
                obj = instrumentDetailsUseCase.execute2(params, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) generatePotentialOfPacChartUseCase$getInstrumentDetail$1);
            }
        }
        generatePotentialOfPacChartUseCase$getInstrumentDetail$1 = new GeneratePotentialOfPacChartUseCase$getInstrumentDetail$1(this, continuation);
        Object obj2 = generatePotentialOfPacChartUseCase$getInstrumentDetail$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label;
        if (i != 0) {
        }
        PortfolioDefinition portfolioDefinition2 = (PortfolioDefinition) ((Either) obj2).getOrNull();
        InstrumentDetailsUseCase instrumentDetailsUseCase2 = this.instrumentDetailsUseCase;
        InstrumentDetailsUseCase.Params params2 = new InstrumentDetailsUseCase.Params(portfolioDefinition2, str2, FeatureProviders.INSTANCE.isEnabled(new Feature.RecurringPlan()));
        generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
        generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        generatePotentialOfPacChartUseCase$getInstrumentDetail$1.L$2 = SpillingKt.nullOutSpilledVariable(portfolioDefinition2);
        generatePotentialOfPacChartUseCase$getInstrumentDetail$1.label = 2;
        obj2 = instrumentDetailsUseCase2.execute2(params2, (Continuation<? super Either<? extends MfErrorEntity, DetailsInstrumentUIModel>>) generatePotentialOfPacChartUseCase$getInstrumentDetail$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<HistoryMarketPriceEntity> normalizeLastMonth(List<HistoryMarketPriceEntity> data) {
        if (data == null || data.size() < 2) {
            return data;
        }
        ZoneId systemDefault = ZoneId.systemDefault();
        HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.last((List) data);
        HistoryMarketPriceEntity historyMarketPriceEntity2 = data.get(data.size() - 2);
        Long date = historyMarketPriceEntity.getDate();
        ChronoLocalDateTime<LocalDate> localDateTime = date != null ? Instant.ofEpochMilli(date.longValue()).atZone(systemDefault).toLocalDateTime() : null;
        Long date2 = historyMarketPriceEntity2.getDate();
        ChronoLocalDateTime<LocalDate> localDateTime2 = date2 != null ? Instant.ofEpochMilli(date2.longValue()).atZone(systemDefault).toLocalDateTime() : null;
        return (localDateTime == null || localDateTime2 == null || !Intrinsics.areEqual(YearMonth.from(localDateTime), YearMonth.from(localDateTime2))) ? data : CollectionsKt.dropLast(data, 1);
    }

    public final boolean isOlderThanFiveYears$app_playStoreRelease(Long timestamp) {
        if (timestamp == null) {
            return false;
        }
        return Instant.ofEpochMilli(timestamp.longValue()).atZone(ZoneId.systemDefault()).toLocalDate().isBefore(LocalDate.now().minusYears(5L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> List<T> distributePointsEvenly(List<? extends T> items, int maxPoints) {
        if (items.size() <= maxPoints) {
            return items;
        }
        if (maxPoints <= 2) {
            return CollectionsKt.listOf(CollectionsKt.first((List) items), CollectionsKt.last((List) items));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        int i = maxPoints - 1;
        for (int i2 = 1; i2 < i; i2++) {
            arrayList.add(Integer.valueOf(((items.size() - 1) * i2) / i));
        }
        arrayList.add(Integer.valueOf(items.size() - 1));
        List distinct = CollectionsKt.distinct(arrayList);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(distinct, 10));
        Iterator<T> it = distinct.iterator();
        while (it.hasNext()) {
            arrayList2.add(items.get(((Number) it.next()).intValue()));
        }
        return arrayList2;
    }

    private final double quantile(double p, double mean, double stdDev) {
        return mean + (stdDev * Math.sqrt(2.0d) * erfinv((2 * p) - 1));
    }

    static /* synthetic */ double quantile$default(GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase, double d, double d2, double d3, int i, Object obj) {
        if ((i & 2) != 0) {
            d2 = 0.0d;
        }
        double d4 = d2;
        if ((i & 4) != 0) {
            d3 = 1.0d;
        }
        return generatePotentialOfPacChartUseCase.quantile(d, d4, d3);
    }

    private final double erfinv(double x) {
        double log = Math.log(1 - (x * x));
        double d = 2;
        double d2 = (d / 0.46181412007769956d) + (log / d);
        return (x < 0.0d ? -1 : 1) * Math.sqrt(Math.sqrt((d2 * d2) - (log / 0.147d)) - d2);
    }

    /* compiled from: GeneratePotentialOfPacChartUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$AnnualProjection;", "", "year", "", "min", "", "coneInnerMin", "median", "coneInnerMax", "max", "<init>", "(IDDDDD)V", "getYear", "()I", "getMin", "()D", "getConeInnerMin", "getMedian", "getConeInnerMax", "getMax", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class AnnualProjection {
        public static final int $stable = 0;
        private final double coneInnerMax;
        private final double coneInnerMin;
        private final double max;
        private final double median;
        private final double min;
        private final int year;

        public static /* synthetic */ AnnualProjection copy$default(AnnualProjection annualProjection, int i, double d, double d2, double d3, double d4, double d5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = annualProjection.year;
            }
            if ((i2 & 2) != 0) {
                d = annualProjection.min;
            }
            if ((i2 & 4) != 0) {
                d2 = annualProjection.coneInnerMin;
            }
            if ((i2 & 8) != 0) {
                d3 = annualProjection.median;
            }
            if ((i2 & 16) != 0) {
                d4 = annualProjection.coneInnerMax;
            }
            if ((i2 & 32) != 0) {
                d5 = annualProjection.max;
            }
            double d6 = d5;
            double d7 = d4;
            double d8 = d3;
            return annualProjection.copy(i, d, d2, d8, d7, d6);
        }

        /* renamed from: component1, reason: from getter */
        public final int getYear() {
            return this.year;
        }

        /* renamed from: component2, reason: from getter */
        public final double getMin() {
            return this.min;
        }

        /* renamed from: component3, reason: from getter */
        public final double getConeInnerMin() {
            return this.coneInnerMin;
        }

        /* renamed from: component4, reason: from getter */
        public final double getMedian() {
            return this.median;
        }

        /* renamed from: component5, reason: from getter */
        public final double getConeInnerMax() {
            return this.coneInnerMax;
        }

        /* renamed from: component6, reason: from getter */
        public final double getMax() {
            return this.max;
        }

        public final AnnualProjection copy(int year, double min, double coneInnerMin, double median, double coneInnerMax, double max) {
            return new AnnualProjection(year, min, coneInnerMin, median, coneInnerMax, max);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AnnualProjection)) {
                return false;
            }
            AnnualProjection annualProjection = (AnnualProjection) other;
            return this.year == annualProjection.year && Double.compare(this.min, annualProjection.min) == 0 && Double.compare(this.coneInnerMin, annualProjection.coneInnerMin) == 0 && Double.compare(this.median, annualProjection.median) == 0 && Double.compare(this.coneInnerMax, annualProjection.coneInnerMax) == 0 && Double.compare(this.max, annualProjection.max) == 0;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.year) * 31) + Double.hashCode(this.min)) * 31) + Double.hashCode(this.coneInnerMin)) * 31) + Double.hashCode(this.median)) * 31) + Double.hashCode(this.coneInnerMax)) * 31) + Double.hashCode(this.max);
        }

        public String toString() {
            return "AnnualProjection(year=" + this.year + ", min=" + this.min + ", coneInnerMin=" + this.coneInnerMin + ", median=" + this.median + ", coneInnerMax=" + this.coneInnerMax + ", max=" + this.max + ")";
        }

        public AnnualProjection(int i, double d, double d2, double d3, double d4, double d5) {
            this.year = i;
            this.min = d;
            this.coneInnerMin = d2;
            this.median = d3;
            this.coneInnerMax = d4;
            this.max = d5;
        }

        public final double getConeInnerMax() {
            return this.coneInnerMax;
        }

        public final double getConeInnerMin() {
            return this.coneInnerMin;
        }

        public final double getMax() {
            return this.max;
        }

        public final double getMedian() {
            return this.median;
        }

        public final double getMin() {
            return this.min;
        }

        public final int getYear() {
            return this.year;
        }
    }

    /* compiled from: GeneratePotentialOfPacChartUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$Trend;", "", "annualizedReturn", "", "annualizedVolatility", "<init>", "(DD)V", "getAnnualizedReturn", "()D", "getAnnualizedVolatility", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Trend {
        public static final int $stable = 0;
        private final double annualizedReturn;
        private final double annualizedVolatility;

        public static /* synthetic */ Trend copy$default(Trend trend, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = trend.annualizedReturn;
            }
            if ((i & 2) != 0) {
                d2 = trend.annualizedVolatility;
            }
            return trend.copy(d, d2);
        }

        /* renamed from: component1, reason: from getter */
        public final double getAnnualizedReturn() {
            return this.annualizedReturn;
        }

        /* renamed from: component2, reason: from getter */
        public final double getAnnualizedVolatility() {
            return this.annualizedVolatility;
        }

        public final Trend copy(double annualizedReturn, double annualizedVolatility) {
            return new Trend(annualizedReturn, annualizedVolatility);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Trend)) {
                return false;
            }
            Trend trend = (Trend) other;
            return Double.compare(this.annualizedReturn, trend.annualizedReturn) == 0 && Double.compare(this.annualizedVolatility, trend.annualizedVolatility) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.annualizedReturn) * 31) + Double.hashCode(this.annualizedVolatility);
        }

        public String toString() {
            return "Trend(annualizedReturn=" + this.annualizedReturn + ", annualizedVolatility=" + this.annualizedVolatility + ")";
        }

        public Trend(double d, double d2) {
            this.annualizedReturn = d;
            this.annualizedVolatility = d2;
        }

        public final double getAnnualizedReturn() {
            return this.annualizedReturn;
        }

        public final double getAnnualizedVolatility() {
            return this.annualizedVolatility;
        }
    }

    /* compiled from: GeneratePotentialOfPacChartUseCase.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0015\u001a\u00020\bH\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/core/interactors/trading/GeneratePotentialOfPacChartUseCase$Params;", "", "portfolioId", "", "instrumentId", "monthlyContribution", "", "years", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;DI)V", "getPortfolioId", "()Ljava/lang/String;", "getInstrumentId", "getMonthlyContribution", "()D", "getYears", "()I", "equals", "", Request.JsonKeys.OTHER, "hashCode", "component1", "component2", "component3", "component4", "copy", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Params {
        public static final int $stable = 0;
        private final String instrumentId;
        private final double monthlyContribution;
        private final String portfolioId;
        private final int years;

        public static /* synthetic */ Params copy$default(Params params, String str, String str2, double d, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = params.portfolioId;
            }
            if ((i2 & 2) != 0) {
                str2 = params.instrumentId;
            }
            if ((i2 & 4) != 0) {
                d = params.monthlyContribution;
            }
            if ((i2 & 8) != 0) {
                i = params.years;
            }
            int i3 = i;
            return params.copy(str, str2, d, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component3, reason: from getter */
        public final double getMonthlyContribution() {
            return this.monthlyContribution;
        }

        /* renamed from: component4, reason: from getter */
        public final int getYears() {
            return this.years;
        }

        public final Params copy(String portfolioId, String instrumentId, double monthlyContribution, int years) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            return new Params(portfolioId, instrumentId, monthlyContribution, years);
        }

        public String toString() {
            return "Params(portfolioId=" + this.portfolioId + ", instrumentId=" + this.instrumentId + ", monthlyContribution=" + this.monthlyContribution + ", years=" + this.years + ")";
        }

        public Params(String portfolioId, String instrumentId, double d, int i) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            this.portfolioId = portfolioId;
            this.instrumentId = instrumentId;
            this.monthlyContribution = d;
            this.years = i;
        }

        public /* synthetic */ Params(String str, String str2, double d, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i2 & 4) != 0 ? 200.0d : d, (i2 & 8) != 0 ? 20 : i);
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final double getMonthlyContribution() {
            return this.monthlyContribution;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final int getYears() {
            return this.years;
        }

        public boolean equals(Object other) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase.Params");
            Params params = (Params) other;
            return this.years == params.years && Intrinsics.areEqual(this.portfolioId, params.portfolioId) && Intrinsics.areEqual(this.instrumentId, params.instrumentId);
        }

        public int hashCode() {
            return (((((Double.hashCode(this.monthlyContribution) * 31) + this.years) * 31) + this.portfolioId.hashCode()) * 31) + this.instrumentId.hashCode();
        }
    }
}
