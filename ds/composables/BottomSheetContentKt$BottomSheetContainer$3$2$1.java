package com.moneyfarm.ds.composables;

import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BottomSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* synthetic */ class BottomSheetContentKt$BottomSheetContainer$3$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    final /* synthetic */ MutableState<Function2<Composer, Integer, Unit>> $bottomSheetContent$delegate;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Map<String, ModalBottomSheetState> $sheetStates;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetContentKt$BottomSheetContainer$3$2$1(CoroutineScope coroutineScope, Map<String, ModalBottomSheetState> map, MutableState<Function2<Composer, Integer, Unit>> mutableState) {
        super(1, Intrinsics.Kotlin.class, "hideBottomSheet", "BottomSheetContainer$hideBottomSheet(Lkotlinx/coroutines/CoroutineScope;Ljava/util/Map;Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
        this.$coroutineScope = coroutineScope;
        this.$sheetStates = map;
        this.$bottomSheetContent$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        BottomSheetContentKt.BottomSheetContainer$hideBottomSheet(this.$coroutineScope, this.$sheetStates, this.$bottomSheetContent$delegate, p0);
    }
}
