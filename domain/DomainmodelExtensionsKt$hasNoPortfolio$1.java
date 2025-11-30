package com.moneyfarm.domain;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DomainmodelExtensions.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.domain.DomainmodelExtensionsKt", f = "DomainmodelExtensions.kt", i = {0, 0}, l = {207}, m = "hasNoPortfolio", n = {"$this$hasNoPortfolio", "product"}, s = {"L$0", "L$1"})
/* loaded from: classes9.dex */
public final class DomainmodelExtensionsKt$hasNoPortfolio$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DomainmodelExtensionsKt$hasNoPortfolio$1(Continuation<? super DomainmodelExtensionsKt$hasNoPortfolio$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return DomainmodelExtensionsKt.hasNoPortfolio((UserDataSource) null, (PortfolioTypeEntity) null, this);
    }
}
