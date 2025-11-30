package com.moneyfarm.data.datasource;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.onfido.android.sdk.capture.ui.OnfidoActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDataSourceImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.datasource.UserDataSourceImpl", f = "UserDataSourceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {OnfidoActivity.ONFIDO_RECREATE}, m = "postPortfolioApplications", n = {"portfolioName", "product", ProductIntroRoute.ProductIntroName.IS_TRANSFER, ProductIntroRoute.ProductIntroName.IS_FIND_CHECK_TRANSFER, "instrumentId", "initialOrderType", "initialTargetType"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
/* loaded from: classes9.dex */
public final class UserDataSourceImpl$postPortfolioApplications$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataSourceImpl$postPortfolioApplications$1(UserDataSourceImpl userDataSourceImpl, Continuation<? super UserDataSourceImpl$postPortfolioApplications$1> continuation) {
        super(continuation);
        this.this$0 = userDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.postPortfolioApplications(null, null, null, null, null, null, null, this);
    }
}
