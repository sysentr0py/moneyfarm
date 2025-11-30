package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.pension.transferonly.screens.TOValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOValueScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOValueScreenKt$TOValueScreen$3$1", f = "TOValueScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TOValueScreenKt$TOValueScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<TOValue.State> $uiState$delegate;
    final /* synthetic */ MutableState<String> $valuationDateField$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOValueScreenKt$TOValueScreen$3$1(MutableState<String> mutableState, State<TOValue.State> state, Continuation<? super TOValueScreenKt$TOValueScreen$3$1> continuation) {
        super(2, continuation);
        this.$valuationDateField$delegate = mutableState;
        this.$uiState$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOValueScreenKt$TOValueScreen$3$1(this.$valuationDateField$delegate, this.$uiState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOValueScreenKt$TOValueScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String TOValueScreen$lambda$16;
        TOValue.State TOValueScreen$lambda$0;
        TOValue.State TOValueScreen$lambda$02;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            TOValueScreen$lambda$16 = TOValueScreenKt.TOValueScreen$lambda$16(this.$valuationDateField$delegate);
            TOValueScreen$lambda$0 = TOValueScreenKt.TOValueScreen$lambda$0(this.$uiState$delegate);
            if (!Intrinsics.areEqual(TOValueScreen$lambda$16, TOValueScreen$lambda$0.getValuationDate())) {
                MutableState<String> mutableState = this.$valuationDateField$delegate;
                TOValueScreen$lambda$02 = TOValueScreenKt.TOValueScreen$lambda$0(this.$uiState$delegate);
                mutableState.setValue(TOValueScreen$lambda$02.getValuationDate());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
