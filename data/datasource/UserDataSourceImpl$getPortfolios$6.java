package com.moneyfarm.data.datasource;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.pdfview.subsamplincscaleimageview.SubsamplingScaleImageView;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserDataSourceImpl.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.datasource.UserDataSourceImpl", f = "UserDataSourceImpl.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {268, SubsamplingScaleImageView.ORIENTATION_270}, m = "getPortfolios", n = {"investmentType", "investmentType", "this_$iv", "accounts", "raise$iv$iv$iv", "$this$getPortfolios_u24lambda_u2437_u24lambda_u2436", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "$i$f$fold", "$i$a$-fold-UserDataSourceImpl$getPortfolios$8", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-UserDataSourceImpl$getPortfolios$8$1", "$i$f$map", "$i$f$mapTo", "$i$a$-map-UserDataSourceImpl$getPortfolios$8$1$2"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7", "I$8"})
/* loaded from: classes9.dex */
public final class UserDataSourceImpl$getPortfolios$6 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    int I$7;
    int I$8;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDataSourceImpl$getPortfolios$6(UserDataSourceImpl userDataSourceImpl, Continuation<? super UserDataSourceImpl$getPortfolios$6> continuation) {
        super(continuation);
        this.this$0 = userDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object portfolios;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        portfolios = this.this$0.getPortfolios((PortfolioTypeEntity) null, (Continuation<? super Either<? extends MfErrorEntity, ? extends List<? extends PortfolioDefinition>>>) this);
        return portfolios;
    }
}
