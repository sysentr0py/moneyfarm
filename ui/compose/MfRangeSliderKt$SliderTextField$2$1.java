package com.moneyfarm.ui.compose;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextRangeKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfRangeSlider.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ui.compose.MfRangeSliderKt$SliderTextField$2$1", f = "MfRangeSlider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class MfRangeSliderKt$SliderTextField$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $isFocused$delegate;
    final /* synthetic */ MutableFloatState $lastCommittedValue$delegate;
    final /* synthetic */ Function1<Float, Unit> $onValueChange;
    final /* synthetic */ TextFieldState $state;
    final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MfRangeSliderKt$SliderTextField$2$1(TextFieldState textFieldState, ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super Float, Unit> function1, State<Boolean> state, MutableFloatState mutableFloatState, Continuation<? super MfRangeSliderKt$SliderTextField$2$1> continuation) {
        super(2, continuation);
        this.$state = textFieldState;
        this.$valueRange = closedFloatingPointRange;
        this.$onValueChange = function1;
        this.$isFocused$delegate = state;
        this.$lastCommittedValue$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MfRangeSliderKt$SliderTextField$2$1(this.$state, this.$valueRange, this.$onValueChange, this.$isFocused$delegate, this.$lastCommittedValue$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MfRangeSliderKt$SliderTextField$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean SliderTextField_v2qD6rA$lambda$15;
        TextFieldState textFieldState;
        float SliderTextField_v2qD6rA$lambda$17;
        float SliderTextField_v2qD6rA$lambda$172;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SliderTextField_v2qD6rA$lambda$15 = MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$15(this.$isFocused$delegate);
            if (SliderTextField_v2qD6rA$lambda$15) {
                textFieldState = this.$state;
                TextFieldBuffer startEdit = textFieldState.startEdit();
                try {
                    startEdit.m1819setSelection5zctL8(TextRangeKt.TextRange(0, startEdit.getLength()));
                    textFieldState.commitEdit(startEdit);
                    textFieldState.finishEditing();
                } finally {
                }
            } else {
                String obj2 = this.$state.getText().toString();
                Float floatOrNull = StringsKt.toFloatOrNull(obj2);
                if (floatOrNull != null) {
                    SliderTextField_v2qD6rA$lambda$172 = MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$17(this.$lastCommittedValue$delegate);
                    if (!Intrinsics.areEqual(floatOrNull, SliderTextField_v2qD6rA$lambda$172)) {
                        float floatValue = ((Number) RangesKt.coerceIn(floatOrNull, this.$valueRange)).floatValue();
                        this.$lastCommittedValue$delegate.setFloatValue(floatValue);
                        this.$onValueChange.invoke(Boxing.boxFloat(floatValue));
                    }
                }
                if (floatOrNull == null || obj2.length() == 0) {
                    textFieldState = this.$state;
                    MutableFloatState mutableFloatState = this.$lastCommittedValue$delegate;
                    TextFieldBuffer startEdit2 = textFieldState.startEdit();
                    try {
                        int length = startEdit2.getLength();
                        SliderTextField_v2qD6rA$lambda$17 = MfRangeSliderKt.SliderTextField_v2qD6rA$lambda$17(mutableFloatState);
                        startEdit2.replace(0, length, String.valueOf((int) SliderTextField_v2qD6rA$lambda$17));
                        textFieldState.commitEdit(startEdit2);
                    } finally {
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
