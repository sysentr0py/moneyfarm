package com.moneyfarm.sections.productintrov3.model;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.productintrov3.ProductIntroState;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: ProductIntroViewModel.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0019R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/model/ProductIntroViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "navigationEvents", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "getNavigationEvents", "()Lkotlinx/coroutines/flow/Flow;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/productintrov3/ProductIntroState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "feesCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "getFeesCollector", "()Lkotlinx/coroutines/flow/FlowCollector;", "onIntent", "", "intent", "(Ljava/lang/Object;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface ProductIntroViewModel<T> {
    FlowCollector<FeesUtils.FeesUI> getFeesCollector();

    Flow<AppRoute.RouteTo> getNavigationEvents();

    ProductIntroType getProductIntroType();

    StateFlow<ProductIntroState> getState();

    void onIntent(T intent);
}
