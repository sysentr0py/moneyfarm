package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$transferPortfolio$1", f = "ProductIntroDetailViewModel.kt", i = {}, l = {490}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$transferPortfolio$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $canBeCreated;
    final /* synthetic */ Context $context;
    final /* synthetic */ PortfolioApplicationEntity $patchApplication;
    final /* synthetic */ ProductIntroType $productIntroType;
    int label;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel$transferPortfolio$1(PortfolioApplicationEntity portfolioApplicationEntity, ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, Context context, boolean z, Continuation<? super ProductIntroDetailViewModel$transferPortfolio$1> continuation) {
        super(2, continuation);
        this.$patchApplication = portfolioApplicationEntity;
        this.this$0 = productIntroDetailViewModel;
        this.$productIntroType = productIntroType;
        this.$context = context;
        this.$canBeCreated = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductIntroDetailViewModel$transferPortfolio$1(this.$patchApplication, this.this$0, this.$productIntroType, this.$context, this.$canBeCreated, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroDetailViewModel$transferPortfolio$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppRouter appRouter;
        LiveEvent mActivityEventLiveEvent;
        NavigationFlow navigationFlow;
        MutableStateFlow mLoadingFlow;
        Object value;
        UserDataSource userDataSource;
        MutableStateFlow mLoadingFlow2;
        Object value2;
        MutableStateFlow mLoadingFlow3;
        Object value3;
        MutableStateFlow mErrorFlow;
        Object value4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$patchApplication != null) {
                mLoadingFlow = this.this$0.getMLoadingFlow();
                do {
                    value = mLoadingFlow.getValue();
                    ((Boolean) value).booleanValue();
                } while (!mLoadingFlow.compareAndSet(value, Boxing.boxBoolean(true)));
                userDataSource = this.this$0.getUserDataSource();
                String applicationId = this.$patchApplication.getApplicationId();
                String str = applicationId == null ? "" : applicationId;
                this.label = 1;
                obj = userDataSource.patchPortfolioApplications(str, this.this$0.toProductEntity(this.$productIntroType), null, Boxing.boxBoolean(true), null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (this.$canBeCreated) {
                    navigationFlow = this.this$0.getNavigationFlow();
                    NavigationFlow.goToRoute$default(navigationFlow, new ProductIntroRoute.ProductIntroName(this.$productIntroType, Boxing.boxBoolean(true), Boxing.boxBoolean(false), null, null), null, 2, null);
                } else {
                    appRouter = this.this$0.getAppRouter();
                    AppRouter.navigateTo$default(appRouter, this.$context, new AppRoute.RouteToAddMoneyTransfer(this.this$0.toProductEntity(this.$productIntroType), null, 2, null), false, 4, null);
                    mActivityEventLiveEvent = this.this$0.getMActivityEventLiveEvent();
                    mActivityEventLiveEvent.postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mLoadingFlow3 = this.this$0.getMLoadingFlow();
            do {
                value3 = mLoadingFlow3.getValue();
                ((Boolean) value3).booleanValue();
            } while (!mLoadingFlow3.compareAndSet(value3, Boxing.boxBoolean(false)));
            mErrorFlow = this.this$0.getMErrorFlow();
            do {
                value4 = mErrorFlow.getValue();
            } while (!mErrorFlow.compareAndSet(value4, (MfErrorEntity) ((Either.Left) either).getValue()));
        } else if (either instanceof Either.Right) {
            mLoadingFlow2 = this.this$0.getMLoadingFlow();
            do {
                value2 = mLoadingFlow2.getValue();
                ((Boolean) value2).booleanValue();
            } while (!mLoadingFlow2.compareAndSet(value2, Boxing.boxBoolean(false)));
            ProductIntroDetailViewModel productIntroDetailViewModel = this.this$0;
            Context context = this.$context;
            ProductIntroType productIntroType = this.$productIntroType;
            String applicationId2 = ((PortfolioApplicationEntity) ((Either.Right) either).getValue()).getApplicationId();
            productIntroDetailViewModel.continueApplicationFlow(context, productIntroType, applicationId2 != null ? applicationId2 : "");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
