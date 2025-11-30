package com.moneyfarm.sections.quickactions;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel;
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
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryPickerSheetViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$producePortfolioItem$1", f = "XODiscoveryPickerSheetViewModel.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {102, 104, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {"$this$flow", "loadingState", "$this$flow", "loadingState", "$this$flow", "loadingState", "tradableCash"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class XODiscoveryPickerSheetViewModel$producePortfolioItem$1 extends SuspendLambda implements Function2<FlowCollector<? super XODiscoveryPickerUIModel.Item>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ String $portfolioTypeLabel;
    final /* synthetic */ AccountEntity.PortfolioPreview $preview;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ XODiscoveryPickerSheetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryPickerSheetViewModel$producePortfolioItem$1(AccountEntity.PortfolioPreview portfolioPreview, AccountEntity accountEntity, String str, XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel, Continuation<? super XODiscoveryPickerSheetViewModel$producePortfolioItem$1> continuation) {
        super(2, continuation);
        this.$preview = portfolioPreview;
        this.$account = accountEntity;
        this.$portfolioTypeLabel = str;
        this.this$0 = xODiscoveryPickerSheetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryPickerSheetViewModel$producePortfolioItem$1 xODiscoveryPickerSheetViewModel$producePortfolioItem$1 = new XODiscoveryPickerSheetViewModel$producePortfolioItem$1(this.$preview, this.$account, this.$portfolioTypeLabel, this.this$0, continuation);
        xODiscoveryPickerSheetViewModel$producePortfolioItem$1.L$0 = obj;
        return xODiscoveryPickerSheetViewModel$producePortfolioItem$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super XODiscoveryPickerUIModel.Item> flowCollector, Continuation<? super Unit> continuation) {
        return ((XODiscoveryPickerSheetViewModel$producePortfolioItem$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00e9, code lost:
    
        if (r0.emit(com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel.Item.Portfolio.m20634copye2DTxcs$default(r6, null, null, null, null, r11, 15, null), r14) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
    
        if (r15 == r1) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        XODiscoveryPickerUIModel.Item.Portfolio portfolio;
        UserDataSource userDataSource;
        LiveDataResult.Failure failure;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            XODiscoveryPickerUIModel.Item.Portfolio portfolio2 = new XODiscoveryPickerUIModel.Item.Portfolio(this.$preview.getName(), this.$preview.getId(), this.$account.getProduct().getId(), this.$portfolioTypeLabel, new LiveDataResult.Loading(false, null, 3, null), null);
            this.L$0 = flowCollector;
            this.L$1 = portfolio2;
            this.label = 1;
            if (flowCollector.emit(portfolio2, this) != coroutine_suspended) {
                portfolio = portfolio2;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            portfolio = (XODiscoveryPickerUIModel.Item.Portfolio) this.L$1;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            portfolio = (XODiscoveryPickerUIModel.Item.Portfolio) this.L$1;
            ResultKt.throwOnFailure(obj);
            XODiscoveryPickerUIModel.Item.Portfolio portfolio3 = portfolio;
            Either either = (Either) obj;
            if (either instanceof Either.Right) {
                failure = new LiveDataResult.Success(((PortfolioDefinition) ((Either.Right) either).getValue()).getTradableCash());
            } else if (either instanceof Either.Left) {
                failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            LiveDataResult liveDataResult = failure;
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(portfolio3);
            this.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
            this.label = 3;
        }
        userDataSource = this.this$0.userDataSource;
        this.L$0 = flowCollector;
        this.L$1 = portfolio;
        this.label = 2;
        obj = userDataSource.getPortfolioDetail(this.$preview.getId(), this);
    }
}
