package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BottomSheetContent.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* synthetic */ class BottomSheetContentKt$BottomSheetContainer$3$1$1 extends FunctionReferenceImpl implements Function2<String, Function2<? super Composer, ? super Integer, ? extends Unit>, Unit> {
    final /* synthetic */ MutableState<Function2<Composer, Integer, Unit>> $bottomSheetContent$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<String> $currentSheetId$delegate;
    final /* synthetic */ Map<String, ModalBottomSheetState> $sheetStates;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetContentKt$BottomSheetContainer$3$1$1(CoroutineScope coroutineScope, Map<String, ModalBottomSheetState> map, Context context, MutableState<Function2<Composer, Integer, Unit>> mutableState, MutableState<String> mutableState2) {
        super(2, Intrinsics.Kotlin.class, "showBottomSheet", "BottomSheetContainer$showBottomSheet(Lkotlinx/coroutines/CoroutineScope;Ljava/util/Map;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", 0);
        this.$coroutineScope = coroutineScope;
        this.$sheetStates = map;
        this.$context = context;
        this.$bottomSheetContent$delegate = mutableState;
        this.$currentSheetId$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Function2<? super Composer, ? super Integer, ? extends Unit> function2) {
        invoke2(str, (Function2<? super Composer, ? super Integer, Unit>) function2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, Function2<? super Composer, ? super Integer, Unit> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        BottomSheetContentKt.BottomSheetContainer$showBottomSheet(this.$coroutineScope, this.$sheetStates, this.$context, this.$bottomSheetContent$delegate, this.$currentSheetId$delegate, p0, p1);
    }
}
