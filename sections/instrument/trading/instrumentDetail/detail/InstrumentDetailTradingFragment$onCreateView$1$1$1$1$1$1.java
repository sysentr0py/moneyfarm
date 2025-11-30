package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.trading.model.InstrumentAlertErrorTypeUI;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailTradingFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/sections/instrument/trading/model/InstrumentAlertErrorTypeUI;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.instrumentDetail.detail.InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1", f = "InstrumentDetailTradingFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1 extends SuspendLambda implements Function2<InstrumentAlertErrorTypeUI, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ InstrumentDetailTradingFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1(InstrumentDetailTradingFragment instrumentDetailTradingFragment, Context context, Continuation<? super InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = instrumentDetailTradingFragment;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1 instrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1 = new InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1(this.this$0, this.$context, continuation);
        instrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1.L$0 = obj;
        return instrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailTradingFragment$onCreateView$1$1$1$1$1$1) create(instrumentAlertErrorTypeUI, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstrumentAlertErrorTypeUI instrumentAlertErrorTypeUI = (InstrumentAlertErrorTypeUI) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.GenericError.INSTANCE)) {
            this.this$0.addGenericError(this.$context);
        } else if (Intrinsics.areEqual(instrumentAlertErrorTypeUI, InstrumentAlertErrorTypeUI.NoFunds.INSTANCE)) {
            this.this$0.addFundsAlert();
        }
        return Unit.INSTANCE;
    }
}
