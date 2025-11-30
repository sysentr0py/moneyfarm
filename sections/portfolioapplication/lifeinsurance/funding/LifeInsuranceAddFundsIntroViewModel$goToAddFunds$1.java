package com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import java.math.BigDecimal;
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
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LifeInsuranceAddFundsIntroViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding.LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1", f = "LifeInsuranceAddFundsIntroViewModel.kt", i = {0, 1, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5}, l = {32, 39, 40, 43, 46, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF}, m = "invokeSuspend", n = {"initialInvestment", "initialInvestment", "initialInvestment", "initialInvestment", OnfidoLauncher.KEY_RESULT, ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "$i$a$-let-LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1$1", "initialInvestment", OnfidoLauncher.KEY_RESULT, ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "newInitialInvestment", "$i$a$-let-LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1$1", "initialInvestment", g.h, "$i$a$-let-LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1$2"}, s = {"L$0", "L$0", "L$0", "L$0", "L$1", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LifeInsuranceEntity $lifeInsuranceEntity;
    final /* synthetic */ PortfolioApplicationEntity $portfolioApplicationEntity;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ LifeInsuranceAddFundsIntroViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1(PortfolioApplicationEntity portfolioApplicationEntity, LifeInsuranceAddFundsIntroViewModel lifeInsuranceAddFundsIntroViewModel, LifeInsuranceEntity lifeInsuranceEntity, Continuation<? super LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1> continuation) {
        super(2, continuation);
        this.$portfolioApplicationEntity = portfolioApplicationEntity;
        this.this$0 = lifeInsuranceAddFundsIntroViewModel;
        this.$lifeInsuranceEntity = lifeInsuranceEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1(this.$portfolioApplicationEntity, this.this$0, this.$lifeInsuranceEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x01b9, code lost:
    
        if (r2.emit(r11, r10) == r0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0180, code lost:
    
        if (r11 == r0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ef, code lost:
    
        if (r11 != r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
    
        if (r11 == r0) goto L54;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0009. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x018d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow protectedUiStateFlow;
        MutableStateFlow protectedUiStateFlow2;
        BigDecimal bigDecimal;
        Object goToAddFunds$goToAddFunds;
        UserDataSource userDataSource;
        String str;
        Either either;
        LifeInsuranceAddFundsIntroViewModel lifeInsuranceAddFundsIntroViewModel;
        LifeInsuranceEntity lifeInsuranceEntity;
        PortfolioApplicationEntity portfolioApplicationEntity;
        Channel commonSideEffectChannel;
        int i;
        LiveDataResult.Failure failure;
        BigDecimal initialInvestment;
        Object goToAddFunds$goToAddFunds2;
        MutableStateFlow protectedUiStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                BigDecimal initialInvestment2 = this.$portfolioApplicationEntity.getProduct().getInitialInvestment();
                if (initialInvestment2 == null) {
                    initialInvestment2 = BigDecimal.ZERO;
                }
                if (initialInvestment2.compareTo(BigDecimal.ZERO) <= 0) {
                    protectedUiStateFlow = this.this$0.getProtectedUiStateFlow();
                    if (!(protectedUiStateFlow.getValue() instanceof LiveDataResult.Loading)) {
                        protectedUiStateFlow2 = this.this$0.getProtectedUiStateFlow();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(initialInvestment2);
                        this.label = 2;
                        if (protectedUiStateFlow2.emit(new LiveDataResult.Loading(false, null, 3, null), this) != coroutine_suspended) {
                            bigDecimal = initialInvestment2;
                            userDataSource = this.this$0.userDataSource;
                            str = this.this$0.applicationId;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                            this.label = 3;
                            obj = userDataSource.getPortfolioApplication(str, this);
                            break;
                        }
                    } else {
                        return Unit.INSTANCE;
                    }
                } else {
                    LifeInsuranceAddFundsIntroViewModel lifeInsuranceAddFundsIntroViewModel2 = this.this$0;
                    LifeInsuranceEntity lifeInsuranceEntity2 = this.$lifeInsuranceEntity;
                    Intrinsics.checkNotNull(initialInvestment2);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(initialInvestment2);
                    this.label = 1;
                    goToAddFunds$goToAddFunds = LifeInsuranceAddFundsIntroViewModel.goToAddFunds$goToAddFunds(lifeInsuranceAddFundsIntroViewModel2, lifeInsuranceEntity2, initialInvestment2, this);
                    break;
                }
                return coroutine_suspended;
            case 1:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 2:
                bigDecimal = (BigDecimal) this.L$0;
                ResultKt.throwOnFailure(obj);
                userDataSource = this.this$0.userDataSource;
                str = this.this$0.applicationId;
                this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                this.label = 3;
                obj = userDataSource.getPortfolioApplication(str, this);
                break;
            case 3:
                bigDecimal = (BigDecimal) this.L$0;
                ResultKt.throwOnFailure(obj);
                either = (Either) obj;
                if (either instanceof Either.Left) {
                    failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
                    protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.I$0 = 0;
                    this.label = 6;
                    break;
                } else {
                    if (either instanceof Either.Right) {
                        Object value = ((Either.Right) either).getValue();
                        lifeInsuranceAddFundsIntroViewModel = this.this$0;
                        lifeInsuranceEntity = this.$lifeInsuranceEntity;
                        portfolioApplicationEntity = (PortfolioApplicationEntity) value;
                        commonSideEffectChannel = lifeInsuranceAddFundsIntroViewModel.getCommonSideEffectChannel();
                        AbsLifeInsuranceStepViewModel.SideEffect.PortfolioApplicationEntityChange portfolioApplicationEntityChange = new AbsLifeInsuranceStepViewModel.SideEffect.PortfolioApplicationEntityChange(portfolioApplicationEntity);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$2 = lifeInsuranceAddFundsIntroViewModel;
                        this.L$3 = lifeInsuranceEntity;
                        this.L$4 = portfolioApplicationEntity;
                        this.I$0 = 0;
                        this.label = 4;
                        if (commonSideEffectChannel.send(portfolioApplicationEntityChange, this) != coroutine_suspended) {
                            i = 0;
                            initialInvestment = portfolioApplicationEntity.getProduct().getInitialInvestment();
                            if (initialInvestment == null) {
                                initialInvestment = BigDecimal.ZERO;
                            }
                            if (initialInvestment.compareTo(BigDecimal.ZERO) <= 0) {
                                Intrinsics.checkNotNull(initialInvestment);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(portfolioApplicationEntity);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(initialInvestment);
                                this.L$4 = null;
                                this.I$0 = i;
                                this.label = 5;
                                goToAddFunds$goToAddFunds2 = LifeInsuranceAddFundsIntroViewModel.goToAddFunds$goToAddFunds(lifeInsuranceAddFundsIntroViewModel, lifeInsuranceEntity, initialInvestment, this);
                                break;
                            } else {
                                failure = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
                                protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                                this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.I$0 = 0;
                                this.label = 6;
                            }
                        }
                        return coroutine_suspended;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            case 4:
                int i2 = this.I$0;
                portfolioApplicationEntity = (PortfolioApplicationEntity) this.L$4;
                lifeInsuranceEntity = (LifeInsuranceEntity) this.L$3;
                lifeInsuranceAddFundsIntroViewModel = (LifeInsuranceAddFundsIntroViewModel) this.L$2;
                either = (Either) this.L$1;
                BigDecimal bigDecimal2 = (BigDecimal) this.L$0;
                ResultKt.throwOnFailure(obj);
                i = i2;
                bigDecimal = bigDecimal2;
                initialInvestment = portfolioApplicationEntity.getProduct().getInitialInvestment();
                if (initialInvestment == null) {
                }
                if (initialInvestment.compareTo(BigDecimal.ZERO) <= 0) {
                }
                break;
            case 5:
                bigDecimal = (BigDecimal) this.L$0;
                ResultKt.throwOnFailure(obj);
                failure = new LiveDataResult.Success(Unit.INSTANCE);
                protectedUiStateFlow3 = this.this$0.getProtectedUiStateFlow();
                this.L$0 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                this.L$1 = SpillingKt.nullOutSpilledVariable(failure);
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.I$0 = 0;
                this.label = 6;
                break;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
