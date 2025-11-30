package com.moneyfarm.sections.instrument;

import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstrumentDetailScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailScreenKt$InstrumentDetailScreen$1$1", f = "InstrumentDetailScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InstrumentDetailScreenKt$InstrumentDetailScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<InstrumentDetailScreenAction> $navigationEffect$delegate;
    final /* synthetic */ Function1<InstrumentDetailScreenAction, Unit> $onNavigateEvent;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InstrumentDetailScreenKt$InstrumentDetailScreen$1$1(Function1<? super InstrumentDetailScreenAction, Unit> function1, State<? extends InstrumentDetailScreenAction> state, Continuation<? super InstrumentDetailScreenKt$InstrumentDetailScreen$1$1> continuation) {
        super(2, continuation);
        this.$onNavigateEvent = function1;
        this.$navigationEffect$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InstrumentDetailScreenKt$InstrumentDetailScreen$1$1(this.$onNavigateEvent, this.$navigationEffect$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InstrumentDetailScreenKt$InstrumentDetailScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstrumentDetailScreenAction InstrumentDetailScreen$lambda$2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1<InstrumentDetailScreenAction, Unit> function1 = this.$onNavigateEvent;
        InstrumentDetailScreen$lambda$2 = InstrumentDetailScreenKt.InstrumentDetailScreen$lambda$2(this.$navigationEffect$delegate);
        function1.invoke(InstrumentDetailScreen$lambda$2);
        return Unit.INSTANCE;
    }
}
