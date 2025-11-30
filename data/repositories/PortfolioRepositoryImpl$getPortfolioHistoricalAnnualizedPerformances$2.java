package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioHistoricalAnnualizedPerformanceMapper;
import com.moneyfarm.data.publicApi.HistoricalAnnualizedPerformance;
import com.moneyfarm.domain.entities.portfolio.HistoricalAnnualizedPerformanceEntity;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/HistoricalAnnualizedPerformanceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends HistoricalAnnualizedPerformanceEntity>>, Object> {
    final /* synthetic */ List<HistoricalAnnualizedPerformanceEntity.Period> $periods;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ PerformanceTypeEntity $type;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, PerformanceTypeEntity performanceTypeEntity, List<? extends HistoricalAnnualizedPerformanceEntity.Period> list, Continuation<? super PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$type = performanceTypeEntity;
        this.$periods = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2(this.this$0, this.$portfolioId, this.$type, this.$periods, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends HistoricalAnnualizedPerformanceEntity>> continuation) {
        return invoke2((Continuation<? super List<HistoricalAnnualizedPerformanceEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<HistoricalAnnualizedPerformanceEntity>> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioHistoricalAnnualizedPerformances$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioHistoricalAnnualizedPerformanceMapper portfolioHistoricalAnnualizedPerformanceMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$portfolioId;
            String key = this.$type.getKey();
            List<HistoricalAnnualizedPerformanceEntity.Period> list = this.$periods;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((HistoricalAnnualizedPerformanceEntity.Period) it.next()).getKey());
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioHistoricalAnnualizedPerformances(str, key, arrayList, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable<HistoricalAnnualizedPerformance> iterable = (Iterable) obj;
        PortfolioRepositoryImpl portfolioRepositoryImpl = this.this$0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        for (HistoricalAnnualizedPerformance historicalAnnualizedPerformance : iterable) {
            portfolioHistoricalAnnualizedPerformanceMapper = portfolioRepositoryImpl.historicalAnnualizedPerformanceMapper;
            arrayList2.add(portfolioHistoricalAnnualizedPerformanceMapper.mapFrom(historicalAnnualizedPerformance));
        }
        return arrayList2;
    }
}
