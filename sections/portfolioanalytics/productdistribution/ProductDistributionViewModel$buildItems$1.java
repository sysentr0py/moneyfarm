package com.moneyfarm.sections.portfolioanalytics.productdistribution;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.salesforce.marketingcloud.push.g;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductDistributionViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel", f = "ProductDistributionViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {116}, m = "buildItems", n = {SentryBaseEvent.JsonKeys.USER, "accounts", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", g.h, "portfolioId", "$i$f$map", "$i$f$mapTo", "$i$a$-map-ProductDistributionViewModel$buildItems$4", "$i$a$-sumOfDouble-ProductDistributionViewModel$buildItems$4$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "L$7", "L$10", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class ProductDistributionViewModel$buildItems$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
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
    final /* synthetic */ ProductDistributionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDistributionViewModel$buildItems$1(ProductDistributionViewModel productDistributionViewModel, Continuation<? super ProductDistributionViewModel$buildItems$1> continuation) {
        super(continuation);
        this.this$0 = productDistributionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object buildItems;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        buildItems = this.this$0.buildItems(null, null, this);
        return buildItems;
    }
}
