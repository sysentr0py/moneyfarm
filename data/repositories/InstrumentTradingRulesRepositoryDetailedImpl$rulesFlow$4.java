package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: InstrumentTradingRulesRepositoryDetailedImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\u0006H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$Rules;", "<destruct>", "Lkotlin/Triple;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$BaseTradingData;", "Lcom/moneyfarm/domain/repository/InstrumentTradingRulesRepository$TradingConfig;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4", f = "InstrumentTradingRulesRepositoryDetailedImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {42, 44, 62, 72, 74}, m = "invokeSuspend", n = {"$this$transformLatest", "<destruct>", "baseData", "config", "$this$transformLatest", "<destruct>", "baseData", "config", "$this$transformLatest", "<destruct>", "baseData", "config", "$this$recover$iv", "raise$iv$iv$iv$iv", "$this$recover_u24lambda_u249$iv", g.h, "$this$invokeSuspend_u24lambda_u242", "$i$f$recover", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-EitherKt__EitherKt$recover$1$iv", "$i$a$-recover-InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4$result$2", "$this$transformLatest", "<destruct>", "baseData", "config", OnfidoLauncher.KEY_RESULT, "$this$transformLatest", "<destruct>", "baseData", "config"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes9.dex */
final class InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4 extends SuspendLambda implements Function3<FlowCollector<? super LiveDataResult<InstrumentTradingRulesRepository.Rules>>, Triple<? extends InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, ? extends Unit>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ InstrumentTradingRulesRepositoryDetailedImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4(InstrumentTradingRulesRepositoryDetailedImpl instrumentTradingRulesRepositoryDetailedImpl, Continuation<? super InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4> continuation) {
        super(3, continuation);
        this.this$0 = instrumentTradingRulesRepositoryDetailedImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super LiveDataResult<InstrumentTradingRulesRepository.Rules>> flowCollector, Triple<? extends InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, ? extends Unit> triple, Continuation<? super Unit> continuation) {
        return invoke2(flowCollector, (Triple<InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, Unit>) triple, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super LiveDataResult<InstrumentTradingRulesRepository.Rules>> flowCollector, Triple<InstrumentTradingRulesRepository.BaseTradingData, ? extends InstrumentTradingRulesRepository.TradingConfig, Unit> triple, Continuation<? super Unit> continuation) {
        InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4 instrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4 = new InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4(this.this$0, continuation);
        instrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4.L$0 = flowCollector;
        instrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4.L$1 = triple;
        return instrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4.invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.data.repositories.InstrumentTradingRulesRepositoryDetailedImpl$rulesFlow$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
