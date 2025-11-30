package com.moneyfarm.sections.investiblecash;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.components.models.NotificationType;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestibleCashViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.investiblecash.InvestibleCashViewModel$fetchContents$1", f = "InvestibleCashViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6}, l = {143, 153, ModuleDescriptor.MODULE_VERSION, 161, 163, 177, 185}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "userDeferred", "accountsDeferred", "$this$launch", "userDeferred", "accountsDeferred", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-InvestibleCashViewModel$fetchContents$1$user$1", "$this$launch", "userDeferred", "accountsDeferred", SentryBaseEvent.JsonKeys.USER, "$this$launch", "userDeferred", "accountsDeferred", SentryBaseEvent.JsonKeys.USER, "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-InvestibleCashViewModel$fetchContents$1$accounts$1", "$this$launch", "userDeferred", "accountsDeferred", SentryBaseEvent.JsonKeys.USER, "accounts", "investibleCash", "availableCash", "shareInvestingCash", "$this$invokeSuspend_u24lambda_u244", "$i$a$-apply-InvestibleCashViewModel$fetchContents$1$uiModels$1", "$this$launch", "userDeferred", "accountsDeferred", SentryBaseEvent.JsonKeys.USER, "accounts", "investibleCash", "availableCash", "shareInvestingCash", "uiModels"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$10", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* loaded from: classes10.dex */
public final class InvestibleCashViewModel$fetchContents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ InvestibleCashViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestibleCashViewModel$fetchContents$1(InvestibleCashViewModel investibleCashViewModel, Continuation<? super InvestibleCashViewModel$fetchContents$1> continuation) {
        super(2, continuation);
        this.this$0 = investibleCashViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InvestibleCashViewModel$fetchContents$1 investibleCashViewModel$fetchContents$1 = new InvestibleCashViewModel$fetchContents$1(this.this$0, continuation);
        investibleCashViewModel$fetchContents$1.L$0 = obj;
        return investibleCashViewModel$fetchContents$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestibleCashViewModel$fetchContents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0250, code lost:
    
        if (r0.emit(new com.moneyfarm.domain.entities.LiveDataResult.Success(r2), r23) != r12) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x029c, code lost:
    
        if (r0.emit(r7, r23) == r12) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x02e7, code lost:
    
        if (r4.emit(r8, r23) == r12) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e0, code lost:
    
        if (r0.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(true, null, 2, null), r23) == r12) goto L50;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0010. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02a8  */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Deferred async$default;
        Deferred async$default2;
        Object await;
        Deferred deferred;
        Deferred deferred2;
        Either either;
        MutableStateFlow mutableStateFlow2;
        Object await2;
        Deferred deferred3;
        Deferred deferred4;
        UserEntity userEntity;
        Either either2;
        MutableStateFlow mutableStateFlow3;
        BigDecimal bigDecimal;
        Object addSubsectionShareInvesting;
        List list;
        BigDecimal bigDecimal2;
        InvestibleCashViewModel investibleCashViewModel;
        ArrayList arrayList;
        UserEntity userEntity2;
        BigDecimal bigDecimal3;
        List list2;
        MutableStateFlow mutableStateFlow4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._contentsFlow;
                this.L$0 = coroutineScope;
                this.label = 1;
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InvestibleCashViewModel$fetchContents$1$userDeferred$1(this.this$0, null), 3, null);
                async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new InvestibleCashViewModel$fetchContents$1$accountsDeferred$1(this.this$0, null), 3, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$2 = async$default2;
                this.label = 2;
                await = async$default.await(this);
                if (await != coroutine_suspended) {
                    deferred = async$default;
                    deferred2 = async$default2;
                    either = (Either) await;
                    InvestibleCashViewModel investibleCashViewModel2 = this.this$0;
                    if (!(either instanceof Either.Right)) {
                        UserEntity userEntity3 = (UserEntity) ((Either.Right) either).getValue();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$3 = userEntity3;
                        this.label = 4;
                        await2 = deferred2.await(this);
                        if (await2 != coroutine_suspended) {
                            deferred3 = deferred2;
                            deferred4 = deferred;
                            userEntity = userEntity3;
                            either2 = (Either) await2;
                            InvestibleCashViewModel investibleCashViewModel3 = this.this$0;
                            if (!(either2 instanceof Either.Right)) {
                                List list3 = (List) ((Either.Right) either2).getValue();
                                bigDecimal = isNotAttached.bigDecimal(userEntity.getFinancialInfo().getInvestibleCash());
                                BigDecimal bigDecimal4 = isNotAttached.bigDecimal(userEntity.getFinancialInfo().getAvailableCash());
                                BigDecimal subtract = bigDecimal.subtract(bigDecimal4);
                                Intrinsics.checkNotNullExpressionValue(subtract, "subtract(...)");
                                ArrayList arrayList2 = new ArrayList();
                                InvestibleCashViewModel investibleCashViewModel4 = this.this$0;
                                investibleCashViewModel4.addSectionTitle(arrayList2);
                                investibleCashViewModel4.addHeader(arrayList2, bigDecimal, bigDecimal4, subtract);
                                investibleCashViewModel4.addSubsectionAvailableCash(arrayList2, bigDecimal4);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred4);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(list3);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                                this.L$6 = SpillingKt.nullOutSpilledVariable(bigDecimal4);
                                this.L$7 = SpillingKt.nullOutSpilledVariable(subtract);
                                this.L$8 = arrayList2;
                                this.L$9 = investibleCashViewModel4;
                                this.L$10 = arrayList2;
                                this.I$0 = 0;
                                this.label = 6;
                                addSubsectionShareInvesting = investibleCashViewModel4.addSubsectionShareInvesting(arrayList2, subtract, userEntity, list3, this);
                                if (addSubsectionShareInvesting != coroutine_suspended) {
                                    list = list3;
                                    bigDecimal2 = bigDecimal4;
                                    investibleCashViewModel = investibleCashViewModel4;
                                    arrayList = arrayList2;
                                    userEntity2 = userEntity;
                                    bigDecimal3 = subtract;
                                    list2 = arrayList;
                                    InvestibleCashViewModel.addNotification$default(investibleCashViewModel, arrayList, NotificationType.Info.INSTANCE, investibleCashViewModel.getManagedPortfoliosAlertTitle(), investibleCashViewModel.getManagedPortfoliosAlertText(), null, 8, null);
                                    mutableStateFlow4 = this.this$0._contentsFlow;
                                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred4);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
                                    this.L$3 = SpillingKt.nullOutSpilledVariable(userEntity2);
                                    this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                                    this.L$5 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                                    this.L$6 = SpillingKt.nullOutSpilledVariable(bigDecimal2);
                                    this.L$7 = SpillingKt.nullOutSpilledVariable(bigDecimal3);
                                    this.L$8 = SpillingKt.nullOutSpilledVariable(list2);
                                    this.L$9 = null;
                                    this.L$10 = null;
                                    this.label = 7;
                                    break;
                                }
                            } else if (either2 instanceof Either.Left) {
                                MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either2).getValue();
                                mutableStateFlow3 = investibleCashViewModel3._contentsFlow;
                                LiveDataResult.Failure failure = new LiveDataResult.Failure(mfErrorEntity);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred4);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(userEntity);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(either2);
                                this.L$5 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                                this.I$0 = 0;
                                this.I$1 = 0;
                                this.label = 5;
                                break;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                    } else if (either instanceof Either.Left) {
                        MfErrorEntity mfErrorEntity2 = (MfErrorEntity) ((Either.Left) either).getValue();
                        mutableStateFlow2 = investibleCashViewModel2._contentsFlow;
                        LiveDataResult.Failure failure2 = new LiveDataResult.Failure(mfErrorEntity2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(mfErrorEntity2);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 3;
                        break;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return coroutine_suspended;
            case 2:
                deferred2 = (Deferred) this.L$2;
                Deferred deferred5 = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                deferred = deferred5;
                await = obj;
                either = (Either) await;
                InvestibleCashViewModel investibleCashViewModel22 = this.this$0;
                if (!(either instanceof Either.Right)) {
                }
                return coroutine_suspended;
            case 3:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 4:
                UserEntity userEntity4 = (UserEntity) this.L$3;
                Deferred deferred6 = (Deferred) this.L$2;
                Deferred deferred7 = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                await2 = obj;
                deferred3 = deferred6;
                deferred4 = deferred7;
                userEntity = userEntity4;
                either2 = (Either) await2;
                InvestibleCashViewModel investibleCashViewModel32 = this.this$0;
                if (!(either2 instanceof Either.Right)) {
                }
                return coroutine_suspended;
            case 5:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 6:
                ?? r0 = (List) this.L$10;
                InvestibleCashViewModel investibleCashViewModel5 = (InvestibleCashViewModel) this.L$9;
                list2 = (List) this.L$8;
                bigDecimal3 = (BigDecimal) this.L$7;
                bigDecimal2 = (BigDecimal) this.L$6;
                bigDecimal = (BigDecimal) this.L$5;
                list = (List) this.L$4;
                userEntity2 = (UserEntity) this.L$3;
                deferred3 = (Deferred) this.L$2;
                deferred4 = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                arrayList = r0;
                investibleCashViewModel = investibleCashViewModel5;
                InvestibleCashViewModel.addNotification$default(investibleCashViewModel, arrayList, NotificationType.Info.INSTANCE, investibleCashViewModel.getManagedPortfoliosAlertTitle(), investibleCashViewModel.getManagedPortfoliosAlertText(), null, 8, null);
                mutableStateFlow4 = this.this$0._contentsFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred4);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$3 = SpillingKt.nullOutSpilledVariable(userEntity2);
                this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                this.L$5 = SpillingKt.nullOutSpilledVariable(bigDecimal);
                this.L$6 = SpillingKt.nullOutSpilledVariable(bigDecimal2);
                this.L$7 = SpillingKt.nullOutSpilledVariable(bigDecimal3);
                this.L$8 = SpillingKt.nullOutSpilledVariable(list2);
                this.L$9 = null;
                this.L$10 = null;
                this.label = 7;
                break;
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
