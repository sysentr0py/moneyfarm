package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: InvestmentsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsViewModel$getDeleteCta$1$1$onDelete$1", f = "InvestmentsViewModel.kt", i = {}, l = {1425}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InvestmentsViewModel$getDeleteCta$1$1$onDelete$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $applicationId;
    Object L$0;
    int label;
    final /* synthetic */ InvestmentsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsViewModel$getDeleteCta$1$1$onDelete$1(InvestmentsViewModel investmentsViewModel, String str, Continuation<? super InvestmentsViewModel$getDeleteCta$1$1$onDelete$1> continuation) {
        super(2, continuation);
        this.this$0 = investmentsViewModel;
        this.$applicationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsViewModel$getDeleteCta$1$1$onDelete$1(this.this$0, this.$applicationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsViewModel$getDeleteCta$1$1$onDelete$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        UserDataSource userDataSource;
        Object closePortfolioApplications;
        MutableLiveData mutableLiveData3;
        LiveDataResult failure;
        MutableStateFlow mutableStateFlow;
        Object value;
        LiveDataResult.Success success;
        List list;
        LiveDataResult.Success success2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mLoadingLiveData;
            mutableLiveData.postValue(new LiveDataResult.Loading(false, null, 3, null));
            mutableLiveData2 = this.this$0.mLoadingLiveData;
            userDataSource = this.this$0.userDataSource;
            String str = this.$applicationId;
            if (str == null) {
                str = "";
            }
            this.L$0 = mutableLiveData2;
            this.label = 1;
            closePortfolioApplications = userDataSource.closePortfolioApplications(str, this);
            if (closePortfolioApplications == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData3 = mutableLiveData2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData3 = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
            closePortfolioApplications = obj;
        }
        Either either = (Either) closePortfolioApplications;
        InvestmentsViewModel investmentsViewModel = this.this$0;
        String str2 = this.$applicationId;
        if (either instanceof Either.Right) {
            mutableStateFlow = investmentsViewModel.mDashboardCardsFlow;
            do {
                value = mutableStateFlow.getValue();
                success = (LiveDataResult) value;
                LiveDataResult.Success success3 = success instanceof LiveDataResult.Success ? (LiveDataResult.Success) success : null;
                if (success3 != null && (list = (List) success3.getData()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if ((obj2 instanceof PortfolioApplicationRow) && Intrinsics.areEqual(((PortfolioApplicationRow) obj2).getPortfolioApplicationId(), str2)) {
                            arrayList.add(obj2);
                        }
                    }
                    PortfolioApplicationRow portfolioApplicationRow = (PortfolioApplicationRow) CollectionsKt.firstOrNull((List) arrayList);
                    if (portfolioApplicationRow != null) {
                        int indexOf = list.indexOf(portfolioApplicationRow);
                        List mutableList = CollectionsKt.toMutableList((Collection) list);
                        mutableList.set(indexOf, PortfolioApplicationRow.copy$default(portfolioApplicationRow, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, 262143, null));
                        success2 = new LiveDataResult.Success(mutableList);
                    } else {
                        success2 = null;
                    }
                    if (success2 != null) {
                        success = success2;
                    }
                }
            } while (!mutableStateFlow.compareAndSet(value, success));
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
