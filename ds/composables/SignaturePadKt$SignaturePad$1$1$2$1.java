package com.moneyfarm.ds.composables;

import android.graphics.Path;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SignaturePad.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SignaturePadKt$SignaturePad$1$1$2$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Boolean> $isDrawing$delegate;
    final /* synthetic */ MutableState<Path> $path$delegate;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SignaturePadKt$SignaturePad$1$1$2$1(MutableState<Path> mutableState, MutableState<Boolean> mutableState2) {
        this.$path$delegate = mutableState;
        this.$isDrawing$delegate = mutableState2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final MutableState<Path> mutableState = this.$path$delegate;
        final MutableState<Boolean> mutableState2 = this.$isDrawing$delegate;
        Function1 function1 = new Function1() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$SignaturePad$1$1$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = SignaturePadKt$SignaturePad$1$1$2$1.invoke$lambda$0(MutableState.this, mutableState2, (Offset) obj);
                return invoke$lambda$0;
            }
        };
        final MutableState<Boolean> mutableState3 = this.$isDrawing$delegate;
        Function0 function0 = new Function0() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$SignaturePad$1$1$2$1$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invoke$lambda$1;
                invoke$lambda$1 = SignaturePadKt$SignaturePad$1$1$2$1.invoke$lambda$1(MutableState.this);
                return invoke$lambda$1;
            }
        };
        final MutableState<Path> mutableState4 = this.$path$delegate;
        Object detectDragGestures$default = DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, function1, function0, null, new Function2() { // from class: com.moneyfarm.ds.composables.SignaturePadKt$SignaturePad$1$1$2$1$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit invoke$lambda$3;
                invoke$lambda$3 = SignaturePadKt$SignaturePad$1$1$2$1.invoke$lambda$3(MutableState.this, (PointerInputChange) obj, (Offset) obj2);
                return invoke$lambda$3;
            }
        }, continuation, 4, null);
        return detectDragGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectDragGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(MutableState mutableState, MutableState mutableState2, Offset offset) {
        Path SignaturePad$lambda$1;
        SignaturePad$lambda$1 = SignaturePadKt.SignaturePad$lambda$1(mutableState);
        SignaturePad$lambda$1.moveTo(Float.intBitsToFloat((int) (offset.m5844unboximpl() >> 32)), Float.intBitsToFloat((int) (offset.m5844unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
        SignaturePadKt.SignaturePad$lambda$8(mutableState2, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3(MutableState mutableState, PointerInputChange change, Offset offset) {
        Path SignaturePad$lambda$1;
        Path SignaturePad$lambda$12;
        Intrinsics.checkNotNullParameter(change, "change");
        SignaturePad$lambda$1 = SignaturePadKt.SignaturePad$lambda$1(mutableState);
        SignaturePad$lambda$1.lineTo(Float.intBitsToFloat((int) (change.getPosition() >> 32)), Float.intBitsToFloat((int) (change.getPosition() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)));
        change.consume();
        Path path = new Path();
        SignaturePad$lambda$12 = SignaturePadKt.SignaturePad$lambda$1(mutableState);
        path.addPath(SignaturePad$lambda$12);
        mutableState.setValue(path);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1(MutableState mutableState) {
        SignaturePadKt.SignaturePad$lambda$8(mutableState, false);
        return Unit.INSTANCE;
    }
}
