package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.repository.PortfolioRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1", f = "PortfolioDetailViewModel.kt", i = {}, l = {1545}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PortfolioDefinition.Holding>>, Object> {
    final /* synthetic */ PortfolioDefinition $portfolio;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, Continuation<? super PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolio = portfolioDefinition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1(this.this$0, this.$portfolio, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PortfolioDefinition.Holding>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<PortfolioDefinition.Holding>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PortfolioDefinition.Holding>> continuation) {
        return ((PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            obj = PortfolioRepository.getPortfolioHoldings$default(userDataSource, this.$portfolio.getId(), HoldingCurrencyStrategyEntity.InstrumentBased, null, this, 4, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) ((Either) obj).getOrNull();
        return list == null ? CollectionsKt.emptyList() : list;
    }
}
