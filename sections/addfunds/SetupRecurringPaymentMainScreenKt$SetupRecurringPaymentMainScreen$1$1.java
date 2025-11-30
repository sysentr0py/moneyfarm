package com.moneyfarm.sections.addfunds;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: SetupRecurringPaymentMainScreen.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/router/AppRoute;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1", f = "SetupRecurringPaymentMainScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1 extends SuspendLambda implements Function2<AppRoute, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppRouter $appRouter;
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1(AppRouter appRouter, Context context, Continuation<? super SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1> continuation) {
        super(2, continuation);
        this.$appRouter = appRouter;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1 setupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1 = new SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1(this.$appRouter, this.$context, continuation);
        setupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1.L$0 = obj;
        return setupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AppRoute appRoute, Continuation<? super Unit> continuation) {
        return ((SetupRecurringPaymentMainScreenKt$SetupRecurringPaymentMainScreen$1$1) create(appRoute, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppRoute appRoute = (AppRoute) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AppRouter.navigateTo$default(this.$appRouter, this.$context, appRoute, false, 4, null);
        return Unit.INSTANCE;
    }
}
