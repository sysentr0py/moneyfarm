package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioDisinvestmentRequestMapper;
import com.moneyfarm.data.mappers.portfolio.PortfolioDisinvestmentRequestStatusMapper;
import com.moneyfarm.data.publicApi.PortfolioDisinvestmentRequest;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getDisinvestmentRequests$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getDisinvestmentRequests$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PortfolioDisinvestmentRequestEntity>>, Object> {
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ PortfolioDisinvestmentRequestEntity.Status $status;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getDisinvestmentRequests$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, PortfolioDisinvestmentRequestEntity.Status status, Continuation<? super PortfolioRepositoryImpl$getDisinvestmentRequests$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$status = status;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getDisinvestmentRequests$2(this.this$0, this.$portfolioId, this.$status, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super List<? extends PortfolioDisinvestmentRequestEntity>> continuation) {
        return ((PortfolioRepositoryImpl$getDisinvestmentRequests$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioDisinvestmentRequestStatusMapper portfolioDisinvestmentRequestStatusMapper;
        PortfolioDisinvestmentRequestMapper portfolioDisinvestmentRequestMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$portfolioId;
            portfolioDisinvestmentRequestStatusMapper = this.this$0.disinvestmentRequestStatusMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioDisinvestmentRequests(str, portfolioDisinvestmentRequestStatusMapper.mapTo(this.$status), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterable iterable = (Iterable) obj;
        portfolioDisinvestmentRequestMapper = this.this$0.disinvestmentRequestMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(portfolioDisinvestmentRequestMapper.mapFrom((PortfolioDisinvestmentRequest) it.next()));
        }
        return arrayList;
    }
}
