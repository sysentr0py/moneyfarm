package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.instrument.InstrumentDetailState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/sections/instrument/InstrumentDetailState;", "state", "isRefreshing", ""}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.InstrumentDetailsViewModel$instrumentDetailSections$1", f = "InstrumentDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class InstrumentDetailsViewModel$instrumentDetailSections$1 extends SuspendLambda implements Function3<InstrumentDetailState, Boolean, Continuation<? super InstrumentDetailState>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public InstrumentDetailsViewModel$instrumentDetailSections$1(Continuation<? super InstrumentDetailsViewModel$instrumentDetailSections$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(InstrumentDetailState instrumentDetailState, boolean z, Continuation<? super InstrumentDetailState> continuation) {
        InstrumentDetailsViewModel$instrumentDetailSections$1 instrumentDetailsViewModel$instrumentDetailSections$1 = new InstrumentDetailsViewModel$instrumentDetailSections$1(continuation);
        instrumentDetailsViewModel$instrumentDetailSections$1.L$0 = instrumentDetailState;
        instrumentDetailsViewModel$instrumentDetailSections$1.Z$0 = z;
        return instrumentDetailsViewModel$instrumentDetailSections$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(InstrumentDetailState instrumentDetailState, Boolean bool, Continuation<? super InstrumentDetailState> continuation) {
        return invoke(instrumentDetailState, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstrumentDetailState instrumentDetailState = (InstrumentDetailState) this.L$0;
        boolean z = this.Z$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (instrumentDetailState instanceof InstrumentDetailState.InstrumentContentState) {
            return InstrumentDetailState.InstrumentContentState.copy$default((InstrumentDetailState.InstrumentContentState) instrumentDetailState, null, null, z, 3, null);
        }
        if (Intrinsics.areEqual(instrumentDetailState, InstrumentDetailState.Loading.INSTANCE) || Intrinsics.areEqual(instrumentDetailState, InstrumentDetailState.Error.INSTANCE)) {
            return instrumentDetailState;
        }
        throw new NoWhenBranchMatchedException();
    }
}
