package com.moneyfarm.sections.stories;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.stories.StoriesContentUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StoriesBottomSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$2$1$1 implements PointerInputEventHandler {
    final /* synthetic */ StoriesContentUIModel.Hint $hint;
    final /* synthetic */ MutableState<Boolean> $isHintEnabled$delegate;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$2$1$1(StoriesContentUIModel.Hint hint, MutableState<Boolean> mutableState) {
        this.$hint = hint;
        this.$isHintEnabled$delegate = mutableState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final StoriesContentUIModel.Hint hint = this.$hint;
        final MutableState<Boolean> mutableState = this.$isHintEnabled$delegate;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$2$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$2$1$1.invoke$lambda$0(StoriesContentUIModel.Hint.this, mutableState, (Offset) obj);
                return invoke$lambda$0;
            }
        }, continuation, 7, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(StoriesContentUIModel.Hint hint, MutableState mutableState, Offset offset) {
        Function0<Unit> disable;
        if (hint != null && (disable = hint.getDisable()) != null) {
            disable.invoke();
        }
        StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$7(mutableState, false);
        return Unit.INSTANCE;
    }
}
