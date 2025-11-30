package com.moneyfarm.sections.account.billing;

import android.view.Menu;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.account.billing.BillingActivity;
import com.moneyfarm.sections.account.billing.BillingViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillingActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.billing.BillingActivity$BillingFragment$setupCompose$1$1$1$4$1", f = "BillingActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class BillingActivity$BillingFragment$setupCompose$1$1$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BillingViewModel.BillingViewState $state;
    int label;
    final /* synthetic */ BillingActivity.BillingFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingActivity$BillingFragment$setupCompose$1$1$1$4$1(BillingActivity.BillingFragment billingFragment, BillingViewModel.BillingViewState billingViewState, Continuation<? super BillingActivity$BillingFragment$setupCompose$1$1$1$4$1> continuation) {
        super(2, continuation);
        this.this$0 = billingFragment;
        this.$state = billingViewState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillingActivity$BillingFragment$setupCompose$1$1$1$4$1(this.this$0, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BillingActivity$BillingFragment$setupCompose$1$1$1$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Menu menu;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Toolbar toolbar = this.this$0.getToolbar();
        if (toolbar != null && (menu = toolbar.getMenu()) != null) {
            menu.clear();
        }
        this.this$0.setupFilter(((BillingViewModel.BillingViewState.BillingState) this.$state).getYears());
        return Unit.INSTANCE;
    }
}
