package com.moneyfarm.core.interactors.trading;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.ds.composables.models.ExpectedChartPoint;
import com.moneyfarm.ds.composables.models.IbbotsonChartData;
import com.moneyfarm.sections.instrument.model.DetailsInstrumentUIModel;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GeneratePotentialOfPacChartUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/ds/composables/models/IbbotsonChartData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.interactors.trading.GeneratePotentialOfPacChartUseCase$execute$2", f = "GeneratePotentialOfPacChartUseCase.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {44, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u246", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GeneratePotentialOfPacChartUseCase$execute$2$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u246", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-GeneratePotentialOfPacChartUseCase$execute$2$1"}, s = {"L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
public final class GeneratePotentialOfPacChartUseCase$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends IbbotsonChartData>>, Object> {
    final /* synthetic */ GeneratePotentialOfPacChartUseCase.Params $input;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ GeneratePotentialOfPacChartUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneratePotentialOfPacChartUseCase$execute$2(GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase, GeneratePotentialOfPacChartUseCase.Params params, Continuation<? super GeneratePotentialOfPacChartUseCase$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = generatePotentialOfPacChartUseCase;
        this.$input = params;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeneratePotentialOfPacChartUseCase$execute$2(this.this$0, this.$input, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends IbbotsonChartData>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, IbbotsonChartData>> continuation) {
        return ((GeneratePotentialOfPacChartUseCase$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x00ee, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r7, r14) == false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0128 A[Catch: all -> 0x002d, RaiseCancellationException -> 0x0030, TryCatch #5 {RaiseCancellationException -> 0x0030, all -> 0x002d, blocks: (B:7:0x0025, B:9:0x0118, B:10:0x011e, B:12:0x0128, B:13:0x012b, B:15:0x013a, B:16:0x0148, B:18:0x014e, B:21:0x015a, B:26:0x015e, B:27:0x0173, B:29:0x0179, B:31:0x0193, B:33:0x01a1, B:36:0x01ea, B:38:0x01f0, B:41:0x0212, B:43:0x021a, B:45:0x0220, B:47:0x0234, B:49:0x023b, B:51:0x0262, B:54:0x0269, B:62:0x01fa, B:63:0x01fe, B:65:0x0204, B:71:0x01a8, B:72:0x01b3, B:74:0x01b9, B:77:0x028a, B:90:0x00e0, B:92:0x00e6, B:94:0x00f0), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x013a A[Catch: all -> 0x002d, RaiseCancellationException -> 0x0030, TryCatch #5 {RaiseCancellationException -> 0x0030, all -> 0x002d, blocks: (B:7:0x0025, B:9:0x0118, B:10:0x011e, B:12:0x0128, B:13:0x012b, B:15:0x013a, B:16:0x0148, B:18:0x014e, B:21:0x015a, B:26:0x015e, B:27:0x0173, B:29:0x0179, B:31:0x0193, B:33:0x01a1, B:36:0x01ea, B:38:0x01f0, B:41:0x0212, B:43:0x021a, B:45:0x0220, B:47:0x0234, B:49:0x023b, B:51:0x0262, B:54:0x0269, B:62:0x01fa, B:63:0x01fe, B:65:0x0204, B:71:0x01a8, B:72:0x01b3, B:74:0x01b9, B:77:0x028a, B:90:0x00e0, B:92:0x00e6, B:94:0x00f0), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00e6 A[Catch: all -> 0x002d, RaiseCancellationException -> 0x0030, TryCatch #5 {RaiseCancellationException -> 0x0030, all -> 0x002d, blocks: (B:7:0x0025, B:9:0x0118, B:10:0x011e, B:12:0x0128, B:13:0x012b, B:15:0x013a, B:16:0x0148, B:18:0x014e, B:21:0x015a, B:26:0x015e, B:27:0x0173, B:29:0x0179, B:31:0x0193, B:33:0x01a1, B:36:0x01ea, B:38:0x01f0, B:41:0x0212, B:43:0x021a, B:45:0x0220, B:47:0x0234, B:49:0x023b, B:51:0x0262, B:54:0x0269, B:62:0x01fa, B:63:0x01fe, B:65:0x0204, B:71:0x01a8, B:72:0x01b3, B:74:0x01b9, B:77:0x028a, B:90:0x00e0, B:92:0x00e6, B:94:0x00f0), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase;
        GeneratePotentialOfPacChartUseCase.Params params;
        DefaultRaise defaultRaise2;
        DefaultRaise defaultRaise3;
        List list;
        InstrumentRepository instrumentRepository;
        Object seriesOfHistoryMarketPrice$default;
        int i;
        int i2;
        int i3;
        int i4;
        GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase2;
        GeneratePotentialOfPacChartUseCase.Params params2;
        Object obj2;
        GeneratePotentialOfPacChartUseCase.Params params3;
        int i5;
        int i6;
        int i7;
        int i8;
        GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase3;
        DetailsInstrumentUIModel detailsInstrumentUIModel;
        Object instrumentDetail;
        GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase4;
        GeneratePotentialOfPacChartUseCase.Params params4;
        GeneratePotentialOfPacChartUseCase.Params params5;
        List list2;
        List normalizeLastMonth;
        List list3;
        GeneratePotentialOfPacChartUseCase.Trend annualizedReturnFromPrices$default;
        IbbotsonChartData generateChart;
        Long date;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = this.label;
        int i10 = 1;
        try {
            if (i9 == 0) {
                ResultKt.throwOnFailure(obj);
                generatePotentialOfPacChartUseCase = this.this$0;
                params = this.$input;
                defaultRaise2 = new DefaultRaise(false);
                try {
                    defaultRaise3 = defaultRaise2;
                    list = generatePotentialOfPacChartUseCase.historyData;
                    if (list != null) {
                        params3 = generatePotentialOfPacChartUseCase.cachedParams;
                        if (Intrinsics.areEqual(params3, params)) {
                            i5 = 0;
                            i6 = 0;
                            i7 = 0;
                            i8 = 0;
                            generatePotentialOfPacChartUseCase3 = generatePotentialOfPacChartUseCase;
                            defaultRaise = defaultRaise2;
                            detailsInstrumentUIModel = generatePotentialOfPacChartUseCase3.instrumentDetail;
                            if (detailsInstrumentUIModel != null) {
                                params4 = generatePotentialOfPacChartUseCase3.cachedParams;
                            }
                            String portfolioId = params.getPortfolioId();
                            String instrumentId = params.getInstrumentId();
                            this.L$0 = generatePotentialOfPacChartUseCase3;
                            this.L$1 = params;
                            this.L$2 = defaultRaise;
                            this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                            this.L$4 = generatePotentialOfPacChartUseCase3;
                            this.I$0 = i8;
                            this.I$1 = i7;
                            this.I$2 = i6;
                            this.I$3 = i5;
                            this.label = 2;
                            instrumentDetail = generatePotentialOfPacChartUseCase3.getInstrumentDetail(portfolioId, instrumentId, this);
                            if (instrumentDetail != coroutine_suspended) {
                                generatePotentialOfPacChartUseCase4 = generatePotentialOfPacChartUseCase3;
                                generatePotentialOfPacChartUseCase3.instrumentDetail = (DetailsInstrumentUIModel) instrumentDetail;
                                generatePotentialOfPacChartUseCase3 = generatePotentialOfPacChartUseCase4;
                                params5 = generatePotentialOfPacChartUseCase3.cachedParams;
                                if (!Intrinsics.areEqual(params5, params)) {
                                }
                                ZoneId systemDefault = ZoneId.systemDefault();
                                list2 = generatePotentialOfPacChartUseCase3.historyData;
                                normalizeLastMonth = generatePotentialOfPacChartUseCase3.normalizeLastMonth(list2);
                                IbbotsonChartData ibbotsonChartData = null;
                                if (normalizeLastMonth != null) {
                                }
                                defaultRaise.complete();
                                return new Either.Right(ibbotsonChartData);
                            }
                            return coroutine_suspended;
                        }
                    }
                    instrumentRepository = generatePotentialOfPacChartUseCase.instrumentRepository;
                    String instrumentId2 = params.getInstrumentId();
                    this.L$0 = generatePotentialOfPacChartUseCase;
                    this.L$1 = params;
                    this.L$2 = defaultRaise2;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                    this.L$4 = generatePotentialOfPacChartUseCase;
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.I$3 = 0;
                    this.label = 1;
                    seriesOfHistoryMarketPrice$default = InstrumentRepository.getSeriesOfHistoryMarketPrice$default(instrumentRepository, instrumentId2, null, null, GeneratePotentialOfPacChartUseCase.ONE_MONTH, null, this, 16, null);
                    if (seriesOfHistoryMarketPrice$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                    generatePotentialOfPacChartUseCase2 = generatePotentialOfPacChartUseCase;
                    params2 = params;
                    obj2 = defaultRaise3;
                } catch (RaiseCancellationException e) {
                    e = e;
                    defaultRaise = defaultRaise2;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                } catch (Throwable th) {
                    th = th;
                    defaultRaise = defaultRaise2;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            } else {
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    generatePotentialOfPacChartUseCase3 = (GeneratePotentialOfPacChartUseCase) this.L$4;
                    defaultRaise = (DefaultRaise) this.L$2;
                    GeneratePotentialOfPacChartUseCase.Params params6 = (GeneratePotentialOfPacChartUseCase.Params) this.L$1;
                    generatePotentialOfPacChartUseCase4 = (GeneratePotentialOfPacChartUseCase) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    params = params6;
                    instrumentDetail = obj;
                    generatePotentialOfPacChartUseCase3.instrumentDetail = (DetailsInstrumentUIModel) instrumentDetail;
                    generatePotentialOfPacChartUseCase3 = generatePotentialOfPacChartUseCase4;
                    params5 = generatePotentialOfPacChartUseCase3.cachedParams;
                    if (!Intrinsics.areEqual(params5, params)) {
                        generatePotentialOfPacChartUseCase3.cachedParams = params;
                    }
                    ZoneId systemDefault2 = ZoneId.systemDefault();
                    list2 = generatePotentialOfPacChartUseCase3.historyData;
                    normalizeLastMonth = generatePotentialOfPacChartUseCase3.normalizeLastMonth(list2);
                    IbbotsonChartData ibbotsonChartData2 = null;
                    if (normalizeLastMonth != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = normalizeLastMonth.iterator();
                        while (it.hasNext()) {
                            Long date2 = ((HistoryMarketPriceEntity) it.next()).getDate();
                            if (date2 != null) {
                                arrayList.add(date2);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(Instant.ofEpochMilli(((Number) it2.next()).longValue()).atZone(systemDefault2).toLocalDateTime());
                        }
                        Iterator it3 = arrayList3.iterator();
                        if (it3.hasNext()) {
                            ArrayList arrayList4 = new ArrayList();
                            Object next = it3.next();
                            while (it3.hasNext()) {
                                Object next2 = it3.next();
                                arrayList4.add(Boxing.boxBoolean(Intrinsics.areEqual(YearMonth.from((LocalDateTime) next2), YearMonth.from((LocalDateTime) next).plusMonths(1L))));
                                next = next2;
                                i10 = i10;
                            }
                            list3 = arrayList4;
                        } else {
                            list3 = CollectionsKt.emptyList();
                        }
                        int i11 = i10;
                        if (list3 != null) {
                            List list4 = list3;
                            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                Iterator it4 = list4.iterator();
                                while (it4.hasNext()) {
                                    if (!((Boolean) it4.next()).booleanValue()) {
                                        break;
                                    }
                                }
                            }
                            HistoryMarketPriceEntity historyMarketPriceEntity = (HistoryMarketPriceEntity) CollectionsKt.firstOrNull(normalizeLastMonth);
                            if (((historyMarketPriceEntity == null || (date = historyMarketPriceEntity.getDate()) == null) ? false : !generatePotentialOfPacChartUseCase3.isOlderThanFiveYears$app_playStoreRelease(Boxing.boxLong(date.longValue()))) && (annualizedReturnFromPrices$default = GeneratePotentialOfPacChartUseCase.getAnnualizedReturnFromPrices$default(generatePotentialOfPacChartUseCase3, normalizeLastMonth, 0, 2, null)) != null) {
                                generateChart = generatePotentialOfPacChartUseCase3.generateChart(params, (HistoryMarketPriceEntity) CollectionsKt.firstOrNull(normalizeLastMonth), (HistoryMarketPriceEntity) CollectionsKt.last(normalizeLastMonth), annualizedReturnFromPrices$default);
                                List<ExpectedChartPoint.ProjectionPoint> data = generateChart.getProjectionLine().getData();
                                List<ExpectedChartPoint.ContributionPoint> data2 = generateChart.getContributionLine().getData();
                                if (data.size() >= 2 && data2.size() >= 2) {
                                    if ((data.get(i11).getY() < data2.get(i11).getY() ? i11 : 0) == 0) {
                                        ibbotsonChartData2 = generateChart;
                                    }
                                }
                            }
                        }
                    }
                    defaultRaise.complete();
                    return new Either.Right(ibbotsonChartData2);
                }
                int i12 = this.I$3;
                int i13 = this.I$2;
                int i14 = this.I$1;
                int i15 = this.I$0;
                GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase5 = (GeneratePotentialOfPacChartUseCase) this.L$4;
                obj2 = (Raise) this.L$3;
                DefaultRaise defaultRaise4 = (DefaultRaise) this.L$2;
                params2 = (GeneratePotentialOfPacChartUseCase.Params) this.L$1;
                GeneratePotentialOfPacChartUseCase generatePotentialOfPacChartUseCase6 = (GeneratePotentialOfPacChartUseCase) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    defaultRaise2 = defaultRaise4;
                    generatePotentialOfPacChartUseCase2 = generatePotentialOfPacChartUseCase6;
                    generatePotentialOfPacChartUseCase = generatePotentialOfPacChartUseCase5;
                    i4 = i15;
                    i3 = i14;
                    i2 = i13;
                    i = i12;
                    seriesOfHistoryMarketPrice$default = obj;
                } catch (RaiseCancellationException e2) {
                    e = e2;
                    defaultRaise = defaultRaise4;
                    defaultRaise.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                } catch (Throwable th2) {
                    th = th2;
                    defaultRaise = defaultRaise4;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            generatePotentialOfPacChartUseCase.historyData = (List) ((Either) seriesOfHistoryMarketPrice$default).getOrNull();
            defaultRaise3 = obj2;
            generatePotentialOfPacChartUseCase3 = generatePotentialOfPacChartUseCase2;
            params = params2;
            i8 = i4;
            i7 = i3;
            i6 = i2;
            i5 = i;
            defaultRaise = defaultRaise2;
            detailsInstrumentUIModel = generatePotentialOfPacChartUseCase3.instrumentDetail;
            if (detailsInstrumentUIModel != null) {
            }
            String portfolioId2 = params.getPortfolioId();
            String instrumentId3 = params.getInstrumentId();
            this.L$0 = generatePotentialOfPacChartUseCase3;
            this.L$1 = params;
            this.L$2 = defaultRaise;
            this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
            this.L$4 = generatePotentialOfPacChartUseCase3;
            this.I$0 = i8;
            this.I$1 = i7;
            this.I$2 = i6;
            this.I$3 = i5;
            this.label = 2;
            instrumentDetail = generatePotentialOfPacChartUseCase3.getInstrumentDetail(portfolioId2, instrumentId3, this);
            if (instrumentDetail != coroutine_suspended) {
            }
            return coroutine_suspended;
        } catch (RaiseCancellationException e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
