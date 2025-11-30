package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1", f = "InvestmentsViewModel.kt", i = {}, l = {1132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PortfolioDisinvestmentRequestEntity>>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ AccountEntity.PortfolioPreview $portfolioPreview;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1(AccountEntity accountEntity, InvestmentsViewModel investmentsViewModel, AccountEntity.PortfolioPreview portfolioPreview, Continuation<? super InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1> continuation) {
        super(2, continuation);
        this.$account = accountEntity;
        this.this$0 = investmentsViewModel;
        this.$portfolioPreview = portfolioPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1(this.$account, this.this$0, this.$portfolioPreview, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PortfolioDisinvestmentRequestEntity>> continuation) {
        return ((InvestmentsViewModel$addPortfolios$handleAccounts$2$2$disinvestmentRequestsDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$account.getProduct().getInvestmentType() == PortfolioTypeEntity.LIFE_INSURANCE) {
                list = null;
                return list != null ? CollectionsKt.emptyList() : list;
            }
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            obj = PortfolioRepository.getDisinvestmentRequests$default(userDataSource, this.$portfolioPreview.getId(), PortfolioDisinvestmentRequestEntity.Status.Pending, null, this, 4, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        list = (List) ((Either) obj).getOrNull();
        if (list != null) {
        }
    }
}
