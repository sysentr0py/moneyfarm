package com.moneyfarm.ds.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MarkdownView.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* synthetic */ class MarkdownView$markwon$1 extends FunctionReferenceImpl implements Function0<Function1<? super String, ? extends Boolean>> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public MarkdownView$markwon$1(Object obj) {
        super(0, obj, MarkdownView.class, "getCustomLinkHandler", "getCustomLinkHandler()Lkotlin/jvm/functions/Function1;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Function1<? super String, ? extends Boolean> invoke() {
        Function1<? super String, ? extends Boolean> customLinkHandler;
        customLinkHandler = ((MarkdownView) this.receiver).getCustomLinkHandler();
        return customLinkHandler;
    }
}
