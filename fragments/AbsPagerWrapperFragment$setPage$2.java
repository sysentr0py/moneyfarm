package com.moneyfarm.fragments;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentTransaction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AbsPagerWrapperFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* synthetic */ class AbsPagerWrapperFragment$setPage$2 extends FunctionReferenceImpl implements Function0<Unit> {
    final /* synthetic */ AbsPagerFragment $fragment;
    final /* synthetic */ FragmentTransaction $transaction;
    final /* synthetic */ View $view;
    final /* synthetic */ AbsPagerWrapperFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPagerWrapperFragment$setPage$2(AbsPagerWrapperFragment absPagerWrapperFragment, AbsPagerFragment absPagerFragment, FragmentTransaction fragmentTransaction, View view) {
        super(0, Intrinsics.Kotlin.class, "continueFlow", "setPage$continueFlow(Lcom/moneyfarm/fragments/AbsPagerWrapperFragment;Lcom/moneyfarm/fragments/AbsPagerFragment;Landroidx/fragment/app/FragmentTransaction;Landroid/view/View;)V", 0);
        this.this$0 = absPagerWrapperFragment;
        this.$fragment = absPagerFragment;
        this.$transaction = fragmentTransaction;
        this.$view = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AbsPagerWrapperFragment.setPage$continueFlow(this.this$0, this.$fragment, this.$transaction, this.$view);
    }
}
