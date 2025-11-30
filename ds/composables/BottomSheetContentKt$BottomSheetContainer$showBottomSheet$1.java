package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BottomSheetContent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ds.composables.BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1", f = "BottomSheetContent.kt", i = {0}, l = {125}, m = "invokeSuspend", n = {"sheetState"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Function2<Composer, Integer, Unit>> $bottomSheetContent$delegate;
    final /* synthetic */ Function2<Composer, Integer, Unit> $content;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<String> $currentSheetId$delegate;
    final /* synthetic */ String $id;
    final /* synthetic */ Map<String, ModalBottomSheetState> $sheetStates;
    Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1(Map<String, ModalBottomSheetState> map, String str, Function2<? super Composer, ? super Integer, Unit> function2, Context context, MutableState<Function2<Composer, Integer, Unit>> mutableState, MutableState<String> mutableState2, Continuation<? super BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1> continuation) {
        super(2, continuation);
        this.$sheetStates = map;
        this.$id = str;
        this.$content = function2;
        this.$context = context;
        this.$bottomSheetContent$delegate = mutableState;
        this.$currentSheetId$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1(this.$sheetStates, this.$id, this.$content, this.$context, this.$bottomSheetContent$delegate, this.$currentSheetId$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BottomSheetContentKt$BottomSheetContainer$showBottomSheet$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Map<String, ModalBottomSheetState> map = this.$sheetStates;
            String str = this.$id;
            Context context = this.$context;
            ModalBottomSheetState modalBottomSheetState = map.get(str);
            if (modalBottomSheetState == null) {
                ModalBottomSheetState modalBottomSheetState2 = new ModalBottomSheetState(ModalBottomSheetValue.Hidden, AndroidDensity_androidKt.Density(context), null, null, true, 12, null);
                map.put(str, modalBottomSheetState2);
                modalBottomSheetState = modalBottomSheetState2;
            }
            ModalBottomSheetState modalBottomSheetState3 = modalBottomSheetState;
            this.$bottomSheetContent$delegate.setValue(this.$content);
            this.$currentSheetId$delegate.setValue(this.$id);
            this.L$0 = SpillingKt.nullOutSpilledVariable(modalBottomSheetState3);
            this.label = 1;
            if (modalBottomSheetState3.show(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
