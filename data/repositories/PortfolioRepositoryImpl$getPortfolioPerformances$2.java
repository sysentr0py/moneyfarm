package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioPerformanceMapper;
import com.moneyfarm.data.publicApi.PortfolioPerformances;
import com.moneyfarm.domain.entities.portfolio.PerformanceTypeEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioPerformanceEntity;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPerformanceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioPerformances$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioPerformances$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PortfolioPerformanceEntity>>, Object> {
    final /* synthetic */ List<PerformanceTypeEntity> $performanceTypes;
    final /* synthetic */ List<PortfolioPerformanceEntity.Period> $periods;
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioRepositoryImpl$getPortfolioPerformances$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, List<? extends PerformanceTypeEntity> list, List<? extends PortfolioPerformanceEntity.Period> list2, Continuation<? super PortfolioRepositoryImpl$getPortfolioPerformances$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$performanceTypes = list;
        this.$periods = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioPerformances$2(this.this$0, this.$portfolioId, this.$performanceTypes, this.$periods, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends PortfolioPerformanceEntity>> continuation) {
        return invoke2((Continuation<? super List<PortfolioPerformanceEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<PortfolioPerformanceEntity>> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioPerformances$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioPerformanceMapper portfolioPerformanceMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$portfolioId;
            List<PerformanceTypeEntity> list = this.$performanceTypes;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PerformanceTypeEntity) it.next()).getKey());
            }
            ArrayList arrayList2 = arrayList;
            List<PortfolioPerformanceEntity.Period> list2 = this.$periods;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((PortfolioPerformanceEntity.Period) it2.next()).getKey());
            }
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioPerformances(str, arrayList2, arrayList3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<PortfolioPerformances.Entry> items = ((PortfolioPerformances) obj).getItems();
        portfolioPerformanceMapper = this.this$0.portfolioPerformanceMapper;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it3 = items.iterator();
        while (it3.hasNext()) {
            arrayList4.add(portfolioPerformanceMapper.mapFrom((PortfolioPerformances.Entry) it3.next()));
        }
        return arrayList4;
    }
}
