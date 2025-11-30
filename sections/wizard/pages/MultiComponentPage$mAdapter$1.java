package com.moneyfarm.sections.wizard.pages;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.WizardAction;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MultiComponentPage.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* synthetic */ class MultiComponentPage$mAdapter$1 extends FunctionReferenceImpl implements Function1<Pair<? extends WizardAction, ? extends Function1<? super WizardAction, ? extends Unit>>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiComponentPage$mAdapter$1(Object obj) {
        super(1, obj, MultiComponentPage.class, "invokeAction", "invokeAction(Lkotlin/Pair;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends WizardAction, ? extends Function1<? super WizardAction, ? extends Unit>> pair) {
        invoke2((Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>) pair);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MultiComponentPage) this.receiver).invokeAction(p0);
    }
}
