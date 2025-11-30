package com.moneyfarm.ui.compose;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.MutableFloatState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfRangeSlider.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ui.compose.MfRangeSliderKt$SliderTextField$1$1", f = "MfRangeSlider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class MfRangeSliderKt$SliderTextField$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableFloatState $lastCommittedValue$delegate;
    final /* synthetic */ TextFieldState $state;
    final /* synthetic */ float $value;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfRangeSliderKt$SliderTextField$1$1(TextFieldState textFieldState, float f, MutableFloatState mutableFloatState, Continuation<? super MfRangeSliderKt$SliderTextField$1$1> continuation) {
        super(2, continuation);
        this.$state = textFieldState;
        this.$value = f;
        this.$lastCommittedValue$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MfRangeSliderKt$SliderTextField$1$1(this.$state, this.$value, this.$lastCommittedValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MfRangeSliderKt$SliderTextField$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String obj2 = this.$state.getText().toString();
        if (!Intrinsics.areEqual(this.$value, StringsKt.toFloatOrNull(obj2))) {
            this.$lastCommittedValue$delegate.setFloatValue(this.$value);
            String valueOf = String.valueOf((int) this.$value);
            if (!Intrinsics.areEqual(obj2, valueOf)) {
                TextFieldState textFieldState = this.$state;
                TextFieldBuffer startEdit = textFieldState.startEdit();
                try {
                    startEdit.replace(0, startEdit.getLength(), valueOf);
                    textFieldState.commitEdit(startEdit);
                } finally {
                    textFieldState.finishEditing();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
