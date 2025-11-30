package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.GenericBannerKey;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.trading.RecurringOrderStatusEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.models.ButtonSimpleModel;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringOrdersViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioRecurringPlanBannerViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1", f = "PortfolioDetailViewModel.kt", i = {}, l = {2046}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $navigateToRecurringPlan;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1(PortfolioDetailViewModel portfolioDetailViewModel, Function0<Unit> function0, Continuation<? super PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$navigateToRecurringPlan = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1(this.this$0, this.$navigateToRecurringPlan, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        String str;
        Object recurringTradingOrders$default;
        PortfolioRecurringOrdersViewHolderModel portfolioRecurringOrdersViewHolderModel;
        MutableLiveData mutableLiveData;
        Datamanager datamanager;
        MutableLiveData mutableLiveData2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            lazy = this.this$0.tradingRepository;
            TradingRepository tradingRepository = (TradingRepository) lazy.getValue();
            str = this.this$0.portfolioId;
            this.label = 1;
            recurringTradingOrders$default = TradingRepository.getRecurringTradingOrders$default(tradingRepository, str, RecurringOrderStatusEntity.Active, null, Boxing.boxInt(0), Boxing.boxInt(2), this, 4, null);
            if (recurringTradingOrders$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            recurringTradingOrders$default = obj;
        }
        PaginateEntity paginateEntity = (PaginateEntity) ((Either) recurringTradingOrders$default).getOrNull();
        if (paginateEntity != null) {
            portfolioRecurringOrdersViewHolderModel = new PortfolioRecurringOrdersViewHolderModel(ViewHolderState.READY, paginateEntity.getItems(), this.$navigateToRecurringPlan);
        } else {
            portfolioRecurringOrdersViewHolderModel = new PortfolioRecurringOrdersViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null);
        }
        mutableLiveData = this.this$0.mPortfolioRecurringOrdersLiveData;
        mutableLiveData.postValue(portfolioRecurringOrdersViewHolderModel);
        ViewHolderState viewHolderState = ViewHolderState.READY;
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16867getRecurringPlanEmptyBannerTitleJxLJQgU(), new MfSParam[0]);
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16865getRecurringPlanEmptyBannerDescriptionJxLJQgU(), new MfSParam[0]);
        ButtonSimpleModel buttonSimpleModel = new ButtonSimpleModel(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16864getRecurringPlanEmptyBannerCtaJxLJQgU(), new MfSParam[0]), false, false, null, ButtonSimpleSize.Small.INSTANCE, ButtonSimpleStyle.Primary.INSTANCE, this.$navigateToRecurringPlan, 14, null);
        final PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
        PortfolioRecurringPlanBannerViewHolderModel portfolioRecurringPlanBannerViewHolderModel = new PortfolioRecurringPlanBannerViewHolderModel(new PortfolioRecurringPlanBannerViewHolderModel.Content(m12700smithersCeaDx_A, m12700smithersCeaDx_A2, buttonSimpleModel, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$lambda$1;
                invokeSuspend$lambda$1 = PortfolioDetailViewModel$reloadRecurringPlanOrders$1$1.invokeSuspend$lambda$1(PortfolioDetailViewModel.this);
                return invokeSuspend$lambda$1;
            }
        }), viewHolderState);
        datamanager = this.this$0.dataManager;
        if (!datamanager.canShowGenericBanner(GenericBannerKey.PortfolioRecurringBanner)) {
            portfolioRecurringPlanBannerViewHolderModel = null;
        }
        if (portfolioRecurringPlanBannerViewHolderModel != null) {
            mutableLiveData2 = this.this$0.mPortfolioRecurringPlanBannerLiveData;
            mutableLiveData2.postValue(portfolioRecurringPlanBannerViewHolderModel);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(PortfolioDetailViewModel portfolioDetailViewModel) {
        Datamanager datamanager;
        MutableLiveData mutableLiveData;
        datamanager = portfolioDetailViewModel.dataManager;
        datamanager.setGenericBannerDismissed(GenericBannerKey.PortfolioRecurringBanner);
        mutableLiveData = portfolioDetailViewModel.mPortfolioRecurringPlanBannerLiveData;
        mutableLiveData.postValue(new PortfolioRecurringPlanBannerViewHolderModel(null, ViewHolderState.NOT_READY, 1, null));
        return Unit.INSTANCE;
    }
}
