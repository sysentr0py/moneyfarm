package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.entities.user.UserEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1", f = "InvestmentsViewModel.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<PortfolioProductType, ? extends PortfolioConstraintCreation[]>>, Object> {
    final /* synthetic */ UserEntity $user;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1(InvestmentsViewModel investmentsViewModel, UserEntity userEntity, Continuation<? super InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$user = userEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1(this.this$0, this.$user, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<PortfolioProductType, ? extends PortfolioConstraintCreation[]>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Map<PortfolioProductType, PortfolioConstraintCreation[]>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<PortfolioProductType, PortfolioConstraintCreation[]>> continuation) {
        return ((InvestmentsViewModel$fetchDashboardCards$1$suggestionRulesDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object fetchSuggestionRules;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        this.label = 1;
        fetchSuggestionRules = this.this$0.fetchSuggestionRules(this.$user, this);
        return fetchSuggestionRules == coroutine_suspended ? coroutine_suspended : fetchSuggestionRules;
    }
}
