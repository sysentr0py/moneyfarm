package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.ShowErrorUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: ShowErrorUtil.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
final /* synthetic */ class ShowErrorUtil$showLater$1 extends FunctionReferenceImpl implements Function0<ShowErrorUtil.ShowLaterRunner> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public ShowErrorUtil$showLater$1(Object obj) {
        super(0, obj, ShowErrorUtil.class, "getShowLaterRunner", "getShowLaterRunner()Lcom/moneyfarm/core/utils/ShowErrorUtil$ShowLaterRunner;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ShowErrorUtil.ShowLaterRunner invoke() {
        ShowErrorUtil.ShowLaterRunner showLaterRunner;
        showLaterRunner = ((ShowErrorUtil) this.receiver).getShowLaterRunner();
        return showLaterRunner;
    }
}
