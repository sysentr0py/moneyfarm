package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1", f = "InvestmentsViewModel.kt", i = {}, l = {1140}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PortfolioDefinition>, Object> {
    final /* synthetic */ AccountEntity.PortfolioPreview $portfolioPreview;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1(InvestmentsViewModel investmentsViewModel, AccountEntity.PortfolioPreview portfolioPreview, Continuation<? super InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$portfolioPreview = portfolioPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1(this.this$0, this.$portfolioPreview, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PortfolioDefinition> continuation) {
        return ((InvestmentsViewModel$addPortfolios$handleAccounts$2$2$portfolioDetailDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            obj = userDataSource.getPortfolioDetail(this.$portfolioPreview.getId(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            return (PortfolioDefinition) ((Either.Right) either).getValue();
        }
        if (!(either instanceof Either.Left)) {
            throw new NoWhenBranchMatchedException();
        }
        return null;
    }
}
