package com.moneyfarm.sections.portfolioanalytics.portfolioinsight;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.Criteria;
import com.moneyfarm.domain.entities.portfolio.PortfolioBreakdownEntity;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.salesforce.marketingcloud.push.g;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import net.zetetic.database.DatabaseUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioInsightViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel$breakdown$2$1", f = "PortfolioInsightViewModel.kt", i = {0, 1, 2, 2, 2}, l = {88, 90, DatabaseUtils.STATEMENT_OTHER}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", g.h, "$i$a$-let-PortfolioInsightViewModel$breakdown$2$1$3"}, s = {"L$0", "L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PortfolioInsightViewModel$breakdown$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Pair<Criteria, Set<String>> $cacheKey;
    final /* synthetic */ Criteria $criteria;
    final /* synthetic */ Set<String> $portfoliosId;
    final /* synthetic */ PortfolioInsightViewModel $this_run;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioInsightViewModel$breakdown$2$1(PortfolioInsightViewModel portfolioInsightViewModel, Set<String> set, Criteria criteria, Pair<? extends Criteria, ? extends Set<String>> pair, Continuation<? super PortfolioInsightViewModel$breakdown$2$1> continuation) {
        super(2, continuation);
        this.$this_run = portfolioInsightViewModel;
        this.$portfoliosId = set;
        this.$criteria = criteria;
        this.$cacheKey = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PortfolioInsightViewModel$breakdown$2$1 portfolioInsightViewModel$breakdown$2$1 = new PortfolioInsightViewModel$breakdown$2$1(this.$this_run, this.$portfoliosId, this.$criteria, this.$cacheKey, continuation);
        portfolioInsightViewModel$breakdown$2$1.L$0 = obj;
        return portfolioInsightViewModel$breakdown$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioInsightViewModel$breakdown$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00bf, code lost:
    
        if (r9.emit(r2, r8) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c1, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (r9 == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
    
        if (r9.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r8) == r1) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        PortfolioRepository portfolioRepository;
        LiveDataResult.Failure failure;
        MutableStateFlow mutableStateFlow2;
        Map map;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.$this_run._resultFlow;
            this.L$0 = coroutineScope;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                Either either = (Either) obj;
                PortfolioInsightViewModel portfolioInsightViewModel = this.$this_run;
                Pair<Criteria, Set<String>> pair = this.$cacheKey;
                if (either instanceof Either.Right) {
                    PortfolioBreakdownEntity portfolioBreakdownEntity = (PortfolioBreakdownEntity) ((Either.Right) either).getValue();
                    map = portfolioInsightViewModel.cachedBreakdown;
                    map.put(pair, portfolioBreakdownEntity);
                    failure = new LiveDataResult.Success(portfolioBreakdownEntity);
                } else if (either instanceof Either.Left) {
                    failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                PortfolioInsightViewModel portfolioInsightViewModel2 = this.$this_run;
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    mutableStateFlow2 = portfolioInsightViewModel2._resultFlow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
                    this.I$0 = 0;
                    this.label = 3;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        portfolioRepository = this.$this_run.portfolioRepository;
        this.L$0 = coroutineScope;
        this.label = 2;
        obj = portfolioRepository.getPortfolioBreakdown(this.$portfoliosId, CollectionsKt.listOf(this.$criteria), this);
    }
}
