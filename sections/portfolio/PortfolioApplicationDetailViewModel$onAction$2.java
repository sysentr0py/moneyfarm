package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel;
import com.moneyfarm.ui.models.UiModelCta;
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
/* compiled from: PortfolioApplicationDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioApplicationDetailViewModel$onAction$2", f = "PortfolioApplicationDetailViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioApplicationDetailViewModel$onAction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ UiModelCta.Action $action;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioApplicationDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioApplicationDetailViewModel$onAction$2(PortfolioApplicationDetailViewModel portfolioApplicationDetailViewModel, UiModelCta.Action action, Continuation<? super PortfolioApplicationDetailViewModel$onAction$2> continuation) {
        super(2, continuation);
        this.this$0 = portfolioApplicationDetailViewModel;
        this.$action = action;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioApplicationDetailViewModel$onAction$2(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioApplicationDetailViewModel$onAction$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        UserDataSource userDataSource;
        String str;
        MutableLiveData mutableLiveData3;
        LiveDataResult failure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mRenameLiveData;
            mutableLiveData.postValue(new LiveDataResult.Loading(false, null, 3, null));
            mutableLiveData2 = this.this$0.mRenameLiveData;
            userDataSource = this.this$0.userDataSource;
            str = this.this$0.applicationId;
            this.L$0 = mutableLiveData2;
            this.label = 1;
            Object patchPortfolioApplications = userDataSource.patchPortfolioApplications(str, null, ((PortfolioApplicationDetailViewModel.ApplicationDetailAction.Rename) this.$action).getNewName(), null, null, this);
            if (patchPortfolioApplications == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData3 = mutableLiveData2;
            obj = patchPortfolioApplications;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData3 = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            failure = new LiveDataResult.Success(Unit.INSTANCE);
        } else if (either instanceof Either.Left) {
            failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableLiveData3.postValue(failure);
        return Unit.INSTANCE;
    }
}
