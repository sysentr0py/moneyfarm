package com.moneyfarm.ds.composables;

import android.graphics.Path;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Size;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SignaturePad.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ds.composables.SignaturePadKt$SignaturePad$2$1", f = "SignaturePad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class SignaturePadKt$SignaturePad$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Size> $canvasSize$delegate;
    final /* synthetic */ MutableState<Boolean> $isDrawing$delegate;
    final /* synthetic */ Function2<String, Size, Unit> $onSignatureChange;
    final /* synthetic */ MutableState<Path> $path$delegate;
    final /* synthetic */ float $stroke;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SignaturePadKt$SignaturePad$2$1(Function2<? super String, ? super Size, Unit> function2, MutableState<Size> mutableState, MutableState<Boolean> mutableState2, MutableState<Path> mutableState3, float f, Continuation<? super SignaturePadKt$SignaturePad$2$1> continuation) {
        super(2, continuation);
        this.$onSignatureChange = function2;
        this.$canvasSize$delegate = mutableState;
        this.$isDrawing$delegate = mutableState2;
        this.$path$delegate = mutableState3;
        this.$stroke = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignaturePadKt$SignaturePad$2$1(this.$onSignatureChange, this.$canvasSize$delegate, this.$isDrawing$delegate, this.$path$delegate, this.$stroke, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignaturePadKt$SignaturePad$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long SignaturePad$lambda$4;
        boolean SignaturePad$lambda$7;
        Path SignaturePad$lambda$1;
        long SignaturePad$lambda$42;
        Pair SignaturePad$getBase64FromDrawing;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SignaturePad$lambda$4 = SignaturePadKt.SignaturePad$lambda$4(this.$canvasSize$delegate);
            if (!Size.m5899equalsimpl0(SignaturePad$lambda$4, Size.INSTANCE.m5912getZeroNHjbRc())) {
                SignaturePad$lambda$7 = SignaturePadKt.SignaturePad$lambda$7(this.$isDrawing$delegate);
                if (!SignaturePad$lambda$7) {
                    SignaturePad$lambda$1 = SignaturePadKt.SignaturePad$lambda$1(this.$path$delegate);
                    if (!SignaturePad$lambda$1.isEmpty()) {
                        MutableState<Path> mutableState = this.$path$delegate;
                        float f = this.$stroke;
                        SignaturePad$lambda$42 = SignaturePadKt.SignaturePad$lambda$4(this.$canvasSize$delegate);
                        SignaturePad$getBase64FromDrawing = SignaturePadKt.SignaturePad$getBase64FromDrawing(mutableState, f, SignaturePad$lambda$42);
                        this.$onSignatureChange.invoke(SignaturePad$getBase64FromDrawing.getFirst(), SignaturePad$getBase64FromDrawing.getSecond());
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
