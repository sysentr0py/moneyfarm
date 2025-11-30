package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.moneyfarm.sections.portfolio.models.PortfolioHoldingsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadHoldings$1$1", f = "PortfolioDetailViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {1552, 1553}, m = "invokeSuspend", n = {"$this$launch", "portfolioHoldings", "instrumentPortfolioHoldings", "$this$launch", "portfolioHoldings", "instrumentPortfolioHoldings"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadHoldings$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PortfolioDefinition $portfolio;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadHoldings$1$1(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, Continuation<? super PortfolioDetailViewModel$reloadHoldings$1$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolio = portfolioDefinition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PortfolioDetailViewModel$reloadHoldings$1$1 portfolioDetailViewModel$reloadHoldings$1$1 = new PortfolioDetailViewModel$reloadHoldings$1$1(this.this$0, this.$portfolio, continuation);
        portfolioDetailViewModel$reloadHoldings$1$1.L$0 = obj;
        return portfolioDetailViewModel$reloadHoldings$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadHoldings$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        Deferred async$default2;
        MutableLiveData mutableLiveData;
        Deferred deferred;
        MutableLiveData mutableLiveData2;
        PortfolioDefinition portfolioDefinition;
        ViewHolderState viewHolderState;
        PortfolioDetailViewModel portfolioDetailViewModel;
        List list;
        PortfolioDefinition portfolioDefinition2;
        PortfolioDetailViewModel portfolioDetailViewModel2;
        MutableLiveData mutableLiveData3;
        ViewHolderState viewHolderState2;
        PortfolioHoldingsViewHolderModel.HoldingContainer mapHoldingsToHoldingContainer;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PortfolioDetailViewModel$reloadHoldings$1$1$portfolioHoldings$1(this.this$0, this.$portfolio, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new PortfolioDetailViewModel$reloadHoldings$1$1$instrumentPortfolioHoldings$1(this.this$0, this.$portfolio, null), 3, null);
            mutableLiveData = this.this$0.mPortfolioHoldingsLiveData;
            ViewHolderState viewHolderState3 = ViewHolderState.READY;
            PortfolioDetailViewModel portfolioDetailViewModel3 = this.this$0;
            PortfolioDefinition portfolioDefinition3 = this.$portfolio;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
            this.L$2 = async$default2;
            this.L$3 = viewHolderState3;
            this.L$4 = mutableLiveData;
            this.L$5 = portfolioDetailViewModel3;
            this.L$6 = portfolioDefinition3;
            this.label = 1;
            Object await = async$default.await(this);
            if (await != coroutine_suspended) {
                deferred = async$default;
                obj = await;
                mutableLiveData2 = mutableLiveData;
                portfolioDefinition = portfolioDefinition3;
                viewHolderState = viewHolderState3;
                portfolioDetailViewModel = portfolioDetailViewModel3;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$7;
            portfolioDefinition2 = (PortfolioDefinition) this.L$6;
            portfolioDetailViewModel2 = (PortfolioDetailViewModel) this.L$5;
            mutableLiveData3 = (MutableLiveData) this.L$4;
            ViewHolderState viewHolderState4 = (ViewHolderState) this.L$3;
            ResultKt.throwOnFailure(obj);
            viewHolderState2 = viewHolderState4;
            final PortfolioDetailViewModel portfolioDetailViewModel4 = this.this$0;
            mapHoldingsToHoldingContainer = portfolioDetailViewModel2.mapHoldingsToHoldingContainer(portfolioDefinition2, list, (List) obj, new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadHoldings$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = PortfolioDetailViewModel$reloadHoldings$1$1.invokeSuspend$lambda$0(PortfolioDetailViewModel.this, (String) obj2);
                    return invokeSuspend$lambda$0;
                }
            });
            mutableLiveData3.setValue(new PortfolioHoldingsViewHolderModel(mapHoldingsToHoldingContainer, null, null, viewHolderState2, 6, null));
            return Unit.INSTANCE;
        }
        portfolioDefinition = (PortfolioDefinition) this.L$6;
        portfolioDetailViewModel = (PortfolioDetailViewModel) this.L$5;
        mutableLiveData2 = (MutableLiveData) this.L$4;
        viewHolderState = (ViewHolderState) this.L$3;
        async$default2 = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        List list2 = (List) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
        this.L$3 = viewHolderState;
        this.L$4 = mutableLiveData2;
        this.L$5 = portfolioDetailViewModel;
        this.L$6 = portfolioDefinition;
        this.L$7 = list2;
        this.label = 2;
        Object await2 = async$default2.await(this);
        if (await2 != coroutine_suspended) {
            list = list2;
            obj = await2;
            portfolioDefinition2 = portfolioDefinition;
            portfolioDetailViewModel2 = portfolioDetailViewModel;
            mutableLiveData3 = mutableLiveData2;
            viewHolderState2 = viewHolderState;
            final PortfolioDetailViewModel portfolioDetailViewModel42 = this.this$0;
            mapHoldingsToHoldingContainer = portfolioDetailViewModel2.mapHoldingsToHoldingContainer(portfolioDefinition2, list, (List) obj, new Function1() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadHoldings$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = PortfolioDetailViewModel$reloadHoldings$1$1.invokeSuspend$lambda$0(PortfolioDetailViewModel.this, (String) obj2);
                    return invokeSuspend$lambda$0;
                }
            });
            mutableLiveData3.setValue(new PortfolioHoldingsViewHolderModel(mapHoldingsToHoldingContainer, null, null, viewHolderState2, 6, null));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(PortfolioDetailViewModel portfolioDetailViewModel, String str) {
        LiveEvent mAppRouterNavigationLiveEvent;
        String str2;
        mAppRouterNavigationLiveEvent = portfolioDetailViewModel.getMAppRouterNavigationLiveEvent();
        str2 = portfolioDetailViewModel.portfolioId;
        mAppRouterNavigationLiveEvent.postValue(new AppRoute.RouteToInstrumentDetails(new InstrumentDetailsPageArgs.WithPortfolio(str, str2, false, 4, null)));
        return Unit.INSTANCE;
    }
}
