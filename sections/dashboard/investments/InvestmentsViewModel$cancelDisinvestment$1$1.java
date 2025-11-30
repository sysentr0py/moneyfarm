package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$cancelDisinvestment$1$1", f = "InvestmentsViewModel.kt", i = {}, l = {832}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsViewModel$cancelDisinvestment$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PortfolioDisinvestmentRequestEntity $disinvestmentRequest;
    final /* synthetic */ String $portfolioId;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$cancelDisinvestment$1$1(InvestmentsViewModel investmentsViewModel, String str, PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity, Continuation<? super InvestmentsViewModel$cancelDisinvestment$1$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$portfolioId = str;
        this.$disinvestmentRequest = portfolioDisinvestmentRequestEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$cancelDisinvestment$1$1(this.this$0, this.$portfolioId, this.$disinvestmentRequest, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$cancelDisinvestment$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            obj = userDataSource.cancelDisinvestmentRequest(this.$portfolioId, this.$disinvestmentRequest.getId(), this);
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
        if (either instanceof Either.Left) {
            mutableLiveData2 = this.this$0.mLoadingLiveData;
            mutableLiveData2.postValue(new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue()));
        } else if (either instanceof Either.Right) {
            mutableLiveData = this.this$0.mLoadingLiveData;
            mutableLiveData.postValue(new LiveDataResult.Success(Unit.INSTANCE));
            this.this$0.showCancelDisinvestmentSuccessBottomSheet();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
