package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.instrument.discovery.CuratedCollectionsUIFlowProducer;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.portfolio.models.PortfolioXOCuratedCollectionsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadXOCuratedCollections$1$1", f = "PortfolioDetailViewModel.kt", i = {0}, l = {2019}, m = "invokeSuspend", n = {"collectionsFlow"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadXOCuratedCollections$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ PortfolioDefinition $portfolio;
    final /* synthetic */ UserEntity $user;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadXOCuratedCollections$1$1(PortfolioDetailViewModel portfolioDetailViewModel, AccountEntity accountEntity, UserEntity userEntity, PortfolioDefinition portfolioDefinition, Continuation<? super PortfolioDetailViewModel$reloadXOCuratedCollections$1$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$account = accountEntity;
        this.$user = userEntity;
        this.$portfolio = portfolioDefinition;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadXOCuratedCollections$1$1(this.this$0, this.$account, this.$user, this.$portfolio, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadXOCuratedCollections$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<? extends Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> flow = FlowKt.flow(new PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1(this.this$0, this.$account, this.$user, null));
            lazy = this.this$0.curatedCollectionsUIFlowProducer;
            Flow<XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections> produce = ((CuratedCollectionsUIFlowProducer) lazy.getValue()).produce(flow, null);
            final PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
            final PortfolioDefinition portfolioDefinition = this.$portfolio;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flow);
            this.label = 1;
            if (produce.collect(new FlowCollector() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadXOCuratedCollections$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections curatedCollections = (XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections) obj2;
                    return m20250emitDsfz2no(curatedCollections != null ? curatedCollections.getState() : null, continuation);
                }

                /* renamed from: emit-Dsfz2no, reason: not valid java name */
                public final Object m20250emitDsfz2no(XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> xOUIStateModel, Continuation<? super Unit> continuation) {
                    PortfolioXOCuratedCollectionsViewHolderModel portfolioXOCuratedCollectionsViewHolderModel;
                    MutableLiveData mutableLiveData;
                    String str;
                    XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> xOUIStateModel2 = xOUIStateModel == null ? null : xOUIStateModel;
                    if (xOUIStateModel2 == null || Intrinsics.areEqual(xOUIStateModel2, XOUIStateModel.Error.INSTANCE)) {
                        portfolioXOCuratedCollectionsViewHolderModel = new PortfolioXOCuratedCollectionsViewHolderModel(ViewHolderState.NOT_READY, null, null, null, 14, null);
                    } else {
                        if (!Intrinsics.areEqual(xOUIStateModel2, XOUIStateModel.Loading.INSTANCE) && !(xOUIStateModel2 instanceof XOUIStateModel.Success)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ViewHolderState viewHolderState = ViewHolderState.READY;
                        str = PortfolioDetailViewModel.this.portfolioId;
                        portfolioXOCuratedCollectionsViewHolderModel = new PortfolioXOCuratedCollectionsViewHolderModel(viewHolderState, str, XOProductEntity.INSTANCE.fromXoPortfolioType(portfolioDefinition.getPortfolioType()), xOUIStateModel, null);
                    }
                    mutableLiveData = PortfolioDetailViewModel.this.mPortfolioXOCuratedCollectionsLiveData;
                    mutableLiveData.postValue(portfolioXOCuratedCollectionsViewHolderModel);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
