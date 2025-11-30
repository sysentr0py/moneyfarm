package com.moneyfarm.fragments;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsPagerWrapperFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* synthetic */ class AbsPagerWrapperFragment$setPage$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    final /* synthetic */ AbsPagerWrapperFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPagerWrapperFragment$setPage$1(AbsPagerWrapperFragment absPagerWrapperFragment) {
        super(1, Intrinsics.Kotlin.class, "onComplete", "setPage$onComplete(Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;Z)V", 0);
        this.this$0 = absPagerWrapperFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        AbsPagerWrapperFragment.setPage$onComplete(this.this$0, z);
    }
}
