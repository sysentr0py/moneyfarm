package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.publicApi.InvestmentAllocation;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.sections.portfolio.models.PortfolioAssetAllocationViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioThemesAddViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadAssetAllocation$11", f = "PortfolioDetailViewModel.kt", i = {1, 1, 1, 1}, l = {1331, 1337}, m = "invokeSuspend", n = {"this_$iv", g.h, "$i$f$fold", "$i$a$-fold-PortfolioDetailViewModel$reloadAssetAllocation$11$2"}, s = {"L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes10.dex */
final class PortfolioDetailViewModel$reloadAssetAllocation$11 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ InvestmentAllocation $investmentAllocation;
    final /* synthetic */ InvestmentStyle $investmentStyle;
    final /* synthetic */ PortfolioTypeEntity $portfolioType;
    final /* synthetic */ String $portfolioUUID;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadAssetAllocation$11(PortfolioDetailViewModel portfolioDetailViewModel, String str, InvestmentAllocation investmentAllocation, InvestmentStyle investmentStyle, PortfolioTypeEntity portfolioTypeEntity, Continuation<? super PortfolioDetailViewModel$reloadAssetAllocation$11> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolioUUID = str;
        this.$investmentAllocation = investmentAllocation;
        this.$investmentStyle = investmentStyle;
        this.$portfolioType = portfolioTypeEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadAssetAllocation$11(this.this$0, this.$portfolioUUID, this.$investmentAllocation, this.$investmentStyle, this.$portfolioType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadAssetAllocation$11) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006e, code lost:
    
        if (r11 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003b, code lost:
    
        if (r11 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        Object reloadAssetAllocation;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            obj = userDataSource.getPortfolioDetail(this.$portfolioUUID, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
        InvestmentAllocation investmentAllocation = this.$investmentAllocation;
        InvestmentStyle investmentStyle = this.$investmentStyle;
        PortfolioTypeEntity portfolioTypeEntity = this.$portfolioType;
        if (either instanceof Either.Right) {
            PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either.Right) either).getValue();
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = SpillingKt.nullOutSpilledVariable(portfolioDefinition);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 2;
            reloadAssetAllocation = portfolioDetailViewModel.reloadAssetAllocation(portfolioDefinition, investmentAllocation, investmentStyle, portfolioTypeEntity, this);
        } else if (either instanceof Either.Left) {
            mutableLiveData = portfolioDetailViewModel.mPortfolioThemesAddLiveData;
            mutableLiveData.setValue(new PortfolioThemesAddViewHolderModel(ViewHolderState.NOT_READY, new Function0() { // from class: com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadAssetAllocation$11$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            }));
            mutableLiveData2 = portfolioDetailViewModel.mPortfolioAssetAllocationLiveData;
            mutableLiveData2.setValue(new PortfolioAssetAllocationViewHolderModel(ViewHolderState.ERROR, null, null, false, null, null, null, WebSocketProtocol.PAYLOAD_SHORT, null));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
