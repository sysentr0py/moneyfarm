package com.moneyfarm.sections.dashboard;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DashboardViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.DashboardViewModel$canAskForReview$1", f = "DashboardViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DashboardViewModel$canAskForReview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ DashboardViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardViewModel$canAskForReview$1(DashboardViewModel dashboardViewModel, Continuation<? super DashboardViewModel$canAskForReview$1> continuation) {
        super(2, continuation);
        this.this$0 = dashboardViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DashboardViewModel$canAskForReview$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DashboardViewModel$canAskForReview$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0082, code lost:
    
        if (r5.isEnabled(new com.moneyfarm.core.facilities.featureproviding.Feature.PromptReview(r3.getDaysFromLastReview())) != false) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        DashboardViewModel dashboardViewModel;
        List emptyList;
        boolean listHasOverallPositivePerformance;
        MutableLiveData mutableLiveData;
        Datamanager datamanager;
        Datamanager datamanager2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DashboardViewModel dashboardViewModel2 = this.this$0;
            userDataSource = dashboardViewModel2.userDataSource;
            this.L$0 = dashboardViewModel2;
            this.label = 1;
            Object portfolios = userDataSource.getPortfolios(this);
            if (portfolios == coroutine_suspended) {
                return coroutine_suspended;
            }
            dashboardViewModel = dashboardViewModel2;
            obj = portfolios;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dashboardViewModel = (DashboardViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            emptyList = (List) ((Either.Right) either).getValue();
        } else if (either instanceof Either.Left) {
            emptyList = CollectionsKt.emptyList();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        listHasOverallPositivePerformance = dashboardViewModel.listHasOverallPositivePerformance(emptyList);
        mutableLiveData = this.this$0.mCanAskForReviewLiveData;
        datamanager = this.this$0.dataManager;
        if (datamanager.canAskForReview() && listHasOverallPositivePerformance) {
            FeatureProviders.Companion companion = FeatureProviders.INSTANCE;
            datamanager2 = this.this$0.dataManager;
        }
        z = false;
        mutableLiveData.postValue(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }
}
