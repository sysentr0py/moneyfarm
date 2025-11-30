package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel$onConfirm$1", f = "RecurringPlanUpdatePeriodViewmodel.kt", i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {79, 83, 85}, m = "invokeSuspend", n = {"this_$iv", "it$iv", g.h, "$i$f$onLeft", "$i$a$-also-Either$onLeft$1$iv", "$i$a$-onLeft-RecurringPlanUpdatePeriodViewmodel$onConfirm$1$1", "this_$iv", "it$iv", g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-RecurringPlanUpdatePeriodViewmodel$onConfirm$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class RecurringPlanUpdatePeriodViewmodel$onConfirm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RecurringPlanUpdatePeriodViewmodel.UiState.Period $period;
    final /* synthetic */ String $portfolioId;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ RecurringPlanUpdatePeriodViewmodel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanUpdatePeriodViewmodel$onConfirm$1(RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel, String str, RecurringPlanUpdatePeriodViewmodel.UiState.Period period, Continuation<? super RecurringPlanUpdatePeriodViewmodel$onConfirm$1> continuation) {
        super(2, continuation);
        this.this$0 = recurringPlanUpdatePeriodViewmodel;
        this.$portfolioId = str;
        this.$period = period;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringPlanUpdatePeriodViewmodel$onConfirm$1(this.this$0, this.$portfolioId, this.$period, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringPlanUpdatePeriodViewmodel$onConfirm$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00d6, code lost:
    
        if (r9.send(r4, r8) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00d8, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x009c, code lost:
    
        if (r9.emit(r4, r8) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r9 == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TradingRepository tradingRepository;
        Either either;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            tradingRepository = this.this$0.tradingRepository;
            this.label = 1;
            obj = tradingRepository.updateRecurringTradingOrderDayOfMonth(this.$portfolioId, this.$period.getDayOfMonth(), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                either = (Either) this.L$1;
                ResultKt.throwOnFailure(obj);
                RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel = this.this$0;
                if (either.isRight()) {
                    Unit unit = (Unit) ((Either.Right) either).getValue();
                    channel = recurringPlanUpdatePeriodViewmodel.navigateBack;
                    Unit unit2 = Unit.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = either;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(unit);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 3;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        either = (Either) obj;
        RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel2 = this.this$0;
        if (either.isLeft()) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            MutableStateFlow<MfErrorEntity> errorState$app_playStoreRelease = recurringPlanUpdatePeriodViewmodel2.getErrorState$app_playStoreRelease();
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = either;
            this.L$2 = SpillingKt.nullOutSpilledVariable(either);
            this.L$3 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.label = 2;
        }
        RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel3 = this.this$0;
        if (either.isRight()) {
        }
        return Unit.INSTANCE;
    }
}
