package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainSideEffect;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateRecurringPaymentOrderMainScreen.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderMainSideEffect;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1", f = "UpdateRecurringPaymentOrderMainScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1 extends SuspendLambda implements Function2<UpdateRecurringPaymentOrderMainSideEffect, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavController $navController;
    final /* synthetic */ UpdateRecurringPaymentOrderMainViewModel $viewModel;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1(NavController navController, UpdateRecurringPaymentOrderMainViewModel updateRecurringPaymentOrderMainViewModel, Continuation<? super UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1> continuation) {
        super(2, continuation);
        this.$navController = navController;
        this.$viewModel = updateRecurringPaymentOrderMainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1 updateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1 = new UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1(this.$navController, this.$viewModel, continuation);
        updateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1.L$0 = obj;
        return updateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(UpdateRecurringPaymentOrderMainSideEffect updateRecurringPaymentOrderMainSideEffect, Continuation<? super Unit> continuation) {
        return ((UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1) create(updateRecurringPaymentOrderMainSideEffect, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UpdateRecurringPaymentOrderMainSideEffect updateRecurringPaymentOrderMainSideEffect = (UpdateRecurringPaymentOrderMainSideEffect) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!(updateRecurringPaymentOrderMainSideEffect instanceof UpdateRecurringPaymentOrderMainSideEffect.Result)) {
            throw new NoWhenBranchMatchedException();
        }
        this.$navController.navigate((NavController) new UpdateRecurringPaymentOrderRoute.Result(this.$viewModel.getPortfolioId(), this.$viewModel.getPortfolioName(), ((UpdateRecurringPaymentOrderMainSideEffect.Result) updateRecurringPaymentOrderMainSideEffect).m18280unboximpl()), new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                Unit invokeSuspend$lambda$1;
                invokeSuspend$lambda$1 = UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1.invokeSuspend$lambda$1((NavOptionsBuilder) obj2);
                return invokeSuspend$lambda$1;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(NavOptionsBuilder navOptionsBuilder) {
        navOptionsBuilder.popUpTo(Reflection.getOrCreateKotlinClass(UpdateRecurringPaymentOrderRoute.Main.class), new Function1() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invokeSuspend$lambda$1$lambda$0;
                invokeSuspend$lambda$1$lambda$0 = UpdateRecurringPaymentOrderMainScreenKt$SideEffectHandler$1$1.invokeSuspend$lambda$1$lambda$0((PopUpToBuilder) obj);
                return invokeSuspend$lambda$1$lambda$0;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(PopUpToBuilder popUpToBuilder) {
        popUpToBuilder.setInclusive(true);
        return Unit.INSTANCE;
    }
}
