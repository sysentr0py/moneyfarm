package com.moneyfarm.sections.pension.add;

import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddPensionScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class AddPensionScreenKt$AddPensionScreen$3$2$1$2$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ MutableState<Boolean> $canDismissBottomSheet$delegate;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionScreenKt$AddPensionScreen$3$2$1$2$1$1(MutableState<Boolean> mutableState) {
        super(1, Intrinsics.Kotlin.class, "canCloseBottomSheet", "AddPensionScreen$canCloseBottomSheet(Landroidx/compose/runtime/MutableState;Z)V", 0);
        this.$canDismissBottomSheet$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        AddPensionScreenKt.AddPensionScreen$lambda$6(this.$canDismissBottomSheet$delegate, z);
    }
}
