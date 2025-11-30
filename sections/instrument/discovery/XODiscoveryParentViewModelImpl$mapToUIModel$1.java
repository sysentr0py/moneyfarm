package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryParentViewModelImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModelImpl", f = "XODiscoveryParentViewModelImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {82, 84, 97}, m = "mapToUIModel", n = {"$this$mapToUIModel", "raise$iv$iv$iv", "$this$mapToUIModel_u24lambda_u249", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-XODiscoveryParentViewModelImpl$mapToUIModel$2", "$this$mapToUIModel", "raise$iv$iv$iv", "$this$mapToUIModel_u24lambda_u249", "actualPortfolioId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-XODiscoveryParentViewModelImpl$mapToUIModel$2", "$this$mapToUIModel", "raise$iv$iv$iv", "$this$mapToUIModel_u24lambda_u249", "supportedAssetTypesConfig", "actualPortfolioId", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-XODiscoveryParentViewModelImpl$mapToUIModel$2"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class XODiscoveryParentViewModelImpl$mapToUIModel$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ XODiscoveryParentViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryParentViewModelImpl$mapToUIModel$1(XODiscoveryParentViewModelImpl xODiscoveryParentViewModelImpl, Continuation<? super XODiscoveryParentViewModelImpl$mapToUIModel$1> continuation) {
        super(continuation);
        this.this$0 = xODiscoveryParentViewModelImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object mapToUIModel;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        mapToUIModel = this.this$0.mapToUIModel(null, this);
        return mapToUIModel;
    }
}
