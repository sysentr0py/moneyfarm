package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.router.AppRoute;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SetupRecurringPaymentViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.SetupRecurringPaymentViewModel$setupClicked$1", f = "SetupRecurringPaymentViewModel.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SetupRecurringPaymentViewModel$setupClicked$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRoute.RouteToAddMoneyTopUp.Method $method;
    final /* synthetic */ int $selectedPaymentDay;
    final /* synthetic */ String $source;
    int label;
    final /* synthetic */ SetupRecurringPaymentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupRecurringPaymentViewModel$setupClicked$1(SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, int i, AppRoute.RouteToAddMoneyTopUp.Method method, String str, Continuation<? super SetupRecurringPaymentViewModel$setupClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = setupRecurringPaymentViewModel;
        this.$selectedPaymentDay = i;
        this.$method = method;
        this.$source = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SetupRecurringPaymentViewModel$setupClicked$1(this.this$0, this.$selectedPaymentDay, this.$method, this.$source, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SetupRecurringPaymentViewModel$setupClicked$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            channel = this.this$0._navigationChannel;
            this.label = 1;
            if (channel.send(new AppRoute.RouteToAddMoneyTopUp(this.this$0.getRoute().getPortfolioId(), AppRoute.RouteToAddMoneyTopUp.FundingFrequency.MONTHLY, this.this$0.getRoute().getAmount(), Boxing.boxInt(this.$selectedPaymentDay), this.$method, this.$source), this) == coroutine_suspended) {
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
