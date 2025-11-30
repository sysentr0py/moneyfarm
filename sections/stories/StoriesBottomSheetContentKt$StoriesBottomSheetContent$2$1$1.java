package com.moneyfarm.sections.stories;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.Constraints;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StoriesBottomSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableIntState $currentIndex$delegate;
    final /* synthetic */ StoriesContentUIModel $model;
    final /* synthetic */ Function0<Unit> $onTrackNext;
    final /* synthetic */ Function0<Unit> $onTrackPrev;
    final /* synthetic */ BoxWithConstraintsScope $this_BoxWithConstraints;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$1$1(BoxWithConstraintsScope boxWithConstraintsScope, StoriesContentUIModel storiesContentUIModel, Function0<Unit> function0, Function0<Unit> function02, MutableIntState mutableIntState) {
        this.$this_BoxWithConstraints = boxWithConstraintsScope;
        this.$model = storiesContentUIModel;
        this.$onTrackNext = function0;
        this.$onTrackPrev = function02;
        this.$currentIndex$delegate = mutableIntState;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final BoxWithConstraintsScope boxWithConstraintsScope = this.$this_BoxWithConstraints;
        final StoriesContentUIModel storiesContentUIModel = this.$model;
        final Function0<Unit> function0 = this.$onTrackNext;
        final Function0<Unit> function02 = this.$onTrackPrev;
        final MutableIntState mutableIntState = this.$currentIndex$delegate;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, new Function1() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = StoriesBottomSheetContentKt$StoriesBottomSheetContent$2$1$1.invoke$lambda$0(BoxWithConstraintsScope.this, storiesContentUIModel, function0, function02, mutableIntState, (Offset) obj);
                return invoke$lambda$0;
            }
        }, continuation, 7, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(BoxWithConstraintsScope boxWithConstraintsScope, StoriesContentUIModel storiesContentUIModel, Function0 function0, Function0 function02, MutableIntState mutableIntState, Offset offset) {
        int StoriesBottomSheetContent$lambda$2;
        int StoriesBottomSheetContent$lambda$22;
        int StoriesBottomSheetContent$lambda$23;
        int StoriesBottomSheetContent$lambda$24;
        if (Float.intBitsToFloat((int) (offset.m5844unboximpl() >> 32)) >= Constraints.m8801getMaxWidthimpl(boxWithConstraintsScope.mo1107getConstraintsmsEJaDk()) / 2) {
            StoriesBottomSheetContent$lambda$23 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$2(mutableIntState);
            if (StoriesBottomSheetContent$lambda$23 < CollectionsKt.getLastIndex(storiesContentUIModel.getPages())) {
                StoriesBottomSheetContent$lambda$24 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$2(mutableIntState);
                mutableIntState.setIntValue(StoriesBottomSheetContent$lambda$24 + 1);
                function0.invoke();
            }
        } else {
            StoriesBottomSheetContent$lambda$2 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$2(mutableIntState);
            if (StoriesBottomSheetContent$lambda$2 > 0) {
                StoriesBottomSheetContent$lambda$22 = StoriesBottomSheetContentKt.StoriesBottomSheetContent$lambda$2(mutableIntState);
                mutableIntState.setIntValue(StoriesBottomSheetContent$lambda$22 - 1);
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
